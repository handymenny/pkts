/** */
package it.smartphonecombo.uecapabilityparser.pcap.framer;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.TransportPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.GsmTapV3Packet;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.impl.GsmTapV3Metadata;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.impl.GsmTapV3PacketImpl;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;
import java.io.IOException;

/**
 * GSMTAP v3, see the <a
 * href="https://gitea.osmocom.org/peremen/gsmtapv3/src/branch/master/GSMTAPv3.md">specification</a>.
 *
 * <p>Packets in the draft format, which has no end of metadata tag, are tolerated.
 */
public final class GsmTapV3Framer implements Framer<TransportPacket, GsmTapV3Packet> {

    public GsmTapV3Framer() {
        // left empty intentionally
    }

    /** {@inheritDoc} */
    @Override
    public Protocol getProtocol() {
        return Protocol.GSMTAPV3;
    }

    /** {@inheritDoc} */
    @Override
    public GsmTapV3Packet frame(final TransportPacket parent, final Buffer buffer)
            throws IOException {
        Buffer header = buffer.readBytes(getPayloadOffset(buffer));
        Buffer payload = buffer.readBytes(buffer.getReadableBytes());
        return new GsmTapV3PacketImpl(parent, header, payload);
    }

    /** {@inheritDoc} */
    @Override
    public boolean accept(final Buffer data) throws IOException {
        int version = data.getUnsignedByte(0);

        // accept only version 3
        if (version != 3) {
            return false;
        }

        int readable = data.getReadableBytes();
        if (readable < GsmTapV3Metadata.FIXED_HEADER_LENGTH) {
            return false;
        }

        int declared = getDeclaredHeaderLength(data);
        if (declared < GsmTapV3Metadata.FIXED_HEADER_LENGTH) {
            return false;
        }

        // The declared length is rounded up to 32 bits, so with a payload of less than 3 bytes it
        // can exceed the packet even though the header is complete.
        return declared <= readable || (declared - readable < 4 && findEndOfMetadata(data) >= 0);
    }

    /** The header length is expressed in number of 32bit words */
    private static int getDeclaredHeaderLength(final Buffer data) {
        return data.getUnsignedShort(2) * 4;
    }

    private static int findEndOfMetadata(final Buffer data) {
        int end = Math.min(getDeclaredHeaderLength(data), data.getReadableBytes());
        return GsmTapV3Metadata.findTag(data, end, GsmTapV3Metadata.END_OF_METADATA);
    }

    /**
     * The payload starts right after the end of metadata tag, which can be up to 3 bytes before the
     * declared (rounded up) header length. The draft has no such tag: there the declared length is
     * all we have.
     */
    private static int getPayloadOffset(final Buffer data) {
        int endOfMetadata = findEndOfMetadata(data);
        return endOfMetadata >= 0 ? endOfMetadata + 2 : getDeclaredHeaderLength(data);
    }
}
