package com.blankj.utilcode.util;

import android.os.Environment;
import java.io.File;

/* renamed from: com.blankj.utilcode.util.l */
/* loaded from: classes2.dex */
public final class C3686l {
    private C3686l() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m58353a() {
        return m58349b(Utils.m59791a().getCacheDir());
    }

    /* renamed from: b */
    public static boolean m58350b() {
        return m58349b(Utils.m59791a().getFilesDir());
    }

    /* renamed from: c */
    public static boolean m58347c() {
        return m58349b(new File(Utils.m59791a().getFilesDir().getParent(), "databases"));
    }

    /* renamed from: a */
    public static boolean m58351a(String str) {
        return Utils.m59791a().deleteDatabase(str);
    }

    /* renamed from: d */
    public static boolean m58344d() {
        return m58349b(new File(Utils.m59791a().getFilesDir().getParent(), "shared_prefs"));
    }

    /* renamed from: e */
    public static boolean m58342e() {
        return "mounted".equals(Environment.getExternalStorageState()) && m58349b(Utils.m59791a().getExternalCacheDir());
    }

    /* renamed from: b */
    public static boolean m58348b(String str) {
        return m58345c(str);
    }

    /* renamed from: a */
    public static boolean m58352a(File file) {
        return m58349b(file);
    }

    /* renamed from: c */
    public static boolean m58345c(String str) {
        return m58349b(m58343d(str));
    }

    /* renamed from: b */
    private static boolean m58349b(File file) {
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
                } else if (file2.isDirectory() && !m58346c(file2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m58346c(File file) {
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
                } else if (file2.isDirectory() && !m58346c(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: d */
    private static File m58343d(String str) {
        if (m58341e(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: e */
    private static boolean m58341e(String str) {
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
