/** */
package it.smartphonecombo.uecapabilityparser.pcap.framer;

import it.smartphonecombo.uecapabilityparser.pcap.Clock;
import it.smartphonecombo.uecapabilityparser.pcap.Pcap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * FramerFactory
 *
 * @author jonas@jonasborjesson.com
 */
public final class FramerManager {

    private static final FramerManager instance = new FramerManager();

    /**
     * The current time in the system, which is driven by {@link
     * Pcap#loop(it.smartphonecombo.uecapabilityparser.pcap.PacketHandler)}.
     */
    private final PcapClock clock = new PcapClock();

    public static final FramerManager getInstance() {
        return instance;
    }

    /** */
    private FramerManager() {
        // left empty intentionally
    }

    /**
     * Move the {@link Clock} to the specified time.
     *
     * @param time
     */
    public void tick(final long time) {
        this.clock.tick(time);
    }

    private static class PcapClock implements Clock {

        private final AtomicLong currentTime = new AtomicLong();

        public PcapClock() {
            // left empty intentionally
        }

        @Override
        public long currentTimeMillis() {
            return this.currentTime.get();
        }

        public void tick(final long time) {
            // final SimpleDateFormat formatter = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss.SSS");
            // final Date date = new Date(time / 1000);
            // System.out.println("Time is: " + formatter.format(date));
            this.currentTime.set(time);
        }
    }
}
