package org.bouncycastle.asn1;

import java.io.IOException;

class StreamUtil {
    private static final long MAX_MEMORY = Runtime.getRuntime().maxMemory();

    StreamUtil() {
    }

    static int calculateBodyLength(int i) {
        int i2 = 1;
        if (i > 127) {
            int i3 = 1;
            while (true) {
                i >>>= 8;
                if (i == 0) {
                    break;
                }
                i3++;
            }
            for (i3 = (i3 - 1) * 8; i3 >= 0; i3 -= 8) {
                i2++;
            }
        }
        return i2;
    }

    static int calculateTagLength(int i) throws IOException {
        if (i < 31) {
            return 1;
        }
        if (i < 128) {
            return 2;
        }
        byte[] bArr = new byte[5];
        int length = bArr.length - 1;
        bArr[length] = (byte) (i & 127);
        do {
            i >>= 7;
            length--;
            bArr[length] = (byte) ((i & 127) | 128);
        } while (i > 127);
        return 1 + (bArr.length - length);
    }

    static int findLimit(java.io.InputStream r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.asn1.StreamUtil.findLimit(java.io.InputStream):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = r5 instanceof org.bouncycastle.asn1.LimitedInputStream;
        if (r0 == 0) goto L_0x000b;
        r5 = (org.bouncycastle.asn1.LimitedInputStream) r5;
        r5 = r5.getLimit();
        return r5;
        r0 = r5 instanceof org.bouncycastle.asn1.ASN1InputStream;
        if (r0 == 0) goto L_0x0016;
        r5 = (org.bouncycastle.asn1.ASN1InputStream) r5;
        r5 = r5.getLimit();
        return r5;
        r0 = r5 instanceof java.io.ByteArrayInputStream;
        if (r0 == 0) goto L_0x0021;
        r5 = (java.io.ByteArrayInputStream) r5;
        r5 = r5.available();
        return r5;
        r0 = r5 instanceof java.io.FileInputStream;
        r1 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        if (r0 == 0) goto L_0x003d;
        r5 = (java.io.FileInputStream) r5;
        r5 = r5.getChannel();
        if (r5 == 0) goto L_0x0035;
        r3 = r5.size();
        goto L_0x0036;
        r3 = r1;
        r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));
        if (r5 >= 0) goto L_0x003d;
        r5 = (int) r3;
        return r5;
        r3 = MAX_MEMORY;
        r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));
        if (r5 <= 0) goto L_0x0047;
        r5 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        return r5;
        r5 = (int) r3;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.StreamUtil.findLimit(java.io.InputStream):int");
    }
}
