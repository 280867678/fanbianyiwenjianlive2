package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import java.io.File;

/* compiled from: PathUtils.java */
/* renamed from: com.blankj.utilcode.util.ah */
/* loaded from: classes.dex */
public class C1681ah {
    private C1681ah() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m27057a() {
        return m27056a(Environment.getRootDirectory());
    }

    /* renamed from: b */
    public static String m27054b() {
        return m27056a(Environment.getDataDirectory());
    }

    /* renamed from: c */
    public static String m27053c() {
        return m27056a(Environment.getDownloadCacheDirectory());
    }

    /* renamed from: d */
    public static String m27052d() {
        if (Build.VERSION.SDK_INT < 24) {
            return Utils.m27424a().getApplicationInfo().dataDir;
        }
        return m27056a(Utils.m27424a().getDataDir());
    }

    /* renamed from: e */
    public static String m27051e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m27056a(Utils.m27424a().getCodeCacheDir());
        }
        return Utils.m27424a().getApplicationInfo().dataDir + "/code_cache";
    }

    /* renamed from: f */
    public static String m27050f() {
        return m27056a(Utils.m27424a().getCacheDir());
    }

    /* renamed from: g */
    public static String m27049g() {
        return Utils.m27424a().getApplicationInfo().dataDir + "/databases";
    }

    /* renamed from: a */
    public static String m27055a(String str) {
        return m27056a(Utils.m27424a().getDatabasePath(str));
    }

    /* renamed from: h */
    public static String m27048h() {
        return m27056a(Utils.m27424a().getFilesDir());
    }

    /* renamed from: i */
    public static String m27047i() {
        return Utils.m27424a().getApplicationInfo().dataDir + "shared_prefs";
    }

    /* renamed from: j */
    public static String m27046j() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m27056a(Utils.m27424a().getNoBackupFilesDir());
        }
        return Utils.m27424a().getApplicationInfo().dataDir + "no_backup";
    }

    /* renamed from: k */
    public static String m27045k() {
        return m27058J() ? "" : m27056a(Environment.getExternalStorageDirectory());
    }

    /* renamed from: l */
    public static String m27044l() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC));
    }

    /* renamed from: m */
    public static String m27043m() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PODCASTS));
    }

    /* renamed from: n */
    public static String m27042n() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES));
    }

    /* renamed from: o */
    public static String m27041o() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_ALARMS));
    }

    /* renamed from: p */
    public static String m27040p() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_NOTIFICATIONS));
    }

    /* renamed from: q */
    public static String m27039q() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    /* renamed from: r */
    public static String m27038r() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES));
    }

    /* renamed from: s */
    public static String m27037s() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
    }

    /* renamed from: t */
    public static String m27036t() {
        return m27058J() ? "" : m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM));
    }

    /* renamed from: u */
    public static String m27035u() {
        if (m27058J()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m27056a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS));
        }
        return m27056a(Environment.getExternalStorageDirectory()) + "/Documents";
    }

    /* renamed from: v */
    public static String m27034v() {
        File externalCacheDir;
        return (!m27058J() && (externalCacheDir = Utils.m27424a().getExternalCacheDir()) != null) ? m27056a(externalCacheDir.getParentFile()) : "";
    }

    /* renamed from: w */
    public static String m27033w() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalCacheDir());
    }

    /* renamed from: x */
    public static String m27032x() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(null));
    }

    /* renamed from: y */
    public static String m27031y() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_MUSIC));
    }

    /* renamed from: z */
    public static String m27030z() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_PODCASTS));
    }

    /* renamed from: A */
    public static String m27067A() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_RINGTONES));
    }

    /* renamed from: B */
    public static String m27066B() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_ALARMS));
    }

    /* renamed from: C */
    public static String m27065C() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_NOTIFICATIONS));
    }

    /* renamed from: D */
    public static String m27064D() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_PICTURES));
    }

    /* renamed from: E */
    public static String m27063E() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_MOVIES));
    }

    /* renamed from: F */
    public static String m27062F() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS));
    }

    /* renamed from: G */
    public static String m27061G() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_DCIM));
    }

    /* renamed from: H */
    public static String m27060H() {
        if (m27058J()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m27056a(Utils.m27424a().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS));
        }
        return m27056a(Utils.m27424a().getExternalFilesDir(null)) + "/Documents";
    }

    /* renamed from: I */
    public static String m27059I() {
        return m27058J() ? "" : m27056a(Utils.m27424a().getObbDir());
    }

    /* renamed from: J */
    private static boolean m27058J() {
        return !"mounted".equals(Environment.getExternalStorageState());
    }

    /* renamed from: a */
    private static String m27056a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
