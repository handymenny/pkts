/** */
package it.smartphonecombo.uecapabilityparser.pcap.packet.impl;

import it.smartphonecombo.uecapabilityparser.pcap.buffer.Buffer;
import it.smartphonecombo.uecapabilityparser.pcap.packet.IPPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.Packet;
import it.smartphonecombo.uecapabilityparser.pcap.packet.PacketParseException;
import it.smartphonecombo.uecapabilityparser.pcap.packet.TransportPacket;
import it.smartphonecombo.uecapabilityparser.pcap.packet.UDPPacket;
import it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol;
import java.io.IOException;

/**
 * ALL packets within this library must implement this {@link AbstractPacket}.
 *
 * @author jonas@jonasborjesson.com
 */
public abstract class AbstractPacket implements Packet {

    /** The protocol of this frame */
    private final Protocol protocol;

    /**
     * A packet may contain additional packets, which are carried within the payload. Note, not all
     * packets have payloads.
     */
    private final Buffer payload;

    /** The parent packet. */
    private final Packet parent;

    /** The next packet. */
    private Packet nextPacket;

    /**
     * @param p the protocol that this {@link Packet} is representing.
     * @param parent all {@link Packet} have a parent, this is it.
     * @param payload the payload of the packet, which may be null. Note, this is the actual payload
     *     of this packet. For an {@link IPPacket} that would typically be {@link TransportPacket}
     *     (such as udp or tcp). For a {@link UDPPacket}, the payload could really be anything.
     */
    public AbstractPacket(final Protocol p, final Packet parent, final Buffer payload) {
        assert p != null;
        this.protocol = p;
        this.payload = payload;
        this.parent = parent;
    }

    /*
     * (non-Javadoc)
     *
     * @see it.smartphonecombo.uecapabilityparser.pcap.packet.Packet#verify()
     */
    @Override
    public void verify() {
        // TODO Auto-generated method stub
    }

    @Override
    public abstract Packet clone();

    @Override
    public Packet getParentPacket() {
        return this.parent;
    }

    /*
     * (non-Javadoc)
     *
     * @see it.smartphonecombo.uecapabilityparser.pcap.packet.Packet#hasProtocol(it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol)
     */
    @Override
    public boolean hasProtocol(final Protocol p) throws IOException {
        if (p == null) {
            return false;
        }

        try {
            final Packet packet = getPacket(p);
            return packet != null;
        } catch (final Exception e) {
            return false;
        }
    }

    /*
     * (non-Javadoc)
     *
     * @see it.smartphonecombo.uecapabilityparser.pcap.packet.Packet#getProtocol()
     */
    @Override
    public Protocol getProtocol() {
        return this.protocol;
    }

    /*
     * (non-Javadoc)
     *
     * @see it.smartphonecombo.uecapabilityparser.pcap.packet.Packet#getPacket(it.smartphonecombo.uecapabilityparser.pcap.protocol.Protocol)
     */
    @Override
    public Packet getPacket(final Protocol p) throws IOException, PacketParseException {
        if (this.protocol == p) {
            return this;
        }

        final Packet child = getNextPacket();
        if (child != null && child.getProtocol() == p) {
            return child;
        }

        if (child == null) {
            return checkParent(p);
        }

        return child.getPacket(p);
    }

    public Packet checkParent(final Protocol p) {
        Packet current = this.parent;
        while (current != null && current.getProtocol() != p) {
            current = current.getParentPacket();
        }

        return current;
    }

    /*
     * (non-Javadoc)
     *
     * @see it.smartphonecombo.uecapabilityparser.pcap.packet.Packet#getName()
     */
    @Override
    public String getName() {
        return this.protocol.getName();
    }

    /*
     * (non-Javadoc)
     *
     * @see it.smartphonecombo.uecapabilityparser.pcap.packet.Packet#getPayload()
     */
    @Override
    public Buffer getPayload() {
        if (this.payload != null) {
            return this.payload.slice();
        }
        return null;
    }
}
