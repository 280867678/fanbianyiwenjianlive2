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
import com.bumptech.glide.load.Key;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.sdk.C4658e;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C4725a;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4748f;
import com.tencent.smtt.utils.C4750g;
import com.tencent.smtt.utils.C4757m;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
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

    /* renamed from: a */
    static boolean f2242a = false;

    /* renamed from: b */
    private static String f2243b = null;

    /* renamed from: c */
    private static Context f2244c = null;

    /* renamed from: d */
    private static Handler f2245d = null;

    /* renamed from: e */
    private static String f2246e = null;

    /* renamed from: f */
    private static Object f2247f = new byte[0];

    /* renamed from: g */
    private static C4674l f2248g = null;

    /* renamed from: h */
    private static HandlerThread f2249h = null;

    /* renamed from: i */
    private static boolean f2250i = false;

    /* renamed from: j */
    private static boolean f2251j = false;

    /* renamed from: k */
    private static boolean f2252k = false;

    /* renamed from: l */
    private static long f2253l = -1;

    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    /* renamed from: a */
    protected static File m2346a(int i) {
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
            if (!str2.equals(f2244c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.m2936a(f2244c, str2, 4, false), getOverSea(f2244c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                if (!file.exists()) {
                    str = "can not find local backup core file";
                } else if (C4725a.m2988a(f2244c, file) == i) {
                    TbsLog.m2975i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                    break;
                } else {
                    str = "version is not match";
                }
                TbsLog.m2975i(LOGTAG, str);
            }
            i2++;
        }
        return file;
    }

    /* renamed from: a */
    private static String m2347a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    private static JSONArray m2348a(boolean z) {
        File file;
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            String a = FileUtil.m2936a(f2244c, str, 4, false);
            if (z) {
                String backupFileName = getOverSea(f2244c) ? "x5.oversea.tbs.org" : getBackupFileName(false);
            } else {
                file = new File(a, "x5.tbs.decouple");
            }
            if (file.exists()) {
                long a2 = (long) C4725a.m2988a(f2244c, file);
                if (a2 > 0) {
                    int i = 0;
                    while (true) {
                        if (i >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (((long) jSONArray.optInt(i)) == a2) {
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

    /* renamed from: a */
    private static JSONObject m2349a(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        int i3;
        int i4;
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.postJsonData]isQuery: " + z + " forDecoupleCore is " + z3);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f2244c);
        String b = m2360b(f2244c);
        String g = C4726b.m3013g(f2244c);
        String f = C4726b.m3012f(f2244c);
        String i5 = C4726b.m3015i(f2244c);
        String id = TimeZone.getDefault().getID();
        String str = id != null ? id : "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) f2244c.getSystemService("phone");
            if (telephonyManager != null) {
                id = telephonyManager.getSimCountryIso();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (id == null) {
            id = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z4 = false;
            if (C4676m.m2608a(f2244c).mo52346c("tpatch_num") < 5) {
                jSONObject.put("REQUEST_TPATCH", 1);
            } else {
                jSONObject.put("REQUEST_TPATCH", 0);
            }
            jSONObject.put("TIMEZONEID", str);
            jSONObject.put("COUNTRYISO", id);
            if (C4726b.m3010d()) {
                i = 1;
                jSONObject.put("REQUEST_64", 1);
            } else {
                i = 1;
            }
            jSONObject.put("PROTOCOLVERSION", i);
            if (TbsShareManager.isThirdPartyApp(f2244c)) {
                i2 = QbSdk.f2126c ? TbsShareManager.m2418a(f2244c, false) : TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            } else {
                i2 = z3 ? C4678o.m2633a().mo52385i(f2244c) : C4678o.m2633a().mo52389m(f2244c);
                if (i2 == 0 && C4678o.m2633a().mo52388l(f2244c)) {
                    i2 = -1;
                    if (TbsConfig.APP_QQ.equals(f2244c.getApplicationInfo().packageName)) {
                        TbsDownloadUpload.clear();
                        TbsDownloadUpload instance2 = TbsDownloadUpload.getInstance(f2244c);
                        instance2.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_LOCAL_CORE_VERSION, -1);
                        instance2.commit();
                        TbsPVConfig.releaseInstance();
                        if (TbsPVConfig.getInstance(f2244c).getLocalCoreVersionMoreTimes() == 1) {
                            i2 = C4678o.m2633a().mo52385i(f2244c);
                        }
                    }
                }
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.postJsonData] tbsLocalVersion=" + i2 + " isDownloadForeground=" + z2);
                if (z2 && !C4678o.m2633a().mo52388l(f2244c)) {
                    i2 = 0;
                }
            }
            if (z) {
                jSONObject.put("FUNCTION", 2);
            } else {
                jSONObject.put("FUNCTION", i2 == 0 ? 0 : 1);
            }
            if (TbsShareManager.isThirdPartyApp(f2244c)) {
                JSONArray g2 = m2369g();
                jSONObject.put("TBSVLARR", g2);
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, g2.toString());
                instance.commit();
                if (QbSdk.f2126c) {
                    jSONObject.put("THIRDREQ", 1);
                }
            } else {
                JSONArray a = m2348a(z3);
                if (Apn.getApnType(f2244c) != 3 && a.length() != 0 && i2 == 0 && z) {
                    jSONObject.put("TBSBACKUPARR", a);
                }
            }
            jSONObject.put("APPN", f2244c.getPackageName());
            jSONObject.put("APPVN", m2347a(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
            jSONObject.put("APPVC", instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
            jSONObject.put("APPMETA", m2347a(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
            jSONObject.put("TBSSDKV", 43967);
            jSONObject.put("TBSV", i2);
            jSONObject.put("DOWNLOADDECOUPLECORE", z3 ? 1 : 0);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(z3 ? 1 : 0));
            instance.commit();
            if (i2 != 0) {
                jSONObject.put("TBSBACKUPV", f2248g.mo52329c(z3));
            }
            jSONObject.put("CPU", f2246e);
            jSONObject.put("UA", b);
            jSONObject.put("IMSI", m2347a(g));
            jSONObject.put("IMEI", m2347a(f));
            jSONObject.put("ANDROID_ID", m2347a(i5));
            jSONObject.put("GUID", C4726b.m3011e(f2244c));
            if (!TbsShareManager.isThirdPartyApp(f2244c)) {
                if (i2 != 0) {
                    jSONObject.put("STATUS", QbSdk.m2323a(f2244c, i2) ? 0 : 1);
                } else {
                    jSONObject.put("STATUS", 0);
                }
                jSONObject.put("TBSDV", C4678o.m2633a().mo52384h(f2244c));
            }
            boolean z5 = TbsDownloadConfig.getInstance(f2244c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
            Object a2 = QbSdk.m2318a(f2244c, "can_unlzma", (Bundle) null);
            if ((a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
                i3 = 1;
                z4 = !z5;
            } else {
                i3 = 1;
            }
            if (z4) {
                jSONObject.put("REQUEST_LZMA", i3);
            }
            if (getOverSea(f2244c)) {
                i4 = 1;
                jSONObject.put("OVERSEA", 1);
            } else {
                i4 = 1;
            }
            if (z2) {
                jSONObject.put("DOWNLOAD_FOREGROUND", i4);
            }
        } catch (Exception unused) {
        }
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
        return jSONObject;
    }

    /* renamed from: a */
    private static void m2350a(JSONArray jSONArray) {
        boolean z;
        String[] f = m2368f();
        int length = f.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            String str = f[i];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(f2244c, str);
            if (sharedTbsCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(f2244c, str, true);
                if (packageContext != null && !C4678o.m2633a().mo52381f(packageContext)) {
                    TbsLog.m2973e(LOGTAG, "host check failed,packageName = " + str);
                } else if (m2353a(f2244c, sharedTbsCoreVersion)) {
                    TbsLog.m2975i(LOGTAG, "add CoreVersionToJsonData,version+" + sharedTbsCoreVersion + " is in black list");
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
                        jSONArray.put(sharedTbsCoreVersion);
                    }
                }
            }
            i++;
        }
        String[] f2 = m2368f();
        for (String str2 : f2) {
            int coreShareDecoupleCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(f2244c, str2);
            if (coreShareDecoupleCoreVersion > 0) {
                Context packageContext2 = TbsShareManager.getPackageContext(f2244c, str2, true);
                if (packageContext2 == null || C4678o.m2633a().mo52381f(packageContext2)) {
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
                        jSONArray.put(coreShareDecoupleCoreVersion);
                    }
                } else {
                    TbsLog.m2973e(LOGTAG, "host check failed,packageName = " + str2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m2351a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.queryConfig]");
        f2245d.removeMessages(100);
        Message obtain = Message.obtain(f2245d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    /* renamed from: a */
    static boolean m2352a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    /* renamed from: a */
    static boolean m2353a(Context context, int i) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i > 0 && i < 45114;
    }

    /* renamed from: a */
    private static boolean m2354a(Context context, boolean z) {
        int i;
        int i2;
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i = -102;
        } else if (!QbSdk.f2126c && TbsShareManager.isThirdPartyApp(f2244c) && !m2365c()) {
            return false;
        } else {
            if (!instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !TbsConfig.APP_WX.equals(context.getApplicationInfo().packageName)) {
                    TbsLog.m2975i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                instance.commit();
                f2251j = z;
                TbsLog.m2975i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || (i2 = Build.VERSION.SDK_INT) == 16 || i2 == 17 || i2 == 18) {
                Matcher matcher = null;
                f2246e = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                if (TextUtils.isEmpty(f2246e)) {
                    return true;
                }
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(f2246e);
                } catch (Exception unused) {
                }
                if (matcher == null || !matcher.find()) {
                    return true;
                }
                TbsLog.m2973e(LOGTAG, "can not support x86 devices!!");
                i = -104;
            } else {
                TbsLog.m2975i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i = -103;
            }
        }
        instance.setDownloadInterruptCode(i);
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x019b, code lost:
        if (r9.equals(r6) != false) goto L_0x0210;
     */
    /* renamed from: a */
    private static boolean m2355a(Context context, boolean z, boolean z2) {
        boolean z3;
        String str;
        boolean z4;
        final TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
        C4658e.m2535a().mo52300a(1000, new C4658e.AbstractC4659a() {
            /* class com.tencent.smtt.sdk.TbsDownloader.C46181 */

            @Override // com.tencent.smtt.sdk.C4658e.AbstractC4659a
            /* renamed from: a */
            public void mo51784a(String str) {
                Log.e("TBSEmergency", "Execute command [1000](" + str + "), force tbs downloader request");
                SharedPreferences.Editor edit = instance.mPreferences.edit();
                edit.putLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0);
                edit.apply();
                edit.commit();
            }
        });
        if (!z) {
            String string = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            int i = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0);
            String string2 = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null);
            String c = C4726b.m3008c(f2244c);
            int d = C4726b.m3009d(f2244c);
            String a = C4726b.m2998a(f2244c, TBS_METADATA);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needSendQueryRequest] appVersionName=" + c + " oldAppVersionName=" + string + " appVersionCode=" + d + " oldAppVersionCode=" + i + " appMetadata=" + a + " oldAppVersionMetadata=" + string2);
            long currentTimeMillis = System.currentTimeMillis();
            long j = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0);
            StringBuilder sb = new StringBuilder();
            sb.append("[TbsDownloader.needSendQueryRequest] timeLastCheck=");
            sb.append(j);
            sb.append(" timeNow=");
            sb.append(currentTimeMillis);
            TbsLog.m2975i(LOGTAG, sb.toString());
            if (z2) {
                boolean contains = instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK);
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.needSendQueryRequest] hasLaskCheckKey=" + contains);
                if (contains && j == 0) {
                    j = currentTimeMillis;
                }
            }
            long j2 = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, 0);
            long j3 = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0);
            long retryInterval = instance.getRetryInterval();
            TbsLog.m2975i(LOGTAG, "retryInterval = " + retryInterval + " s");
            TbsPVConfig.releaseInstance();
            int emergentCoreVersion = TbsPVConfig.getInstance(f2244c).getEmergentCoreVersion();
            int i2 = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            long j4 = currentTimeMillis - j;
            long j5 = retryInterval * 1000;
            if (j4 <= j5 && ((emergentCoreVersion <= C4678o.m2633a().mo52385i(f2244c) || emergentCoreVersion <= i2) && (!TbsShareManager.isThirdPartyApp(f2244c) || j2 <= 0 || currentTimeMillis - j2 <= j5 || j3 >= 11))) {
                if (!TbsShareManager.isThirdPartyApp(f2244c) || TbsShareManager.findCoreForThirdPartyApp(f2244c) != 0 || m2367e()) {
                    if (c == null || d == 0 || a == null) {
                        if (TbsShareManager.isThirdPartyApp(f2244c)) {
                            str = "timeNow - timeLastCheck is " + j4 + " TbsShareManager.findCoreForThirdPartyApp(sAppContext) is " + TbsShareManager.findCoreForThirdPartyApp(f2244c) + " sendRequestWithSameHostCoreVersion() is " + m2367e() + " appVersionName is " + c + " appVersionCode is " + d + " appMetadata is " + a + " oldAppVersionName is " + string + " oldAppVersionCode is " + i + " oldAppVersionMetadata is " + string2;
                            z4 = false;
                            z3 = z4;
                        }
                    } else if (c.equals(string)) {
                        if (d == i) {
                        }
                    }
                    str = null;
                    z4 = false;
                    z3 = z4;
                } else {
                    C4678o.m2633a().mo52377d(f2244c);
                }
            }
            str = null;
            z4 = true;
            z3 = z4;
        } else {
            str = null;
            z3 = true;
        }
        if (!z3 && TbsShareManager.isThirdPartyApp(f2244c)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(f2244c).tbsLogInfo();
            tbsLogInfo.setErrorCode(-119);
            tbsLogInfo.setFailDetail(str);
            TbsLogReport.getInstance(f2244c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
        }
        return z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0384, code lost:
        if (r0 > 0) goto L_0x038a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02d6  */
    /* JADX WARNING: Removed duplicated region for block: B:315:0x0811  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0240 A[Catch:{ Exception -> 0x02a2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x024f  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x025b A[Catch:{ Exception -> 0x02b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x026d A[Catch:{ Exception -> 0x02b4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x027c  */
    @TargetApi(11)
    /* renamed from: a */
    private static boolean m2356a(String str, int i, boolean z, boolean z2, boolean z3) throws Exception {
        int i2;
        int i3;
        String str2;
        String str3;
        int i4;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        boolean z6;
        String str4;
        int i7;
        int i8;
        int i9;
        int i10;
        long j;
        long j2;
        int i11;
        int i12;
        boolean z7;
        int i13;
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
        int i14;
        boolean z9;
        int i15;
        boolean z10;
        String str7;
        String str8;
        Throwable th;
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.readResponse] response=" + str + "isNeedInstall=" + z3);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f2244c);
        if (TextUtils.isEmpty(str)) {
            instance.setDownloadInterruptCode(z ? -108 : -208);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.readResponse] return #1,response is empty...");
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        int i16 = jSONObject.getInt("RET");
        if (i16 != 0) {
            instance.setDownloadInterruptCode(z ? -109 : -209);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.readResponse] return #2,returnCode=" + i16);
            return false;
        }
        int i17 = jSONObject.getInt("RESPONSECODE");
        String string = jSONObject.getString("DOWNLOADURL");
        String optString = jSONObject.optString("URLLIST", "");
        int i18 = jSONObject.getInt("TBSAPKSERVERVERSION");
        int i19 = jSONObject.getInt("DOWNLOADMAXFLOW");
        int i20 = jSONObject.getInt("DOWNLOAD_MIN_FREE_SPACE");
        int i21 = jSONObject.getInt("DOWNLOAD_SUCCESS_MAX_RETRYTIMES");
        int i22 = jSONObject.getInt("DOWNLOAD_FAILED_MAX_RETRYTIMES");
        long j3 = jSONObject.getLong("DOWNLOAD_SINGLE_TIMEOUT");
        long j4 = jSONObject.getLong("TBSAPKFILESIZE");
        long optLong = jSONObject.optLong("RETRY_INTERVAL", 0);
        int optInt = jSONObject.optInt("FLOWCTR", -1);
        try {
            i2 = jSONObject.getInt("USEBBACKUPVER");
        } catch (Exception unused) {
            i2 = 0;
        }
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(i2));
        if (!z || !QbSdk.f2132i || !TbsShareManager.isThirdPartyApp(f2244c)) {
            i3 = i20;
        } else {
            try {
                i3 = i20;
                try {
                    TbsExtensionFunctionManager.getInstance().setFunctionEnable(f2244c, TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME, jSONObject.optInt("BUGLY", 0) == 1);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                i3 = i20;
                TbsLog.m2975i("qbsdk", "throwable:" + th.toString());
                if (z) {
                }
                str8 = jSONObject.getString("PKGMD5");
                try {
                    i6 = jSONObject.getInt("RESETX5");
                    try {
                        i5 = jSONObject.getInt("UPLOADLOG");
                        try {
                            if (!jSONObject.has("RESETTOKEN")) {
                            }
                        } catch (Exception unused2) {
                            str7 = "";
                            z6 = false;
                            z10 = true;
                            str2 = str8;
                            str4 = str7;
                            z5 = z10;
                            str3 = optString;
                            i4 = i19;
                            z4 = true;
                            i7 = jSONObject.getInt("RESETDECOUPLECORE");
                            i8 = jSONObject.getInt("RESETTODECOUPLECORE");
                            synchronized (f2247f) {
                            }
                        }
                        try {
                            if (jSONObject.has("SETTOKEN")) {
                            }
                            if (!jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK")) {
                            }
                            str2 = str8;
                            z5 = z10;
                            str3 = optString;
                            z4 = jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") || jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") != 0;
                            str4 = str7;
                            i4 = i19;
                        } catch (Exception unused3) {
                            z10 = true;
                            str2 = str8;
                            str4 = str7;
                            z5 = z10;
                            str3 = optString;
                            i4 = i19;
                            z4 = true;
                            i7 = jSONObject.getInt("RESETDECOUPLECORE");
                            i8 = jSONObject.getInt("RESETTODECOUPLECORE");
                            synchronized (f2247f) {
                            }
                        }
                    } catch (Exception unused4) {
                        str7 = "";
                        z6 = false;
                        i5 = 0;
                        z10 = true;
                        str2 = str8;
                        str4 = str7;
                        z5 = z10;
                        str3 = optString;
                        i4 = i19;
                        z4 = true;
                        i7 = jSONObject.getInt("RESETDECOUPLECORE");
                        i8 = jSONObject.getInt("RESETTODECOUPLECORE");
                        synchronized (f2247f) {
                        }
                    }
                } catch (Exception unused5) {
                    str7 = "";
                    z6 = false;
                    i6 = 0;
                    i5 = 0;
                    z10 = true;
                    str2 = str8;
                    str4 = str7;
                    z5 = z10;
                    str3 = optString;
                    i4 = i19;
                    z4 = true;
                    i7 = jSONObject.getInt("RESETDECOUPLECORE");
                    i8 = jSONObject.getInt("RESETTODECOUPLECORE");
                    synchronized (f2247f) {
                    }
                }
                i7 = jSONObject.getInt("RESETDECOUPLECORE");
                i8 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f2247f) {
                }
            }
        }
        if (z) {
            try {
                int optInt2 = jSONObject.optInt("TEMPLATESWITCH", 0);
                boolean z11 = (optInt2 & 1) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(f2244c, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME, z11);
                TbsLog.m2980w(LOGTAG, "useCookieCompatiable:" + z11);
                boolean z12 = (optInt2 & 2) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(f2244c, TbsExtensionFunctionManager.DISABLE_GET_APK_VERSION_SWITCH_FILE_NAME, z12);
                TbsLog.m2980w(LOGTAG, "disableGetApkVersionByReadFile:" + z12);
                boolean z13 = (optInt2 & 4) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(f2244c, TbsExtensionFunctionManager.DISABLE_UNPREINIT, z13);
                QbSdk.setDisableUnpreinitBySwitch(z13);
                TbsLog.m2975i(LOGTAG, "disableUnpreinitBySwitch:" + z13);
                boolean z14 = (optInt2 & 8) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(f2244c, TbsExtensionFunctionManager.DISABLE_USE_HOST_BACKUP_CORE, z14);
                QbSdk.setDisableUseHostBackupCoreBySwitch(z14);
                TbsLog.m2975i(LOGTAG, "disableUseHostBackupCoreBySwitch:" + z14);
            } catch (Throwable th4) {
                TbsLog.m2975i("qbsdk", "throwable:" + th4.toString());
            }
        }
        try {
            str8 = jSONObject.getString("PKGMD5");
            i6 = jSONObject.getInt("RESETX5");
            i5 = jSONObject.getInt("UPLOADLOG");
            if (!jSONObject.has("RESETTOKEN")) {
                z6 = jSONObject.getInt("RESETTOKEN") != 0;
                str7 = "";
            } else {
                str7 = "";
                z6 = false;
            }
            if (jSONObject.has("SETTOKEN")) {
                str7 = jSONObject.getString("SETTOKEN");
            }
            if (!jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK")) {
                z10 = jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK") != 0;
            } else {
                z10 = true;
            }
            try {
                str2 = str8;
                z5 = z10;
                str3 = optString;
                z4 = jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") || jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") != 0;
                str4 = str7;
                i4 = i19;
            } catch (Exception unused6) {
                str2 = str8;
                str4 = str7;
                z5 = z10;
                str3 = optString;
                i4 = i19;
                z4 = true;
                i7 = jSONObject.getInt("RESETDECOUPLECORE");
                i8 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f2247f) {
                }
            }
        } catch (Exception unused7) {
            str7 = "";
            z6 = false;
            str8 = null;
            i6 = 0;
            i5 = 0;
            z10 = true;
            str2 = str8;
            str4 = str7;
            z5 = z10;
            str3 = optString;
            i4 = i19;
            z4 = true;
            i7 = jSONObject.getInt("RESETDECOUPLECORE");
            i8 = jSONObject.getInt("RESETTODECOUPLECORE");
            synchronized (f2247f) {
            }
        }
        try {
            i7 = jSONObject.getInt("RESETDECOUPLECORE");
        } catch (Exception unused8) {
            i7 = 0;
        }
        try {
            i8 = jSONObject.getInt("RESETTODECOUPLECORE");
        } catch (Exception unused9) {
            i8 = 0;
        }
        synchronized (f2247f) {
            if (z6) {
                i10 = i17;
                i9 = i18;
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
            } else {
                i10 = i17;
                i9 = i18;
            }
            if (!TextUtils.isEmpty(str4) && str4.length() == 96) {
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str4 + "&" + C4750g.m3069c());
            }
        }
        if (i6 == 1) {
            instance.setDownloadInterruptCode(z ? -110 : -210);
            QbSdk.reset(f2244c, i8 == 1);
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
            if (i7 == 1) {
                QbSdk.resetDecoupleCore(f2244c);
            }
            if (i5 == 1) {
                f2245d.removeMessages(104);
                Message.obtain(f2245d, 104).sendToTarget();
            }
            if (optInt == 1) {
                j2 = 604800;
                if (optLong <= 604800) {
                    j2 = optLong;
                }
                j = 0;
            } else {
                j = 0;
            }
            j2 = 86400;
            if (getRetryIntervalInSeconds() >= j) {
                j2 = getRetryIntervalInSeconds();
            }
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(j2));
            if (z) {
                try {
                    i15 = jSONObject.getInt("DECOUPLECOREVERSION");
                } catch (Exception unused10) {
                    i11 = 0;
                }
            } else {
                i15 = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
            }
            i11 = i15;
            try {
                i12 = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
            } catch (Exception unused11) {
                i12 = 0;
            }
            if (z && !TbsShareManager.isThirdPartyApp(f2244c) && i11 == 0) {
                i11 = C4678o.m2633a().mo52384h(f2244c);
            }
            TbsLog.m2975i(LOGTAG, "in response decoupleCoreVersion is " + i11);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(i11));
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i12));
            if (!TbsShareManager.isThirdPartyApp(f2244c)) {
                if (i11 > 0 && i11 != C4678o.m2633a().mo52384h(f2244c) && i11 == C4678o.m2633a().mo52385i(f2244c)) {
                    C4678o.m2633a().mo52390n(f2244c);
                } else if (i11 == 0) {
                    try {
                        FileUtil.m2954b(C4678o.m2633a().mo52392p(f2244c));
                    } catch (Throwable unused12) {
                    }
                }
            }
            if (!TextUtils.isEmpty(string) || !TbsShareManager.isThirdPartyApp(f2244c)) {
                TbsLog.m2975i(LOGTAG, "in response responseCode is " + i10);
                if (i10 == 0) {
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i10));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    Map<String, Object> map2 = instance.mSyncMap;
                    if (z) {
                        map2.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                    } else {
                        map2.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                        instance.setDownloadInterruptCode(-211);
                    }
                    instance.commit();
                    if (!TbsShareManager.isThirdPartyApp(f2244c)) {
                        startDecoupleCoreIfNeeded();
                    }
                    TbsLog.m2975i(LOGTAG, "[TbsDownloader.readResponse] return #5,responseCode=0");
                    return false;
                }
                int i23 = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                if (i23 > i9) {
                    f2248g.mo52330c();
                    C4678o.m2633a().mo52391o(f2244c);
                }
                if (!TbsShareManager.isThirdPartyApp(f2244c)) {
                    int e = C4678o.m2633a().mo52378e(f2244c, 0);
                    z7 = e >= i9;
                    TbsLog.m2975i(LOGTAG, "tmpCoreVersion is " + e + " tbsDownloadVersion is" + i9);
                    i13 = i;
                } else {
                    i13 = i;
                    z7 = false;
                }
                if ((i13 >= i9 || TextUtils.isEmpty(string) || z7) && i12 != 1) {
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                    if (z) {
                        if (TextUtils.isEmpty(string)) {
                            map = instance.mSyncMap;
                            i14 = -124;
                        } else {
                            map = instance.mSyncMap;
                            i14 = i9 <= 0 ? -125 : i13 >= i9 ? -127 : -112;
                        }
                        map.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i14));
                    } else {
                        int i24 = -212;
                        if (TextUtils.isEmpty(string)) {
                            i24 = -217;
                        } else if (i9 <= 0) {
                            i24 = -218;
                        } else if (i13 >= i9) {
                            i24 = -219;
                        }
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i24));
                        instance.setDownloadInterruptCode(i24);
                    }
                    instance.commit();
                    sb = new StringBuilder();
                    sb.append("version error or downloadUrl empty ,return ahead tbsLocalVersion=");
                    sb.append(i13);
                    sb.append(" tbsDownloadVersion=");
                    sb.append(i9);
                    sb.append(" tbsLastDownloadVersion=");
                    sb.append(i23);
                    sb.append(" downloadUrl=");
                    sb.append(string);
                } else {
                    if (!string.equals(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                        f2248g.mo52330c();
                        num = 0;
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, null);
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, null);
                    } else {
                        num = 0;
                    }
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i9));
                    TbsLog.m2975i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i9);
                    if (i9 > 0) {
                        if (i12 == 1) {
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                        } else {
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, num);
                        }
                        TbsLog.m2975i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i12);
                    }
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, str3);
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i10));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i4));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i3));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i21));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i22));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                    instance.commit();
                    if (str2 != null) {
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str2);
                    }
                    if (z2 || !z3 || !C4678o.m2633a().mo52370b(f2244c, i9)) {
                        if (!z2 && z3) {
                            if (f2248g.mo52325a(z2, i10 == 1 || i10 == 2)) {
                                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(f2244c).tbsLogInfo();
                                tbsLogInfo.setErrorCode(100);
                                tbsLogInfo.setFailDetail("use local backup apk in needDownload" + f2248g.f2515a);
                                if (m2352a(f2244c)) {
                                    tbsLogReport2 = TbsLogReport.getInstance(f2244c);
                                    eventType2 = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport2 = TbsLogReport.getInstance(f2244c);
                                    eventType2 = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport2.eventReport(eventType2, tbsLogInfo);
                                str5 = LOGTAG;
                                str6 = "[TbsDownloader.readResponse] ##7 set needDownload=false";
                            }
                        }
                        if (TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 || !f2248g.mo52324a()) {
                            if (!z) {
                                instance.setDownloadInterruptCode(-216);
                            }
                            z8 = true;
                            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                            TbsLog.m2975i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                            if (jSONObject.optInt("stop_pre_oat", 0) == z8) {
                                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z8));
                            }
                            instance.commit();
                            return z8;
                        }
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(f2244c).tbsLogInfo();
                        tbsLogInfo2.setErrorCode(100);
                        tbsLogInfo2.setFailDetail("installDecoupleCoreFromBackup" + f2248g.f2515a);
                        if (m2352a(f2244c)) {
                            tbsLogReport = TbsLogReport.getInstance(f2244c);
                            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                        } else {
                            tbsLogReport = TbsLogReport.getInstance(f2244c);
                            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                        }
                        tbsLogReport.eventReport(eventType, tbsLogInfo2);
                        str5 = LOGTAG;
                        str6 = "[TbsDownloader.readResponse] ##8 set needDownload=false";
                    } else {
                        Map<String, Object> map3 = instance.mSyncMap;
                        if (z) {
                            map3.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -113);
                        } else {
                            map3.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -213);
                            instance.setDownloadInterruptCode(-213);
                        }
                        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        str5 = LOGTAG;
                        str6 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
                    }
                    TbsLog.m2975i(str5, str6);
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
                    TbsShareManager.writeCoreInfoForThirdPartyApp(f2244c, i9, false);
                } else {
                    z9 = false;
                }
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.readResponse] return #4,current app is third app...");
                return z9;
            }
        }
        TbsLog.m2975i(LOGTAG, sb.toString());
        return false;
    }

    /* renamed from: b */
    protected static File m2359b(int i) {
        StringBuilder sb;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i2 = 0;
        while (i2 < length) {
            String str = coreProviderAppList[i2];
            File file2 = new File(FileUtil.m2936a(f2244c, str, 4, false), getOverSea(f2244c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            if (!file2.exists() || C4725a.m2988a(f2244c, file2) != i) {
                file2 = new File(FileUtil.m2936a(f2244c, str, 4, false), "x5.tbs.decouple");
                if (!file2.exists() || C4725a.m2988a(f2244c, file2) != i) {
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
            TbsLog.m2975i(LOGTAG, sb.toString());
            return file2;
        }
        return file;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ad  */
    /* renamed from: b */
    static String m2360b(Context context) {
        String str;
        String replaceAll;
        String str2;
        if (!TextUtils.isEmpty(f2243b)) {
            return f2243b;
        }
        Locale locale = Locale.getDefault();
        StringBuffer stringBuffer = new StringBuffer();
        String str3 = Build.VERSION.RELEASE;
        try {
            str3 = new String(str3.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
        } catch (Exception unused) {
        }
        if (str3 != null && str3.length() > 0) {
            stringBuffer.append(str3);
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
                str2 = country.toLowerCase();
            }
            if ("REL".equals(Build.VERSION.CODENAME)) {
                String str4 = Build.MODEL;
                try {
                    str4 = new String(str4.getBytes(Key.STRING_CHARSET_NAME), "ISO8859-1");
                } catch (Exception unused2) {
                }
                if (str4 == null) {
                    stringBuffer.append("; ");
                } else if (str4.length() > 0) {
                    stringBuffer.append("; ");
                    stringBuffer.append(str4);
                }
            }
            str = Build.ID;
            if (str == null) {
                str = "";
            }
            replaceAll = str.replaceAll("[一-龥]", "");
            if (replaceAll != null) {
                stringBuffer.append(" Build/");
                replaceAll = "00";
            } else {
                if (replaceAll.length() > 0) {
                    stringBuffer.append(" Build/");
                }
                String format = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
                f2243b = format;
                return format;
            }
            stringBuffer.append(replaceAll);
            String format2 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
            f2243b = format2;
            return format2;
        }
        str2 = "en";
        stringBuffer.append(str2);
        if ("REL".equals(Build.VERSION.CODENAME)) {
        }
        str = Build.ID;
        if (str == null) {
        }
        replaceAll = str.replaceAll("[一-龥]", "");
        if (replaceAll != null) {
        }
        stringBuffer.append(replaceAll);
        String format22 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
        f2243b = format22;
        return format22;
    }

    /* renamed from: b */
    private static void m2361b(JSONArray jSONArray) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int a = C4678o.m2633a().mo52353a(TbsShareManager.getHostCorePathAppDefined());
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
                jSONArray.put(a);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0343 A[Catch:{ all -> 0x03b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x036b A[Catch:{ all -> 0x03b3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x03ba  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03bd  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0251  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0285  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02c2  */
    /* renamed from: b */
    public static boolean m2362b(final boolean z, boolean z2, boolean z3, boolean z4) {
        Map<String, Object> map;
        boolean z5;
        int i;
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
            instance5 = TbsDownloadUpload.getInstance(f2244c);
            instance5.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 144);
        } else {
            if (!z3) {
                instance5 = TbsDownloadUpload.getInstance(f2244c);
                instance5.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_5));
            }
            map = QbSdk.f2137n;
            if (map != null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.f2137n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
                if (!C4678o.m2633a().mo52374c(f2244c)) {
                    TbsLog.m2975i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
                    if (z) {
                        instance3 = TbsDownloadUpload.getInstance(f2244c);
                        instance3.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_7));
                    } else {
                        if (!z3) {
                            instance3 = TbsDownloadUpload.getInstance(f2244c);
                            instance3.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_7));
                        }
                        return false;
                    }
                    instance3.commit();
                    return false;
                }
                final TbsDownloadConfig instance6 = TbsDownloadConfig.getInstance(f2244c);
                String str2 = "x5.oversea.tbs.org";
                File file = new File(FileUtil.m2935a(f2244c, 1), getOverSea(f2244c) ? str2 : getBackupFileName(false));
                File file2 = new File(FileUtil.m2935a(f2244c, 2), getOverSea(f2244c) ? str2 : getBackupFileName(false));
                File file3 = new File(FileUtil.m2935a(f2244c, 3), getOverSea(f2244c) ? str2 : getBackupFileName(false));
                String a = FileUtil.m2935a(f2244c, 4);
                if (!getOverSea(f2244c)) {
                    str2 = getBackupFileName(false);
                }
                File file4 = new File(a, str2);
                if (!file4.exists()) {
                    if (file3.exists()) {
                        file3.renameTo(file4);
                    } else if (file2.exists()) {
                        file2.renameTo(file4);
                    } else if (file.exists()) {
                        file.renameTo(file4);
                    }
                }
                if (f2246e == null) {
                    f2246e = C4726b.m3005b();
                    instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, f2246e);
                    instance6.commit();
                }
                if (!TextUtils.isEmpty(f2246e)) {
                    Matcher matcher = null;
                    try {
                        matcher = Pattern.compile("i686|mips|x86_64").matcher(f2246e);
                    } catch (Exception unused) {
                    }
                    if (matcher != null && matcher.find()) {
                        if (TbsShareManager.isThirdPartyApp(f2244c)) {
                            TbsLog.m2973e(LOGTAG, "don't support x86 devices,skip send request");
                            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(f2244c).tbsLogInfo();
                            if (z) {
                                instance6.setDownloadInterruptCode(-104);
                                tbsLogInfo.setErrorCode(-104);
                            } else {
                                instance6.setDownloadInterruptCode(-205);
                                tbsLogInfo.setErrorCode(-205);
                            }
                            tbsLogInfo.setFailDetail("mycpu is " + f2246e);
                            TbsLogReport.getInstance(f2244c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                        } else if (z) {
                            instance6.setDownloadInterruptCode(-104);
                        } else {
                            instance6.setDownloadInterruptCode(-205);
                        }
                        z5 = true;
                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, C4726b.m3008c(f2244c));
                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(C4726b.m3009d(f2244c)));
                        instance6.commit();
                        JSONObject a2 = m2349a(z, z2, z3);
                        i = a2.getInt("TBSV");
                        if (!z5 || i != -1) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!TbsShareManager.isThirdPartyApp(f2244c)) {
                                z6 = z5;
                                jSONObject = a2;
                                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(currentTimeMillis - instance6.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0) < instance6.getRetryInterval() * 1000 ? instance6.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0) + 1 : 1));
                            } else {
                                z6 = z5;
                                jSONObject = a2;
                            }
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis));
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, C4726b.m3008c(f2244c));
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(C4726b.m3009d(f2244c)));
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, C4726b.m2998a(f2244c, TBS_METADATA));
                            instance6.commit();
                            if (z6) {
                                if (z) {
                                    instance = TbsDownloadUpload.getInstance(f2244c);
                                    instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_8));
                                } else if (z3) {
                                    return false;
                                } else {
                                    instance = TbsDownloadUpload.getInstance(f2244c);
                                    instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_8));
                                }
                                instance.commit();
                                return false;
                            }
                        } else {
                            jSONObject = a2;
                        }
                        if (i == -1 || z3) {
                            String d = C4757m.m3105a(f2244c).mo52640d();
                            TbsLog.m2975i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + d);
                            if (!z) {
                                TbsDownloadUpload instance7 = TbsDownloadUpload.getInstance(f2244c);
                                instance7.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_9));
                                instance7.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 1);
                                instance7.commit();
                                str = "sendRequest query 148";
                            } else {
                                if (!z3) {
                                    TbsDownloadUpload instance8 = TbsDownloadUpload.getInstance(f2244c);
                                    instance8.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_9));
                                    instance8.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 1);
                                    instance8.commit();
                                    str = "sendRequest download 168";
                                }
                                z7 = false;
                                return m2356a(C4748f.m3058a(d, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new C4748f.AbstractC4749a() {
                                    /* class com.tencent.smtt.sdk.TbsDownloader.C46203 */

                                    @Override // com.tencent.smtt.utils.C4748f.AbstractC4749a
                                    /* renamed from: a */
                                    public void mo51786a(int i) {
                                        TbsDownloadConfig tbsDownloadConfig;
                                        int i2;
                                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                        instance6.commit();
                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
                                        if (TbsShareManager.isThirdPartyApp(TbsDownloader.f2244c) && i == 200) {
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
                                }, false), i, z, z2, z4);
                            }
                            TbsLog.m2975i(LOGTAG, str);
                            z7 = false;
                            try {
                                return m2356a(C4748f.m3058a(d, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new C4748f.AbstractC4749a() {
                                    /* class com.tencent.smtt.sdk.TbsDownloader.C46203 */

                                    @Override // com.tencent.smtt.utils.C4748f.AbstractC4749a
                                    /* renamed from: a */
                                    public void mo51786a(int i) {
                                        TbsDownloadConfig tbsDownloadConfig;
                                        int i2;
                                        instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                        instance6.commit();
                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
                                        if (TbsShareManager.isThirdPartyApp(TbsDownloader.f2244c) && i == 200) {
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
                                }, false), i, z, z2, z4);
                            } catch (Throwable th2) {
                                th = th2;
                                th.printStackTrace();
                                instance6.setDownloadInterruptCode(!z ? -106 : -206);
                                return z7;
                            }
                        } else {
                            if (z) {
                                instance2 = TbsDownloadUpload.getInstance(f2244c);
                                instance2.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_10));
                            } else {
                                if (!z3) {
                                    instance2 = TbsDownloadUpload.getInstance(f2244c);
                                    instance2.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_10));
                                }
                                return false;
                            }
                            instance2.commit();
                            return false;
                        }
                    }
                }
                z5 = false;
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, C4726b.m3008c(f2244c));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(C4726b.m3009d(f2244c)));
                instance6.commit();
                JSONObject a22 = m2349a(z, z2, z3);
                try {
                    i = a22.getInt("TBSV");
                } catch (Exception unused2) {
                    i = -1;
                }
                if (!z5) {
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                if (!TbsShareManager.isThirdPartyApp(f2244c)) {
                }
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis2));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, C4726b.m3008c(f2244c));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(C4726b.m3009d(f2244c)));
                instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, C4726b.m2998a(f2244c, TBS_METADATA));
                instance6.commit();
                if (z6) {
                }
                if (i == -1) {
                }
                try {
                    String d2 = C4757m.m3105a(f2244c).mo52640d();
                    TbsLog.m2975i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + d2);
                    if (!z) {
                    }
                    TbsLog.m2975i(LOGTAG, str);
                    z7 = false;
                    return m2356a(C4748f.m3058a(d2, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new C4748f.AbstractC4749a() {
                        /* class com.tencent.smtt.sdk.TbsDownloader.C46203 */

                        @Override // com.tencent.smtt.utils.C4748f.AbstractC4749a
                        /* renamed from: a */
                        public void mo51786a(int i) {
                            TbsDownloadConfig tbsDownloadConfig;
                            int i2;
                            instance6.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                            instance6.commit();
                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i);
                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.f2244c) && i == 200) {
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
                    }, false), i, z, z2, z4);
                } catch (Throwable th3) {
                    th = th3;
                    z7 = false;
                    th.printStackTrace();
                    instance6.setDownloadInterruptCode(!z ? -106 : -206);
                    return z7;
                }
            } else {
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
                if (z) {
                    instance4 = TbsDownloadUpload.getInstance(f2244c);
                    instance4.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_6));
                } else {
                    if (!z3) {
                        instance4 = TbsDownloadUpload.getInstance(f2244c);
                        instance4.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_6));
                    }
                    return false;
                }
                instance4.commit();
                return false;
            }
        }
        instance5.commit();
        map = QbSdk.f2137n;
        if (map != null) {
        }
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
        if (!C4678o.m2633a().mo52374c(f2244c)) {
        }
    }

    @TargetApi(11)
    /* renamed from: c */
    static void m2363c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        C4674l.m2580c(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    /* renamed from: c */
    private static void m2364c(JSONArray jSONArray) {
        StringBuilder sb;
        boolean z;
        if (!TbsPVConfig.getInstance(f2244c).isDisableHostBackupCore()) {
            String[] f = m2368f();
            for (String str : f) {
                int backupCoreVersion = TbsShareManager.getBackupCoreVersion(f2244c, str);
                boolean z2 = true;
                if (backupCoreVersion > 0) {
                    Context packageContext = TbsShareManager.getPackageContext(f2244c, str, false);
                    if (packageContext != null && !C4678o.m2633a().mo52381f(packageContext)) {
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str);
                        TbsLog.m2973e(LOGTAG, sb.toString());
                    } else if (m2353a(f2244c, backupCoreVersion)) {
                        TbsLog.m2975i(LOGTAG, "add addBackupVersionToJsonData,version+" + backupCoreVersion + " is in black list");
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
                            jSONArray.put(backupCoreVersion);
                        }
                    }
                }
                int backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(f2244c, str);
                if (backupDecoupleCoreVersion > 0) {
                    Context packageContext2 = TbsShareManager.getPackageContext(f2244c, str, false);
                    if (packageContext2 == null || C4678o.m2633a().mo52381f(packageContext2)) {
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
                            jSONArray.put(backupDecoupleCoreVersion);
                        }
                    } else {
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str);
                        TbsLog.m2973e(LOGTAG, sb.toString());
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static boolean m2365c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(f2244c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: d */
    private static synchronized void m2366d() {
        synchronized (TbsDownloader.class) {
            if (f2249h == null) {
                f2249h = HandlerThreadC4677n.m2627a();
                try {
                    f2248g = new C4674l(f2244c);
                    f2245d = new Handler(f2249h.getLooper()) {
                        /* class com.tencent.smtt.sdk.TbsDownloader.HandlerC46192 */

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
                                            boolean b = TbsDownloader.m2362b(true, false, false, message.arg2 == 1);
                                            Object obj = message.obj;
                                            if (obj != null && (obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.m2975i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b);
                                                String str2 = (TbsDownloader.f2244c == null || TbsDownloader.f2244c.getApplicationContext() == null || TbsDownloader.f2244c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.f2244c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b && !z2) {
                                                    if (TbsConfig.APP_WX.equals(str2) || TbsConfig.APP_QQ.equals(str2)) {
                                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b, TbsDownloadConfig.getInstance(TbsDownloader.f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.f2244c) && b) {
                                                TbsDownloader.startDownload(TbsDownloader.f2244c);
                                                return;
                                            }
                                            return;
                                        case 101:
                                            break;
                                        case 102:
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a = TbsShareManager.isThirdPartyApp(TbsDownloader.f2244c) ? TbsShareManager.m2418a(TbsDownloader.f2244c, false) : C4678o.m2633a().mo52389m(TbsDownloader.f2244c);
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a);
                                            TbsDownloader.f2248g.mo52322a(a);
                                            TbsLogReport.getInstance(TbsDownloader.f2244c).dailyReport();
                                            return;
                                        case 103:
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                            if (message.arg1 == 0) {
                                                C4678o.m2633a().mo52360a((Context) message.obj, true);
                                                return;
                                            } else {
                                                C4678o.m2633a().mo52360a((Context) message.obj, false);
                                                return;
                                            }
                                        case 104:
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                            TbsLogReport.getInstance(TbsDownloader.f2244c).reportTbsLog();
                                            return;
                                        default:
                                            return;
                                    }
                                } else if (TbsDownloader.f2248g != null) {
                                    TbsDownloader.f2248g.mo52333f();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            if (Apn.getApnType(TbsDownloader.f2244c) == 3 || QbSdk.getDownloadWithoutWifi()) {
                                FileLock fileLock = null;
                                if (!TbsShareManager.isThirdPartyApp(TbsDownloader.f2244c)) {
                                    fileOutputStream = FileUtil.m2952b(TbsDownloader.f2244c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (fileOutputStream != null) {
                                        fileLock = FileUtil.m2937a(TbsDownloader.f2244c, fileOutputStream);
                                        if (fileLock == null) {
                                            QbSdk.f2136m.onDownloadFinish(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING);
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                                            TbsDownloadConfig.getInstance(TbsDownloader.f2244c).setDownloadInterruptCode(-203);
                                            str = "MSG_START_DOWNLOAD_DECOUPLECORE return #1";
                                        }
                                    } else if (FileUtil.m2942a(TbsDownloader.f2244c)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f2244c).setDownloadInterruptCode(-204);
                                        str = "MSG_START_DOWNLOAD_DECOUPLECORE return #2";
                                    }
                                } else {
                                    fileOutputStream = null;
                                }
                                boolean z3 = message.arg1 == 1;
                                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(TbsDownloader.f2244c);
                                if (TbsDownloader.m2362b(false, z3, 108 == message.what, true)) {
                                    if (z3 && C4678o.m2633a().mo52370b(TbsDownloader.f2244c, TbsDownloadConfig.getInstance(TbsDownloader.f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        QbSdk.f2136m.onDownloadFinish(122);
                                        instance.setDownloadInterruptCode(-213);
                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                        FileUtil.m2941a(fileLock, fileOutputStream);
                                        return;
                                    } else if (instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f2244c).setDownloadInterruptCode(-215);
                                        C4674l lVar = TbsDownloader.f2248g;
                                        if (108 != message.what) {
                                            z = false;
                                        }
                                        lVar.mo52327b(z3, z);
                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                        FileUtil.m2941a(fileLock, fileOutputStream);
                                        return;
                                    }
                                }
                                QbSdk.f2136m.onDownloadFinish(110);
                                TbsLog.m2975i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                FileUtil.m2941a(fileLock, fileOutputStream);
                                return;
                            }
                            str = "not wifi,no need send request";
                            TbsLog.m2975i(TbsDownloader.LOGTAG, str);
                        }
                    };
                } catch (Exception unused) {
                    f2250i = true;
                    TbsLog.m2973e(LOGTAG, "TbsApkDownloader init has Exception");
                }
            }
        }
    }

    /* renamed from: e */
    private static boolean m2367e() {
        try {
            return TbsDownloadConfig.getInstance(f2244c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(m2369g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    private static String[] m2368f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{f2244c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = f2244c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.m2430f(f2244c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[(length + 1)];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    /* renamed from: g */
    private static JSONArray m2369g() {
        if (!TbsShareManager.isThirdPartyApp(f2244c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        m2350a(jSONArray);
        m2364c(jSONArray);
        m2361b(jSONArray);
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return z ? C4726b.m3010d() ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : C4726b.m3010d() ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return C4678o.m2633a().mo52384h(f2244c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return C4678o.m2633a().mo52384h(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!f2252k) {
                f2252k = true;
                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
                if (instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    f2251j = instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                    TbsLog.m2975i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + f2251j);
                }
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + f2251j);
            }
            z = f2251j;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return f2253l;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return f2249h;
    }

    /* renamed from: h */
    private static boolean m2370h() {
        int i;
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f2244c);
        if (instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= instance.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.m2976i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i = -115;
        } else if (instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= instance.getDownloadFailedMaxRetrytimes()) {
            TbsLog.m2976i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i = -116;
        } else if (!FileUtil.m2955b(f2244c)) {
            TbsLog.m2976i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i = -117;
        } else {
            if (System.currentTimeMillis() - instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0) <= 86400000) {
                long j = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0);
                TbsLog.m2975i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j);
                if (j >= instance.getDownloadMaxflow()) {
                    TbsLog.m2976i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i = -120;
                }
            }
            return true;
        }
        instance.setDownloadInterruptCode(i);
        return false;
    }

    public static boolean isDownloadForeground() {
        C4674l lVar = f2248g;
        return lVar != null && lVar.mo52331d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.isDownloading] is " + f2242a);
            z = f2242a;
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
        TbsLog.m2975i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        TbsDownloadUpload.clear();
        TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
        instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_1));
        instance.commit();
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        TbsLog.initIfNeed(context);
        if (C4678o.f2543b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#1,return " + false);
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1));
            instance.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        f2244c = context.getApplicationContext();
        TbsDownloadConfig instance2 = TbsDownloadConfig.getInstance(f2244c);
        instance2.setDownloadInterruptCode(-100);
        if (!m2354a(f2244c, z)) {
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#2,return " + false);
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 141);
            instance.commit();
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2));
            instance.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        m2366d();
        if (f2250i) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            instance2.setDownloadInterruptCode(-105);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#3,return " + false);
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 142);
            instance.commit();
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3));
            instance.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a = m2355a(f2244c, z2, false);
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a);
        if (a) {
            m2351a(z2, tbsDownloaderCallback, z3);
            instance2.setDownloadInterruptCode(-114);
        } else {
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_4));
            instance.commit();
        }
        f2245d.removeMessages(102);
        Message.obtain(f2245d, 102).sendToTarget();
        if (QbSdk.f2126c || !TbsShareManager.isThirdPartyApp(context)) {
            z4 = instance2.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + z4);
            z5 = (z4 || TbsShareManager.isThirdPartyApp(context)) ? instance2.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z5 = false;
            z4 = false;
        }
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z5 + ",hasNeedDownloadKey=" + z4);
        if (!z5) {
            int m = C4678o.m2633a().mo52389m(f2244c);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + m + ",needSendRequest=" + a);
            if (a || m <= 0) {
                f2245d.removeMessages(103);
                ((m > 0 || a) ? Message.obtain(f2245d, 103, 1, 0, f2244c) : Message.obtain(f2245d, 103, 0, 0, f2244c)).sendToTarget();
                i = -121;
            } else {
                i = -119;
            }
            instance2.setDownloadInterruptCode(i);
        } else if (!m2370h()) {
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z5 = false;
        } else {
            instance2.setDownloadInterruptCode(-118);
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload]#6");
        }
        if (!a && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z5);
        instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z5 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4));
        instance.commit();
        return z5;
    }

    public static boolean needDownloadDecoupleCore() {
        int i;
        if (TbsShareManager.isThirdPartyApp(f2244c) || m2352a(f2244c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(f2244c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0) >= TbsDownloadConfig.getInstance(f2244c).getRetryInterval() * 1000 && (i = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i != C4678o.m2633a().mo52384h(f2244c) && TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        f2244c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        if (!m2354a(f2244c, z)) {
            return false;
        }
        int m = C4678o.m2633a().mo52389m(context);
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + m);
        if (m > 0) {
            return false;
        }
        boolean z2 = true;
        if (m2355a(f2244c, false, true)) {
            return true;
        }
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f2244c);
        boolean contains = instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z3);
        if (!z3 || !m2370h()) {
            z2 = false;
        }
        TbsLog.m2975i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z2);
        return z2;
    }

    public static void pauseDownload() {
        TbsLog.m2975i(LOGTAG, "called pauseDownload,downloader=" + f2248g);
        C4674l lVar = f2248g;
        if (lVar != null) {
            lVar.mo52332e();
        }
    }

    public static void resumeDownload() {
        TbsLog.m2975i(LOGTAG, "called resumeDownload,downloader=" + f2248g);
        Handler handler = f2245d;
        if (handler != null) {
            handler.removeMessages(109);
            f2245d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            f2244c = context.getApplicationContext();
        }
    }

    public static void setRetryIntervalInSeconds(Context context, long j) {
        if (context != null) {
            if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
                f2253l = j;
            }
            TbsLog.m2975i(LOGTAG, "mRetryIntervalInSeconds is " + f2253l);
        }
    }

    public static boolean startDecoupleCoreIfNeeded() {
        StringBuilder sb;
        int i;
        TbsLog.m2975i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(f2244c)) {
            return false;
        }
        TbsLog.m2975i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        if (m2352a(f2244c) || f2245d == null) {
            return false;
        }
        TbsLog.m2975i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        long j = TbsDownloadConfig.getInstance(f2244c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0);
        if (System.currentTimeMillis() - j < TbsDownloadConfig.getInstance(f2244c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.m2975i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i2 = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        if (i2 <= 0 || i2 == C4678o.m2633a().mo52384h(f2244c)) {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" getTbsCoreShareDecoupleCoreVersion is ");
            i = C4678o.m2633a().mo52384h(f2244c);
        } else if (TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2 || TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
            TbsLog.m2975i(LOGTAG, "startDecoupleCoreIfNeeded #4");
            f2242a = true;
            f2245d.removeMessages(108);
            Message obtain = Message.obtain(f2245d, 108, QbSdk.f2136m);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(f2244c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
            return true;
        } else {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is ");
            sb.append(TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            sb.append(" deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" KEY_TBS_DOWNLOAD_V_TYPE is ");
            i = TbsDownloadConfig.getInstance(f2244c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        sb.append(i);
        TbsLog.m2975i(LOGTAG, sb.toString());
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
            instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_1));
            instance.commit();
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + f2244c);
            if (C4678o.f2543b) {
                instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_2));
                instance.commit();
                return;
            }
            int i = 1;
            f2242a = true;
            f2244c = context.getApplicationContext();
            TbsDownloadConfig.getInstance(f2244c).setDownloadInterruptCode(-200);
            if (Build.VERSION.SDK_INT < 8) {
                QbSdk.f2136m.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(f2244c).setDownloadInterruptCode(-201);
                instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_3));
                instance.commit();
                return;
            }
            m2366d();
            if (f2250i) {
                QbSdk.f2136m.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(f2244c).setDownloadInterruptCode(-202);
                instance.f2234a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_4));
                instance.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            f2245d.removeMessages(101);
            f2245d.removeMessages(100);
            Message obtain = Message.obtain(f2245d, 101, QbSdk.f2136m);
            if (!z) {
                i = 0;
            }
            obtain.arg1 = i;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (!f2250i) {
            TbsLog.m2975i(LOGTAG, "[TbsDownloader.stopDownload]");
            C4674l lVar = f2248g;
            if (lVar != null) {
                lVar.mo52326b();
            }
            Handler handler = f2245d;
            if (handler != null) {
                handler.removeMessages(100);
                f2245d.removeMessages(101);
                f2245d.removeMessages(108);
            }
        }
    }
}
