package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C2673a;
import com.tencent.smtt.utils.C2674b;
import com.tencent.smtt.utils.C2701f;
import com.tencent.smtt.utils.C2712n;
import com.tencent.smtt.utils.C2717q;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";

    /* renamed from: a */
    public static boolean f1452a = false;

    /* renamed from: b */
    public static String f1453b = null;

    /* renamed from: c */
    public static Context f1454c = null;

    /* renamed from: d */
    public static Handler f1455d = null;

    /* renamed from: e */
    public static String f1456e = null;

    /* renamed from: f */
    public static Object f1457f = new byte[0];

    /* renamed from: g */
    public static C2622m f1458g = null;

    /* renamed from: h */
    public static HandlerThread f1459h = null;

    /* renamed from: i */
    public static boolean f1460i = false;

    /* renamed from: j */
    public static String f1461j = "";

    /* renamed from: k */
    public static boolean f1462k = false;

    /* renamed from: l */
    public static boolean f1463l = false;

    /* renamed from: m */
    public static int f1464m = 0;

    /* renamed from: n */
    public static boolean f1465n = false;

    /* renamed from: o */
    public static int f1466o = 0;

    /* renamed from: p */
    public static long f1467p = 0;

    /* renamed from: q */
    public static int f1468q = 0;

    /* renamed from: r */
    public static JSONObject f1469r = null;

    /* renamed from: s */
    public static JSONObject f1470s = null;

    /* renamed from: t */
    public static JSONObject f1471t = null;

    /* renamed from: u */
    public static long f1472u = -1;

    /* loaded from: classes4.dex */
    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    /* renamed from: a */
    public static File m870a(int i) {
        String str;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            String str2 = coreProviderAppList[i2];
            if (!str2.equals(f1454c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.m255a(f1454c, str2, 4, false), getOverSea(f1454c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                if (!file.exists()) {
                    str = "can not find local backup core file";
                } else if (C2673a.m199a(f1454c, file) == i) {
                    TbsLog.m215i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                    break;
                } else {
                    str = "version is not match";
                }
                TbsLog.m215i(LOGTAG, str);
            }
            i2++;
        }
        return file;
    }

    /* renamed from: a */
    public static String m864a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static JSONArray m861a(boolean z) {
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            String a = FileUtil.m255a(f1454c, str, 4, false);
            File file = z ? new File(a, getOverSea(f1454c) ? "x5.oversea.tbs.org" : getBackupFileName(false)) : new File(a, "x5.tbs.decouple");
            if (file.exists()) {
                long a2 = C2673a.m199a(f1454c, file);
                if (a2 > 0) {
                    int i = 0;
                    while (true) {
                        if (i >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (jSONArray.optInt(i) == a2) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (!z2) {
                        jSONArray.put(a2);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0385 A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x038c A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0399 A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03a3 A[Catch: Exception -> 0x03a8, TRY_LEAVE, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8 A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01eb A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022b A[Catch: Exception -> 0x03a8, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02c6 A[Catch: Exception -> 0x03a8, TRY_ENTER, TryCatch #0 {Exception -> 0x03a8, blocks: (B:16:0x0076, B:18:0x007e, B:20:0x0087, B:22:0x0096, B:23:0x009c, B:24:0x00a1, B:26:0x00b0, B:27:0x00b7, B:29:0x00c6, B:32:0x00cf, B:36:0x00d8, B:38:0x00e8, B:40:0x00f0, B:42:0x00fd, B:44:0x0101, B:46:0x010c, B:48:0x011e, B:49:0x0129, B:51:0x0135, B:53:0x0141, B:55:0x0152, B:57:0x017b, B:59:0x0189, B:61:0x01a7, B:67:0x01ba, B:71:0x01c5, B:75:0x01cf, B:77:0x01eb, B:79:0x0224, B:80:0x022b, B:82:0x0238, B:86:0x0242, B:87:0x0247, B:91:0x02ac, B:95:0x02b8, B:98:0x02c6, B:99:0x02cf, B:103:0x030d, B:107:0x0318, B:108:0x031d, B:109:0x0321, B:111:0x0329, B:114:0x0333, B:116:0x0339, B:117:0x033e, B:118:0x0348, B:120:0x0350, B:121:0x0357, B:123:0x036c, B:125:0x0377, B:127:0x037b, B:130:0x0385, B:133:0x038c, B:134:0x0391, B:136:0x0399, B:139:0x03a3), top: B:143:0x0076 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m859a(boolean r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m859a(boolean, boolean, boolean):org.json.JSONObject");
    }

    /* renamed from: a */
    public static void m862a(JSONArray jSONArray) {
        String[] f;
        boolean z;
        String[] f2 = m844f();
        int length = f2.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            String str = f2[i];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(f1454c, str);
            if (sharedTbsCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(f1454c, str, true);
                if (packageContext != null && !C2626p.m563a().m513g(packageContext)) {
                    TbsLog.m218e(LOGTAG, "host check failed,packageName = " + str);
                } else if (m867a(f1454c, sharedTbsCoreVersion)) {
                    TbsLog.m215i(LOGTAG, "add CoreVersionToJsonData,version+" + sharedTbsCoreVersion + " is in black list");
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (jSONArray.optInt(i2) == sharedTbsCoreVersion) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (!z2) {
                        TbsLog.m215i(LOGTAG, "addCoreVersionToJsonData,pkg=" + str + ";version=" + sharedTbsCoreVersion);
                        jSONArray.put(sharedTbsCoreVersion);
                    }
                }
            }
            i++;
        }
        for (String str2 : m844f()) {
            int coreShareDecoupleCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(f1454c, str2);
            if (coreShareDecoupleCoreVersion > 0) {
                Context packageContext2 = TbsShareManager.getPackageContext(f1454c, str2, true);
                if (packageContext2 == null || C2626p.m563a().m513g(packageContext2)) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= jSONArray.length()) {
                            z = false;
                            break;
                        } else if (jSONArray.optInt(i3) == coreShareDecoupleCoreVersion) {
                            z = true;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (!z) {
                        TbsLog.m215i(LOGTAG, "addCoreVersionToJsonDataByDecouple,pkg=" + str2 + ";version=" + coreShareDecoupleCoreVersion);
                        jSONArray.put(coreShareDecoupleCoreVersion);
                    }
                } else {
                    TbsLog.m218e(LOGTAG, "host check failed,packageName = " + str2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m860a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.m215i(LOGTAG, "[TbsDownloader.queryConfig]");
        f1455d.removeMessages(100);
        Message obtain = Message.obtain(f1455d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    /* renamed from: a */
    public static boolean m869a(int i, int i2, int i3) {
        try {
            TbsLog.m215i(LOGTAG, "copyFromOldBackupDone newCoreVersion is " + i + " localStableCoreVersion is " + i2 + " cpuType is " + i3);
            if (i > 0 && i != i2) {
                File file = new File(FileUtil.m258a(f1454c, 3), getBackupFileName(false, i3));
                int i4 = -1;
                if (file.exists() && file.canRead() && (i4 = C2673a.m192b(file)) <= 0) {
                    i4 = C2673a.m199a(f1454c, file);
                }
                TbsLog.m215i(LOGTAG, "copyFromOldBackupDone oldBackupCoreVersion is " + i4);
                if (i == i4) {
                    File file2 = new File(FileUtil.m255a(f1454c, TbsConfig.APP_WX, 4, true));
                    boolean b = FileUtil.m234b(file, new File(file2, getBackupFileName(false, i3)));
                    TbsLog.m215i(LOGTAG, "copyFromOldBackupDone #01 result is " + b);
                    if (b) {
                        File[] listFiles = file2.listFiles();
                        Pattern compile = Pattern.compile(C2673a.m194a(false, i3));
                        for (File file3 : listFiles) {
                            if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                file3.delete();
                            }
                        }
                        File file4 = new File(file2, C2673a.m194a(false, i3) + "." + i);
                        if (!file4.exists()) {
                            file4.createNewFile();
                        }
                    }
                    return b;
                }
            }
        } catch (Throwable th) {
            TbsLog.m215i(LOGTAG, "stack is " + Log.getStackTraceString(th));
        }
        TbsLog.m215i(LOGTAG, "copyFromOldBackupDone result is false  #10");
        return false;
    }

    /* renamed from: a */
    public static boolean m868a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    /* renamed from: a */
    public static boolean m867a(Context context, int i) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i > 0 && i < 45114;
    }

    /* renamed from: a */
    public static boolean m866a(Context context, boolean z) {
        int i;
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i = -102;
        } else if (!QbSdk.f1336c && TbsShareManager.isThirdPartyApp(f1454c) && !m852c()) {
            return false;
        } else {
            if (!tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !TbsConfig.APP_WX.equals(context.getApplicationInfo().packageName)) {
                    TbsLog.m215i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                tbsDownloadConfig.commit();
                f1462k = z;
                TbsLog.m215i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || (i2 = Build.VERSION.SDK_INT) == 16 || i2 == 17 || i2 == 18) {
                Matcher matcher = null;
                String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                f1456e = string;
                if (TextUtils.isEmpty(string)) {
                    return true;
                }
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(f1456e);
                } catch (Exception unused) {
                }
                if (matcher == null || !matcher.find()) {
                    return true;
                }
                TbsLog.m218e(LOGTAG, "can not support x86 devices!!");
                i = -104;
            } else {
                TbsLog.m215i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i = -103;
            }
        }
        tbsDownloadConfig.setDownloadInterruptCode(i);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0242  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m865a(android.content.Context r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m865a(android.content.Context, boolean, boolean):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:16|(1:18)(1:19)|20|(2:316|21)|(1:23)(2:25|(1:27)(31:28|31|303|32|34|(4:301|40|(1:42)(1:43)|44)|(10:307|48|(1:50)(1:51)|52|(1:54)(1:55)|56|(1:58)(1:59)|60|(1:62)(1:63)|64)|67|305|68|293|69|299|70|318|71|(4:314|73|(1:75)(1:76)|77)(1:78)|320|79|(1:81)|82|(2:84|(11:86|88|322|98|100|297|101|103|2ef|114|(5:(1:117)(1:118)|119|(1:121)(1:122)|123|124)(19:(1:126)|127|(1:129)|(1:131)|132|(4:134|(1:136)|137|(1:139))(1:140)|141|(1:143)|144|311|(3:146|309|147)(1:148)|291|150|152|(1:157)|158|(1:(1:(2:295|167))(1:165))|169|(2:179|(6:181|(1:183)(1:184)|185|(1:187)|188|189)(5:190|(1:192)|193|(3:195|(1:197)(1:198)|199)(1:200)|(4:207|(3:209|(1:211)(2:213|(1:215)(1:(1:217)(1:218)))|212)(3:219|(1:221)(1:(1:223)(1:(1:225)))|226)|227|228)(12:229|(1:231)(1:232)|233|(3:235|(1:237)(1:238)|239)|240|(1:242)|243|(4:253|(4:256|(1:261)(1:260)|262|(3:264|(1:266)(1:267)|268))|269|(2:(1:279)|280)(3:273|(1:275)(1:276)|277))(3:248|(1:250)(1:251)|252)|281|(1:283)|284|285)))(4:173|(1:175)(1:176)|177|178))))|87|88|322|98|100|297|101|103|2ef))|24|31|303|32|34|(6:36|38|301|40|(0)(0)|44)|(0)|67|305|68|293|69|299|70|318|71|(0)(0)|320|79|(0)|82|(0)|87|88|322|98|100|297|101|103|2ef) */
    /* JADX WARN: Can't wrap try/catch for region: R(37:16|(1:18)(1:19)|20|316|21|(1:23)(2:25|(1:27)(31:28|31|303|32|34|(4:301|40|(1:42)(1:43)|44)|(10:307|48|(1:50)(1:51)|52|(1:54)(1:55)|56|(1:58)(1:59)|60|(1:62)(1:63)|64)|67|305|68|293|69|299|70|318|71|(4:314|73|(1:75)(1:76)|77)(1:78)|320|79|(1:81)|82|(2:84|(11:86|88|322|98|100|297|101|103|2ef|114|(5:(1:117)(1:118)|119|(1:121)(1:122)|123|124)(19:(1:126)|127|(1:129)|(1:131)|132|(4:134|(1:136)|137|(1:139))(1:140)|141|(1:143)|144|311|(3:146|309|147)(1:148)|291|150|152|(1:157)|158|(1:(1:(2:295|167))(1:165))|169|(2:179|(6:181|(1:183)(1:184)|185|(1:187)|188|189)(5:190|(1:192)|193|(3:195|(1:197)(1:198)|199)(1:200)|(4:207|(3:209|(1:211)(2:213|(1:215)(1:(1:217)(1:218)))|212)(3:219|(1:221)(1:(1:223)(1:(1:225)))|226)|227|228)(12:229|(1:231)(1:232)|233|(3:235|(1:237)(1:238)|239)|240|(1:242)|243|(4:253|(4:256|(1:261)(1:260)|262|(3:264|(1:266)(1:267)|268))|269|(2:(1:279)|280)(3:273|(1:275)(1:276)|277))(3:248|(1:250)(1:251)|252)|281|(1:283)|284|285)))(4:173|(1:175)(1:176)|177|178))))|87|88|322|98|100|297|101|103|2ef))|24|31|303|32|34|(6:36|38|301|40|(0)(0)|44)|(0)|67|305|68|293|69|299|70|318|71|(0)(0)|320|79|(0)|82|(0)|87|88|322|98|100|297|101|103|2ef) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ec, code lost:
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0153, code lost:
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02c3, code lost:
        r0 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02ca, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02ce, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02d2, code lost:
        r4 = false;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02d6, code lost:
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02d7, code lost:
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02e2, code lost:
        r7 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a1 A[Catch: Exception -> 0x02c3, TryCatch #15 {Exception -> 0x02c3, blocks: (B:79:0x0299, B:81:0x02a1, B:82:0x02a9, B:84:0x02b1), top: B:320:0x0299 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b1 A[Catch: Exception -> 0x02c3, TRY_LEAVE, TryCatch #15 {Exception -> 0x02c3, blocks: (B:79:0x0299, B:81:0x02a1, B:82:0x02a9, B:84:0x02b1), top: B:320:0x0299 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x03dd -> B:291:0x03de). Please submit an issue!!! */
    @android.annotation.TargetApi(11)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m863a(java.lang.String r31, int r32, boolean r33, boolean r34, boolean r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m863a(java.lang.String, int, boolean, boolean, boolean):boolean");
    }

    /* renamed from: b */
    public static File m856b(int i) {
        StringBuilder sb;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i2 = 0;
        while (i2 < length) {
            String str = coreProviderAppList[i2];
            File file2 = new File(FileUtil.m255a(f1454c, str, 4, false), getOverSea(f1454c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            if (!file2.exists() || C2673a.m199a(f1454c, file2) != i) {
                file2 = new File(FileUtil.m255a(f1454c, str, 4, false), "x5.tbs.decouple");
                if (!file2.exists() || C2673a.m199a(f1454c, file2) != i) {
                    i2++;
                    file = file2;
                } else {
                    sb = new StringBuilder();
                }
            } else {
                sb = new StringBuilder();
            }
            sb.append("local tbs version fond,path = ");
            sb.append(file2.getAbsolutePath());
            TbsLog.m215i(LOGTAG, sb.toString());
            return file2;
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m855b(android.content.Context r7) {
        /*
            java.lang.String r0 = "ISO8859-1"
            java.lang.String r1 = "UTF-8"
            java.lang.String r2 = com.tencent.smtt.sdk.TbsDownloader.f1453b
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lf
            java.lang.String r7 = com.tencent.smtt.sdk.TbsDownloader.f1453b
            return r7
        Lf:
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L25
            byte[] r6 = r4.getBytes(r1)     // Catch: java.lang.Exception -> L25
            r5.<init>(r6, r0)     // Catch: java.lang.Exception -> L25
            r4 = r5
            goto L26
        L25:
        L26:
            java.lang.String r5 = "1.0"
            if (r4 != 0) goto L2e
        L2a:
            r3.append(r5)
            goto L37
        L2e:
            int r6 = r4.length()
            if (r6 <= 0) goto L2a
            r3.append(r4)
        L37:
            java.lang.String r4 = "; "
            r3.append(r4)
            java.lang.String r5 = r2.getLanguage()
            if (r5 == 0) goto L59
            java.lang.String r5 = r5.toLowerCase()
            r3.append(r5)
            java.lang.String r2 = r2.getCountry()
            if (r2 == 0) goto L5e
            java.lang.String r5 = "-"
            r3.append(r5)
            java.lang.String r2 = r2.toLowerCase()
            goto L5b
        L59:
            java.lang.String r2 = "en"
        L5b:
            r3.append(r2)
        L5e:
            java.lang.String r2 = android.os.Build.VERSION.CODENAME
            java.lang.String r5 = "REL"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L8a
            java.lang.String r7 = com.tencent.smtt.utils.C2717q.m40d(r7)
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Exception -> L77
            byte[] r1 = r7.getBytes(r1)     // Catch: java.lang.Exception -> L77
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L77
            r7 = r2
            goto L78
        L77:
        L78:
            if (r7 != 0) goto L7e
            r3.append(r4)
            goto L8a
        L7e:
            int r0 = r7.length()
            if (r0 <= 0) goto L8a
            r3.append(r4)
            r3.append(r7)
        L8a:
            java.lang.String r7 = android.os.Build.ID
            java.lang.String r0 = ""
            if (r7 != 0) goto L91
            r7 = r0
        L91:
            java.lang.String r1 = "[一-龥]"
            java.lang.String r7 = r7.replaceAll(r1, r0)
            java.lang.String r0 = " Build/"
            if (r7 != 0) goto La4
            r3.append(r0)
            java.lang.String r7 = "00"
        La0:
            r3.append(r7)
            goto Lae
        La4:
            int r1 = r7.length()
            if (r1 <= 0) goto Lae
            r3.append(r0)
            goto La0
        Lae:
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r0 = 0
            r7[r0] = r3
            java.lang.String r0 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1"
            java.lang.String r7 = java.lang.String.format(r0, r7)
            com.tencent.smtt.sdk.TbsDownloader.f1453b = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m855b(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    public static void m854b(JSONArray jSONArray) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int a = C2626p.m563a().m544a(TbsShareManager.getHostCorePathAppDefined());
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= jSONArray.length()) {
                    break;
                } else if (jSONArray.optInt(i) == a) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                TbsLog.m215i(LOGTAG, "addAppDefinedToCoreVersions, version=" + a);
                jSONArray.put(a);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:186:0x0757
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public static boolean m853b(boolean r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1929
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m853b(boolean, boolean, boolean, boolean):boolean");
    }

    /* renamed from: c */
    public static void m851c(int i) {
        int i2;
        int i3;
        String str;
        try {
            TbsLog.m215i(LOGTAG, "sendRequestForOtherStableCore cpuType is " + i + " mJsonDataQuery is " + f1469r + " mJsonDataDownloadUpdate is " + f1470s);
            if (!C2717q.m46b(f1454c)) {
                TbsLog.m215i(LOGTAG, "sendRequestForOtherStableCore isStableCoreForHostEnable is false and return ");
            } else if (i >= 32) {
                if (f1469r == null) {
                    f1469r = f1470s;
                }
                if (f1469r != null) {
                    if (System.currentTimeMillis() - TbsDownloadConfig.getInstance(f1454c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_STABLE_CORE_OTHER_CPU, 0L) < TbsDownloadConfig.getInstance(f1454c).getRetryInterval() * 1000) {
                        TbsLog.m215i(LOGTAG, "sendRequestForOtherStableCore less than and return ");
                        return;
                    }
                    int i4 = -1;
                    if (i == 64) {
                        f1469r.put("REQUEST_64", 1);
                        i4 = 1;
                    } else if (i == 32) {
                        f1469r.remove("REQUEST_64");
                    }
                    f1469r.put("DOWNLOADDECOUPLECORE", 1);
                    if (i == 64) {
                        if (C2624n.m586a(f1454c).m575c("stable_64_tpatch_fail") == 1) {
                            str = "sendRequestForOtherStableCore stable_64_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                            TbsLog.m215i(LOGTAG, str);
                            i2 = 0;
                        }
                        i2 = 1;
                    } else {
                        if (C2624n.m586a(f1454c).m575c("stable_32_tpatch_fail") == 1) {
                            str = "sendRequestForOtherStableCore stable_32_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                            TbsLog.m215i(LOGTAG, str);
                            i2 = 0;
                        }
                        i2 = 1;
                    }
                    f1469r.put("REQUEST_TPATCH", i2);
                    int tbsStableCoreVersion = TbsShareManager.getTbsStableCoreVersion(f1454c, i);
                    f1469r.put("TBSDV", tbsStableCoreVersion);
                    f1469r.put("TBSBACKUPV", tbsStableCoreVersion);
                    if (i2 == 0) {
                        f1469r.put("TBSDV", 0);
                        f1469r.put("TBSBACKUPV", 0);
                    }
                    if (tbsStableCoreVersion > 0) {
                        f1469r.put("FUNCTION", 1);
                        i3 = 1;
                    } else {
                        f1469r.put("FUNCTION", 0);
                        i3 = 0;
                    }
                    f1469r.put("TBSV", 0);
                    String g = C2712n.m80a(f1454c).m74g();
                    TbsLog.m215i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] postUrl=" + g);
                    TbsLog.m215i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] mJsonDataQuery=" + f1469r.toString());
                    f1471t = f1469r;
                    C2717q.m45b(f1454c, "request_download_update_other", (((("requesttpatch=is=" + i2) + "_tbsdv=is=" + tbsStableCoreVersion) + "_tbsbackupv=is=" + tbsStableCoreVersion) + "_request64=is=" + i4) + "_functionUpload=is=" + i3);
                    String a = C2701f.m134a(g, f1469r.toString().getBytes("utf-8"), new C2701f.AbstractC2702a() { // from class: com.tencent.smtt.sdk.TbsDownloader.4
                        @Override // com.tencent.smtt.utils.C2701f.AbstractC2702a
                        /* renamed from: a */
                        public void mo130a(int i5) {
                        }
                    }, false);
                    StringBuilder sb = new StringBuilder();
                    sb.append("[TbsDownloader.sendRequestForOtherStableCore] response=");
                    sb.append(a);
                    TbsLog.m215i(LOGTAG, sb.toString());
                    JSONObject jSONObject = new JSONObject(a);
                    TbsDownloadConfig.getInstance(f1454c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_STABLE_CORE_OTHER_CPU, Long.valueOf(System.currentTimeMillis()));
                    TbsDownloadConfig.getInstance(f1454c).commit();
                    String string = jSONObject.getString("DOWNLOADURL");
                    long j = jSONObject.getLong("TBSAPKFILESIZE");
                    String string2 = jSONObject.getString("PKGMD5");
                    int i5 = jSONObject.getInt("TBSAPKSERVERVERSION");
                    int i6 = jSONObject.getInt("RESPONSECODE");
                    if (C2717q.m46b(f1454c)) {
                        int tbsStableCoreVersion2 = TbsShareManager.getTbsStableCoreVersion(f1454c, i);
                        C2717q.m45b(f1454c, "response_download_update_other", ((((("newcore=is=" + i5) + "_oldcore=is=" + tbsStableCoreVersion2) + "_RESPONSECODE=is=" + i6) + "_DOWNLOADURLEmpty=is=" + TextUtils.isEmpty(string)) + "_TBSAPKSERVERVERSION=is=" + i5) + "_TBSAPKFILESIZE=is=" + j);
                        if (tbsStableCoreVersion2 < i5) {
                            if (m869a(i5, tbsStableCoreVersion2, i)) {
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f1454c);
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, Integer.valueOf(i));
                                tbsDownloadConfig.commit();
                                TbsLog.m215i(LOGTAG, "sendRequestForOtherStableCore stable core " + i5 + " copy from old backup and return ");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("oldcore=is=");
                                sb2.append(tbsStableCoreVersion2);
                                C2717q.m45b(f1454c, "copy_other_cpu_core_ok", sb2.toString() + "_newcore=is=" + i5);
                                return;
                            }
                            TbsDownloadConfig tbsDownloadConfig2 = TbsDownloadConfig.getInstance(f1454c);
                            tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                            tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j));
                            tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, Integer.valueOf(i));
                            Map<String, Object> map = tbsDownloadConfig2.mSyncMap;
                            if (string2 == null) {
                                string2 = "";
                            }
                            map.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, string2);
                            tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 1);
                            tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i5));
                            tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i6));
                            tbsDownloadConfig2.commit();
                            TbsLog.m213i(LOGTAG, "sendRequestForOtherStableCore downloadUrl is " + string, true);
                            if (!TextUtils.isEmpty(string)) {
                                f1458g.m611b(false, true);
                            }
                        }
                    }
                    m847d(i);
                }
            }
        } catch (Throwable th) {
            String str2 = "stack is " + Log.getStackTraceString(th);
        }
    }

    @TargetApi(11)
    /* renamed from: c */
    public static void m850c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        C2622m.m602e(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    /* renamed from: c */
    public static void m849c(JSONArray jSONArray) {
        String[] f;
        StringBuilder sb;
        String str;
        boolean z;
        if (!TbsPVConfig.getInstance(f1454c).isDisableHostBackupCore()) {
            for (String str2 : m844f()) {
                int backupCoreVersion = TbsShareManager.getBackupCoreVersion(f1454c, str2);
                boolean z2 = true;
                if (backupCoreVersion > 0) {
                    Context packageContext = TbsShareManager.getPackageContext(f1454c, str2, false);
                    if (packageContext != null && !C2626p.m563a().m513g(packageContext)) {
                        sb = new StringBuilder();
                        str = "addBackupVersionToJsonData,host check failed,packageName = ";
                        sb.append(str);
                        sb.append(str2);
                        TbsLog.m218e(LOGTAG, sb.toString());
                    } else if (m867a(f1454c, backupCoreVersion)) {
                        TbsLog.m215i(LOGTAG, "add addBackupVersionToJsonData,version+" + backupCoreVersion + " is in black list");
                    } else {
                        int i = 0;
                        while (true) {
                            if (i >= jSONArray.length()) {
                                z = false;
                                break;
                            } else if (jSONArray.optInt(i) == backupCoreVersion) {
                                z = true;
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (!z) {
                            TbsLog.m215i(LOGTAG, "addBackupVersionToJsonData,pkg=" + str2 + ";version=" + backupCoreVersion);
                            jSONArray.put(backupCoreVersion);
                        }
                    }
                }
                int backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(f1454c, str2);
                if (backupDecoupleCoreVersion > 0) {
                    Context packageContext2 = TbsShareManager.getPackageContext(f1454c, str2, false);
                    if (packageContext2 == null || C2626p.m563a().m513g(packageContext2)) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= jSONArray.length()) {
                                z2 = false;
                                break;
                            } else if (jSONArray.optInt(i2) == backupDecoupleCoreVersion) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (!z2) {
                            TbsLog.m215i(LOGTAG, "addBackupVersionToJsonDataByDecouple,pkg=" + str2 + ";version=" + backupDecoupleCoreVersion);
                            jSONArray.put(backupDecoupleCoreVersion);
                        }
                    } else {
                        sb = new StringBuilder();
                        str = "host check failed,packageName = ";
                        sb.append(str);
                        sb.append(str2);
                        TbsLog.m218e(LOGTAG, sb.toString());
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static boolean m852c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(f1454c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: d */
    public static synchronized void m848d() {
        synchronized (TbsDownloader.class) {
            if (f1459h == null) {
                f1459h = HandlerThreadC2625o.m570a();
                try {
                    f1458g = new C2622m(f1454c);
                    f1455d = new Handler(f1459h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            FileLock fileLock;
                            String str;
                            int i = message.what;
                            boolean z = true;
                            if (i != 108) {
                                if (i != 109) {
                                    switch (i) {
                                        case 100:
                                            boolean z2 = message.arg1 == 1;
                                            boolean b = TbsDownloader.m853b(true, false, false, message.arg2 == 1);
                                            Object obj = message.obj;
                                            if (obj != null && (obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.m215i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b);
                                                String str2 = (TbsDownloader.f1454c == null || TbsDownloader.f1454c.getApplicationContext() == null || TbsDownloader.f1454c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.f1454c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b && !z2) {
                                                    if (TbsConfig.APP_WX.equals(str2) || TbsConfig.APP_QQ.equals(str2)) {
                                                        TbsLog.m215i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b, TbsDownloadConfig.getInstance(TbsDownloader.f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.f1454c) && b) {
                                                TbsDownloader.startDownload(TbsDownloader.f1454c);
                                                return;
                                            }
                                            return;
                                        case 101:
                                            break;
                                        case 102:
                                            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a = TbsShareManager.isThirdPartyApp(TbsDownloader.f1454c) ? TbsShareManager.m793a(TbsDownloader.f1454c, false) : C2626p.m563a().m501n(TbsDownloader.f1454c);
                                            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a);
                                            TbsDownloader.f1458g.m633a(a);
                                            TbsLogReport.getInstance(TbsDownloader.f1454c).dailyReport();
                                            return;
                                        case 103:
                                            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                            if (message.arg1 == 0) {
                                                C2626p.m563a().m550a((Context) message.obj, true);
                                                return;
                                            } else {
                                                C2626p.m563a().m550a((Context) message.obj, false);
                                                return;
                                            }
                                        case 104:
                                            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                            TbsLogReport.getInstance(TbsDownloader.f1454c).reportTbsLog();
                                            return;
                                        default:
                                            return;
                                    }
                                } else if (TbsDownloader.f1458g != null) {
                                    TbsDownloader.f1458g.m600f();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            if (Apn.getApnType(TbsDownloader.f1454c) == 3 || QbSdk.getDownloadWithoutWifi()) {
                                FileOutputStream fileOutputStream = null;
                                FileLock fileLock2 = null;
                                if (!TbsShareManager.isThirdPartyApp(TbsDownloader.f1454c)) {
                                    FileOutputStream b2 = FileUtil.m236b(TbsDownloader.f1454c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (b2 != null) {
                                        fileLock2 = FileUtil.m257a(TbsDownloader.f1454c, b2);
                                        if (fileLock2 == null) {
                                            QbSdk.f1347n.onDownloadFinish(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING);
                                            TbsLog.m215i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                                            TbsDownloadConfig.getInstance(TbsDownloader.f1454c).setDownloadInterruptCode(-203);
                                            str = "MSG_START_DOWNLOAD_DECOUPLECORE return #1";
                                        }
                                        fileLock = fileLock2;
                                        fileOutputStream = b2;
                                    } else {
                                        if (FileUtil.m259a(TbsDownloader.f1454c)) {
                                            TbsDownloadConfig.getInstance(TbsDownloader.f1454c).setDownloadInterruptCode(-204);
                                            str = "MSG_START_DOWNLOAD_DECOUPLECORE return #2";
                                        }
                                        fileLock = fileLock2;
                                        fileOutputStream = b2;
                                    }
                                } else {
                                    fileLock = null;
                                }
                                boolean z3 = message.arg1 == 1;
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.f1454c);
                                boolean b3 = TbsDownloader.m853b(false, z3, 108 == message.what, true);
                                StringBuilder sb = new StringBuilder();
                                sb.append("needStartDownload is ");
                                sb.append(b3);
                                sb.append(" forDecoupleCore is ");
                                sb.append(108 == message.what);
                                TbsLog.m215i(TbsDownloader.LOGTAG, sb.toString());
                                TbsLog.m215i(TbsDownloader.LOGTAG, "idownloadConfig.mPreferences.getBoolean(TbsConfigKey.KEY_NEEDDOWNLOAD, false) is " + tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false));
                                if (b3) {
                                    if (z3 && C2626p.m563a().m540b(TbsDownloader.f1454c, TbsDownloadConfig.getInstance(TbsDownloader.f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        TbsLog.m215i(TbsDownloader.LOGTAG, "in needStartDownload true #1");
                                        QbSdk.f1347n.onDownloadFinish(122);
                                        tbsDownloadConfig.setDownloadInterruptCode(-213);
                                    } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f1454c).setDownloadInterruptCode(-215);
                                        if (108 == message.what) {
                                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
                                            tbsDownloadConfig.commit();
                                        }
                                        C2622m mVar = TbsDownloader.f1458g;
                                        if (108 != message.what) {
                                            z = false;
                                        }
                                        mVar.m611b(z3, z);
                                    }
                                    TbsLog.m215i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                    FileUtil.m239a(fileLock, fileOutputStream);
                                    return;
                                }
                                QbSdk.f1347n.onDownloadFinish(110);
                                TbsLog.m215i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                FileUtil.m239a(fileLock, fileOutputStream);
                                return;
                            }
                            str = "not wifi,no need send request";
                            TbsLog.m215i(TbsDownloader.LOGTAG, str);
                        }
                    };
                } catch (Exception unused) {
                    f1460i = true;
                    TbsLog.m218e(LOGTAG, "TbsApkDownloader init has Exception");
                }
            }
        }
    }

    /* renamed from: d */
    public static void m847d(int i) {
        JSONObject jSONObject = f1471t;
        if (jSONObject != null) {
            try {
                jSONObject.put("FUNCTION", 2);
                String g = C2712n.m80a(f1454c).m74g();
                TbsLog.m215i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] postUrl=" + g);
                TbsLog.m215i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] mJsonDataQueryReset=" + f1471t.toString());
                String a = C2701f.m134a(g, f1471t.toString().getBytes("utf-8"), new C2701f.AbstractC2702a() { // from class: com.tencent.smtt.sdk.TbsDownloader.5
                    @Override // com.tencent.smtt.utils.C2701f.AbstractC2702a
                    /* renamed from: a */
                    public void mo130a(int i2) {
                    }
                }, false);
                TbsLog.m215i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] response=" + a);
                if (new JSONObject(a).getInt("RESETDECOUPLECORE") == 1) {
                    Context packageContext = TbsShareManager.getPackageContext(f1454c, TbsConfig.APP_WX, false);
                    File file = packageContext == null ? new File(FileUtil.m255a(f1454c, TbsConfig.APP_WX, 4, true)) : new File(FileUtil.m258a(packageContext, 4));
                    TbsLog.m213i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] resetDecoupleCore mFilePathStable is " + file.getAbsolutePath(), true);
                    File[] listFiles = file.listFiles();
                    Pattern compile = Pattern.compile(C2673a.m194a(false, i));
                    for (File file2 : listFiles) {
                        if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                            TbsLog.m213i(LOGTAG, "resetOtherCpuStableCore file is " + file2.getAbsolutePath(), true);
                            file2.delete();
                        }
                    }
                    File file3 = new File(file, getBackupFileName(false, i));
                    TbsLog.m213i(LOGTAG, "resetOtherCpuStableCore file is " + file3.getAbsolutePath(), true);
                    file3.delete();
                }
            } catch (Throwable th) {
                String str = "stack is " + Log.getStackTraceString(th);
            }
        }
    }

    /* renamed from: d */
    public static void m846d(JSONArray jSONArray) {
        String[] f;
        boolean z;
        for (String str : m844f()) {
            int stableCoreVersion = TbsShareManager.getStableCoreVersion(f1454c, str);
            if (stableCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(f1454c, str, false);
                if (packageContext == null || C2626p.m563a().m513g(packageContext)) {
                    int i = 0;
                    while (true) {
                        if (i >= jSONArray.length()) {
                            z = false;
                            break;
                        } else if (jSONArray.optInt(i) == stableCoreVersion) {
                            z = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (!z) {
                        TbsLog.m215i(LOGTAG, "addStableVersionToJsonData,pkg=" + str + ";version=" + stableCoreVersion);
                        jSONArray.put(stableCoreVersion);
                    }
                } else {
                    TbsLog.m218e(LOGTAG, "addStableVersionToJsonData,host check failed,packageName = " + str);
                }
            }
        }
    }

    /* renamed from: e */
    public static boolean m845e() {
        try {
            return TbsDownloadConfig.getInstance(f1454c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(m843g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static String[] m844f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{f1454c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = f1454c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.m785f(f1454c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[length + 1];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    /* renamed from: g */
    public static JSONArray m843g() {
        if (!TbsShareManager.isThirdPartyApp(f1454c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        m862a(jSONArray);
        TbsLog.m215i(LOGTAG, "getHostCoreVersions addCoreVersionToJsonData is " + jSONArray.toString());
        m849c(jSONArray);
        TbsLog.m215i(LOGTAG, "getHostCoreVersions addBackupVersionToJsonData is " + jSONArray.toString());
        m854b(jSONArray);
        TbsLog.m215i(LOGTAG, "getHostCoreVersions addAppDefinedToCoreVersions is " + jSONArray.toString());
        m846d(jSONArray);
        TbsLog.m215i(LOGTAG, "getHostCoreVersions addStableVersionToJsonData is " + jSONArray.toString());
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return getBackupFileName(z, 0);
    }

    public static String getBackupFileName(boolean z, int i) {
        boolean b = i == 64 ? true : i == 32 ? false : C2674b.m182b();
        return z ? b ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : b ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return C2626p.m563a().m508i(f1454c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return C2626p.m563a().m508i(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!f1463l) {
                f1463l = true;
                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    f1462k = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                    TbsLog.m215i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + f1462k);
                }
                TbsLog.m215i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + f1462k);
            }
            z = f1462k;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return f1472u;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return f1459h;
    }

    /* renamed from: h */
    public static boolean m842h() {
        int i;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f1454c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.m213i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.m213i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i = -116;
        } else if (!FileUtil.m238b(f1454c)) {
            TbsLog.m213i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i = -117;
        } else {
            if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                long j = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                TbsLog.m215i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j);
                if (j >= tbsDownloadConfig.getDownloadMaxflow()) {
                    TbsLog.m213i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i = -120;
                }
            }
            return true;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i);
        return false;
    }

    public static boolean isDownloadForeground() {
        C2622m mVar = f1458g;
        return mVar != null && mVar.m606d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.m215i(LOGTAG, "[TbsDownloader.isDownloading] is " + f1452a);
            z = f1452a;
        }
        return z;
    }

    public static boolean needDownload(Context context, boolean z) {
        return needDownload(context, z, false, true, null);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, TbsDownloaderCallback tbsDownloaderCallback) {
        return needDownload(context, z, z2, true, tbsDownloaderCallback);
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, boolean z3, TbsDownloaderCallback tbsDownloaderCallback) {
        boolean z4;
        boolean z5;
        int i;
        C2717q.m45b(context, "need_download", "");
        C2717q.m49a(context, "need_download", "");
        f1454c = context.getApplicationContext();
        C2717q.m48a("1");
        TbsLog.initIfNeed(context);
        TbsLog.m215i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        TbsDownloadUpload.clear();
        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
        tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 140);
        tbsDownloadUpload.commit();
        C2626p.m563a().m533b(context, C2608g.f1699a == 0);
        int b = C2626p.m563a().m541b(context);
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + b);
        if (b != 0) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.f1489a = 129;
            tbsLogInfo.setFailDetail("code=2" + b);
            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
        }
        if (b < 0) {
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + b);
            return false;
        }
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        if (C2626p.f1769b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#1,return false");
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1));
            tbsDownloadUpload.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        Context applicationContext = context.getApplicationContext();
        f1454c = applicationContext;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(applicationContext);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        if (!m866a(f1454c, z)) {
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#2,return false");
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 141);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 172);
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        m848d();
        if (f1460i) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#3,return false");
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 142);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3));
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a = m865a(f1454c, z2, false);
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a);
        if (a) {
            m860a(z2, tbsDownloaderCallback, z3);
            tbsDownloadConfig.setDownloadInterruptCode(-114);
        } else {
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 143);
            tbsDownloadUpload.commit();
        }
        f1455d.removeMessages(102);
        Message.obtain(f1455d, 102).sendToTarget();
        if (QbSdk.f1336c || !TbsShareManager.isThirdPartyApp(context)) {
            z4 = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + z4);
            z5 = (z4 || TbsShareManager.isThirdPartyApp(context)) ? tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z5 = false;
            z4 = false;
        }
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z5 + ",hasNeedDownloadKey=" + z4);
        if (!z5) {
            int n = C2626p.m563a().m501n(f1454c);
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + n + ",needSendRequest=" + a);
            if (a || n <= 0) {
                f1455d.removeMessages(103);
                ((n > 0 || a) ? Message.obtain(f1455d, 103, 1, 0, f1454c) : Message.obtain(f1455d, 103, 0, 0, f1454c)).sendToTarget();
                i = -121;
            } else {
                i = -119;
            }
            tbsDownloadConfig.setDownloadInterruptCode(i);
        } else if (!m842h()) {
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z5 = false;
        } else {
            tbsDownloadConfig.setDownloadInterruptCode(-118);
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload]#6");
        }
        if (!a && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z5);
        tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z5 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 174));
        tbsDownloadUpload.commit();
        return z5;
    }

    public static boolean needDownloadDecoupleCore() {
        int i;
        if (TbsShareManager.isThirdPartyApp(f1454c) || m868a(f1454c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(f1454c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(f1454c).getRetryInterval() * 1000 && (i = TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i != C2626p.m563a().m508i(f1454c) && TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        f1454c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        boolean z2 = false;
        if (!m866a(f1454c, z)) {
            return false;
        }
        int n = C2626p.m563a().m501n(context);
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + n);
        if (n > 0) {
            return false;
        }
        if (m865a(f1454c, false, true)) {
            return true;
        }
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f1454c);
        boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z3);
        if (z3 && m842h()) {
            z2 = true;
        }
        TbsLog.m215i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z2);
        return z2;
    }

    public static void pauseDownload() {
        TbsLog.m215i(LOGTAG, "called pauseDownload,downloader=" + f1458g);
        C2622m mVar = f1458g;
        if (mVar != null) {
            mVar.m603e();
        }
    }

    public static void resumeDownload() {
        TbsLog.m215i(LOGTAG, "called resumeDownload,downloader=" + f1458g);
        Handler handler = f1455d;
        if (handler != null) {
            handler.removeMessages(109);
            f1455d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            f1454c = context.getApplicationContext();
        }
    }

    public static void setRetryIntervalInSeconds(Context context, long j) {
        if (context != null) {
            if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
                f1472u = j;
            }
            TbsLog.m215i(LOGTAG, "mRetryIntervalInSeconds is " + f1472u);
        }
    }

    public static boolean startDecoupleCoreIfNeeded() {
        if (!C2717q.m46b(f1454c)) {
            TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded isStableCoreForHostEnable is false and return ");
            return false;
        }
        boolean startDecoupleCoreIfNeededImpl = startDecoupleCoreIfNeededImpl();
        TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded startDecoupleCoreIfNeededImpl return is " + startDecoupleCoreIfNeededImpl);
        if (!startDecoupleCoreIfNeededImpl && C2717q.m46b(f1454c)) {
            int i = TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
            TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded cpuTypeForOtherStableCore is " + i);
            int i2 = 64;
            if (i == 0) {
                if (C2674b.m182b()) {
                    i2 = 32;
                }
                m851c(i2);
            } else if (i == 32 || i == 64) {
                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f1454c);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, "");
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, "");
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                tbsDownloadConfig.commit();
            }
        }
        return startDecoupleCoreIfNeededImpl;
    }

    public static boolean startDecoupleCoreIfNeededImpl() {
        String str;
        TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(f1454c)) {
            return false;
        }
        TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        C2622m.m627a(f1454c);
        C2622m.m613b(f1454c);
        if (m868a(f1454c) || f1455d == null) {
            return false;
        }
        TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        if (System.currentTimeMillis() - TbsDownloadConfig.getInstance(f1454c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) < TbsDownloadConfig.getInstance(f1454c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i = TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        int tbsStableCoreVersion = C2717q.m46b(f1454c) ? TbsShareManager.getTbsStableCoreVersion(f1454c, 0) : C2626p.m563a().m508i(f1454c);
        TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded coreVersionForThirdApp is " + tbsStableCoreVersion + " deCoupleCoreVersion is " + i);
        if (i <= 0 || i == tbsStableCoreVersion) {
            str = "startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + tbsStableCoreVersion;
        } else if (m869a(i, tbsStableCoreVersion, 0)) {
            TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f1454c);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
            tbsDownloadConfig.commit();
            TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeededImpl stable core " + i + " copy from old backup and return ");
            StringBuilder sb = new StringBuilder();
            sb.append("oldcore=is=");
            sb.append(tbsStableCoreVersion);
            C2717q.m45b(f1454c, "copy_my_cpu_core_ok", sb.toString() + "_newcore=is=" + i);
            return false;
        } else if (TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i || TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
            TbsLog.m215i(LOGTAG, "startDecoupleCoreIfNeeded #4");
            f1452a = true;
            f1455d.removeMessages(108);
            Message obtain = Message.obtain(f1455d, 108, QbSdk.f1347n);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(f1454c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
            return true;
        } else {
            str = "startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is " + TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + " deCoupleCoreVersion is " + i + " KEY_TBS_DOWNLOAD_V_TYPE is " + TbsDownloadConfig.getInstance(f1454c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        TbsLog.m215i(LOGTAG, str);
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsLog.initIfNeed(context);
            TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 160);
            tbsDownloadUpload.commit();
            TbsLog.m215i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + f1454c);
            if (C2626p.f1769b) {
                tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 161);
                tbsDownloadUpload.commit();
                return;
            }
            int i = 0;
            C2626p.m563a().m533b(context, C2608g.f1699a == 0);
            int b = C2626p.m563a().m541b(context);
            TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + b);
            if (b != 0) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                tbsLogInfo.f1489a = 129;
                tbsLogInfo.setFailDetail("code=2" + b);
                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
            }
            if (b < 0) {
                TbsLog.m215i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + b);
                return;
            }
            f1452a = true;
            Context applicationContext = context.getApplicationContext();
            f1454c = applicationContext;
            TbsDownloadConfig.getInstance(applicationContext).setDownloadInterruptCode(-200);
            if (Build.VERSION.SDK_INT < 8) {
                QbSdk.f1347n.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(f1454c).setDownloadInterruptCode(-201);
                tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_3));
                tbsDownloadUpload.commit();
                return;
            }
            m848d();
            if (f1460i) {
                QbSdk.f1347n.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(f1454c).setDownloadInterruptCode(-202);
                tbsDownloadUpload.f1444a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 163);
                tbsDownloadUpload.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            f1455d.removeMessages(101);
            f1455d.removeMessages(100);
            Message obtain = Message.obtain(f1455d, 101, QbSdk.f1347n);
            if (z) {
                i = 1;
            }
            obtain.arg1 = i;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (!f1460i) {
            TbsLog.m215i(LOGTAG, "[TbsDownloader.stopDownload]");
            C2622m mVar = f1458g;
            if (mVar != null) {
                mVar.m615b();
            }
            Handler handler = f1455d;
            if (handler != null) {
                handler.removeMessages(100);
                f1455d.removeMessages(101);
                f1455d.removeMessages(108);
            }
        }
    }
}
