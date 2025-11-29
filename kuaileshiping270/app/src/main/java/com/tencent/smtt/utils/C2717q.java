package com.tencent.smtt.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.PointerIconCompat;
import com.tencent.smtt.sdk.C2601c;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsShareManager;
import com.tencent.smtt.sdk.stat.C2642b;
import java.io.File;

/* renamed from: com.tencent.smtt.utils.q */
/* loaded from: classes4.dex */
public class C2717q {

    /* renamed from: a */
    public static File f2137a = null;

    /* renamed from: b */
    public static String f2138b = "";

    /* renamed from: c */
    public static String f2139c = "";

    /* renamed from: d */
    public static int f2140d = -1;

    /* renamed from: e */
    public static String f2141e = "";

    /* renamed from: f */
    public static String f2142f = null;

    /* renamed from: g */
    public static int f2143g = 0;

    /* renamed from: h */
    public static String f2144h = null;

    /* renamed from: i */
    public static boolean f2145i = false;

    /* renamed from: j */
    public static boolean f2146j = false;

    /* renamed from: k */
    public static String f2147k = "unknown";

    /* renamed from: l */
    public static int f2148l = -1;

    /* renamed from: m */
    public static int f2149m = -1;

    /* renamed from: n */
    public static int f2150n = -1;

    /* renamed from: o */
    public static int f2151o = -1;

    /* renamed from: p */
    public static int f2152p = -1;

    /* renamed from: a */
    public static int m50a(Context context, String str, int i, int i2) {
        File file = new File(FileUtil.m255a(context, str, i, true), TbsDownloader.getBackupFileName(false, i2));
        if (!file.exists() || !file.canRead()) {
            return -1;
        }
        int b = C2673a.m192b(file);
        return b <= 0 ? C2673a.m199a(context, file) : b;
    }

