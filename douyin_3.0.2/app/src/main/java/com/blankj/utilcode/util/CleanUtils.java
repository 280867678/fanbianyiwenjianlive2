package com.blankj.utilcode.util;

import android.os.Environment;
import java.io.File;

/* renamed from: com.blankj.utilcode.util.m */
/* loaded from: classes.dex */
public final class CleanUtils {
    private CleanUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m26085a() {
        return m26081b(Utils.m27424a().getCacheDir());
    }

    /* renamed from: b */
    public static boolean m26082b() {
        return m26081b(Utils.m27424a().getFilesDir());
    }

    /* renamed from: c */
    public static boolean m26079c() {
        return m26081b(new File(Utils.m27424a().getFilesDir().getParent(), "databases"));
    }

    /* renamed from: a */
    public static boolean m26083a(String str) {
        return Utils.m27424a().deleteDatabase(str);
    }

    /* renamed from: d */
    public static boolean m26076d() {
        return m26081b(new File(Utils.m27424a().getFilesDir().getParent(), "shared_prefs"));
    }

    /* renamed from: e */
    public static boolean m26074e() {
        return "mounted".equals(Environment.getExternalStorageState()) && m26081b(Utils.m27424a().getExternalCacheDir());
    }

    /* renamed from: b */
    public static boolean m26080b(String str) {
        return m26077c(str);
    }

    /* renamed from: a */
    public static boolean m26084a(File file) {
        return m26081b(file);
    }

    /* renamed from: c */
    public static boolean m26077c(String str) {
        return m26081b(m26075d(str));
    }

    /* renamed from: b */
    private static boolean m26081b(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !m26078c(file2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m26078c(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !m26078c(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: d */
    private static File m26075d(String str) {
        if (m26073e(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: e */
    private static boolean m26073e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
