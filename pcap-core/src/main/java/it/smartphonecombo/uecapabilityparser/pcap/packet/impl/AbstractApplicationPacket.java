/** */
package it.smartphonecombo.uecapabilityparser.pcap.packet.impl;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.TransportPacket;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;

/**
 * @author jonas@jonasborjesson.com
 */
public abstract class AbstractApplicationPacket extends AbstractPacket
        implements ApplicationPacket {

    private final TransportPacket parent;

    private final Buffer payload;

    /**
     * @param p
     * @param parent
     * @param payload
     */
    public AbstractApplicationPacket(
            final Protocol p, final TransportPacket parent, final Buffer payload) {
        super(p, parent, payload);
        this.parent = parent;
        this.payload = payload;
    }

    protected TransportPacket getParent() {
        return this.parent;
    }

    /** {@inheritDoc} */
    @Override
    public final long getArrivalTime() {
        return this.parent.getArrivalTime();
    }

    /** {@inheritDoc} */
    @Override
    public abstract ApplicationPacket clone();
}
