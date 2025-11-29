package com.umeng.umzid;

import android.content.Context;
import android.net.Proxy;
import android.os.Build;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class Spy {
    public static boolean initSuccess;

    static {
        try {
            System.loadLibrary("umeng-spy");
            initSuccess = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String getID() {
        if (initSuccess) {
            return getNativeID();
        }
        return null;
    }

    public static native String getNativeID();

    public static native String getNativeLibraryVersion();

    public static native String getNativeTag(boolean z, boolean z2);

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0037, code lost:
        if (r4 != (-1)) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String getTag(Context context) {
        String host;
        int port;
        String nativeTag;
        synchronized (Spy.class) {
            boolean z = true;
            boolean z2 = false;
            if (context != null) {
                if (Build.VERSION.SDK_INT >= 14) {
                    host = System.getProperty("http.proxyHost");
                    String property = System.getProperty("http.proxyPort");
                    if (property == null) {
                        property = "-1";
                    }
                    port = Integer.parseInt(property);
                } else {
                    host = Proxy.getHost(context);
                    port = Proxy.getPort(context);
                }
                if (!TextUtils.isEmpty(host)) {
                }
            }
            z = false;
            if (context != null) {
                z2 = c.d(context);
            }
            nativeTag = getNativeTag(z, z2);
        }
        return nativeTag;
    }

    public static String getVersion() {
        if (initSuccess) {
            return getNativeLibraryVersion();
        }
        return null;
    }
}
