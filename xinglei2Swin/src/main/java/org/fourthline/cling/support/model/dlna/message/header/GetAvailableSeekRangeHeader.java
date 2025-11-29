package org.fourthline.cling.support.model.dlna.message.header;

public class GetAvailableSeekRangeHeader extends DLNAHeader<Integer> {
    public GetAvailableSeekRangeHeader() {
        setValue(Integer.valueOf(1));
    }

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
        r0 = java.lang.Integer.parseInt(r4);	 Catch:{ Exception -> 0x000e }
        r1 = 1;
        if (r0 != r1) goto L_0x000e;
    L_0x000d:
        return;
    L_0x000e:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid GetAvailableSeekRange header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.GetAvailableSeekRangeHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((Integer) getValue()).toString();
    }
}
