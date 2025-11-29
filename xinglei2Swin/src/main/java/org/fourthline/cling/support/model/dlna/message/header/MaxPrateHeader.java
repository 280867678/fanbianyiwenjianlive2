package org.fourthline.cling.support.model.dlna.message.header;

public class MaxPrateHeader extends DLNAHeader<Long> {
    public MaxPrateHeader() {
        setValue(Long.valueOf(0));
    }

    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = java.lang.Long.parseLong(r4);	 Catch:{ NumberFormatException -> 0x000c }
        r0 = java.lang.Long.valueOf(r0);	 Catch:{ NumberFormatException -> 0x000c }
        r3.setValue(r0);	 Catch:{ NumberFormatException -> 0x000c }
        return;
    L_0x000c:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid SCID header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.MaxPrateHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((Long) getValue()).toString();
    }
}
