package p063c.p099g.p100a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;

/* renamed from: c.g.a.s */
/* loaded from: classes.dex */
final class C1531s {
    /* renamed from: a */
    private static File m21506a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File m21505b = (!z || !"mounted".equals(str) || Build.VERSION.SDK_INT > 28) ? null : m21505b(context);
        if (m21505b == null) {
            m21505b = context.getCacheDir();
        }
        if (m21505b == null) {
            String str2 = "/data/data/" + context.getPackageName() + "/cache/";
            C1509f.m21592f("Can't define system cache directory! '" + str2 + "%s' will be used.");
            return new File(str2);
        }
        return m21505b;
    }

    /* renamed from: b */
    private static File m21505b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        C1509f.m21592f("Unable to create external cache directory");
        return null;
    }

    /* renamed from: c */
    public static File m21504c(Context context) {
        return new File(m21506a(context, true), "video-cache");
    }
}
