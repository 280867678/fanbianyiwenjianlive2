package com.github.megatronking.stringfog.xor;

import com.github.megatronking.stringfog.IStringFog;

public final class StringFogImpl implements IStringFog {
    private static final String CHARSET_NAME_UTF_8 = "UTF-8";

    public java.lang.String encrypt(java.lang.String r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 2;
        r1 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        r2 = "UTF-8";	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        r2 = r4.getBytes(r2);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        r2 = xor(r2, r5);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        r2 = com.github.megatronking.stringfog.Base64.encode(r2, r0);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        r1.<init>(r2);	 Catch:{ UnsupportedEncodingException -> 0x0015 }
        goto L_0x0026;
    L_0x0015:
        r1 = new java.lang.String;
        r4 = r4.getBytes();
        r4 = xor(r4, r5);
        r4 = com.github.megatronking.stringfog.Base64.encode(r4, r0);
        r1.<init>(r4);
    L_0x0026:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.megatronking.stringfog.xor.StringFogImpl.encrypt(java.lang.String, java.lang.String):java.lang.String");
    }

    public java.lang.String decrypt(java.lang.String r5, java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 2;
        r1 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x0011 }
        r2 = com.github.megatronking.stringfog.Base64.decode(r5, r0);	 Catch:{ UnsupportedEncodingException -> 0x0011 }
        r2 = xor(r2, r6);	 Catch:{ UnsupportedEncodingException -> 0x0011 }
        r3 = "UTF-8";	 Catch:{ UnsupportedEncodingException -> 0x0011 }
        r1.<init>(r2, r3);	 Catch:{ UnsupportedEncodingException -> 0x0011 }
        goto L_0x001e;
    L_0x0011:
        r1 = new java.lang.String;
        r5 = com.github.megatronking.stringfog.Base64.decode(r5, r0);
        r5 = xor(r5, r6);
        r1.<init>(r5);
    L_0x001e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.megatronking.stringfog.xor.StringFogImpl.decrypt(java.lang.String, java.lang.String):java.lang.String");
    }

    public boolean overflow(String str, String str2) {
        return (str == null || (str.length() * 4) / 3 < 65535) ? null : true;
    }

    private static byte[] xor(byte[] bArr, String str) {
        int length = bArr.length;
        int length2 = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            if (i2 >= length2) {
                i2 = 0;
            }
            bArr[i] = (byte) (bArr[i] ^ str.charAt(i2));
            i++;
            i2++;
        }
        return bArr;
    }
}
