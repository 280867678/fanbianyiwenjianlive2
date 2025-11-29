package org.fourthline.cling.support.model.dlna.message.header;

import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;

public class BufferBytesHeader extends DLNAHeader<UnsignedIntegerFourBytes> {
    public BufferBytesHeader() {
        setValue(new UnsignedIntegerFourBytes(0));
    }

    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new org.fourthline.cling.model.types.UnsignedIntegerFourBytes;	 Catch:{ NumberFormatException -> 0x0009 }
        r0.<init>(r4);	 Catch:{ NumberFormatException -> 0x0009 }
        r3.setValue(r0);	 Catch:{ NumberFormatException -> 0x0009 }
        return;
    L_0x0009:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.BufferBytesHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((UnsignedIntegerFourBytes) getValue()).getValue().toString();
    }
}
