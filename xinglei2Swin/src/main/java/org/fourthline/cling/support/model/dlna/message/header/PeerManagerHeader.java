package org.fourthline.cling.support.model.dlna.message.header;

import org.fourthline.cling.model.ServiceReference;

public class PeerManagerHeader extends DLNAHeader<ServiceReference> {
    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r4.length();
        if (r0 == 0) goto L_0x001b;
    L_0x0006:
        r0 = new org.fourthline.cling.model.ServiceReference;	 Catch:{ Exception -> 0x001b }
        r0.<init>(r4);	 Catch:{ Exception -> 0x001b }
        r1 = r0.getUdn();	 Catch:{ Exception -> 0x001b }
        if (r1 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x0011:
        r1 = r0.getServiceId();	 Catch:{ Exception -> 0x001b }
        if (r1 == 0) goto L_0x001b;	 Catch:{ Exception -> 0x001b }
    L_0x0017:
        r3.setValue(r0);	 Catch:{ Exception -> 0x001b }
        return;
    L_0x001b:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid PeerManager header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.PeerManagerHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((ServiceReference) getValue()).toString();
    }
}
