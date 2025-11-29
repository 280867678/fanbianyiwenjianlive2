package com.alipay.security.mobile.module.a.a;

import java.lang.reflect.Method;
import javax.crypto.spec.PBEKeySpec;

public final class c {
    private static String a = "idnjfhncnsfuobcnt847y929o449u474w7j3h22aoddc98euk#%&&)*&^%#";

    public static String a() {
        String str = new String();
        for (int i = 0; i < a.length() - 1; i += 4) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(a.charAt(i));
            str = stringBuilder.toString();
        }
        return str;
    }

    public static java.lang.String a(java.lang.String r5, java.lang.String r6) {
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
        r5 = a(r5);	 Catch:{ Exception -> 0x0052 }
        r6 = r6.getBytes();	 Catch:{ Exception -> 0x0052 }
        r0 = b();	 Catch:{ Exception -> 0x0052 }
        r1 = "PBKDF2WithHmacSHA1";	 Catch:{ Exception -> 0x0052 }
        r1 = javax.crypto.SecretKeyFactory.getInstance(r1);	 Catch:{ Exception -> 0x0052 }
        r1 = r1.generateSecret(r5);	 Catch:{ Exception -> 0x0052 }
        r1 = r1.getEncoded();	 Catch:{ Exception -> 0x0052 }
        r2 = new javax.crypto.spec.SecretKeySpec;	 Catch:{ Exception -> 0x0052 }
        r3 = "AES";	 Catch:{ Exception -> 0x0052 }
        r2.<init>(r1, r3);	 Catch:{ Exception -> 0x0052 }
        r1 = "AES/CBC/PKCS5Padding";	 Catch:{ Exception -> 0x0052 }
        r1 = javax.crypto.Cipher.getInstance(r1);	 Catch:{ Exception -> 0x0052 }
        r3 = 1;	 Catch:{ Exception -> 0x0052 }
        r4 = new javax.crypto.spec.IvParameterSpec;	 Catch:{ Exception -> 0x0052 }
        r4.<init>(r0);	 Catch:{ Exception -> 0x0052 }
        r1.init(r3, r2, r4);	 Catch:{ Exception -> 0x0052 }
        r5 = r5.getSalt();	 Catch:{ Exception -> 0x0052 }
        r0 = r5.length;	 Catch:{ Exception -> 0x0052 }
        r2 = r6.length;	 Catch:{ Exception -> 0x0052 }
        r2 = r1.getOutputSize(r2);	 Catch:{ Exception -> 0x0052 }
        r0 = r0 + r2;	 Catch:{ Exception -> 0x0052 }
        r0 = java.nio.ByteBuffer.allocate(r0);	 Catch:{ Exception -> 0x0052 }
        r0.put(r5);	 Catch:{ Exception -> 0x0052 }
        r5 = java.nio.ByteBuffer.wrap(r6);	 Catch:{ Exception -> 0x0052 }
        r1.doFinal(r5, r0);	 Catch:{ Exception -> 0x0052 }
        r5 = r0.array();	 Catch:{ Exception -> 0x0052 }
        r5 = a(r5);	 Catch:{ Exception -> 0x0052 }
        return r5;
    L_0x0052:
        r5 = 0;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.a.a.c.a(java.lang.String, java.lang.String):java.lang.String");
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b : bArr) {
            String str = "0123456789ABCDEF";
            stringBuffer.append(str.charAt((b >> 4) & 15));
            stringBuffer.append(str.charAt(b & 15));
        }
        return stringBuffer.toString();
    }

    private static PBEKeySpec a(String str) {
        Class cls = Class.forName(new String(a.a("amF2YS5zZWN1cml0eS5TZWN1cmVSYW5kb20=")));
        Object newInstance = cls.newInstance();
        Method method = cls.getMethod("nextBytes", new Class[]{new byte[16].getClass()});
        method.setAccessible(true);
        method.invoke(newInstance, new Object[]{r2});
        return new PBEKeySpec(str.toCharArray(), new byte[16], 10, 128);
    }

    public static java.lang.String b(java.lang.String r8, java.lang.String r9) {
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
        r0 = 0;
        r8 = a(r8);	 Catch:{ Exception -> 0x007e }
        r1 = r9.length();	 Catch:{ Exception -> 0x007e }
        r2 = 2;	 Catch:{ Exception -> 0x007e }
        r1 = r1 / r2;	 Catch:{ Exception -> 0x007e }
        r3 = new byte[r1];	 Catch:{ Exception -> 0x007e }
        r4 = 0;	 Catch:{ Exception -> 0x007e }
    L_0x000e:
        r5 = 16;	 Catch:{ Exception -> 0x007e }
        if (r4 >= r1) goto L_0x0027;	 Catch:{ Exception -> 0x007e }
    L_0x0012:
        r6 = r4 * 2;	 Catch:{ Exception -> 0x007e }
        r7 = r6 + 2;	 Catch:{ Exception -> 0x007e }
        r6 = r9.substring(r6, r7);	 Catch:{ Exception -> 0x007e }
        r5 = java.lang.Integer.valueOf(r6, r5);	 Catch:{ Exception -> 0x007e }
        r5 = r5.byteValue();	 Catch:{ Exception -> 0x007e }
        r3[r4] = r5;	 Catch:{ Exception -> 0x007e }
        r4 = r4 + 1;	 Catch:{ Exception -> 0x007e }
        goto L_0x000e;	 Catch:{ Exception -> 0x007e }
    L_0x0027:
        r9 = b();	 Catch:{ Exception -> 0x007e }
        r1 = r3.length;	 Catch:{ Exception -> 0x007e }
        if (r1 > r5) goto L_0x0030;	 Catch:{ Exception -> 0x007e }
    L_0x002e:
        r8 = r0;	 Catch:{ Exception -> 0x007e }
        goto L_0x006a;	 Catch:{ Exception -> 0x007e }
    L_0x0030:
        r1 = new javax.crypto.spec.PBEKeySpec;	 Catch:{ Exception -> 0x007e }
        r8 = r8.getPassword();	 Catch:{ Exception -> 0x007e }
        r4 = java.util.Arrays.copyOf(r3, r5);	 Catch:{ Exception -> 0x007e }
        r6 = 10;	 Catch:{ Exception -> 0x007e }
        r7 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ Exception -> 0x007e }
        r1.<init>(r8, r4, r6, r7);	 Catch:{ Exception -> 0x007e }
        r8 = "PBKDF2WithHmacSHA1";	 Catch:{ Exception -> 0x007e }
        r8 = javax.crypto.SecretKeyFactory.getInstance(r8);	 Catch:{ Exception -> 0x007e }
        r8 = r8.generateSecret(r1);	 Catch:{ Exception -> 0x007e }
        r8 = r8.getEncoded();	 Catch:{ Exception -> 0x007e }
        r1 = new javax.crypto.spec.SecretKeySpec;	 Catch:{ Exception -> 0x007e }
        r4 = "AES";	 Catch:{ Exception -> 0x007e }
        r1.<init>(r8, r4);	 Catch:{ Exception -> 0x007e }
        r8 = "AES/CBC/PKCS5Padding";	 Catch:{ Exception -> 0x007e }
        r8 = javax.crypto.Cipher.getInstance(r8);	 Catch:{ Exception -> 0x007e }
        r4 = new javax.crypto.spec.IvParameterSpec;	 Catch:{ Exception -> 0x007e }
        r4.<init>(r9);	 Catch:{ Exception -> 0x007e }
        r8.init(r2, r1, r4);	 Catch:{ Exception -> 0x007e }
        r9 = r3.length;	 Catch:{ Exception -> 0x007e }
        r9 = r9 - r5;	 Catch:{ Exception -> 0x007e }
        r8 = r8.doFinal(r3, r5, r9);	 Catch:{ Exception -> 0x007e }
    L_0x006a:
        if (r8 == 0) goto L_0x0078;	 Catch:{ Exception -> 0x007e }
    L_0x006c:
        r9 = new java.lang.String;	 Catch:{ Exception -> 0x007e }
        r9.<init>(r8);	 Catch:{ Exception -> 0x007e }
        r8 = com.alipay.security.mobile.module.a.a.c(r9);	 Catch:{ Exception -> 0x007e }
        if (r8 == 0) goto L_0x007e;	 Catch:{ Exception -> 0x007e }
    L_0x0077:
        return r9;	 Catch:{ Exception -> 0x007e }
    L_0x0078:
        r8 = new java.lang.Exception;	 Catch:{ Exception -> 0x007e }
        r8.<init>();	 Catch:{ Exception -> 0x007e }
        throw r8;	 Catch:{ Exception -> 0x007e }
    L_0x007e:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.a.a.c.b(java.lang.String, java.lang.String):java.lang.String");
    }

    private static byte[] b() {
        try {
            String str = "AsAgAtA5A6AdAgABABACADAfAsAdAfAsAgAaAgA3A5A6=8=0";
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < 48; i += 2) {
                stringBuilder.append(str.charAt(i));
            }
            return a.a(stringBuilder.toString());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
