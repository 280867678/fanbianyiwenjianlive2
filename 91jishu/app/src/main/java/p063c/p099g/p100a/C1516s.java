package p063c.p099g.p100a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;

/* renamed from: c.g.a.s */
/* loaded from: classes.dex */
final class C1516s {
    /* renamed from: a */
    private static File m20476a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File m20475b = (!z || !"mounted".equals(str) || Build.VERSION.SDK_INT > 28) ? null : m20475b(context);
        if (m20475b == null) {
            m20475b = context.getCacheDir();
        }
        if (m20475b == null) {
            String str2 = "/data/data/" + context.getPackageName() + "/cache/";
            C1494f.m20562f("Can't define system cache directory! '" + str2 + "%s' will be used.");
            return new File(str2);
        }
        return m20475b;
    }

    /* renamed from: b */
    private static File m20475b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        C1494f.m20562f("Unable to create external cache directory");
        return null;
    }

    /* renamed from: c */
    public static File m20474c(Context context) {
        return new File(m20476a(context, true), "video-cache");
    }
}
