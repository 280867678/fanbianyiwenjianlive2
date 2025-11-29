package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import java.io.File;

/* renamed from: com.blankj.utilcode.util.aj */
/* loaded from: classes2.dex */
public class C3629aj {
    private C3629aj() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m59296a() {
        return m59295a(Environment.getRootDirectory());
    }

    /* renamed from: b */
    public static String m59293b() {
        return m59295a(Environment.getDataDirectory());
    }

    /* renamed from: c */
    public static String m59292c() {
        return m59295a(Environment.getDownloadCacheDirectory());
    }

    /* renamed from: d */
    public static String m59291d() {
        if (Build.VERSION.SDK_INT < 24) {
            return Utils.m59791a().getApplicationInfo().dataDir;
        }
        return m59295a(Utils.m59791a().getDataDir());
    }

    /* renamed from: e */
    public static String m59290e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m59295a(Utils.m59791a().getCodeCacheDir());
        }
        return Utils.m59791a().getApplicationInfo().dataDir + "/code_cache";
    }

    /* renamed from: f */
    public static String m59289f() {
        return m59295a(Utils.m59791a().getCacheDir());
    }

    /* renamed from: g */
    public static String m59288g() {
        return Utils.m59791a().getApplicationInfo().dataDir + "/databases";
    }

    /* renamed from: a */
    public static String m59294a(String str) {
        return m59295a(Utils.m59791a().getDatabasePath(str));
    }

    /* renamed from: h */
    public static String m59287h() {
        return m59295a(Utils.m59791a().getFilesDir());
    }

    /* renamed from: i */
    public static String m59286i() {
        return Utils.m59791a().getApplicationInfo().dataDir + "/shared_prefs";
    }

    /* renamed from: j */
    public static String m59285j() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m59295a(Utils.m59791a().getNoBackupFilesDir());
        }
        return Utils.m59791a().getApplicationInfo().dataDir + "/no_backup";
    }

    /* renamed from: k */
    public static String m59284k() {
        return m59297J() ? "" : m59295a(Environment.getExternalStorageDirectory());
    }

    /* renamed from: l */
    public static String m59283l() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC));
    }

    /* renamed from: m */
    public static String m59282m() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PODCASTS));
    }

    /* renamed from: n */
    public static String m59281n() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES));
    }

    /* renamed from: o */
    public static String m59280o() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_ALARMS));
    }

    /* renamed from: p */
    public static String m59279p() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_NOTIFICATIONS));
    }

    /* renamed from: q */
    public static String m59278q() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    /* renamed from: r */
    public static String m59277r() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES));
    }

    /* renamed from: s */
    public static String m59276s() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
    }

    /* renamed from: t */
    public static String m59275t() {
        return m59297J() ? "" : m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM));
    }

    /* renamed from: u */
    public static String m59274u() {
        if (m59297J()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m59295a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS));
        }
        return m59295a(Environment.getExternalStorageDirectory()) + "/Documents";
    }

    /* renamed from: v */
    public static String m59273v() {
        File externalCacheDir;
        return (!m59297J() && (externalCacheDir = Utils.m59791a().getExternalCacheDir()) != null) ? m59295a(externalCacheDir.getParentFile()) : "";
    }

    /* renamed from: w */
    public static String m59272w() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalCacheDir());
    }

    /* renamed from: x */
    public static String m59271x() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(null));
    }

    /* renamed from: y */
    public static String m59270y() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_MUSIC));
    }

    /* renamed from: z */
    public static String m59269z() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_PODCASTS));
    }

    /* renamed from: A */
    public static String m59306A() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_RINGTONES));
    }

    /* renamed from: B */
    public static String m59305B() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_ALARMS));
    }

    /* renamed from: C */
    public static String m59304C() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_NOTIFICATIONS));
    }

    /* renamed from: D */
    public static String m59303D() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_PICTURES));
    }

    /* renamed from: E */
    public static String m59302E() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_MOVIES));
    }

    /* renamed from: F */
    public static String m59301F() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS));
    }

    /* renamed from: G */
    public static String m59300G() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_DCIM));
    }

    /* renamed from: H */
    public static String m59299H() {
        if (m59297J()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m59295a(Utils.m59791a().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS));
        }
        return m59295a(Utils.m59791a().getExternalFilesDir(null)) + "/Documents";
    }

    /* renamed from: I */
    public static String m59298I() {
        return m59297J() ? "" : m59295a(Utils.m59791a().getObbDir());
    }

    /* renamed from: J */
    private static boolean m59297J() {
        return !"mounted".equals(Environment.getExternalStorageState());
    }

    /* renamed from: a */
    private static String m59295a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
