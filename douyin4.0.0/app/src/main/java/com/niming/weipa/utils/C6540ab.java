package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.IOException;

/* compiled from: StorageUtils.java */
/* renamed from: com.niming.weipa.utils.ab */
/* loaded from: classes2.dex */
public final class C6540ab {

    /* renamed from: a */
    private static final String f32619a = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: b */
    private static final String f32620b = "uil-images";

    private C6540ab() {
    }

    /* renamed from: a */
    public static File m6633a(Context context) {
        return m6631a(context, true);
    }

    /* renamed from: a */
    public static File m6631a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File c = (!z || !"mounted".equals(str) || !m6626d(context)) ? null : m6627c(context);
        if (c == null) {
            c = context.getCacheDir();
        }
        if (c != null) {
            return c;
        }
        return new File("/data/data/" + context.getPackageName() + "/cache/");
    }

    /* renamed from: b */
    public static File m6629b(Context context) {
        File a = m6633a(context);
        File file = new File(a, f32620b);
        return (file.exists() || file.mkdir()) ? file : a;
    }

    /* renamed from: a */
    public static File m6632a(Context context, String str) {
        File file = (!"mounted".equals(Environment.getExternalStorageState()) || !m6626d(context)) ? null : new File(Environment.getExternalStorageDirectory(), str);
        return (file == null || (!file.exists() && !file.mkdirs())) ? context.getCacheDir() : file;
    }

    /* renamed from: c */
    private static File m6627c(Context context) {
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
    private static boolean m6626d(Context context) {
        return context.checkCallingOrSelfPermission(f32619a) == 0;
    }

    /* renamed from: a */
    public static boolean m6630a(String str) {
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
    public static boolean m6628b(String str) {
        return new File(str).exists();
    }

    /* renamed from: a */
    public static boolean m6634a() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
