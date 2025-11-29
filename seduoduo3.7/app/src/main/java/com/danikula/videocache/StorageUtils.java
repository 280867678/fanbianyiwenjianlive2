package com.danikula.videocache;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;

/* loaded from: classes.dex */
public class StorageUtils {
    /* renamed from: a */
    public static File m31685a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File a = (!z || !"mounted".equals(str) || Build.VERSION.SDK_INT > 28) ? null : m31686a(context);
        if (a == null) {
            a = context.getCacheDir();
        }
        if (a != null) {
            return a;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        HttpProxyCacheDebuger.m31770c("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    /* renamed from: b */
    public static File m31684b(Context context) {
        return new File(m31685a(context, true), "video-cache");
    }

    /* renamed from: a */
    public static File m31686a(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        HttpProxyCacheDebuger.m31770c("Unable to create external cache directory");
        return null;
    }
}
