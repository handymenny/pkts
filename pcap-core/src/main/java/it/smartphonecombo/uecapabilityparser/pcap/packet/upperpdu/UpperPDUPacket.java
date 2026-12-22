/** */
package it.smartphonecombo.uecapabilityparser.pcap.packet.upperpdu;

import it.smartphonecombo.uecapabilityparser.pcap.packet.Packet;

public interface UpperPDUPacket extends Packet, Cloneable {
    @Override
    UpperPDUPacket clone();

    PDUOption[] getOptions();

    String getDissector();
}
