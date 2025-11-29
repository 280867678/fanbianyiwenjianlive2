package org.fourthline.cling.model.message.header;

public class MXHeader extends UpnpHeader<Integer> {
    public static final Integer DEFAULT_VALUE = Integer.valueOf(3);

    public MXHeader() {
        setValue(DEFAULT_VALUE);
    }

    public MXHeader(Integer num) {
        setValue(num);
    }

    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = java.lang.Integer.parseInt(r4);	 Catch:{ Exception -> 0x0021 }
        r4 = java.lang.Integer.valueOf(r0);	 Catch:{ Exception -> 0x0021 }
        r0 = r4.intValue();
        if (r0 < 0) goto L_0x001b;
    L_0x000e:
        r0 = r4.intValue();
        r1 = 120; // 0x78 float:1.68E-43 double:5.93E-322;
        if (r0 <= r1) goto L_0x0017;
    L_0x0016:
        goto L_0x001b;
    L_0x0017:
        r3.setValue(r4);
        goto L_0x0020;
    L_0x001b:
        r4 = DEFAULT_VALUE;
        r3.setValue(r4);
    L_0x0020:
        return;
    L_0x0021:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Can't parse MX seconds integer from: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.message.header.MXHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((Integer) getValue()).toString();
    }
}
