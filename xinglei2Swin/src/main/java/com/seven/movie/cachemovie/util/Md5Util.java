package com.seven.movie.cachemovie.util;

public class Md5Util {
    private static char[] hexDigits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static java.lang.String getMd5(java.lang.String r2) {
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
        r0 = "MD5";	 Catch:{ Exception -> 0x0015 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ Exception -> 0x0015 }
        r1 = r2.getBytes();	 Catch:{ Exception -> 0x0015 }
        r0.update(r1);	 Catch:{ Exception -> 0x0015 }
        r0 = r0.digest();	 Catch:{ Exception -> 0x0015 }
        r2 = byteArrayToHex(r0);	 Catch:{ Exception -> 0x0015 }
    L_0x0015:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.util.Md5Util.getMd5(java.lang.String):java.lang.String");
    }

    public static java.lang.String getMd5256(java.lang.String r2) {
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
        r0 = "SHA-256";	 Catch:{ Exception -> 0x0015 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ Exception -> 0x0015 }
        r1 = r2.getBytes();	 Catch:{ Exception -> 0x0015 }
        r0.update(r1);	 Catch:{ Exception -> 0x0015 }
        r0 = r0.digest();	 Catch:{ Exception -> 0x0015 }
        r2 = byteArrayToHex(r0);	 Catch:{ Exception -> 0x0015 }
    L_0x0015:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.util.Md5Util.getMd5256(java.lang.String):java.lang.String");
    }

    public static java.lang.String getMd51(java.lang.String r2) {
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
        r0 = "SHA-1";	 Catch:{ Exception -> 0x0015 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ Exception -> 0x0015 }
        r1 = r2.getBytes();	 Catch:{ Exception -> 0x0015 }
        r0.update(r1);	 Catch:{ Exception -> 0x0015 }
        r0 = r0.digest();	 Catch:{ Exception -> 0x0015 }
        r2 = byteArrayToHex(r0);	 Catch:{ Exception -> 0x0015 }
    L_0x0015:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.util.Md5Util.getMd51(java.lang.String):java.lang.String");
    }

    public static String byteArrayToHex(byte[] bArr) {
        char[] cArr = new char[(bArr.length * 2)];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = hexDigits;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static void main(String[] strArr) {
        System.out.println(getMd5256("/api/v2/user/login/2/53&1536569214262&3ace178t&2.0.0&2&53&3ace1781571b766ad65c6d7eecc285db"));
    }

    public static String getMd5Key(String str) {
        int indexOf = str.indexOf("?");
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        return getMd5(str);
    }
}
