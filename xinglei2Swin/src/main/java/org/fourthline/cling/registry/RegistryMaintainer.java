package org.fourthline.cling.registry;

import java.util.logging.Level;
import java.util.logging.Logger;

public class RegistryMaintainer implements Runnable {
    private static Logger log = Logger.getLogger(RegistryMaintainer.class.getName());
    private final RegistryImpl registry;
    private final int sleepIntervalMillis;
    private volatile boolean stopped = false;

    public RegistryMaintainer(RegistryImpl registryImpl, int i) {
        this.registry = registryImpl;
        this.sleepIntervalMillis = i;
    }

    public void stop() {
        if (log.isLoggable(Level.FINE)) {
            log.fine("Setting stopped status on thread");
        }
        this.stopped = true;
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r3.stopped = r0;
        r0 = log;
        r1 = java.util.logging.Level.FINE;
        r0 = r0.isLoggable(r1);
        if (r0 == 0) goto L_0x0025;
    L_0x000d:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Running registry maintenance loop every milliseconds: ";
        r1.append(r2);
        r2 = r3.sleepIntervalMillis;
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
    L_0x0025:
        r0 = r3.stopped;
        if (r0 != 0) goto L_0x0039;
    L_0x0029:
        r0 = r3.registry;	 Catch:{ InterruptedException -> 0x0035 }
        r0.maintain();	 Catch:{ InterruptedException -> 0x0035 }
        r0 = r3.sleepIntervalMillis;	 Catch:{ InterruptedException -> 0x0035 }
        r0 = (long) r0;	 Catch:{ InterruptedException -> 0x0035 }
        java.lang.Thread.sleep(r0);	 Catch:{ InterruptedException -> 0x0035 }
        goto L_0x0025;
    L_0x0035:
        r0 = 1;
        r3.stopped = r0;
        goto L_0x0025;
    L_0x0039:
        r0 = log;
        r1 = "Stopped status on thread received, ending maintenance loop";
        r0.fine(r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.registry.RegistryMaintainer.run():void");
    }
}
