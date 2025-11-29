package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.e;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import com.tencent.smtt.utils.f;
import com.tencent.smtt.utils.g;
import com.tencent.smtt.utils.m;
import com.youdao.sdk.app.other.t;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
    static boolean a;
    private static String b;
    private static Context c;
    private static Handler d;
    private static String e;
    private static Object f = new byte[0];
    private static l g;
    private static HandlerThread h;
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = false;
    private static long l = -1;

    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    protected static File a(int i2) {
        String str;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            String str2 = coreProviderAppList[i3];
            if (!str2.equals(c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.a(c, str2, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                if (!file.exists()) {
                    str = "can not find local backup core file";
                } else if (a.a(c, file) == i2) {
                    TbsLog.i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                    break;
                } else {
                    str = "version is not match";
                }
                TbsLog.i(LOGTAG, str);
            }
            i3++;
        }
        return file;
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    private static JSONArray a(boolean z) {
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (String str : coreProviderAppList) {
            File file = z ? new File(FileUtil.a(c, str, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false)) : new File(FileUtil.a(c, str, 4, false), "x5.tbs.decouple");
            if (file.exists()) {
                long a2 = (long) a.a(c, file);
                if (a2 > 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (((long) jSONArray.optInt(i2)) == a2) {
                            z2 = true;
                            break;
                        } else {
                            i2++;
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

    private static JSONObject a(boolean z, boolean z2, boolean z3) {
        int i2;
        int i3;
        int i4;
        int i5;
        TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData]isQuery: " + z + " forDecoupleCore is " + z3);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(c);
        String b2 = b(c);
        String g2 = b.g(c);
        String f2 = b.f(c);
        String i6 = b.i(c);
        String id = TimeZone.getDefault().getID();
        String str = id != null ? id : "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) c.getSystemService("phone");
            if (telephonyManager != null) {
                id = telephonyManager.getSimCountryIso();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (id == null) {
            id = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z4 = false;
            if (m.a(c).c("tpatch_num") < 5) {
                jSONObject.put("REQUEST_TPATCH", 1);
            } else {
                jSONObject.put("REQUEST_TPATCH", 0);
            }
            jSONObject.put("TIMEZONEID", str);
            jSONObject.put("COUNTRYISO", id);
            if (b.d()) {
                i2 = 1;
                jSONObject.put("REQUEST_64", 1);
            } else {
                i2 = 1;
            }
            jSONObject.put("PROTOCOLVERSION", i2);
            if (TbsShareManager.isThirdPartyApp(c)) {
                i3 = QbSdk.c ? TbsShareManager.a(c, false) : TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            } else {
                i3 = z3 ? o.a().i(c) : o.a().m(c);
                if (i3 == 0 && o.a().l(c)) {
                    i3 = -1;
                    if (TbsConfig.APP_QQ.equals(c.getApplicationInfo().packageName)) {
                        TbsDownloadUpload.clear();
                        TbsDownloadUpload instance2 = TbsDownloadUpload.getInstance(c);
                        instance2.a.put(TbsDownloadUpload.TbsUploadKey.KEY_LOCAL_CORE_VERSION, -1);
                        instance2.commit();
                        TbsPVConfig.releaseInstance();
                        if (TbsPVConfig.getInstance(c).getLocalCoreVersionMoreTimes() == 1) {
                            i3 = o.a().i(c);
                        }
                    }
                }
                TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData] tbsLocalVersion=" + i3 + " isDownloadForeground=" + z2);
                if (z2 && !o.a().l(c)) {
                    i3 = 0;
                }
            }
            if (z) {
                jSONObject.put("FUNCTION", 2);
            } else {
                jSONObject.put("FUNCTION", i3 == 0 ? 0 : 1);
            }
            if (TbsShareManager.isThirdPartyApp(c)) {
                JSONArray g3 = g();
                jSONObject.put("TBSVLARR", g3);
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, g3.toString());
                instance.commit();
                if (QbSdk.c) {
                    jSONObject.put("THIRDREQ", 1);
                }
            } else {
                JSONArray a2 = a(z3);
                if (Apn.getApnType(c) != 3 && a2.length() != 0 && i3 == 0 && z) {
                    jSONObject.put("TBSBACKUPARR", a2);
                }
            }
            jSONObject.put("APPN", c.getPackageName());
            jSONObject.put("APPVN", a(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
            jSONObject.put("APPVC", instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
            jSONObject.put("APPMETA", a(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
            jSONObject.put("TBSSDKV", 43967);
            jSONObject.put("TBSV", i3);
            jSONObject.put("DOWNLOADDECOUPLECORE", z3 ? 1 : 0);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(z3 ? 1 : 0));
            instance.commit();
            if (i3 != 0) {
                jSONObject.put("TBSBACKUPV", g.c(z3));
            }
            jSONObject.put("CPU", e);
            jSONObject.put("UA", b2);
            jSONObject.put("IMSI", a(g2));
            jSONObject.put("IMEI", a(f2));
            jSONObject.put("ANDROID_ID", a(i6));
            jSONObject.put("GUID", b.e(c));
            if (!TbsShareManager.isThirdPartyApp(c)) {
                if (i3 != 0) {
                    jSONObject.put("STATUS", QbSdk.a(c, i3) ? 0 : 1);
                } else {
                    jSONObject.put("STATUS", 0);
                }
                jSONObject.put("TBSDV", o.a().h(c));
            }
            boolean z5 = TbsDownloadConfig.getInstance(c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
            Object a3 = QbSdk.a(c, "can_unlzma", (Bundle) null);
            if ((a3 == null || !(a3 instanceof Boolean)) ? false : ((Boolean) a3).booleanValue()) {
                i4 = 1;
                z4 = !z5;
            } else {
                i4 = 1;
            }
            if (z4) {
                jSONObject.put("REQUEST_LZMA", i4);
            }
            if (getOverSea(c)) {
                i5 = 1;
                jSONObject.put("OVERSEA", 1);
            } else {
                i5 = 1;
            }
            if (z2) {
                jSONObject.put("DOWNLOAD_FOREGROUND", i5);
            }
        } catch (Exception unused) {
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
        return jSONObject;
    }

    private static void a(JSONArray jSONArray) {
        boolean z;
        String[] f2 = f();
        int length = f2.length;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= length) {
                break;
            }
            String str = f2[i2];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(c, str);
            if (sharedTbsCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(c, str, true);
                if (packageContext != null && !o.a().f(packageContext)) {
                    TbsLog.e(LOGTAG, "host check failed,packageName = " + str);
                } else if (a(c, sharedTbsCoreVersion)) {
                    TbsLog.i(LOGTAG, "add CoreVersionToJsonData,version+" + sharedTbsCoreVersion + " is in black list");
                } else {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (jSONArray.optInt(i3) == sharedTbsCoreVersion) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (!z2) {
                        jSONArray.put(sharedTbsCoreVersion);
                    }
                }
            }
            i2++;
        }
        String[] f3 = f();
        for (String str2 : f3) {
            int coreShareDecoupleCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(c, str2);
            if (coreShareDecoupleCoreVersion > 0) {
                Context packageContext2 = TbsShareManager.getPackageContext(c, str2, true);
                if (packageContext2 == null || o.a().f(packageContext2)) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= jSONArray.length()) {
                            z = false;
                            break;
                        } else if (jSONArray.optInt(i4) == coreShareDecoupleCoreVersion) {
                            z = true;
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        jSONArray.put(coreShareDecoupleCoreVersion);
                    }
                } else {
                    TbsLog.e(LOGTAG, "host check failed,packageName = " + str2);
                }
            }
        }
    }

    private static void a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.i(LOGTAG, "[TbsDownloader.queryConfig]");
        d.removeMessages(100);
        Message obtain = Message.obtain(d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    static boolean a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    static boolean a(Context context, int i2) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i2 > 0 && i2 < 45114;
    }

    private static boolean a(Context context, boolean z) {
        int i2;
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i2 = -102;
        } else if (!QbSdk.c && TbsShareManager.isThirdPartyApp(c) && !c()) {
            return false;
        } else {
            if (!instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !TbsConfig.APP_WX.equals(context.getApplicationInfo().packageName)) {
                    TbsLog.i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                instance.commit();
                j = z;
                TbsLog.i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || Build.VERSION.SDK_INT == 16 || Build.VERSION.SDK_INT == 17 || Build.VERSION.SDK_INT == 18) {
                Matcher matcher = null;
                e = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                if (TextUtils.isEmpty(e)) {
                    return true;
                }
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(e);
                } catch (Exception unused) {
                }
                if (matcher == null || !matcher.find()) {
                    return true;
                }
                TbsLog.e(LOGTAG, "can not support x86 devices!!");
                i2 = -104;
            } else {
                TbsLog.i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i2 = -103;
            }
        }
        instance.setDownloadInterruptCode(i2);
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0187, code lost:
        if (r9.equals(r6) != false) goto L_0x01f3;
     */
    private static boolean a(Context context, boolean z, boolean z2) {
        boolean z3;
        String str;
        boolean z4;
        final TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
        e.a().a(1000, new e.a() {
            /* class com.tencent.smtt.sdk.TbsDownloader.AnonymousClass1 */

            @Override // com.tencent.smtt.sdk.e.a
            public void a(String str) {
                Log.e("TBSEmergency", "Execute command [1000](" + str + "), force tbs downloader request");
                SharedPreferences.Editor edit = instance.mPreferences.edit();
                edit.putLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0);
                edit.apply();
                edit.commit();
            }
        });
        if (!z) {
            String string = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            int i2 = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0);
            String string2 = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null);
            String c2 = b.c(c);
            int d2 = b.d(c);
            String a2 = b.a(c, TBS_METADATA);
            TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] appVersionName=" + c2 + " oldAppVersionName=" + string + " appVersionCode=" + d2 + " oldAppVersionCode=" + i2 + " appMetadata=" + a2 + " oldAppVersionMetadata=" + string2);
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0);
            StringBuilder sb = new StringBuilder();
            sb.append("[TbsDownloader.needSendQueryRequest] timeLastCheck=");
            sb.append(j2);
            sb.append(" timeNow=");
            sb.append(currentTimeMillis);
            TbsLog.i(LOGTAG, sb.toString());
            if (z2) {
                boolean contains = instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK);
                TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] hasLaskCheckKey=" + contains);
                if (contains && j2 == 0) {
                    j2 = currentTimeMillis;
                }
            }
            long j3 = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, 0);
            long j4 = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0);
            long retryInterval = instance.getRetryInterval();
            TbsLog.i(LOGTAG, "retryInterval = " + retryInterval + " s");
            TbsPVConfig.releaseInstance();
            int emergentCoreVersion = TbsPVConfig.getInstance(c).getEmergentCoreVersion();
            int i3 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            long j5 = currentTimeMillis - j2;
            long j6 = retryInterval * 1000;
            if (j5 <= j6 && ((emergentCoreVersion <= o.a().i(c) || emergentCoreVersion <= i3) && (!TbsShareManager.isThirdPartyApp(c) || j3 <= 0 || currentTimeMillis - j3 <= j6 || j4 >= 11))) {
                if (!TbsShareManager.isThirdPartyApp(c) || TbsShareManager.findCoreForThirdPartyApp(c) != 0 || e()) {
                    if (c2 == null || d2 == 0 || a2 == null) {
                        if (TbsShareManager.isThirdPartyApp(c)) {
                            str = "timeNow - timeLastCheck is " + j5 + " TbsShareManager.findCoreForThirdPartyApp(sAppContext) is " + TbsShareManager.findCoreForThirdPartyApp(c) + " sendRequestWithSameHostCoreVersion() is " + e() + " appVersionName is " + c2 + " appVersionCode is " + d2 + " appMetadata is " + a2 + " oldAppVersionName is " + string + " oldAppVersionCode is " + i2 + " oldAppVersionMetadata is " + string2;
                            z4 = false;
                            z3 = z4;
                        }
                    } else if (c2.equals(string)) {
                        if (d2 == i2) {
                        }
                    }
                    str = null;
                    z4 = false;
                    z3 = z4;
                } else {
                    o.a().d(c);
                }
            }
            str = null;
            z4 = true;
            z3 = z4;
        } else {
            str = null;
            z3 = true;
        }
        if (!z3 && TbsShareManager.isThirdPartyApp(c)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
            tbsLogInfo.setErrorCode(-119);
            tbsLogInfo.setFailDetail(str);
            TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
        }
        return z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0346, code lost:
        if (r0 > 0) goto L_0x034c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x0797  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0211 A[Catch:{ Exception -> 0x026c }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x022a A[Catch:{ Exception -> 0x027e }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x023a A[Catch:{ Exception -> 0x027e }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0248  */
    @TargetApi(11)
    private static boolean a(String str, int i2, boolean z, boolean z2, boolean z3) throws Exception {
        int i3;
        int i4;
        String str2;
        String str3;
        int i5;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        boolean z6;
        String str4;
        int i8;
        int i9;
        int i10;
        int i11;
        long j2;
        long j3;
        int i12;
        int i13;
        boolean z7;
        int i14;
        Integer num;
        boolean z8;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        String str5;
        String str6;
        TbsLogReport.EventType eventType2;
        TbsLogReport tbsLogReport2;
        StringBuilder sb;
        Map<String, Object> map;
        int i15;
        boolean z9;
        int i16;
        boolean z10;
        String str7;
        String str8;
        Throwable th;
        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] response=" + str + "isNeedInstall=" + z3);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(c);
        if (TextUtils.isEmpty(str)) {
            instance.setDownloadInterruptCode(z ? -108 : -208);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #1,response is empty...");
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        int i17 = jSONObject.getInt("RET");
        if (i17 != 0) {
            instance.setDownloadInterruptCode(z ? -109 : -209);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #2,returnCode=" + i17);
            return false;
        }
        int i18 = jSONObject.getInt("RESPONSECODE");
        String string = jSONObject.getString("DOWNLOADURL");
        String optString = jSONObject.optString("URLLIST", "");
        int i19 = jSONObject.getInt("TBSAPKSERVERVERSION");
        int i20 = jSONObject.getInt("DOWNLOADMAXFLOW");
        int i21 = jSONObject.getInt("DOWNLOAD_MIN_FREE_SPACE");
        int i22 = jSONObject.getInt("DOWNLOAD_SUCCESS_MAX_RETRYTIMES");
        int i23 = jSONObject.getInt("DOWNLOAD_FAILED_MAX_RETRYTIMES");
        long j4 = jSONObject.getLong("DOWNLOAD_SINGLE_TIMEOUT");
        long j5 = jSONObject.getLong("TBSAPKFILESIZE");
        long optLong = jSONObject.optLong("RETRY_INTERVAL", 0);
        int optInt = jSONObject.optInt("FLOWCTR", -1);
        try {
            i3 = jSONObject.getInt("USEBBACKUPVER");
        } catch (Exception unused) {
            i3 = 0;
        }
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(i3));
        if (!z || !QbSdk.i || !TbsShareManager.isThirdPartyApp(c)) {
            i4 = i21;
        } else {
            try {
                i4 = i21;
                try {
                    TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME, jSONObject.optInt("BUGLY", 0) == 1);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                i4 = i21;
                TbsLog.i("qbsdk", "throwable:" + th.toString());
                if (z) {
                }
                str8 = jSONObject.getString("PKGMD5");
                try {
                    i7 = jSONObject.getInt("RESETX5");
                    i6 = jSONObject.getInt("UPLOADLOG");
                } catch (Exception unused2) {
                    str7 = "";
                    z6 = false;
                    i7 = 0;
                    i6 = 0;
                    z10 = true;
                    str2 = str8;
                    str4 = str7;
                    z5 = z10;
                    str3 = optString;
                    i5 = i20;
                    z4 = true;
                    i8 = jSONObject.getInt("RESETDECOUPLECORE");
                    i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                    synchronized (f) {
                    }
                }
                try {
                    if (!jSONObject.has("RESETTOKEN")) {
                    }
                    if (jSONObject.has("SETTOKEN")) {
                    }
                    if (!jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK")) {
                    }
                    try {
                        str2 = str8;
                        z5 = z10;
                        str3 = optString;
                        z4 = jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") || jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") != 0;
                        str4 = str7;
                        i5 = i20;
                    } catch (Exception unused3) {
                        str2 = str8;
                        str4 = str7;
                        z5 = z10;
                        str3 = optString;
                        i5 = i20;
                        z4 = true;
                        i8 = jSONObject.getInt("RESETDECOUPLECORE");
                        i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                        synchronized (f) {
                        }
                    }
                } catch (Exception unused4) {
                    str7 = "";
                    z6 = false;
                    z10 = true;
                    str2 = str8;
                    str4 = str7;
                    z5 = z10;
                    str3 = optString;
                    i5 = i20;
                    z4 = true;
                    i8 = jSONObject.getInt("RESETDECOUPLECORE");
                    i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                    synchronized (f) {
                    }
                }
                i8 = jSONObject.getInt("RESETDECOUPLECORE");
                i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f) {
                }
            }
        }
        if (z) {
            try {
                int optInt2 = jSONObject.optInt("TEMPLATESWITCH", 0);
                boolean z11 = (optInt2 & 1) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME, z11);
                TbsLog.w(LOGTAG, "useCookieCompatiable:" + z11);
                boolean z12 = (optInt2 & 2) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_GET_APK_VERSION_SWITCH_FILE_NAME, z12);
                TbsLog.w(LOGTAG, "disableGetApkVersionByReadFile:" + z12);
                boolean z13 = (optInt2 & 4) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_UNPREINIT, z13);
                QbSdk.setDisableUnpreinitBySwitch(z13);
                TbsLog.i(LOGTAG, "disableUnpreinitBySwitch:" + z13);
                boolean z14 = (optInt2 & 8) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_USE_HOST_BACKUP_CORE, z14);
                QbSdk.setDisableUseHostBackupCoreBySwitch(z14);
                TbsLog.i(LOGTAG, "disableUseHostBackupCoreBySwitch:" + z14);
            } catch (Throwable th4) {
                TbsLog.i("qbsdk", "throwable:" + th4.toString());
            }
        }
        try {
            str8 = jSONObject.getString("PKGMD5");
            i7 = jSONObject.getInt("RESETX5");
            try {
                i6 = jSONObject.getInt("UPLOADLOG");
                if (!jSONObject.has("RESETTOKEN")) {
                    z6 = jSONObject.getInt("RESETTOKEN") != 0;
                    str7 = "";
                } else {
                    str7 = "";
                    z6 = false;
                }
            } catch (Exception unused5) {
                str7 = "";
                z6 = false;
                i6 = 0;
                z10 = true;
                str2 = str8;
                str4 = str7;
                z5 = z10;
                str3 = optString;
                i5 = i20;
                z4 = true;
                i8 = jSONObject.getInt("RESETDECOUPLECORE");
                i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f) {
                }
            }
            try {
                if (jSONObject.has("SETTOKEN")) {
                    str7 = jSONObject.getString("SETTOKEN");
                }
                if (!jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK")) {
                    z10 = jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK") != 0;
                } else {
                    z10 = true;
                }
                str2 = str8;
                z5 = z10;
                str3 = optString;
                z4 = jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") || jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") != 0;
                str4 = str7;
                i5 = i20;
            } catch (Exception unused6) {
                z10 = true;
                str2 = str8;
                str4 = str7;
                z5 = z10;
                str3 = optString;
                i5 = i20;
                z4 = true;
                i8 = jSONObject.getInt("RESETDECOUPLECORE");
                i9 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f) {
                }
            }
        } catch (Exception unused7) {
            str7 = "";
            z6 = false;
            str8 = null;
            i7 = 0;
            i6 = 0;
            z10 = true;
            str2 = str8;
            str4 = str7;
            z5 = z10;
            str3 = optString;
            i5 = i20;
            z4 = true;
            i8 = jSONObject.getInt("RESETDECOUPLECORE");
            i9 = jSONObject.getInt("RESETTODECOUPLECORE");
            synchronized (f) {
            }
        }
        try {
            i8 = jSONObject.getInt("RESETDECOUPLECORE");
        } catch (Exception unused8) {
            i8 = 0;
        }
        try {
            i9 = jSONObject.getInt("RESETTODECOUPLECORE");
        } catch (Exception unused9) {
            i9 = 0;
        }
        synchronized (f) {
            if (z6) {
                i11 = i18;
                i10 = i19;
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
            } else {
                i11 = i18;
                i10 = i19;
            }
            if (!TextUtils.isEmpty(str4) && str4.length() == 96) {
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str4 + "&" + g.c());
            }
        }
        if (i7 == 1) {
            instance.setDownloadInterruptCode(z ? -110 : -210);
            QbSdk.reset(c, i9 == 1);
            sb = new StringBuilder();
            sb.append("[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=");
            sb.append(z);
        } else {
            if (!z5) {
                instance.setTbsCoreLoadRenameFileLockEnable(z5);
            }
            if (!z4) {
                instance.setTbsCoreLoadRenameFileLockWaitEnable(z4);
            }
            if (i8 == 1) {
                QbSdk.resetDecoupleCore(c);
            }
            if (i6 == 1) {
                d.removeMessages(104);
                Message.obtain(d, 104).sendToTarget();
            }
            if (optInt == 1) {
                j3 = 604800;
                if (optLong <= 604800) {
                    j3 = optLong;
                }
                j2 = 0;
            } else {
                j2 = 0;
            }
            j3 = 86400;
            if (getRetryIntervalInSeconds() >= j2) {
                j3 = getRetryIntervalInSeconds();
            }
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(j3));
            if (z) {
                try {
                    i16 = jSONObject.getInt("DECOUPLECOREVERSION");
                } catch (Exception unused10) {
                    i12 = 0;
                }
            } else {
                i16 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
            }
            i12 = i16;
            try {
                i13 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
            } catch (Exception unused11) {
                i13 = 0;
            }
            if (z && !TbsShareManager.isThirdPartyApp(c) && i12 == 0) {
                i12 = o.a().h(c);
            }
            TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + i12);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(i12));
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i13));
            if (!TbsShareManager.isThirdPartyApp(c)) {
                if (i12 > 0 && i12 != o.a().h(c) && i12 == o.a().i(c)) {
                    o.a().n(c);
                } else if (i12 == 0) {
                    try {
                        FileUtil.b(o.a().p(c));
                    } catch (Throwable unused12) {
                    }
                }
            }
            if (!TextUtils.isEmpty(string) || !TbsShareManager.isThirdPartyApp(c)) {
                TbsLog.i(LOGTAG, "in response responseCode is " + i11);
                if (i11 == 0) {
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i11));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                    } else {
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                        instance.setDownloadInterruptCode(-211);
                    }
                    instance.commit();
                    if (!TbsShareManager.isThirdPartyApp(c)) {
                        startDecoupleCoreIfNeeded();
                    }
                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #5,responseCode=0");
                    return false;
                }
                int i24 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                if (i24 > i10) {
                    g.c();
                    o.a().o(c);
                }
                if (!TbsShareManager.isThirdPartyApp(c)) {
                    int e2 = o.a().e(c, 0);
                    z7 = e2 >= i10;
                    TbsLog.i(LOGTAG, "tmpCoreVersion is " + e2 + " tbsDownloadVersion is" + i10);
                    i14 = i2;
                } else {
                    i14 = i2;
                    z7 = false;
                }
                if ((i14 >= i10 || TextUtils.isEmpty(string) || z7) && i13 != 1) {
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        if (TextUtils.isEmpty(string)) {
                            map = instance.mSyncMap;
                            i15 = -124;
                        } else if (i10 <= 0) {
                            map = instance.mSyncMap;
                            i15 = -125;
                        } else if (i14 >= i10) {
                            map = instance.mSyncMap;
                            i15 = -127;
                        } else {
                            map = instance.mSyncMap;
                            i15 = -112;
                        }
                        map.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i15));
                    } else {
                        int i25 = -212;
                        if (TextUtils.isEmpty(string)) {
                            i25 = -217;
                        } else if (i10 <= 0) {
                            i25 = -218;
                        } else if (i14 >= i10) {
                            i25 = -219;
                        }
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i25));
                        instance.setDownloadInterruptCode(i25);
                    }
                    instance.commit();
                    sb = new StringBuilder();
                    sb.append("version error or downloadUrl empty ,return ahead tbsLocalVersion=");
                    sb.append(i14);
                    sb.append(" tbsDownloadVersion=");
                    sb.append(i10);
                    sb.append(" tbsLastDownloadVersion=");
                    sb.append(i24);
                    sb.append(" downloadUrl=");
                    sb.append(string);
                } else {
                    if (!string.equals(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                        g.c();
                        num = 0;
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, null);
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, null);
                    } else {
                        num = 0;
                    }
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i10));
                    TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i10);
                    if (i10 > 0) {
                        if (i13 == 1) {
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                        } else {
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, num);
                        }
                        TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i13);
                    }
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, str3);
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i11));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i5));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i4));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i22));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i23));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j4));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j5));
                    instance.commit();
                    if (str2 != null) {
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str2);
                    }
                    if (z2 || !z3 || !o.a().b(c, i10)) {
                        if (!z2 && z3) {
                            if (g.a(z2, i11 == 1 || i11 == 2)) {
                                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                                tbsLogInfo.setErrorCode(100);
                                tbsLogInfo.setFailDetail("use local backup apk in needDownload" + g.a);
                                if (a(c)) {
                                    tbsLogReport2 = TbsLogReport.getInstance(c);
                                    eventType2 = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport2 = TbsLogReport.getInstance(c);
                                    eventType2 = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport2.eventReport(eventType2, tbsLogInfo);
                                str5 = LOGTAG;
                                str6 = "[TbsDownloader.readResponse] ##7 set needDownload=false";
                            }
                        }
                        if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 || !g.a()) {
                            if (!z) {
                                instance.setDownloadInterruptCode(-216);
                            }
                            z8 = true;
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                            if (jSONObject.optInt("stop_pre_oat", 0) == z8) {
                                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z8));
                            }
                            instance.commit();
                            return z8;
                        }
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(c).tbsLogInfo();
                        tbsLogInfo2.setErrorCode(100);
                        tbsLogInfo2.setFailDetail("installDecoupleCoreFromBackup" + g.a);
                        if (a(c)) {
                            tbsLogReport = TbsLogReport.getInstance(c);
                            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                        } else {
                            tbsLogReport = TbsLogReport.getInstance(c);
                            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                        }
                        tbsLogReport.eventReport(eventType, tbsLogInfo2);
                        str5 = LOGTAG;
                        str6 = "[TbsDownloader.readResponse] ##8 set needDownload=false";
                    } else {
                        if (z) {
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -113);
                        } else {
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -213);
                            instance.setDownloadInterruptCode(-213);
                        }
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        str5 = LOGTAG;
                        str6 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
                    }
                    TbsLog.i(str5, str6);
                    z8 = true;
                    if (jSONObject.optInt("stop_pre_oat", 0) == z8) {
                    }
                    instance.commit();
                    return z8;
                }
            } else {
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                instance.commit();
                if (z) {
                    z9 = false;
                    TbsShareManager.writeCoreInfoForThirdPartyApp(c, i10, false);
                } else {
                    z9 = false;
                }
                TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #4,current app is third app...");
                return z9;
            }
        }
        TbsLog.i(LOGTAG, sb.toString());
        return false;
    }

    protected static File b(int i2) {
        StringBuilder sb;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i3 = 0;
        while (i3 < length) {
            String str = coreProviderAppList[i3];
            File file2 = new File(FileUtil.a(c, str, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            if (!file2.exists() || a.a(c, file2) != i2) {
                file2 = new File(FileUtil.a(c, str, 4, false), "x5.tbs.decouple");
                if (!file2.exists() || a.a(c, file2) != i2) {
                    i3++;
                    file = file2;
                } else {
                    sb = new StringBuilder();
                }
            } else {
                sb = new StringBuilder();
            }
            sb.append("local tbs version fond,path = ");
            sb.append(file2.getAbsolutePath());
            TbsLog.i(LOGTAG, sb.toString());
            return file2;
        }
        return file;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a1  */
    static String b(Context context) {
        String replaceAll;
        String str;
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        Locale locale = Locale.getDefault();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = Build.VERSION.RELEASE;
        try {
            str2 = new String(str2.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        if (str2 != null && str2.length() > 0) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append("1.0");
        }
        stringBuffer.append("; ");
        String language = locale.getLanguage();
        if (language != null) {
            stringBuffer.append(language.toLowerCase());
            String country = locale.getCountry();
            if (country != null) {
                stringBuffer.append("-");
                str = country.toLowerCase();
            }
            if ("REL".equals(Build.VERSION.CODENAME)) {
                String str3 = Build.MODEL;
                try {
                    str3 = new String(str3.getBytes("UTF-8"), "ISO8859-1");
                } catch (Exception unused2) {
                }
                if (str3 == null) {
                    stringBuffer.append("; ");
                } else if (str3.length() > 0) {
                    stringBuffer.append("; ");
                    stringBuffer.append(str3);
                }
            }
            replaceAll = (Build.ID != null ? "" : Build.ID).replaceAll("[一-龥]", "");
            if (replaceAll != null) {
                stringBuffer.append(" Build/");
                replaceAll = t.MCC_CMCC;
            } else {
                if (replaceAll.length() > 0) {
                    stringBuffer.append(" Build/");
                }
                String format = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
                b = format;
                return format;
            }
            stringBuffer.append(replaceAll);
            String format2 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
            b = format2;
            return format2;
        }
        str = "en";
        stringBuffer.append(str);
        if ("REL".equals(Build.VERSION.CODENAME)) {
        }
        replaceAll = (Build.ID != null ? "" : Build.ID).replaceAll("[一-龥]", "");
        if (replaceAll != null) {
        }
        stringBuffer.append(replaceAll);
        String format22 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
        b = format22;
        return format22;
    }

    private static void b(JSONArray jSONArray) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int a2 = o.a().a(TbsShareManager.getHostCorePathAppDefined());
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= jSONArray.length()) {
                    break;
                } else if (jSONArray.optInt(i2) == a2) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (!z) {
                jSONArray.put(a2);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x032d A[Catch:{ Throwable -> 0x0398 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0353 A[Catch:{ Throwable -> 0x0398 }] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x039f  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03a2  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0272  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02ad  */
    public static boolean b(final boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        int i2;
        JSONObject jSONObject;
        boolean z6;
        TbsDownloadUpload instance;
        boolean z7;
        Throwable th;
        String str;
        TbsDownloadUpload instance2;
        TbsDownloadUpload instance3;
        TbsDownloadUpload instance4;
        TbsDownloadUpload instance5;
        if (z) {
            instance5 = TbsDownloadUpload.getInstance(c);
            instance5.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 144);
        } else {
            if (!z3) {
                instance5 = TbsDownloadUpload.getInstance(c);
                instance5.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 164);
            }
            if (QbSdk.n != null || !QbSdk.n.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
                if (!o.a().c(c)) {
                    TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
                    if (z) {
                        instance3 = TbsDownloadUpload.getInstance(c);
                        instance3.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 146);
                    } else {
                        if (!z3) {
                            instance3 = TbsDownloadUpload.getInstance(c);
                            instance3.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 166);
                        }
                        return false;
                    }
                    instance3.commit();
                    return false;
                }
                final TbsDownloadConfig instance6 = TbsDownloadConfig.getInstance(c);
                String str2 = "x5.oversea.tbs.org";
                File file = new File(FileUtil.a(c, 1), getOverSea(c) ? str2 : getBackupFileName(false));
                File file2 = new File(FileUtil.a(c, 2), getOverSea(c) ? str2 : getBackupFileName(false));
                File file3 = new File(FileUtil.a(c, 3), getOverSea(c) ? str2 : getBackupFileName(false));
                String a2 = FileUtil.a(c, 4);
                if (!getOverSea(c)) {
                    str2 = getBackupFileName(false);
                }
                File file4 = new File(a2, str2);
                if (!file4.exists()) {
                    if (file3.exists()) {
                        file3.renameTo(file4);
                    } else if (file2.exists()) {
                        file2.renameTo(file4);
                    } else if (file.exists()) {
                        file.renameTo(file4);
                    }
                }
                if (e == null) {
                    e = b.b();
                    instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, e);
                    instance6.commit();
                }
                if (!TextUtils.isEmpty(e)) {
                    Matcher matcher = null;
                    try {
                        matcher = Pattern.compile("i686|mips|x86_64").matcher(e);
                    } catch (Exception unused) {
                    }
                    if (matcher != null && matcher.find()) {
                        if (TbsShareManager.isThirdPartyApp(c)) {
                            TbsLog.e(LOGTAG, "don't support x86 devices,skip send request");
                            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                            if (z) {
                                instance6.setDownloadInterruptCode(-104);
                                tbsLogInfo.setErrorCode(-104);
                            } else {
                                instance6.setDownloadInterruptCode(-205);
                                tbsLogInfo.setErrorCode(-205);
                            }
                            tbsLogInfo.setFailDetail("mycpu is " + e);
                            TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                        } else if (z) {
                            instance6.setDownloadInterruptCode(-104);
                        } else {
                            instance6.setDownloadInterruptCode(-205);
                        }
                        z5 = true;
                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                        instance6.commit();
                        JSONObject a3 = a(z, z2, z3);
                        i2 = a3.getInt("TBSV");
                        if (!z5 || i2 != -1) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!TbsShareManager.isThirdPartyApp(c)) {
                                z6 = z5;
                                jSONObject = a3;
                                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(currentTimeMillis - instance6.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0) < instance6.getRetryInterval() * 1000 ? instance6.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0) + 1 : 1));
                            } else {
                                z6 = z5;
                                jSONObject = a3;
                            }
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis));
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, b.a(c, TBS_METADATA));
                            instance6.commit();
                            if (z6) {
                                if (z) {
                                    instance = TbsDownloadUpload.getInstance(c);
                                    instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 147);
                                } else if (z3) {
                                    return false;
                                } else {
                                    instance = TbsDownloadUpload.getInstance(c);
                                    instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 167);
                                }
                                instance.commit();
                                return false;
                            }
                        } else {
                            jSONObject = a3;
                        }
                        if (i2 == -1 || z3) {
                            String d2 = m.a(c).d();
                            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + d2);
                            if (!z) {
                                TbsDownloadUpload instance7 = TbsDownloadUpload.getInstance(c);
                                instance7.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 148);
                                instance7.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 1);
                                instance7.commit();
                                str = "sendRequest query 148";
                            } else {
                                if (!z3) {
                                    TbsDownloadUpload instance8 = TbsDownloadUpload.getInstance(c);
                                    instance8.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 168);
                                    instance8.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 1);
                                    instance8.commit();
                                    str = "sendRequest download 168";
                                }
                                z7 = false;
                                return a(f.a(d2, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new f.a() {
                                    /* class com.tencent.smtt.sdk.TbsDownloader.AnonymousClass3 */

                                    @Override // com.tencent.smtt.utils.f.a
                                    public void a(int i) {
                                        TbsDownloadConfig tbsDownloadConfig;
                                        int i2;
                                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                        instance6.commit();
                                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
                                        if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i == 200) {
                                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                            instance6.commit();
                                        }
                                        if (i >= 300) {
                                            if (z) {
                                                tbsDownloadConfig = instance6;
                                                i2 = -107;
                                            } else {
                                                tbsDownloadConfig = instance6;
                                                i2 = -207;
                                            }
                                            tbsDownloadConfig.setDownloadInterruptCode(i2);
                                        }
                                    }
                                }, false), i2, z, z2, z4);
                            }
                            TbsLog.i(LOGTAG, str);
                            z7 = false;
                            return a(f.a(d2, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new f.a() {
                                /* class com.tencent.smtt.sdk.TbsDownloader.AnonymousClass3 */

                                @Override // com.tencent.smtt.utils.f.a
                                public void a(int i) {
                                    TbsDownloadConfig tbsDownloadConfig;
                                    int i2;
                                    instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                    instance6.commit();
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
                                    if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i == 200) {
                                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                        instance6.commit();
                                    }
                                    if (i >= 300) {
                                        if (z) {
                                            tbsDownloadConfig = instance6;
                                            i2 = -107;
                                        } else {
                                            tbsDownloadConfig = instance6;
                                            i2 = -207;
                                        }
                                        tbsDownloadConfig.setDownloadInterruptCode(i2);
                                    }
                                }
                            }, false), i2, z, z2, z4);
                        }
                        if (z) {
                            instance2 = TbsDownloadUpload.getInstance(c);
                            instance2.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 149);
                        } else {
                            if (!z3) {
                                instance2 = TbsDownloadUpload.getInstance(c);
                                instance2.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 169);
                            }
                            return false;
                        }
                        instance2.commit();
                        return false;
                    }
                }
                z5 = false;
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                instance6.commit();
                JSONObject a32 = a(z, z2, z3);
                try {
                    i2 = a32.getInt("TBSV");
                } catch (Exception unused2) {
                    i2 = -1;
                }
                if (!z5) {
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                if (!TbsShareManager.isThirdPartyApp(c)) {
                }
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis2));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, b.a(c, TBS_METADATA));
                instance6.commit();
                if (z6) {
                }
                if (i2 == -1) {
                }
                try {
                    String d22 = m.a(c).d();
                    TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + d22);
                    if (!z) {
                    }
                    TbsLog.i(LOGTAG, str);
                    z7 = false;
                    try {
                        return a(f.a(d22, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new f.a() {
                            /* class com.tencent.smtt.sdk.TbsDownloader.AnonymousClass3 */

                            @Override // com.tencent.smtt.utils.f.a
                            public void a(int i) {
                                TbsDownloadConfig tbsDownloadConfig;
                                int i2;
                                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                instance6.commit();
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
                                if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i == 200) {
                                    instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                    instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                    instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                    instance6.commit();
                                }
                                if (i >= 300) {
                                    if (z) {
                                        tbsDownloadConfig = instance6;
                                        i2 = -107;
                                    } else {
                                        tbsDownloadConfig = instance6;
                                        i2 = -207;
                                    }
                                    tbsDownloadConfig.setDownloadInterruptCode(i2);
                                }
                            }
                        }, false), i2, z, z2, z4);
                    } catch (Throwable th2) {
                        th = th2;
                        th.printStackTrace();
                        instance6.setDownloadInterruptCode(!z ? -106 : -206);
                        return z7;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z7 = false;
                    th.printStackTrace();
                    instance6.setDownloadInterruptCode(!z ? -106 : -206);
                    return z7;
                }
            } else {
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
                if (z) {
                    instance4 = TbsDownloadUpload.getInstance(c);
                    instance4.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 145);
                } else {
                    if (!z3) {
                        instance4 = TbsDownloadUpload.getInstance(c);
                        instance4.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 165);
                    }
                    return false;
                }
                instance4.commit();
                return false;
            }
        }
        instance5.commit();
        if (QbSdk.n != null) {
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
        if (!o.a().c(c)) {
        }
    }

    @TargetApi(11)
    static void c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        l.c(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    private static void c(JSONArray jSONArray) {
        StringBuilder sb;
        boolean z;
        if (!TbsPVConfig.getInstance(c).isDisableHostBackupCore()) {
            String[] f2 = f();
            for (String str : f2) {
                int backupCoreVersion = TbsShareManager.getBackupCoreVersion(c, str);
                boolean z2 = true;
                if (backupCoreVersion > 0) {
                    Context packageContext = TbsShareManager.getPackageContext(c, str, false);
                    if (packageContext != null && !o.a().f(packageContext)) {
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str);
                        TbsLog.e(LOGTAG, sb.toString());
                    } else if (a(c, backupCoreVersion)) {
                        TbsLog.i(LOGTAG, "add addBackupVersionToJsonData,version+" + backupCoreVersion + " is in black list");
                    } else {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= jSONArray.length()) {
                                z = false;
                                break;
                            } else if (jSONArray.optInt(i2) == backupCoreVersion) {
                                z = true;
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (!z) {
                            jSONArray.put(backupCoreVersion);
                        }
                    }
                }
                int backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(c, str);
                if (backupDecoupleCoreVersion > 0) {
                    Context packageContext2 = TbsShareManager.getPackageContext(c, str, false);
                    if (packageContext2 == null || o.a().f(packageContext2)) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= jSONArray.length()) {
                                z2 = false;
                                break;
                            } else if (jSONArray.optInt(i3) == backupDecoupleCoreVersion) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (!z2) {
                            jSONArray.put(backupDecoupleCoreVersion);
                        }
                    } else {
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str);
                        TbsLog.e(LOGTAG, sb.toString());
                    }
                }
            }
        }
    }

    private static boolean c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    private static synchronized void d() {
        synchronized (TbsDownloader.class) {
            if (h == null) {
                h = n.a();
                try {
                    g = new l(c);
                    d = new Handler(h.getLooper()) {
                        /* class com.tencent.smtt.sdk.TbsDownloader.AnonymousClass2 */

                        public void handleMessage(Message message) {
                            FileOutputStream fileOutputStream;
                            String str;
                            int i = message.what;
                            boolean z = true;
                            if (i != 108) {
                                if (i != 109) {
                                    switch (i) {
                                        case 100:
                                            boolean z2 = message.arg1 == 1;
                                            boolean b = TbsDownloader.b(true, false, false, message.arg2 == 1);
                                            if (message.obj != null && (message.obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b);
                                                String str2 = (TbsDownloader.c == null || TbsDownloader.c.getApplicationContext() == null || TbsDownloader.c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b && !z2) {
                                                    if (TbsConfig.APP_WX.equals(str2) || TbsConfig.APP_QQ.equals(str2)) {
                                                        TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && b) {
                                                TbsDownloader.startDownload(TbsDownloader.c);
                                                return;
                                            }
                                            return;
                                        case 101:
                                            break;
                                        case 102:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a = TbsShareManager.isThirdPartyApp(TbsDownloader.c) ? TbsShareManager.a(TbsDownloader.c, false) : o.a().m(TbsDownloader.c);
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a);
                                            TbsDownloader.g.a(a);
                                            TbsLogReport.getInstance(TbsDownloader.c).dailyReport();
                                            return;
                                        case 103:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                            if (message.arg1 == 0) {
                                                o.a().a((Context) message.obj, true);
                                                return;
                                            } else {
                                                o.a().a((Context) message.obj, false);
                                                return;
                                            }
                                        case 104:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                            TbsLogReport.getInstance(TbsDownloader.c).reportTbsLog();
                                            return;
                                        default:
                                            return;
                                    }
                                } else if (TbsDownloader.g != null) {
                                    TbsDownloader.g.f();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            if (Apn.getApnType(TbsDownloader.c) == 3 || QbSdk.getDownloadWithoutWifi()) {
                                FileLock fileLock = null;
                                if (!TbsShareManager.isThirdPartyApp(TbsDownloader.c)) {
                                    fileOutputStream = FileUtil.b(TbsDownloader.c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (fileOutputStream != null) {
                                        fileLock = FileUtil.a(TbsDownloader.c, fileOutputStream);
                                        if (fileLock == null) {
                                            QbSdk.m.onDownloadFinish(177);
                                            TbsLog.i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                                            TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-203);
                                            str = "MSG_START_DOWNLOAD_DECOUPLECORE return #1";
                                        }
                                    } else if (FileUtil.a(TbsDownloader.c)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-204);
                                        str = "MSG_START_DOWNLOAD_DECOUPLECORE return #2";
                                    }
                                } else {
                                    fileOutputStream = null;
                                }
                                boolean z3 = message.arg1 == 1;
                                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(TbsDownloader.c);
                                if (TbsDownloader.b(false, z3, 108 == message.what, true)) {
                                    if (z3 && o.a().b(TbsDownloader.c, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        QbSdk.m.onDownloadFinish(122);
                                        instance.setDownloadInterruptCode(-213);
                                        TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                        FileUtil.a(fileLock, fileOutputStream);
                                        return;
                                    } else if (instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-215);
                                        l lVar = TbsDownloader.g;
                                        if (108 != message.what) {
                                            z = false;
                                        }
                                        lVar.b(z3, z);
                                        TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                        FileUtil.a(fileLock, fileOutputStream);
                                        return;
                                    }
                                }
                                QbSdk.m.onDownloadFinish(110);
                                TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                FileUtil.a(fileLock, fileOutputStream);
                                return;
                            }
                            str = "not wifi,no need send request";
                            TbsLog.i(TbsDownloader.LOGTAG, str);
                        }
                    };
                } catch (Exception unused) {
                    i = true;
                    TbsLog.e(LOGTAG, "TbsApkDownloader init has Exception");
                }
            }
        }
    }

    private static boolean e() {
        try {
            return TbsDownloadConfig.getInstance(c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    private static String[] f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.f(c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[(length + 1)];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    private static JSONArray g() {
        if (!TbsShareManager.isThirdPartyApp(c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        a(jSONArray);
        c(jSONArray);
        b(jSONArray);
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return z ? b.d() ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : b.d() ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return o.a().h(c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return o.a().h(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!k) {
                k = true;
                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
                if (instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    j = instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                    TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + j);
                }
                TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + j);
            }
            z = j;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return l;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return h;
    }

    private static boolean h() {
        int i2;
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(c);
        if (instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= instance.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i2 = -115;
        } else if (instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= instance.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i2 = -116;
        } else if (!FileUtil.b(c)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i2 = -117;
        } else {
            if (System.currentTimeMillis() - instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0) <= DateUtils.ONE_DAY_MILLIONS) {
                long j2 = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0);
                TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j2);
                if (j2 >= instance.getDownloadMaxflow()) {
                    TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i2 = -120;
                }
            }
            return true;
        }
        instance.setDownloadInterruptCode(i2);
        return false;
    }

    public static boolean isDownloadForeground() {
        l lVar = g;
        return lVar != null && lVar.d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.i(LOGTAG, "[TbsDownloader.isDownloading] is " + a);
            z = a;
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
        int i2;
        TbsLog.i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        TbsDownloadUpload.clear();
        TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
        instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 140);
        instance.commit();
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        TbsLog.initIfNeed(context);
        if (o.b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#1,return " + false);
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 171);
            instance.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        c = context.getApplicationContext();
        TbsDownloadConfig instance2 = TbsDownloadConfig.getInstance(c);
        instance2.setDownloadInterruptCode(-100);
        if (!a(c, z)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#2,return " + false);
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 141);
            instance.commit();
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 172);
            instance.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        d();
        if (i) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            instance2.setDownloadInterruptCode(-105);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#3,return " + false);
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 142);
            instance.commit();
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 173);
            instance.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a2 = a(c, z2, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a2);
        if (a2) {
            a(z2, tbsDownloaderCallback, z3);
            instance2.setDownloadInterruptCode(-114);
        } else {
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 143);
            instance.commit();
        }
        d.removeMessages(102);
        Message.obtain(d, 102).sendToTarget();
        if (QbSdk.c || !TbsShareManager.isThirdPartyApp(context)) {
            z4 = instance2.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + z4);
            z5 = (z4 || TbsShareManager.isThirdPartyApp(context)) ? instance2.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z5 = false;
            z4 = false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z5 + ",hasNeedDownloadKey=" + z4);
        if (!z5) {
            int m = o.a().m(c);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + m + ",needSendRequest=" + a2);
            if (a2 || m <= 0) {
                d.removeMessages(103);
                ((m > 0 || a2) ? Message.obtain(d, 103, 1, 0, c) : Message.obtain(d, 103, 0, 0, c)).sendToTarget();
                i2 = -121;
            } else {
                i2 = -119;
            }
            instance2.setDownloadInterruptCode(i2);
        } else if (!h()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z5 = false;
        } else {
            instance2.setDownloadInterruptCode(-118);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#6");
        }
        if (!a2 && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z5);
        instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z5 ? 170 : 174));
        instance.commit();
        return z5;
    }

    public static boolean needDownloadDecoupleCore() {
        int i2;
        if (TbsShareManager.isThirdPartyApp(c) || a(c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0) >= TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000 && (i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i2 != o.a().h(c) && TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        if (!a(c, z)) {
            return false;
        }
        int m = o.a().m(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + m);
        if (m > 0) {
            return false;
        }
        boolean z2 = true;
        if (a(c, false, true)) {
            return true;
        }
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(c);
        boolean contains = instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z3);
        if (!z3 || !h()) {
            z2 = false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z2);
        return z2;
    }

    public static void pauseDownload() {
        TbsLog.i(LOGTAG, "called pauseDownload,downloader=" + g);
        l lVar = g;
        if (lVar != null) {
            lVar.e();
        }
    }

    public static void resumeDownload() {
        TbsLog.i(LOGTAG, "called resumeDownload,downloader=" + g);
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(109);
            d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            c = context.getApplicationContext();
        }
    }

    public static void setRetryIntervalInSeconds(Context context, long j2) {
        if (context != null) {
            if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
                l = j2;
            }
            TbsLog.i(LOGTAG, "mRetryIntervalInSeconds is " + l);
        }
    }

    public static boolean startDecoupleCoreIfNeeded() {
        StringBuilder sb;
        int i2;
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(c)) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        if (a(c) || d == null) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        long j2 = TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0);
        if (System.currentTimeMillis() - j2 < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i3 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        if (i3 <= 0 || i3 == o.a().h(c)) {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is ");
            sb.append(i3);
            sb.append(" getTbsCoreShareDecoupleCoreVersion is ");
            i2 = o.a().h(c);
        } else if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i3 || TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
            TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #4");
            a = true;
            d.removeMessages(108);
            Message obtain = Message.obtain(d, 108, QbSdk.m);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
            return true;
        } else {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is ");
            sb.append(TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            sb.append(" deCoupleCoreVersion is ");
            sb.append(i3);
            sb.append(" KEY_TBS_DOWNLOAD_V_TYPE is ");
            i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        sb.append(i2);
        TbsLog.i(LOGTAG, sb.toString());
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
            instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 160);
            instance.commit();
            TbsLog.i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + c);
            if (o.b) {
                instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 161);
                instance.commit();
                return;
            }
            int i2 = 1;
            a = true;
            c = context.getApplicationContext();
            TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-200);
            if (Build.VERSION.SDK_INT < 8) {
                QbSdk.m.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-201);
                instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 162);
                instance.commit();
                return;
            }
            d();
            if (i) {
                QbSdk.m.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-202);
                instance.a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 163);
                instance.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            d.removeMessages(101);
            d.removeMessages(100);
            Message obtain = Message.obtain(d, 101, QbSdk.m);
            if (!z) {
                i2 = 0;
            }
            obtain.arg1 = i2;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (!i) {
            TbsLog.i(LOGTAG, "[TbsDownloader.stopDownload]");
            l lVar = g;
            if (lVar != null) {
                lVar.b();
            }
            Handler handler = d;
            if (handler != null) {
                handler.removeMessages(100);
                d.removeMessages(101);
                d.removeMessages(108);
            }
        }
    }
}
