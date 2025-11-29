package com.blankj.utilcode.util;

import android.os.Environment;
import java.io.File;

/* compiled from: PathUtils.java */
/* loaded from: classes.dex */
public class i {
    public static String a() {
        return c() ? "" : a(Utils.b().getExternalCacheDir());
    }

    public static String b() {
        return c() ? "" : a(Utils.b().getExternalFilesDir(null));
    }

    private static boolean c() {
        return !"mounted".equals(Environment.getExternalStorageState());
    }

    private static String a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
