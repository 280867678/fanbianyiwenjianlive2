package com.youdao.sdk.app.other;

import java.security.Key;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class i {
    public static byte[] a(String str, String str2) {
        return a(str, str2.getBytes());
    }

    public static byte[] a(String str, byte[] bArr) {
        try {
            Key generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
            instance.init(1, generateSecret, new IvParameterSpec(str.getBytes()));
            return instance.doFinal(bArr);
        } catch (String str2) {
            throw new Exception(str2);
        }
    }

    public static byte[] b(String str, byte[] bArr) {
        try {
            SecureRandom secureRandom = new SecureRandom();
            Key generateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str.getBytes()));
            Cipher instance = Cipher.getInstance("DES/CBC/PKCS5Padding");
            instance.init(2, generateSecret, new IvParameterSpec(str.getBytes()));
            return instance.doFinal(bArr);
        } catch (String str2) {
            throw new Exception(str2);
        }
    }

    public static java.lang.String b(java.lang.String r1, java.lang.String r2) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = r2.getBytes();	 Catch:{ Exception -> 0x0013 }
        r0 = 0;	 Catch:{ Exception -> 0x0013 }
        r2 = android.util.Base64.decode(r2, r0);	 Catch:{ Exception -> 0x0013 }
        r1 = b(r1, r2);	 Catch:{ Exception -> 0x0013 }
        r2 = new java.lang.String;	 Catch:{ Exception -> 0x0013 }
        r2.<init>(r1);	 Catch:{ Exception -> 0x0013 }
        goto L_0x0015;
    L_0x0013:
        r2 = "";
    L_0x0015:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.youdao.sdk.app.other.i.b(java.lang.String, java.lang.String):java.lang.String");
    }
}
