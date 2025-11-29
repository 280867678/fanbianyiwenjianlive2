package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.IOException;

/* compiled from: StorageUtils.java */
/* renamed from: com.niming.weipa.utils.x */
/* loaded from: classes2.dex */
public final class C5531x {

    /* renamed from: a */
    private static final String f29200a = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: b */
    private static final String f29201b = "uil-images";

    private C5531x() {
    }

    /* renamed from: a */
    public static File m6339a(Context context) {
        return m6337a(context, true);
    }

    /* renamed from: a */
    public static File m6337a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File c = (!z || !"mounted".equals(str) || !m6332d(context)) ? null : m6333c(context);
        if (c == null) {
            c = context.getCacheDir();
        }
        if (c != null) {
            return c;
        }
        return new File("/data/data/" + context.getPackageName() + "/cache/");
    }

    /* renamed from: b */
    public static File m6335b(Context context) {
        File a = m6339a(context);
        File file = new File(a, f29201b);
        return (file.exists() || file.mkdir()) ? file : a;
    }

    /* renamed from: a */
    public static File m6338a(Context context, String str) {
        File file = (!"mounted".equals(Environment.getExternalStorageState()) || !m6332d(context)) ? null : new File(Environment.getExternalStorageDirectory(), str);
        return (file == null || (!file.exists() && !file.mkdirs())) ? context.getCacheDir() : file;
    }

    /* renamed from: c */
    private static File m6333c(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (!file.exists()) {
            if (!file.mkdirs()) {
                return null;
            }
            try {
                new File(file, ".nomedia").createNewFile();
            } catch (IOException unused) {
            }
        }
        return file;
    }

    /* renamed from: d */
    private static boolean m6332d(Context context) {
        return context.checkCallingOrSelfPermission(f29200a) == 0;
    }

    /* renamed from: a */
    public static boolean m6336a(String str) {
        File file = new File(str);
        if (file.exists()) {
            return false;
        }
        try {
            file.mkdirs();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m6334b(String str) {
        return new File(str).exists();
    }

    /* renamed from: a */
    public static boolean m6340a() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
