package com.seven.movie.hotfix.pack;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Environment;
import com.seven.movie.hotfix.pack.signing.AXML;
import com.seven.movie.hotfix.pack.signing.JarMap;
import com.seven.movie.hotfix.pack.signing.Keygen;
import com.seven.movie.hotfix.pack.signing.SignApk;
import com.seven.movie.pay.mvp.model.api.ProxyDao;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Random;
import java.util.jar.JarEntry;
import kotlin.Pair;

/* loaded from: classes12.dex */
public class HideAPK {
    public static final String ALPHA = "abcdefghijklmnopqrstuvwxyz";
    public static final String ALPHADOTS = "abcdefghijklmnopqrstuvwxyz.....";
    public static final String ANDROID_MANIFEST = "AndroidManifest.xml";
    public static final String APPLICATION_ID = "com.xxx.player";
    public static final String APP_NAME = "XX视频";
    public static final Random rand = new Random();

    public static String genPackageName() {
        int nextInt = rand.nextInt(15) + 5;
        StringBuilder sb = new StringBuilder(nextInt);
        char c = 0;
        for (int i = 0; i < nextInt; i++) {
            if (c == '.' || i == 0 || i == nextInt - 1) {
                c = ALPHA.charAt(rand.nextInt(26));
            } else {
                c = ALPHADOTS.charAt(rand.nextInt(31));
            }
            sb.append(c);
        }
        if (!sb.toString().contains(".")) {
            sb.setCharAt(rand.nextInt(nextInt - 1), '.');
        }
        return sb.toString();
    }

    @SuppressLint({"PrivateApi"})
    public static Application getApplicationUsingReflection() throws Exception {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    }

    public static String genAppName() {
        int nextInt = rand.nextInt(5) + 2;
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nextInt; i++) {
            sb.append(ProxyDao.SOURCE.charAt(random.nextInt(62)));
        }
        return sb.toString();
    }

    public static boolean hide(final Context context) {
        try {
            if (!context.getPackageName().equals(APPLICATION_ID)) {
                return false;
            }
            new Thread() { // from class: com.seven.movie.hotfix.pack.HideAPK.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        HideAPK hideAPK = new HideAPK();
                        String genPackageName = HideAPK.genPackageName();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
                        String packageResourcePath = context.getPackageResourcePath();
                        hideAPK.patch(packageResourcePath, path + "/r.apk", genPackageName);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }.start();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean patch(String str, String str2, String str3) throws Exception {
        try {
            JarMap open = JarMap.open(new File(str), true);
            JarEntry jarEntry = open.getJarEntry("AndroidManifest.xml");
            AXML axml = new AXML(open.getRawData(jarEntry));
            if (!axml.findAndPatch(new Pair<>(APPLICATION_ID, str3), new Pair<>(APP_NAME, genAppName()))) {
                return false;
            }
            open.getOutputStream(jarEntry).write(axml.getBytes());
            Keygen keygen = new Keygen(getApplicationUsingReflection());
            SignApk.sign(keygen.getCert(), keygen.getKey(), open, new FileOutputStream(new File(str2)));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
