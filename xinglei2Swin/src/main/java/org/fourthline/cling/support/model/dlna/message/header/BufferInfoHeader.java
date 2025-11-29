package org.fourthline.cling.support.model.dlna.message.header;

import org.fourthline.cling.support.model.dlna.types.BufferInfoType;

public class BufferInfoHeader extends DLNAHeader<BufferInfoType> {
    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r4.length();
        if (r0 == 0) goto L_0x000e;
    L_0x0006:
        r0 = org.fourthline.cling.support.model.dlna.types.BufferInfoType.valueOf(r4);	 Catch:{ Exception -> 0x000e }
        r3.setValue(r0);	 Catch:{ Exception -> 0x000e }
        return;
    L_0x000e:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid BufferInfo header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.BufferInfoHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((BufferInfoType) getValue()).getString();
    }
}
