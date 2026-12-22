/** */
package it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.impl;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.Packet;
import it.smartphonecombo.uecapabilityparser.pcap.packet.TransportPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.GsmTapV3Packet;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.GsmTapV3SubType.IGsmTapV3SubType;
import it.smartphonecombo.uecapabilityparser.pcap.packet.gsmtap.GsmTapV3Type;
import it.smartphonecombo.uecapabilityparser.pcap.packet.impl.AbstractPacket;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;
import java.io.IOException;

public final class GsmTapV3PacketImpl extends AbstractPacket implements GsmTapV3Packet {

    private final TransportPacket parent;
    private final Buffer headers;

    public GsmTapV3PacketImpl(
            final TransportPacket parent, final Buffer headers, final Buffer payload) {
        super(Protocol.GSMTAPV3, parent, payload);
        this.parent = parent;
        this.headers = headers;
    }

    @Override
    public long getArrivalTime() {
        return parent.getArrivalTime();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GSMTAP ");
        sb.append(" Version: ")
                .append(getVersion())
                .append(" Type: ")
                .append(getType())
                .append("(")
                .append(getTypeAsInt())
                .append(")")
                .append(" SubType: ")
                .append(getSubType())
                .append("(")
                .append(getSubTypeAsInt())
                .append(")")
                .append(" Header Length: ")
                .append(getHeaders().getReadableBytes())
                .append(" Payload Length: ")
                .append(getPayload().getReadableBytes());
        return sb.toString();
    }

    @Override
    public GsmTapV3Packet clone() {
        final TransportPacket p = this.parent.clone();
        return new GsmTapV3PacketImpl(p, this.headers.clone(), getPayload().clone());
    }

    @Override
    public Packet getNextPacket() throws IOException {
        return null;
    }

    @Override
    public Buffer getHeaders() {
        return headers;
    }

    @Override
    public int getVersion() {
        return headers.getUnsignedByte(0);
    }

    @Override
    public GsmTapV3Type getType() {
        return GsmTapV3Type.valueOf(getTypeAsInt());
    }

    private int getTypeAsInt() {
        return headers.getUnsignedShort(4);
    }

    @Override
    public IGsmTapV3SubType getSubType() {
        return IGsmTapV3SubType.valueOf(getType(), getSubTypeAsInt());
    }

    private int getSubTypeAsInt() {
        return headers.getUnsignedShort(6);
    }

    @Override
    public int getArfcn() {
        int offset =
                GsmTapV3Metadata.findTag(
                        headers, headers.getReadableBytes(), GsmTapV3Metadata.CHANNEL_NUMBER);
        if (offset < 0 || headers.getUnsignedShort(offset + 2) != 4) {
            return -1;
        }
        // The most significant bit is the direction (uplink or downlink) for GSM and the other
        // technologies without separate uplink and downlink channel numbers.
        return headers.getInt(offset + 4) & 0x7fffffff;
    }
}
