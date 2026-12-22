package it.smartphonecombo.uecapabilityparser.pcap.packet.sctp;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.IPPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.TransportPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.sctp.impl.SctpPacketImpl;
import java.util.List;

public interface SctpPacket extends TransportPacket {

    static SctpPacket frame(final IPPacket ipPacket, final Buffer buffer) {
        return SctpPacketImpl.frame(ipPacket, buffer);
    }

    List<SctpChunk> getChunks();
}
