package com.youdao.sdk.app;

import android.util.Base64;
import com.youdao.sdk.app.other.i;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.TranslateSdk;

public class EncryptHelper {
    public static java.lang.String[] generateEncryptV1(java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 1;
        r1 = 0;
        r2 = 2;
        r3 = getKey();	 Catch:{ Exception -> 0x0018 }
        r3 = com.youdao.sdk.app.other.i.a(r3, r5);	 Catch:{ Exception -> 0x0018 }
        r4 = new java.lang.String[r2];	 Catch:{ Exception -> 0x0018 }
        r3 = getBase64(r3);	 Catch:{ Exception -> 0x0018 }
        r4[r1] = r3;	 Catch:{ Exception -> 0x0018 }
        r3 = "0";	 Catch:{ Exception -> 0x0018 }
        r4[r0] = r3;	 Catch:{ Exception -> 0x0018 }
        return r4;
    L_0x0018:
        r2 = new java.lang.String[r2];
        r5 = r5.getBytes();
        r5 = getBase64(r5);
        r2[r1] = r5;
        r5 = "1";
        r2[r0] = r5;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.EncryptHelper.generateEncryptV1(java.lang.String):java.lang.String[]");
    }

    public static String generateDecryptV1(String str) {
        try {
            return i.b(getKey(), str);
        } catch (String str2) {
            YouDaoLog.e("decrypt error", str2);
            return null;
        }
    }

    public static String generateEncrypt(String str) {
        try {
            return getBase64(i.a(getKey(), str));
        } catch (String str2) {
            YouDaoLog.e("encrypt error", str2);
            return null;
        }
    }

    public static String getKey() {
        return new TranslateSdk().signKey();
    }

    public static String getBase64(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).toString();
    }

    public static String getReverseBase64(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).reverse().toString();
    }
}
