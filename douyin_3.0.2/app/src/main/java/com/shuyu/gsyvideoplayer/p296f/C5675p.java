package com.shuyu.gsyvideoplayer.p296f;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* compiled from: StorageUtils.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.p */
/* loaded from: classes2.dex */
public class C5675p {

    /* renamed from: a */
    private static final String f30331a = "video-cache";

    /* renamed from: a */
    public static File m5296a(Context context) {
        return new File(m5295a(context, true), f30331a);
    }

    /* renamed from: a */
    private static File m5295a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b = (!z || !"mounted".equals(str)) ? null : m5294b(context);
        if (b == null) {
            b = context.getCacheDir();
        }
        if (b != null) {
            return b;
        }
        return new File("/data/data/" + context.getPackageName() + "/cache/");
    }

    /* renamed from: b */
    private static File m5294b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }
}
