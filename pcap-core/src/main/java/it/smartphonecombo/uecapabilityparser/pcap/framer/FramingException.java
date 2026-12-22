package it.smartphonecombo.uecapabilityparser.pcap.framer;

import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;

public class FramingException extends RuntimeException {
    private final Protocol protocol;

    FramingException(final String message, final Protocol protocol) {
        super(message);
        this.protocol = protocol;
    }

    public Protocol getProtocol() {
        return protocol;
    }
}
