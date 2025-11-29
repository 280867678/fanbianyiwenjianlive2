package org.fourthline.cling.support.model.dlna.message.header;

import org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.TransportPlaySpeed;

public class PlaySpeedHeader extends DLNAHeader<TransportPlaySpeed> {
    public PlaySpeedHeader(TransportPlaySpeed transportPlaySpeed) {
        setValue(transportPlaySpeed);
    }

    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r4.length();
        if (r0 == 0) goto L_0x000f;
    L_0x0006:
        r0 = new org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable$TransportPlaySpeed;	 Catch:{ InvalidValueException -> 0x000f }
        r0.<init>(r4);	 Catch:{ InvalidValueException -> 0x000f }
        r3.setValue(r0);	 Catch:{ InvalidValueException -> 0x000f }
        return;
    L_0x000f:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid PlaySpeed header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.PlaySpeedHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return (String) ((TransportPlaySpeed) getValue()).getValue();
    }
}
