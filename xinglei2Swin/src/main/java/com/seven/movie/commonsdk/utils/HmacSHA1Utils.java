package com.seven.movie.commonsdk.utils;

public class HmacSHA1Utils {
    public static final String ENCODING = "UTF-8";
    private static final String MAC_NAME = "HmacSHA1";

    public static java.lang.String HmacSHA1Encrypt(java.lang.String r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "HmacSHA1";
        r1 = "UTF-8";
        r4 = r4.getBytes(r1);	 Catch:{ Exception -> 0x0021 }
        r2 = new javax.crypto.spec.SecretKeySpec;	 Catch:{ Exception -> 0x0021 }
        r2.<init>(r4, r0);	 Catch:{ Exception -> 0x0021 }
        r4 = javax.crypto.Mac.getInstance(r0);	 Catch:{ Exception -> 0x0021 }
        r4.init(r2);	 Catch:{ Exception -> 0x0021 }
        r3 = r3.getBytes(r1);	 Catch:{ Exception -> 0x0021 }
        r3 = r4.doFinal(r3);	 Catch:{ Exception -> 0x0021 }
        r3 = com.common.use.util.EncodeUtils.base64Encode2String(r3);	 Catch:{ Exception -> 0x0021 }
        return r3;
    L_0x0021:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonsdk.utils.HmacSHA1Utils.HmacSHA1Encrypt(java.lang.String, java.lang.String):java.lang.String");
    }
}