    /* renamed from: a */
    public static long m53a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSize() * statFs.getAvailableBlocks();
    }

    /* renamed from: a */
    public static void m52a(int i) {
        f2140d = i;
    }

    /* renamed from: a */
    public static void m49a(Context context, String str, String str2) {
        String str3;
        try {
            if (TbsShareManager.isThirdPartyApp(context) && m32l(context)) {
                String str4 = "thirdapp_" + str;
                if (TextUtils.isEmpty(str2)) {
                    str3 = "";
                } else {
                    str3 = str2 + "_";
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append("mycpuis");
                sb.append(C2674b.m182b() ? 64 : 32);
                String str5 = (sb.toString() + "_64scoreis" + TbsShareManager.getTbsStableCoreVersion(context, 64)) + "_32scoreis" + TbsShareManager.getTbsStableCoreVersion(context, 32);
                C2642b.m445a(context, str4, str5);
                TbsLog.m215i("uploadThirdAppCoreUpdate", "action is " + str4 + " p1 is " + str5);
            }
        } catch (Throwable th) {
            TbsLog.m215i("uploadThirdAppCoreUpdate", "stack is  " + Log.getStackTraceString(th));
        }
    }

    /* renamed from: a */
    public static void m48a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(f2138b)) {
                str = f2138b + "&" + str;
            }
            f2138b = str;
        }
    }

    @TargetApi(9)
    /* renamed from: a */
    public static boolean m51a(Context context) {
        File tbsFolderDir;
        if (context == null) {
            return false;
        }
        if (f2137a != null) {
            return true;
        }
        try {
            if (context.getApplicationInfo().processName.contains(TbsConfig.APP_WX) && (tbsFolderDir = QbSdk.getTbsFolderDir(context)) != null && tbsFolderDir.isDirectory()) {
                File file = new File(tbsFolderDir, "share");
                if (!file.isDirectory() && !file.mkdir()) {
                    return false;
                }
                f2137a = file;
                file.setExecutable(true, false);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static String m47b() {
        if (QbSdk.getIsSysWebViewForcedByOuter()) {
            return "SysWebViewForcedByOuter";
        }
        String str = QbSdk.getIsInitX5Environment() ? "pre" : "nopre";
        return str + "&" + f2138b;
    }

    /* renamed from: b */
    public static void m45b(Context context, String str, String str2) {
        String str3;
        try {
            if (!TbsShareManager.isThirdPartyApp(context) && m33k(context)) {
                if (TextUtils.isEmpty(str2)) {
                    str3 = "";
                } else {
                    str3 = str2 + "_";
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append("mycpuis");
                sb.append(C2674b.m182b() ? 64 : 32);
                String str4 = (sb.toString() + "_64scoreis" + TbsShareManager.getTbsStableCoreVersion(context, 64)) + "_32scoreis" + TbsShareManager.getTbsStableCoreVersion(context, 32);
                C2642b.m445a(context, str, str4);
                TbsLog.m215i("recordStableUpdate", "action is " + str + " p1 is " + str4);
            }
        } catch (Throwable th) {
            TbsLog.m215i("recordStableUpdate", "stack is  " + Log.getStackTraceString(th));
        }
    }

    /* renamed from: b */
    public static void m44b(String str) {
        f2141e = str;
    }

    /* renamed from: b */
    public static boolean m46b(final Context context) {
        try {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.m215i("TbsUtils", "isStableCoreForHostEnable app is thirdapp return is false ");
                return false;
            }
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
        }
        boolean z = true;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("scfh", true);
            String str = "isStableCoreForHostEnable is " + z;
            TbsLog.m215i("TbsUtils", "isStableCoreForHostEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_HELP), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.1
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("scfh", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1003](" + str2 + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_VERTICAL_TEXT), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.7
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("scfh", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1009](" + str2 + ")");
                }
            });
            return z;
        } catch (Throwable th2) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th2));
            return z;
        }
    }

    /* renamed from: c */
    public static void m43c() {
        f2138b = "";
    }

    /* renamed from: c */
    public static boolean m42c(final Context context) {
        boolean z = true;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("ucup", true);
            r0 = "isUploadCoreUpdateEnable is " + z;
            TbsLog.m215i("TbsUtils", "isUploadCoreUpdateEnable is " + z);
            C2601c.m680a().m677a(context, (Integer) 1005, new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.8
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("ucup", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1005](" + str + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: d */
    public static String m41d() {
        return f2141e;
    }

    /* renamed from: d */
    public static String m40d(Context context) {
        SharedPreferences sharedPreferences;
        String string;
        if (!TextUtils.isEmpty(f2139c)) {
            r0 = "getBuildModel cache is " + f2139c;
            return f2139c;
        }
        try {
            sharedPreferences = context.getSharedPreferences("sai", 0);
            string = sharedPreferences.getString("bmo", "");
            f2139c = string;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
        }
        if (!TextUtils.isEmpty(string)) {
            r0 = "getBuildModel sp is " + f2139c;
            return f2139c;
        }
        f2139c = Build.MODEL;
        String str = "getBuildModel is " + f2139c;
        TbsLog.m215i("TbsUtils", "getBuildModel is " + f2139c);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("bmo", f2139c);
        edit.commit();
        return f2139c;
    }

    /* renamed from: e */
    public static boolean m39e(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("rrff", false);
            r0 = "isReadResponseFromFileEnable is " + z;
            TbsLog.m215i("TbsUtils", "isReadResponseFromFileEnable is " + z);
            C2601c.m680a().m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_CELL), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.9
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("rrff", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1006](" + str + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: f */
    public static boolean m38f(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("fwdn", false);
            TbsLog.m215i("TbsUtils", "isReadResponseFromFileEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_CROSSHAIR), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.10
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("fwdn", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command 1007(" + str + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_TEXT), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.11
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("fwdn", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command 1008(" + str + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: g */
    public static boolean m37g(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("cbau", false);
            String str = "isClearBackupEnable is " + z;
            TbsLog.m215i("TbsUtils", "isClearBackupEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_ALL_SCROLL), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.12
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("cbau", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1013](" + str2 + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.13
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("cbau", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1014](" + str2 + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: h */
    public static boolean m36h(final Context context) {
        if (QbSdk.getTbsVersion(context) == f2140d) {
            TbsLog.m215i("TbsUtils", "isUploadCoreSourceEnable core source version " + f2140d + " already uploaded and return ");
            return false;
        }
        boolean z = true;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("ucst", true);
            String str = "isUploadCoreSourceEnable is " + z;
            TbsLog.m215i("TbsUtils", "isUploadCoreSourceEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.14
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("ucst", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1016](" + str2 + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.2
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("ucst", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1015](" + str2 + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: i */
    public static boolean m35i(Context context) {
        boolean z;
        try {
            z = context.getApplicationInfo().packageName.contains("com.tencent.qqmusic");
        } catch (Throwable unused) {
            z = false;
        }
        TbsLog.m215i("TbsUtils", "shouldUploadDestroyCode is " + z);
        return z;
    }

    /* renamed from: j */
    public static String m34j(Context context) {
        f2148l = m50a(context, TbsConfig.APP_WX, 3, 32);
        f2149m = m50a(context, TbsConfig.APP_WX, 3, 64);
        f2150n = m50a(context, TbsConfig.APP_QQ, 3, 32);
        f2151o = m50a(context, TbsConfig.APP_WX, 4, 32);
        f2152p = m50a(context, TbsConfig.APP_WX, 4, 64);
        m31m(context);
        String str = "coretype=ctis=" + f2147k;
        int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(context, TbsConfig.APP_WX);
        int sharedTbsCoreVersion2 = TbsShareManager.getSharedTbsCoreVersion(context, TbsConfig.APP_QQ);
        return str + "=split=" + ("wx=ceis=" + sharedTbsCoreVersion + "_wxd=ceis=" + TbsShareManager.getCoreShareDecoupleCoreVersion(context, TbsConfig.APP_WX) + "_qq=ceis=" + sharedTbsCoreVersion2 + "_qqd=ceis=" + TbsShareManager.getCoreShareDecoupleCoreVersion(context, TbsConfig.APP_QQ) + "_wxb32=ceis=" + f2148l + "_wxb64=ceis=" + f2149m + "_qqb=ceis=" + f2150n + "_s32=ceis=" + f2151o + "_s64=ceis=" + f2152p);
    }

    /* renamed from: k */
    public static boolean m33k(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("rscu", false);
            String str = "isRecordStableUpdateEnable is " + z;
            TbsLog.m215i("TbsUtils", "isRecordStableUpdateEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.3
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("rscu", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1017](" + str2 + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_ZOOM_IN), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.4
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("rscu", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1018](" + str2 + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* renamed from: l */
    public static boolean m32l(final Context context) {
        boolean z = false;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("utcu", false);
            String str = "isUploadThirdAppCoreUpdateEnable is " + z;
            TbsLog.m215i("TbsUtils", "isUploadThirdAppCoreUpdateEnable is " + z);
            C2601c a = C2601c.m680a();
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_ZOOM_OUT), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.5
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("utcu", true);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1019](" + str2 + ")");
                }
            });
            a.m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_GRAB), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.q.6
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str2) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("utcu", false);
                    edit.commit();
                    TbsLog.m218e("TbsUtils", "Execute command [1020](" + str2 + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("TbsUtils", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078 A[Catch: all -> 0x00b5, TryCatch #0 {all -> 0x00b5, blocks: (B:3:0x0002, B:6:0x000b, B:8:0x0029, B:9:0x0034, B:11:0x0040, B:12:0x0042, B:14:0x004e, B:17:0x005a, B:18:0x005d, B:21:0x006a, B:23:0x0078, B:25:0x0082, B:28:0x0089, B:30:0x008f, B:33:0x0096, B:36:0x009e, B:39:0x00a7), top: B:42:0x0002 }] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m31m(android.content.Context r4) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "core_info"
            java.io.File r1 = com.tencent.smtt.sdk.TbsShareManager.getTbsShareFile(r4, r1)     // Catch: java.lang.Throwable -> Lb5
            if (r1 != 0) goto Lb
            return
        Lb:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lb5
            r2.<init>(r1)     // Catch: java.lang.Throwable -> Lb5
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> Lb5
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lb5
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> Lb5
            r2.<init>()     // Catch: java.lang.Throwable -> Lb5
            r2.load(r1)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = "core_version"
            java.lang.String r1 = r2.getProperty(r1, r0)     // Catch: java.lang.Throwable -> Lb5
            boolean r3 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lb5
            if (r3 != 0) goto L34
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.Throwable -> Lb5
            r3 = 0
            int r1 = java.lang.Math.max(r1, r3)     // Catch: java.lang.Throwable -> Lb5
            com.tencent.smtt.utils.C2717q.f2143g = r1     // Catch: java.lang.Throwable -> Lb5
        L34:
            java.lang.String r1 = "core_packagename"
            java.lang.String r1 = r2.getProperty(r1, r0)     // Catch: java.lang.Throwable -> Lb5
            boolean r3 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lb5
            if (r3 != 0) goto L42
            com.tencent.smtt.utils.C2717q.f2144h = r1     // Catch: java.lang.Throwable -> Lb5
        L42:
            java.lang.String r1 = "core_path"
            java.lang.String r1 = r2.getProperty(r1, r0)     // Catch: java.lang.Throwable -> Lb5
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lb5
            if (r0 != 0) goto La7
            com.tencent.smtt.utils.C2717q.f2142f = r1     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r0 = "com.tencent.mm"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> Lb5
            if (r0 == 0) goto L5d
            java.lang.String r0 = "shareFromWX"
        L5a:
            com.tencent.smtt.utils.C2717q.f2147k = r0     // Catch: java.lang.Throwable -> Lb5
            goto L6a
        L5d:
            java.lang.String r0 = com.tencent.smtt.utils.C2717q.f2142f     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r1 = "com.tencent.mobileqq"
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> Lb5
            if (r0 == 0) goto L6a
            java.lang.String r0 = "shareFromQQ"
            goto L5a
        L6a:
            java.lang.String r0 = com.tencent.smtt.utils.C2717q.f2142f     // Catch: java.lang.Throwable -> Lb5
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r4 = r4.packageName     // Catch: java.lang.Throwable -> Lb5
            boolean r4 = r0.contains(r4)     // Catch: java.lang.Throwable -> Lb5
            if (r4 == 0) goto La7
            java.lang.String r4 = "downloadOWN"
            com.tencent.smtt.utils.C2717q.f2147k = r4     // Catch: java.lang.Throwable -> Lb5
            int r4 = com.tencent.smtt.utils.C2717q.f2143g     // Catch: java.lang.Throwable -> Lb5
            int r0 = com.tencent.smtt.utils.C2717q.f2151o     // Catch: java.lang.Throwable -> Lb5
            if (r4 == r0) goto La4
            int r4 = com.tencent.smtt.utils.C2717q.f2143g     // Catch: java.lang.Throwable -> Lb5
            int r0 = com.tencent.smtt.utils.C2717q.f2152p     // Catch: java.lang.Throwable -> Lb5
            if (r4 != r0) goto L89
            goto La4
        L89:
            int r4 = com.tencent.smtt.utils.C2717q.f2143g     // Catch: java.lang.Throwable -> Lb5
            int r0 = com.tencent.smtt.utils.C2717q.f2148l     // Catch: java.lang.Throwable -> Lb5
            if (r4 == r0) goto La1
            int r4 = com.tencent.smtt.utils.C2717q.f2143g     // Catch: java.lang.Throwable -> Lb5
            int r0 = com.tencent.smtt.utils.C2717q.f2149m     // Catch: java.lang.Throwable -> Lb5
            if (r4 != r0) goto L96
            goto La1
        L96:
            int r4 = com.tencent.smtt.utils.C2717q.f2143g     // Catch: java.lang.Throwable -> Lb5
            int r0 = com.tencent.smtt.utils.C2717q.f2150n     // Catch: java.lang.Throwable -> Lb5
            if (r4 != r0) goto La7
            java.lang.String r4 = "copyBackupFromQQ"
        L9e:
            com.tencent.smtt.utils.C2717q.f2147k = r4     // Catch: java.lang.Throwable -> Lb5
            goto La7
        La1:
            java.lang.String r4 = "copyBackupFromWX"
            goto L9e
        La4:
            java.lang.String r4 = "copyFromStable"
            goto L9e
        La7:
            java.lang.String r4 = "core_disabled"
            java.lang.String r0 = "false"
            java.lang.String r4 = r2.getProperty(r4, r0)     // Catch: java.lang.Throwable -> Lb5
            boolean r4 = java.lang.Boolean.parseBoolean(r4)     // Catch: java.lang.Throwable -> Lb5
            com.tencent.smtt.utils.C2717q.f2145i = r4     // Catch: java.lang.Throwable -> Lb5
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.C2717q.m31m(android.content.Context):void");
    }
}
