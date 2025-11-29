package org.fourthline.cling.support.model.dlna.message.header;

import org.fourthline.cling.support.model.dlna.types.NormalPlayTime;

public class RealTimeInfoHeader extends DLNAHeader<NormalPlayTime> {
    public static final String PREFIX = "DLNA.ORG_TLAG=";

    public void setString(java.lang.String r4) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r4.length();
        if (r0 == 0) goto L_0x0026;
    L_0x0006:
        r0 = "DLNA.ORG_TLAG=";
        r0 = r4.startsWith(r0);
        if (r0 == 0) goto L_0x0026;
    L_0x000e:
        r0 = 14;
        r4 = r4.substring(r0);	 Catch:{ Exception -> 0x0026 }
        r0 = "*";	 Catch:{ Exception -> 0x0026 }
        r0 = r4.equals(r0);	 Catch:{ Exception -> 0x0026 }
        if (r0 == 0) goto L_0x001e;	 Catch:{ Exception -> 0x0026 }
    L_0x001c:
        r0 = 0;	 Catch:{ Exception -> 0x0026 }
        goto L_0x0022;	 Catch:{ Exception -> 0x0026 }
    L_0x001e:
        r0 = org.fourthline.cling.support.model.dlna.types.NormalPlayTime.valueOf(r4);	 Catch:{ Exception -> 0x0026 }
    L_0x0022:
        r3.setValue(r0);	 Catch:{ Exception -> 0x0026 }
        return;
    L_0x0026:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid RealTimeInfo header value: ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.model.dlna.message.header.RealTimeInfoHeader.setString(java.lang.String):void");
    }

    public String getString() {
        NormalPlayTime normalPlayTime = (NormalPlayTime) getValue();
        if (normalPlayTime == null) {
            return "DLNA.ORG_TLAG=*";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(normalPlayTime.getString());
        return stringBuilder.toString();
    }
}
