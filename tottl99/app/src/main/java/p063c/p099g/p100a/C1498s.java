package p063c.p099g.p100a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;

/* renamed from: c.g.a.s */
/* loaded from: classes.dex */
final class C1498s {
    /* renamed from: a */
    private static File m7578a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File m7579b = (!z || !"mounted".equals(str) || Build.VERSION.SDK_INT > 28) ? null : m7579b(context);
        if (m7579b == null) {
            m7579b = context.getCacheDir();
        }
        if (m7579b == null) {
            String str2 = "/data/data/" + context.getPackageName() + "/cache/";
            C1476f.m7489f("Can't define system cache directory! '" + str2 + "%s' will be used.");
            return new File(str2);
        }
        return m7579b;
    }

    /* renamed from: b */
    private static File m7579b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        C1476f.m7489f("Unable to create external cache directory");
        return null;
    }

    /* renamed from: c */
    public static File m7580c(Context context) {
        return new File(m7578a(context, true), "video-cache");
    }
}
