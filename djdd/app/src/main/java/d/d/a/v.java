package d.d.a;

import android.content.Context;
import android.os.Environment;
import i.c.c;
import i.c.d;
import java.io.File;

/* compiled from: StorageUtils.java */
/* loaded from: classes.dex */
final class v {

    /* renamed from: a  reason: collision with root package name */
    private static final c f7740a = d.a("StorageUtils");

    /* renamed from: b  reason: collision with root package name */
    private static final String f7741b = "video-cache";

    v() {
    }

    private static File a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File a2 = (!z || !"mounted".equals(str)) ? null : a(context);
        if (a2 == null) {
            a2 = context.getCacheDir();
        }
        if (a2 != null) {
            return a2;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        f7740a.d("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    public static File b(Context context) {
        return new File(a(context, true), f7741b);
    }

    private static File a(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        f7740a.d("Unable to create external cache directory");
        return null;
    }
}
