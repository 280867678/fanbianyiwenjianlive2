package org.fourthline.cling.model.message.header;

import org.fourthline.cling.model.ServerClientTokens;

public class ServerHeader extends UpnpHeader<ServerClientTokens> {
    public ServerHeader() {
        setValue(new ServerClientTokens());
    }

    public ServerHeader(ServerClientTokens serverClientTokens) {
        setValue(serverClientTokens);
    }

    public void setString(java.lang.String r11) throws org.fourthline.cling.model.message.header.InvalidHeaderException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = ",";
        r1 = new org.fourthline.cling.model.ServerClientTokens;
        r1.<init>();
        r2 = "UNKNOWN";
        r1.setOsName(r2);
        r1.setOsVersion(r2);
        r1.setProductName(r2);
        r1.setProductVersion(r2);
        r3 = "UPnP/1.1";
        r3 = r11.contains(r3);
        r4 = "UPnP/1.";
        r5 = 1;
        if (r3 == 0) goto L_0x0024;
    L_0x0020:
        r1.setMinorVersion(r5);
        goto L_0x002a;
    L_0x0024:
        r3 = r11.contains(r4);
        if (r3 == 0) goto L_0x00cc;
    L_0x002a:
        r3 = 0;
        r6 = 0;
        r7 = 0;
    L_0x002d:
        r8 = r11.length();	 Catch:{ Exception -> 0x00bc }
        if (r6 >= r8) goto L_0x0040;	 Catch:{ Exception -> 0x00bc }
    L_0x0033:
        r8 = r11.charAt(r6);	 Catch:{ Exception -> 0x00bc }
        r9 = 32;	 Catch:{ Exception -> 0x00bc }
        if (r8 != r9) goto L_0x003d;	 Catch:{ Exception -> 0x00bc }
    L_0x003b:
        r7 = r7 + 1;	 Catch:{ Exception -> 0x00bc }
    L_0x003d:
        r6 = r6 + 1;	 Catch:{ Exception -> 0x00bc }
        goto L_0x002d;	 Catch:{ Exception -> 0x00bc }
    L_0x0040:
        r6 = r11.contains(r0);	 Catch:{ Exception -> 0x00bc }
        r8 = 2;
        r9 = "/";
        if (r6 == 0) goto L_0x005a;
    L_0x0049:
        r11 = r11.split(r0);	 Catch:{ Exception -> 0x00bc }
        r0 = r11[r3];	 Catch:{ Exception -> 0x00bc }
        r0 = r0.split(r9);	 Catch:{ Exception -> 0x00bc }
        r11 = r11[r8];	 Catch:{ Exception -> 0x00bc }
        r11 = r11.split(r9);	 Catch:{ Exception -> 0x00bc }
        goto L_0x0091;	 Catch:{ Exception -> 0x00bc }
    L_0x005a:
        if (r7 <= r8) goto L_0x007f;	 Catch:{ Exception -> 0x00bc }
    L_0x005c:
        r0 = r11.indexOf(r4);	 Catch:{ Exception -> 0x00bc }
        r0 = r11.substring(r3, r0);	 Catch:{ Exception -> 0x00bc }
        r0 = r0.trim();	 Catch:{ Exception -> 0x00bc }
        r4 = r11.indexOf(r4);	 Catch:{ Exception -> 0x00bc }
        r4 = r4 + 8;	 Catch:{ Exception -> 0x00bc }
        r11 = r11.substring(r4);	 Catch:{ Exception -> 0x00bc }
        r11 = r11.trim();	 Catch:{ Exception -> 0x00bc }
        r0 = r0.split(r9);	 Catch:{ Exception -> 0x00bc }
        r11 = r11.split(r9);	 Catch:{ Exception -> 0x00bc }
        goto L_0x0091;	 Catch:{ Exception -> 0x00bc }
    L_0x007f:
        r0 = " ";	 Catch:{ Exception -> 0x00bc }
        r11 = r11.split(r0);	 Catch:{ Exception -> 0x00bc }
        r0 = r11[r3];	 Catch:{ Exception -> 0x00bc }
        r0 = r0.split(r9);	 Catch:{ Exception -> 0x00bc }
        r11 = r11[r8];	 Catch:{ Exception -> 0x00bc }
        r11 = r11.split(r9);	 Catch:{ Exception -> 0x00bc }
    L_0x0091:
        r4 = r0[r3];	 Catch:{ Exception -> 0x00bc }
        r4 = r4.trim();	 Catch:{ Exception -> 0x00bc }
        r1.setOsName(r4);	 Catch:{ Exception -> 0x00bc }
        r4 = r0.length;	 Catch:{ Exception -> 0x00bc }
        if (r4 <= r5) goto L_0x00a6;	 Catch:{ Exception -> 0x00bc }
    L_0x009d:
        r0 = r0[r5];	 Catch:{ Exception -> 0x00bc }
        r0 = r0.trim();	 Catch:{ Exception -> 0x00bc }
        r1.setOsVersion(r0);	 Catch:{ Exception -> 0x00bc }
    L_0x00a6:
        r0 = r11[r3];	 Catch:{ Exception -> 0x00bc }
        r0 = r0.trim();	 Catch:{ Exception -> 0x00bc }
        r1.setProductName(r0);	 Catch:{ Exception -> 0x00bc }
        r0 = r11.length;	 Catch:{ Exception -> 0x00bc }
        if (r0 <= r5) goto L_0x00c8;	 Catch:{ Exception -> 0x00bc }
    L_0x00b2:
        r11 = r11[r5];	 Catch:{ Exception -> 0x00bc }
        r11 = r11.trim();	 Catch:{ Exception -> 0x00bc }
        r1.setProductVersion(r11);	 Catch:{ Exception -> 0x00bc }
        goto L_0x00c8;
    L_0x00bc:
        r1.setOsName(r2);
        r1.setOsVersion(r2);
        r1.setProductName(r2);
        r1.setProductVersion(r2);
    L_0x00c8:
        r10.setValue(r1);
        return;
    L_0x00cc:
        r0 = new org.fourthline.cling.model.message.header.InvalidHeaderException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Missing 'UPnP/1.' in server information: ";
        r1.append(r2);
        r1.append(r11);
        r11 = r1.toString();
        r0.<init>(r11);
        goto L_0x00e4;
    L_0x00e3:
        throw r0;
    L_0x00e4:
        goto L_0x00e3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.message.header.ServerHeader.setString(java.lang.String):void");
    }

    public String getString() {
        return ((ServerClientTokens) getValue()).getHttpToken();
    }
}
