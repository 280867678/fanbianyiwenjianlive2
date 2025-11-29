package com.danikula.videocache;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* renamed from: com.danikula.videocache.s */
/* loaded from: classes.dex */
final class StorageUtils {

    /* renamed from: a */
    private static final String f14753a = "video-cache";

    StorageUtils() {
    }

    /* renamed from: a */
    public static File m26613a(Context context) {
        return new File(m26612a(context, true), f14753a);
    }

    /* renamed from: a */
    private static File m26612a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b = (!z || !"mounted".equals(str)) ? null : m26611b(context);
        if (b == null) {
            b = context.getCacheDir();
        }
        if (b != null) {
            return b;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        HttpProxyCacheDebuger.m26706b("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    /* renamed from: b */
    private static File m26611b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        HttpProxyCacheDebuger.m26706b("Unable to create external cache directory");
        return null;
    }
}
