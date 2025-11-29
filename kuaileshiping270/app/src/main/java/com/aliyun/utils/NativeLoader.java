package com.aliyun.utils;

/* loaded from: classes3.dex */
public class NativeLoader {
    public static boolean downloaderLoaded;
    public static boolean playerLoaded;

    public static synchronized void loadDownloader() {
        synchronized (NativeLoader.class) {
            loadPlayer();
            if (!downloaderLoaded) {
                try {
                    System.loadLibrary("saasDownloader");
                    downloaderLoaded = true;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static synchronized void loadPlayer() {
        synchronized (NativeLoader.class) {
            if (!playerLoaded) {
                try {
                    System.loadLibrary("alivcffmpeg");
                    System.loadLibrary("saasCorePlayer");
                    playerLoaded = true;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
