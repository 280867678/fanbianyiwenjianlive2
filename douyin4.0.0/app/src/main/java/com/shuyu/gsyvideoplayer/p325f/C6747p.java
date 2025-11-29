package com.shuyu.gsyvideoplayer.p325f;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* compiled from: StorageUtils.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.p */
/* loaded from: classes2.dex */
public class C6747p {

    /* renamed from: a */
    private static final String f33964a = "video-cache";

    /* renamed from: a */
    public static File m5217a(Context context) {
        return new File(m5216a(context, true), f33964a);
    }

    /* renamed from: a */
    private static File m5216a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b = (!z || !"mounted".equals(str)) ? null : m5215b(context);
        if (b == null) {
            b = context.getCacheDir();
        }
        if (b != null) {
            return b;
        }
        return new File("/data/data/" + context.getPackageName() + "/cache/");
    }

    /* renamed from: b */
    private static File m5215b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }
}
