/** */
package it.smartphonecombo.uecapabilityparser.pcap.framer;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.IPPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.sctp.SctpPacket;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;
import java.io.IOException;

/**
 * @author jonas@jonasborjesson.com
 */
public final class SctpFramer implements Framer<IPPacket, SctpPacket> {

    public SctpFramer() {
        // left empty intentionally
    }

    /** {@inheritDoc} */
    @Override
    public Protocol getProtocol() {
        return Protocol.SCTP;
    }

    /** {@inheritDoc} */
    @Override
    public SctpPacket frame(final IPPacket parent, final Buffer buffer) throws IOException {
        return SctpPacket.frame(parent, buffer);
    }

    /** {@inheritDoc} */
    @Override
    public boolean accept(final Buffer data) throws IOException {
        // TODO Auto-generated method stub
        return false;
    }
}
