package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* compiled from: PathUtils.java */
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a  reason: collision with root package name */
    private static final char f3599a = File.separatorChar;

    private l0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String A() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PODCASTS));
    }

    public static String B() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES));
    }

    public static String C() {
        return !i1.q() ? "" : a(Environment.getExternalStorageDirectory());
    }

    public static String D() {
        String l = l();
        return TextUtils.isEmpty(l) ? I() : l;
    }

    public static String E() {
        return a(g1.a().getCacheDir());
    }

    public static String F() {
        if (Build.VERSION.SDK_INT >= 21) {
            return a(g1.a().getCodeCacheDir());
        }
        return g1.a().getApplicationInfo().dataDir + "/code_cache";
    }

    public static String G() {
        if (Build.VERSION.SDK_INT < 24) {
            return g1.a().getApplicationInfo().dataDir;
        }
        return a(g1.a().getDataDir());
    }

    public static String H() {
        return g1.a().getApplicationInfo().dataDir + "/databases";
    }

    public static String I() {
        return a(g1.a().getFilesDir());
    }

    public static String J() {
        if (Build.VERSION.SDK_INT >= 21) {
            return a(g1.a().getNoBackupFilesDir());
        }
        return g1.a().getApplicationInfo().dataDir + "/no_backup";
    }

    public static String K() {
        return g1.a().getApplicationInfo().dataDir + "/shared_prefs";
    }

    public static String L() {
        return a(Environment.getRootDirectory());
    }

    public static String M() {
        String C = C();
        return TextUtils.isEmpty(C) ? L() : C;
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (str == null) {
            str = "";
        }
        int length = str.length();
        String b2 = b(str2);
        if (length == 0) {
            return f3599a + b2;
        } else if (str.charAt(length - 1) == f3599a) {
            return str + b2;
        } else {
            return str + f3599a + b2;
        }
    }

    private static String b(String str) {
        char[] charArray = str.toCharArray();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < charArray.length; i3++) {
            if (charArray[i3] != f3599a) {
                if (i == -1) {
                    i = i3;
                }
                i2 = i3;
            }
        }
        if (i >= 0 && i2 >= i) {
            return str.substring(i, i2 + 1);
        }
        throw new IllegalArgumentException("segment of <" + str + "> is illegal");
    }

    public static String c() {
        return a(Environment.getDataDirectory());
    }

    public static String d() {
        return a(Environment.getDownloadCacheDirectory());
    }

    public static String e() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_ALARMS));
    }

    public static String f() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_ALARMS));
    }

    public static String g() {
        return !i1.q() ? "" : a(g1.a().getExternalCacheDir());
    }

    public static String h() {
        File externalCacheDir;
        return (i1.q() && (externalCacheDir = g1.a().getExternalCacheDir()) != null) ? a(externalCacheDir.getParentFile()) : "";
    }

    public static String i() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_DCIM));
    }

    public static String j() {
        if (!i1.q()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return a(g1.a().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS));
        }
        return a(g1.a().getExternalFilesDir(null)) + "/Documents";
    }

    public static String k() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS));
    }

    public static String l() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(null));
    }

    public static String m() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_MOVIES));
    }

    public static String n() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_MUSIC));
    }

    public static String o() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_NOTIFICATIONS));
    }

    public static String p() {
        return !i1.q() ? "" : a(g1.a().getObbDir());
    }

    public static String q() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_PICTURES));
    }

    public static String r() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_PODCASTS));
    }

    public static String s() {
        return !i1.q() ? "" : a(g1.a().getExternalFilesDir(Environment.DIRECTORY_RINGTONES));
    }

    public static String t() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM));
    }

    public static String u() {
        if (!i1.q()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS));
        }
        return a(Environment.getExternalStorageDirectory()) + "/Documents";
    }

    public static String v() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
    }

    public static String w() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES));
    }

    public static String x() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC));
    }

    public static String y() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_NOTIFICATIONS));
    }

    public static String z() {
        return !i1.q() ? "" : a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    public static String b() {
        String g = g();
        return TextUtils.isEmpty(g) ? E() : g;
    }

    public static String a(String str) {
        return a(g1.a().getDatabasePath(str));
    }

    public static String a() {
        String h = h();
        return TextUtils.isEmpty(h) ? G() : h;
    }

    private static String a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
