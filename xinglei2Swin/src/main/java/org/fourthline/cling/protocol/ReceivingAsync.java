package org.fourthline.cling.protocol;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.transport.RouterException;

public abstract class ReceivingAsync<M extends UpnpMessage> implements Runnable {
    private static final Logger log = Logger.getLogger(UpnpService.class.getName());
    private M inputMessage;
    private final UpnpService upnpService;

    protected abstract void execute() throws RouterException;

    protected boolean waitBeforeExecution() throws InterruptedException {
        return true;
    }

    protected ReceivingAsync(UpnpService upnpService, M m) {
        this.upnpService = upnpService;
        this.inputMessage = m;
    }

    public UpnpService getUpnpService() {
        return this.upnpService;
    }

    public M getInputMessage() {
        return this.inputMessage;
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.waitBeforeExecution();	 Catch:{ InterruptedException -> 0x0005 }
        goto L_0x0024;
    L_0x0005:
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Protocol wait before execution interrupted (on shutdown?): ";
        r1.append(r2);
        r2 = r7.getClass();
        r2 = r2.getSimpleName();
        r1.append(r2);
        r1 = r1.toString();
        r0.info(r1);
        r0 = 0;
    L_0x0024:
        if (r0 == 0) goto L_0x0081;
    L_0x0026:
        r7.execute();	 Catch:{ Exception -> 0x002a }
        goto L_0x0081;
    L_0x002a:
        r0 = move-exception;
        r1 = org.seamless.util.Exceptions.unwrap(r0);
        r2 = r1 instanceof java.lang.InterruptedException;
        r3 = "': ";
        if (r2 == 0) goto L_0x005c;
    L_0x0035:
        r2 = log;
        r4 = java.util.logging.Level.INFO;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "Interrupted protocol '";
        r5.append(r6);
        r6 = r7.getClass();
        r6 = r6.getSimpleName();
        r5.append(r6);
        r5.append(r3);
        r5.append(r0);
        r0 = r5.toString();
        r2.log(r4, r0, r1);
        goto L_0x0081;
    L_0x005c:
        r1 = new java.lang.RuntimeException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "Fatal error while executing protocol '";
        r2.append(r4);
        r4 = r7.getClass();
        r4 = r4.getSimpleName();
        r2.append(r4);
        r2.append(r3);
        r2.append(r0);
        r2 = r2.toString();
        r1.<init>(r2, r0);
        throw r1;
    L_0x0081:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.protocol.ReceivingAsync.run():void");
    }

    protected <H extends UpnpHeader> H getFirstHeader(Type type, Class<H> cls) {
        return getInputMessage().getHeaders().getFirstHeader(type, cls);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
