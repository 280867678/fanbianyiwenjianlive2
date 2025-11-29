package com.google.zxing.client.result;

import java.util.regex.Pattern;

public final class EmailAddressResultParser extends ResultParser {
    private static final Pattern COMMA = Pattern.compile(",");

    public com.google.zxing.client.result.EmailAddressParsedResult parse(com.google.zxing.Result r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r11 = com.google.zxing.client.result.ResultParser.getMassagedText(r11);
        r0 = "mailto:";
        r0 = r11.startsWith(r0);
        r1 = 0;
        if (r0 != 0) goto L_0x0023;
    L_0x000d:
        r0 = "MAILTO:";
        r0 = r11.startsWith(r0);
        if (r0 == 0) goto L_0x0016;
    L_0x0015:
        goto L_0x0023;
    L_0x0016:
        r0 = com.google.zxing.client.result.EmailDoCoMoResultParser.isBasicallyValidEmailAddress(r11);
        if (r0 != 0) goto L_0x001d;
    L_0x001c:
        return r1;
    L_0x001d:
        r0 = new com.google.zxing.client.result.EmailAddressParsedResult;
        r0.<init>(r11);
        return r0;
    L_0x0023:
        r0 = 7;
        r0 = r11.substring(r0);
        r2 = 63;
        r2 = r0.indexOf(r2);
        if (r2 < 0) goto L_0x0035;
    L_0x0030:
        r3 = 0;
        r0 = r0.substring(r3, r2);
    L_0x0035:
        r0 = com.google.zxing.client.result.ResultParser.urlDecode(r0);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r2 = r0.isEmpty();
        if (r2 != 0) goto L_0x0046;
    L_0x003f:
        r2 = COMMA;
        r0 = r2.split(r0);
        goto L_0x0047;
    L_0x0046:
        r0 = r1;
    L_0x0047:
        r11 = com.google.zxing.client.result.ResultParser.parseNameValuePairs(r11);
        if (r11 == 0) goto L_0x0097;
    L_0x004d:
        if (r0 != 0) goto L_0x005f;
    L_0x004f:
        r2 = "to";
        r2 = r11.get(r2);
        r2 = (java.lang.String) r2;
        if (r2 == 0) goto L_0x005f;
    L_0x0059:
        r0 = COMMA;
        r0 = r0.split(r2);
    L_0x005f:
        r2 = "cc";
        r2 = r11.get(r2);
        r2 = (java.lang.String) r2;
        if (r2 == 0) goto L_0x0070;
    L_0x0069:
        r3 = COMMA;
        r2 = r3.split(r2);
        goto L_0x0071;
    L_0x0070:
        r2 = r1;
    L_0x0071:
        r3 = "bcc";
        r3 = r11.get(r3);
        r3 = (java.lang.String) r3;
        if (r3 == 0) goto L_0x0081;
    L_0x007b:
        r1 = COMMA;
        r1 = r1.split(r3);
    L_0x0081:
        r3 = "subject";
        r3 = r11.get(r3);
        r3 = (java.lang.String) r3;
        r4 = "body";
        r11 = r11.get(r4);
        r11 = (java.lang.String) r11;
        r9 = r11;
        r5 = r0;
        r7 = r1;
        r6 = r2;
        r8 = r3;
        goto L_0x009c;
    L_0x0097:
        r5 = r0;
        r6 = r1;
        r7 = r6;
        r8 = r7;
        r9 = r8;
    L_0x009c:
        r11 = new com.google.zxing.client.result.EmailAddressParsedResult;
        r4 = r11;
        r4.<init>(r5, r6, r7, r8, r9);
        return r11;
    L_0x00a3:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.EmailAddressResultParser.parse(com.google.zxing.Result):com.google.zxing.client.result.EmailAddressParsedResult");
    }
}
