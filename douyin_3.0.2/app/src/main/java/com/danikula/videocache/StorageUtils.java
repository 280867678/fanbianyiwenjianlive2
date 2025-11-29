package com.danikula.videocache;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* renamed from: com.danikula.videocache.s */
/* loaded from: classes.dex */
final class StorageUtils {

    /* renamed from: a */
    private static final String f12815a = "video-cache";

    StorageUtils() {
    }

    /* renamed from: a */
    public static File m23930a(Context context) {
        return new File(m23929a(context, true), f12815a);
    }

    /* renamed from: a */
    private static File m23929a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b = (!z || !"mounted".equals(str)) ? null : m23928b(context);
        if (b == null) {
            b = context.getCacheDir();
        }
        if (b != null) {
            return b;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        HttpProxyCacheDebuger.m24023b("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    /* renamed from: b */
    private static File m23928b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        HttpProxyCacheDebuger.m24023b("Unable to create external cache directory");
        return null;
    }
}
