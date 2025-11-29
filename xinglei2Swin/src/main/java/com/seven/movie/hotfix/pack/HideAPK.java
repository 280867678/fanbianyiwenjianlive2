package com.seven.movie.hotfix.pack;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Environment;
import com.seven.movie.pay.mvp.model.api.ProxyDao;
import java.util.Random;

public class HideAPK {
    public static final String ALPHA = "abcdefghijklmnopqrstuvwxyz";
    public static final String ALPHADOTS = "abcdefghijklmnopqrstuvwxyz.....";
    public static final String ANDROID_MANIFEST = "AndroidManifest.xml";
    public static final String APPLICATION_ID = "com.xxx.player";
    public static final String APP_NAME = "XX视频";
    public static final Random rand = new Random();

    public static String genPackageName() {
        int nextInt = rand.nextInt(15) + 5;
        StringBuilder stringBuilder = new StringBuilder(nextInt);
        int i = 0;
        char c = '\u0000';
        while (i < nextInt) {
            if (!(c == '.' || i == 0)) {
                if (i != nextInt - 1) {
                    c = ALPHADOTS.charAt(rand.nextInt(31));
                    stringBuilder.append(c);
                    i++;
                }
            }
            c = ALPHA.charAt(rand.nextInt(26));
            stringBuilder.append(c);
            i++;
        }
        if (!stringBuilder.toString().contains(".")) {
            stringBuilder.setCharAt(rand.nextInt(nextInt - 1), '.');
        }
        return stringBuilder.toString();
    }

    @SuppressLint({"PrivateApi"})
    public static Application getApplicationUsingReflection() throws Exception {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    }

    public static String genAppName() {
        int nextInt = rand.nextInt(5) + 2;
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nextInt; i++) {
            stringBuilder.append(ProxyDao.SOURCE.charAt(random.nextInt(62)));
        }
        return stringBuilder.toString();
    }

    public static boolean hide(final Context context) {
        try {
            if (context.getPackageName().equals(APPLICATION_ID)) {
                new Thread() {
                    public void run() {
                        try {
                            HideAPK hideAPK = new HideAPK();
                            String genPackageName = HideAPK.genPackageName();
                            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
                            String packageResourcePath = context.getPackageResourcePath();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(path);
                            stringBuilder.append("/r.apk");
                            hideAPK.patch(packageResourcePath, stringBuilder.toString(), genPackageName);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
                return true;
            }
        } catch (Context context2) {
            context2.printStackTrace();
        }
        return null;
    }

    public boolean patch(java.lang.String r8, java.lang.String r9, java.lang.String r10) throws java.lang.Exception {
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
        r7 = this;
        r0 = 0;
        r1 = new java.io.File;	 Catch:{ Exception -> 0x0064 }
        r1.<init>(r8);	 Catch:{ Exception -> 0x0064 }
        r8 = 1;	 Catch:{ Exception -> 0x0064 }
        r1 = com.seven.movie.hotfix.pack.signing.JarMap.open(r1, r8);	 Catch:{ Exception -> 0x0064 }
        r2 = "AndroidManifest.xml";	 Catch:{ Exception -> 0x0064 }
        r2 = r1.getJarEntry(r2);	 Catch:{ Exception -> 0x0064 }
        r3 = new com.seven.movie.hotfix.pack.signing.AXML;	 Catch:{ Exception -> 0x0064 }
        r4 = r1.getRawData(r2);	 Catch:{ Exception -> 0x0064 }
        r3.<init>(r4);	 Catch:{ Exception -> 0x0064 }
        r4 = 2;	 Catch:{ Exception -> 0x0064 }
        r4 = new kotlin.Pair[r4];	 Catch:{ Exception -> 0x0064 }
        r5 = new kotlin.Pair;	 Catch:{ Exception -> 0x0064 }
        r6 = "com.xxx.player";	 Catch:{ Exception -> 0x0064 }
        r5.<init>(r6, r10);	 Catch:{ Exception -> 0x0064 }
        r4[r0] = r5;	 Catch:{ Exception -> 0x0064 }
        r10 = new kotlin.Pair;	 Catch:{ Exception -> 0x0064 }
        r5 = "XX视频";	 Catch:{ Exception -> 0x0064 }
        r6 = genAppName();	 Catch:{ Exception -> 0x0064 }
        r10.<init>(r5, r6);	 Catch:{ Exception -> 0x0064 }
        r4[r8] = r10;	 Catch:{ Exception -> 0x0064 }
        r10 = r3.findAndPatch(r4);	 Catch:{ Exception -> 0x0064 }
        if (r10 != 0) goto L_0x003a;	 Catch:{ Exception -> 0x0064 }
    L_0x0039:
        return r0;	 Catch:{ Exception -> 0x0064 }
    L_0x003a:
        r10 = r1.getOutputStream(r2);	 Catch:{ Exception -> 0x0064 }
        r2 = r3.getBytes();	 Catch:{ Exception -> 0x0064 }
        r10.write(r2);	 Catch:{ Exception -> 0x0064 }
        r10 = new com.seven.movie.hotfix.pack.signing.Keygen;	 Catch:{ Exception -> 0x0064 }
        r2 = getApplicationUsingReflection();	 Catch:{ Exception -> 0x0064 }
        r10.<init>(r2);	 Catch:{ Exception -> 0x0064 }
        r2 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x0064 }
        r3 = new java.io.File;	 Catch:{ Exception -> 0x0064 }
        r3.<init>(r9);	 Catch:{ Exception -> 0x0064 }
        r2.<init>(r3);	 Catch:{ Exception -> 0x0064 }
        r9 = r10.getCert();	 Catch:{ Exception -> 0x0064 }
        r10 = r10.getKey();	 Catch:{ Exception -> 0x0064 }
        com.seven.movie.hotfix.pack.signing.SignApk.sign(r9, r10, r1, r2);	 Catch:{ Exception -> 0x0064 }
        return r8;
    L_0x0064:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.pack.HideAPK.patch(java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
