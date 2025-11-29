package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.IOException;

/* compiled from: StorageUtils.java */
/* loaded from: classes2.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9282a = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: b  reason: collision with root package name */
    private static final String f9283b = "uil-images";

    private a0() {
    }

    public static File a(Context context) {
        return a(context, true);
    }

    private static File b(Context context) {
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

    public static File c(Context context) {
        File a2 = a(context);
        File file = new File(a2, f9283b);
        return (file.exists() || file.mkdir()) ? file : a2;
    }

    private static boolean d(Context context) {
        return context.checkCallingOrSelfPermission(f9282a) == 0;
    }

    public static File a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b2 = (!z || !"mounted".equals(str) || !d(context)) ? null : b(context);
        if (b2 == null) {
            b2 = context.getCacheDir();
        }
        if (b2 != null) {
            return b2;
        }
        return new File("/data/data/" + context.getPackageName() + "/cache/");
    }

    public static boolean b(String str) {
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

    public static File a(Context context, String str) {
        File file = (!"mounted".equals(Environment.getExternalStorageState()) || !d(context)) ? null : new File(Environment.getExternalStorageDirectory(), str);
        return (file == null || (!file.exists() && !file.mkdirs())) ? context.getCacheDir() : file;
    }

    public static boolean a(String str) {
        return new File(str).exists();
    }

    public static boolean a() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
