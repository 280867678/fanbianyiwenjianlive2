package org.fourthline.cling.protocol.async;

import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.model.message.discovery.OutgoingSearchRequest;
import org.fourthline.cling.model.message.header.MXHeader;
import org.fourthline.cling.model.message.header.STAllHeader;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.model.message.header.UpnpHeader.Type;
import org.fourthline.cling.protocol.SendingAsync;

public class SendingSearch extends SendingAsync {
    private static final Logger log = Logger.getLogger(SendingSearch.class.getName());
    private final int mxSeconds;
    private final UpnpHeader searchTarget;

    public int getBulkIntervalMilliseconds() {
        return 500;
    }

    public int getBulkRepeat() {
        return 5;
    }

    protected void prepareOutgoingSearchRequest(OutgoingSearchRequest outgoingSearchRequest) {
    }

    public SendingSearch(UpnpService upnpService) {
        this(upnpService, new STAllHeader());
    }

    public SendingSearch(UpnpService upnpService, UpnpHeader upnpHeader) {
        this(upnpService, upnpHeader, MXHeader.DEFAULT_VALUE.intValue());
    }

    public SendingSearch(UpnpService upnpService, UpnpHeader upnpHeader, int i) {
        super(upnpService);
        if (Type.ST.isValidHeaderType(upnpHeader.getClass()) != null) {
            this.searchTarget = upnpHeader;
            this.mxSeconds = i;
            return;
        }
        i = new StringBuilder();
        i.append("Given search target instance is not a valid header class for type ST: ");
        i.append(upnpHeader.getClass());
        throw new IllegalArgumentException(i.toString());
    }

    public UpnpHeader getSearchTarget() {
        return this.searchTarget;
    }

    public int getMxSeconds() {
        return this.mxSeconds;
    }

    protected void execute() throws org.fourthline.cling.transport.RouterException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = log;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Executing search for target: ";
        r1.append(r2);
        r2 = r5.searchTarget;
        r2 = r2.getString();
        r1.append(r2);
        r2 = " with MX seconds: ";
        r1.append(r2);
        r2 = r5.getMxSeconds();
        r1.append(r2);
        r1 = r1.toString();
        r0.fine(r1);
        r0 = new org.fourthline.cling.model.message.discovery.OutgoingSearchRequest;
        r1 = r5.searchTarget;
        r2 = r5.getMxSeconds();
        r0.<init>(r1, r2);
        r5.prepareOutgoingSearchRequest(r0);
        r1 = 0;
    L_0x0037:
        r2 = r5.getBulkRepeat();
        if (r1 >= r2) goto L_0x0072;
    L_0x003d:
        r2 = r5.getUpnpService();	 Catch:{ InterruptedException -> 0x0072 }
        r2 = r2.getRouter();	 Catch:{ InterruptedException -> 0x0072 }
        r2.send(r0);	 Catch:{ InterruptedException -> 0x0072 }
        r2 = log;	 Catch:{ InterruptedException -> 0x0072 }
        r3 = new java.lang.StringBuilder;	 Catch:{ InterruptedException -> 0x0072 }
        r3.<init>();	 Catch:{ InterruptedException -> 0x0072 }
        r4 = "Sleeping ";	 Catch:{ InterruptedException -> 0x0072 }
        r3.append(r4);	 Catch:{ InterruptedException -> 0x0072 }
        r4 = r5.getBulkIntervalMilliseconds();	 Catch:{ InterruptedException -> 0x0072 }
        r3.append(r4);	 Catch:{ InterruptedException -> 0x0072 }
        r4 = " milliseconds";	 Catch:{ InterruptedException -> 0x0072 }
        r3.append(r4);	 Catch:{ InterruptedException -> 0x0072 }
        r3 = r3.toString();	 Catch:{ InterruptedException -> 0x0072 }
        r2.finer(r3);	 Catch:{ InterruptedException -> 0x0072 }
        r2 = r5.getBulkIntervalMilliseconds();	 Catch:{ InterruptedException -> 0x0072 }
        r2 = (long) r2;	 Catch:{ InterruptedException -> 0x0072 }
        java.lang.Thread.sleep(r2);	 Catch:{ InterruptedException -> 0x0072 }
        r1 = r1 + 1;
        goto L_0x0037;
    L_0x0072:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.protocol.async.SendingSearch.execute():void");
    }
}
