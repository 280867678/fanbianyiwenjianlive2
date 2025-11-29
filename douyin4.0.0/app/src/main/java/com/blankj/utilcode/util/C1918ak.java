package com.blankj.utilcode.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* compiled from: PathUtils.java */
/* renamed from: com.blankj.utilcode.util.ak */
/* loaded from: classes.dex */
public final class C1918ak {

    /* renamed from: a */
    private static final char f12594a = File.separatorChar;

    private C1918ak() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static String m30673a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (str == null) {
            str = "";
        }
        int length = str.length();
        String b = m30671b(str2);
        if (length == 0) {
            return f12594a + b;
        } else if (str.charAt(length - 1) == f12594a) {
            return str + b;
        } else {
            return str + f12594a + b;
        }
    }

    /* renamed from: b */
    private static String m30671b(String str) {
        char[] charArray = str.toCharArray();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < charArray.length; i3++) {
            if (charArray[i3] != f12594a) {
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

    /* renamed from: a */
    public static String m30676a() {
        return m30675a(Environment.getRootDirectory());
    }

    /* renamed from: b */
    public static String m30672b() {
        return m30675a(Environment.getDataDirectory());
    }

    /* renamed from: c */
    public static String m30670c() {
        return m30675a(Environment.getDownloadCacheDirectory());
    }

    /* renamed from: d */
    public static String m30669d() {
        if (Build.VERSION.SDK_INT < 24) {
            return C1973bg.m29992a().getApplicationInfo().dataDir;
        }
        return m30675a(C1973bg.m29992a().getDataDir());
    }

    /* renamed from: e */
    public static String m30668e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m30675a(C1973bg.m29992a().getCodeCacheDir());
        }
        return C1973bg.m29992a().getApplicationInfo().dataDir + "/code_cache";
    }

    /* renamed from: f */
    public static String m30667f() {
        return m30675a(C1973bg.m29992a().getCacheDir());
    }

    /* renamed from: g */
    public static String m30666g() {
        return C1973bg.m29992a().getApplicationInfo().dataDir + "/databases";
    }

    /* renamed from: a */
    public static String m30674a(String str) {
        return m30675a(C1973bg.m29992a().getDatabasePath(str));
    }

    /* renamed from: h */
    public static String m30665h() {
        return m30675a(C1973bg.m29992a().getFilesDir());
    }

    /* renamed from: i */
    public static String m30664i() {
        return C1973bg.m29992a().getApplicationInfo().dataDir + "/shared_prefs";
    }

    /* renamed from: j */
    public static String m30663j() {
        if (Build.VERSION.SDK_INT >= 21) {
            return m30675a(C1973bg.m29992a().getNoBackupFilesDir());
        }
        return C1973bg.m29992a().getApplicationInfo().dataDir + "/no_backup";
    }

    /* renamed from: k */
    public static String m30662k() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStorageDirectory());
    }

    /* renamed from: l */
    public static String m30661l() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC));
    }

    /* renamed from: m */
    public static String m30660m() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PODCASTS));
    }

    /* renamed from: n */
    public static String m30659n() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES));
    }

    /* renamed from: o */
    public static String m30658o() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_ALARMS));
    }

    /* renamed from: p */
    public static String m30657p() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_NOTIFICATIONS));
    }

    /* renamed from: q */
    public static String m30656q() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
    }

    /* renamed from: r */
    public static String m30655r() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES));
    }

    /* renamed from: s */
    public static String m30654s() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
    }

    /* renamed from: t */
    public static String m30653t() {
        return !UtilsBridge.m29848t() ? "" : m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM));
    }

    /* renamed from: u */
    public static String m30652u() {
        if (!UtilsBridge.m29848t()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m30675a(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS));
        }
        return m30675a(Environment.getExternalStorageDirectory()) + "/Documents";
    }

    /* renamed from: v */
    public static String m30651v() {
        File externalCacheDir;
        return (UtilsBridge.m29848t() && (externalCacheDir = C1973bg.m29992a().getExternalCacheDir()) != null) ? m30675a(externalCacheDir.getParentFile()) : "";
    }

    /* renamed from: w */
    public static String m30650w() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalCacheDir());
    }

    /* renamed from: x */
    public static String m30649x() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(null));
    }

    /* renamed from: y */
    public static String m30648y() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_MUSIC));
    }

    /* renamed from: z */
    public static String m30647z() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_PODCASTS));
    }

    /* renamed from: A */
    public static String m30689A() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_RINGTONES));
    }

    /* renamed from: B */
    public static String m30688B() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_ALARMS));
    }

    /* renamed from: C */
    public static String m30687C() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_NOTIFICATIONS));
    }

    /* renamed from: D */
    public static String m30686D() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_PICTURES));
    }

    /* renamed from: E */
    public static String m30685E() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_MOVIES));
    }

    /* renamed from: F */
    public static String m30684F() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS));
    }

    /* renamed from: G */
    public static String m30683G() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_DCIM));
    }

    /* renamed from: H */
    public static String m30682H() {
        if (!UtilsBridge.m29848t()) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m30675a(C1973bg.m29992a().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS));
        }
        return m30675a(C1973bg.m29992a().getExternalFilesDir(null)) + "/Documents";
    }

    /* renamed from: I */
    public static String m30681I() {
        return !UtilsBridge.m29848t() ? "" : m30675a(C1973bg.m29992a().getObbDir());
    }

    /* renamed from: J */
    public static String m30680J() {
        String k = m30662k();
        return TextUtils.isEmpty(k) ? m30676a() : k;
    }

    /* renamed from: K */
    public static String m30679K() {
        String v = m30651v();
        return TextUtils.isEmpty(v) ? m30669d() : v;
    }

    /* renamed from: L */
    public static String m30678L() {
        String x = m30649x();
        return TextUtils.isEmpty(x) ? m30665h() : x;
    }

    /* renamed from: M */
    public static String m30677M() {
        String w = m30650w();
        return TextUtils.isEmpty(w) ? m30667f() : w;
    }

    /* renamed from: a */
    private static String m30675a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
