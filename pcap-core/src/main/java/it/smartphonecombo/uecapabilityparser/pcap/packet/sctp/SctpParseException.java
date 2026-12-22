package it.smartphonecombo.uecapabilityparser.pcap.packet.sctp;

import it.smartphonecombo.uecapabilityparser.pcap.packet.PacketParseException;

public class SctpParseException extends PacketParseException {

    public SctpParseException(final int errorOffset, final String message) {
        super(errorOffset, message);
    }
}
