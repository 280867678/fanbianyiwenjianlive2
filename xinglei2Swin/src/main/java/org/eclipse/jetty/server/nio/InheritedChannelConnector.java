package org.eclipse.jetty.server.nio;

import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class InheritedChannelConnector extends SelectChannelConnector {
    private static final Logger LOG = Log.getLogger(InheritedChannelConnector.class);

    public void open() throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = 0;
        r1 = java.lang.System.inheritedChannel();	 Catch:{ NoSuchMethodError -> 0x004c }
        r2 = r1 instanceof java.nio.channels.ServerSocketChannel;	 Catch:{ NoSuchMethodError -> 0x004c }
        if (r2 == 0) goto L_0x000f;	 Catch:{ NoSuchMethodError -> 0x004c }
    L_0x000a:
        r1 = (java.nio.channels.ServerSocketChannel) r1;	 Catch:{ NoSuchMethodError -> 0x004c }
        r5._acceptChannel = r1;	 Catch:{ NoSuchMethodError -> 0x004c }
        goto L_0x003f;	 Catch:{ NoSuchMethodError -> 0x004c }
    L_0x000f:
        r2 = LOG;	 Catch:{ NoSuchMethodError -> 0x004c }
        r3 = new java.lang.StringBuilder;	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.<init>();	 Catch:{ NoSuchMethodError -> 0x004c }
        r4 = "Unable to use System.inheritedChannel() [";	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.append(r4);	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.append(r1);	 Catch:{ NoSuchMethodError -> 0x004c }
        r1 = "]. Trying a new ServerSocketChannel at ";	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.append(r1);	 Catch:{ NoSuchMethodError -> 0x004c }
        r1 = r5.getHost();	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.append(r1);	 Catch:{ NoSuchMethodError -> 0x004c }
        r1 = ":";	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.append(r1);	 Catch:{ NoSuchMethodError -> 0x004c }
        r1 = r5.getPort();	 Catch:{ NoSuchMethodError -> 0x004c }
        r3.append(r1);	 Catch:{ NoSuchMethodError -> 0x004c }
        r1 = r3.toString();	 Catch:{ NoSuchMethodError -> 0x004c }
        r3 = new java.lang.Object[r0];	 Catch:{ NoSuchMethodError -> 0x004c }
        r2.warn(r1, r3);	 Catch:{ NoSuchMethodError -> 0x004c }
    L_0x003f:
        r1 = r5._acceptChannel;	 Catch:{ NoSuchMethodError -> 0x004c }
        if (r1 == 0) goto L_0x0055;	 Catch:{ NoSuchMethodError -> 0x004c }
    L_0x0043:
        r1 = r5._acceptChannel;	 Catch:{ NoSuchMethodError -> 0x004c }
        r2 = 1;	 Catch:{ NoSuchMethodError -> 0x004c }
        r1.configureBlocking(r2);	 Catch:{ NoSuchMethodError -> 0x004c }
        goto L_0x0055;
    L_0x004a:
        r0 = move-exception;
        goto L_0x005e;
    L_0x004c:
        r1 = LOG;	 Catch:{ all -> 0x004a }
        r2 = "Need at least Java 5 to use socket inherited from xinetd/inetd.";	 Catch:{ all -> 0x004a }
        r0 = new java.lang.Object[r0];	 Catch:{ all -> 0x004a }
        r1.warn(r2, r0);	 Catch:{ all -> 0x004a }
    L_0x0055:
        r0 = r5._acceptChannel;	 Catch:{ all -> 0x004a }
        if (r0 != 0) goto L_0x005c;	 Catch:{ all -> 0x004a }
    L_0x0059:
        super.open();	 Catch:{ all -> 0x004a }
    L_0x005c:
        monitor-exit(r5);	 Catch:{ all -> 0x004a }
        return;	 Catch:{ all -> 0x004a }
    L_0x005e:
        monitor-exit(r5);	 Catch:{ all -> 0x004a }
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.nio.InheritedChannelConnector.open():void");
    }
}
