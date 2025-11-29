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
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsListener;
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
import com.tomatolive.library.http.utils.EncryptUtil;
import com.tomatolive.library.utils.DateUtils;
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

/* loaded from: classes3.dex */
public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";

    /* renamed from: a  reason: collision with root package name */
    static boolean f1709a = false;

    /* renamed from: b  reason: collision with root package name */
    private static String f1710b = null;
    private static Context c = null;
    private static Handler d = null;
    private static String e = null;
    private static Object f = new byte[0];
    private static l g = null;
    private static HandlerThread h = null;
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = false;
    private static long l = -1;

    /* loaded from: classes3.dex */
    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static File a(int i2) {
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
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            String a2 = FileUtil.a(c, str, 4, false);
            File file = z ? new File(a2, getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false)) : new File(a2, "x5.tbs.decouple");
            if (file.exists()) {
                long a3 = a.a(c, file);
                if (a3 > 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (jSONArray.optInt(i2) == a3) {
                            z2 = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (!z2) {
                        jSONArray.put(a3);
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
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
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
                        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(c);
                        tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_LOCAL_CORE_VERSION, -1);
                        tbsDownloadUpload.commit();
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
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, g3.toString());
                tbsDownloadConfig.commit();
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
            jSONObject.put("APPVN", a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
            jSONObject.put("APPVC", tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
            jSONObject.put("APPMETA", a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
            jSONObject.put("TBSSDKV", 43967);
            jSONObject.put("TBSV", i3);
            jSONObject.put("DOWNLOADDECOUPLECORE", z3 ? 1 : 0);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(z3 ? 1 : 0));
            tbsDownloadConfig.commit();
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
        String[] f2;
        boolean z;
        String[] f3 = f();
        int length = f3.length;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= length) {
                break;
            }
            String str = f3[i2];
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
        for (String str2 : f()) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, int i2) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i2 > 0 && i2 < 45114;
    }

    private static boolean a(Context context, boolean z) {
        int i2;
        int i3;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i2 = -102;
        } else if (!QbSdk.c && TbsShareManager.isThirdPartyApp(c) && !c()) {
            return false;
        } else {
            if (!tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !TbsConfig.APP_WX.equals(context.getApplicationInfo().packageName)) {
                    TbsLog.i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                tbsDownloadConfig.commit();
                j = z;
                TbsLog.i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || (i3 = Build.VERSION.SDK_INT) == 16 || i3 == 17 || i3 == 18) {
                Matcher matcher = null;
                e = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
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
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x019b, code lost:
        if (r9.equals(r6) != false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(Context context, boolean z, boolean z2) {
        boolean z3;
        String str;
        boolean z4;
        final TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        e.a().a(1000, new e.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.1
            @Override // com.tencent.smtt.sdk.e.a
            public void a(String str2) {
                Log.e("TBSEmergency", "Execute command [1000](" + str2 + "), force tbs downloader request");
                SharedPreferences.Editor edit = TbsDownloadConfig.this.mPreferences.edit();
                edit.putLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
                edit.apply();
                edit.commit();
            }
        });
        if (!z) {
            String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null);
            int i2 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0);
            String string2 = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null);
            String c2 = b.c(c);
            int d2 = b.d(c);
            String a2 = b.a(c, TBS_METADATA);
            TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] appVersionName=" + c2 + " oldAppVersionName=" + string + " appVersionCode=" + d2 + " oldAppVersionCode=" + i2 + " appMetadata=" + a2 + " oldAppVersionMetadata=" + string2);
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, 0L);
            StringBuilder sb = new StringBuilder();
            sb.append("[TbsDownloader.needSendQueryRequest] timeLastCheck=");
            sb.append(j2);
            sb.append(" timeNow=");
            sb.append(currentTimeMillis);
            TbsLog.i(LOGTAG, sb.toString());
            if (z2) {
                boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK);
                TbsLog.i(LOGTAG, "[TbsDownloader.needSendQueryRequest] hasLaskCheckKey=" + contains);
                if (contains && j2 == 0) {
                    j2 = currentTimeMillis;
                }
            }
            long j3 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, 0L);
            long j4 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
            long retryInterval = tbsDownloadConfig.getRetryInterval();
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

    /* JADX WARN: Can't wrap try/catch for region: R(20:16|(2:304|17)|19|(1:35)(6:298|25|26|(1:28)(1:29)|292|30)|(10:296|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)(1:48)|49|(1:51)(1:52)|53)|56|294|57|300|58|(3:316|59|(10:318|60|(3:62|(1:64)(1:65)|66)(1:67)|308|68|(1:70)|71|(3:73|(1:75)(1:76)|77)(1:78)|306|79))|(2:81|(12:83|85|302|94|310|96|98|2d5|109|(4:(1:112)(1:113)|114|(1:116)(1:117)|118)(21:(1:122)|(1:124)|125|(1:127)|(1:129)|130|(3:132|(1:134)|135)(1:137)|138|139|(1:141)|142|312|(1:144)(1:146)|145|288|148|(1:154)|155|(1:(1:(2:314|164))(1:162))|166|(2:176|(6:178|(1:180)(1:181)|182|(1:184)|185|186)(5:187|(1:189)|190|(3:192|(1:194)(1:195)|196)(1:197)|(3:204|(3:206|(1:208)(2:210|(1:212)(1:(1:214)(1:215)))|209)(3:216|(1:218)(1:(1:220)(1:(1:222)))|223)|224)(13:225|(1:227)(1:228)|229|(3:231|(1:233)(1:234)|235)|236|(1:238)|239|(4:250|(4:253|(1:258)(1:257)|259|(3:261|(1:263)(1:264)|265))|266|(6:(1:276)|277|278|(1:280)|281|282)(3:270|(1:272)(1:273)|274))(3:244|(1:246)(1:247)|248)|249|278|(0)|281|282)))(4:170|(1:172)(1:173)|174|175))|119|120))|84|85|302|94|310|96|98|2d5) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:16|304|17|19|(1:35)(6:298|25|26|(1:28)(1:29)|292|30)|(10:296|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)(1:48)|49|(1:51)(1:52)|53)|56|294|57|300|58|(3:316|59|(10:318|60|(3:62|(1:64)(1:65)|66)(1:67)|308|68|(1:70)|71|(3:73|(1:75)(1:76)|77)(1:78)|306|79))|(2:81|(12:83|85|302|94|310|96|98|2d5|109|(4:(1:112)(1:113)|114|(1:116)(1:117)|118)(21:(1:122)|(1:124)|125|(1:127)|(1:129)|130|(3:132|(1:134)|135)(1:137)|138|139|(1:141)|142|312|(1:144)(1:146)|145|288|148|(1:154)|155|(1:(1:(2:314|164))(1:162))|166|(2:176|(6:178|(1:180)(1:181)|182|(1:184)|185|186)(5:187|(1:189)|190|(3:192|(1:194)(1:195)|196)(1:197)|(3:204|(3:206|(1:208)(2:210|(1:212)(1:(1:214)(1:215)))|209)(3:216|(1:218)(1:(1:220)(1:(1:222)))|223)|224)(13:225|(1:227)(1:228)|229|(3:231|(1:233)(1:234)|235)|236|(1:238)|239|(4:250|(4:253|(1:258)(1:257)|259|(3:261|(1:263)(1:264)|265))|266|(6:(1:276)|277|278|(1:280)|281|282)(3:270|(1:272)(1:273)|274))(3:244|(1:246)(1:247)|248)|249|278|(0)|281|282)))(4:170|(1:172)(1:173)|174|175))|119|120))|84|85|302|94|310|96|98|2d5) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0384, code lost:
        if (r0 > 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02c9, code lost:
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02d2, code lost:
        r1 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0240 A[Catch: Exception -> 0x02a2, TRY_LEAVE, TryCatch #15 {Exception -> 0x02a2, blocks: (B:60:0x0237, B:62:0x0240), top: B:318:0x0237 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x025b A[Catch: Exception -> 0x02b4, TryCatch #10 {Exception -> 0x02b4, blocks: (B:68:0x0252, B:70:0x025b, B:71:0x0264, B:73:0x026d), top: B:308:0x0252 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x026d A[Catch: Exception -> 0x02b4, TRY_LEAVE, TryCatch #10 {Exception -> 0x02b4, blocks: (B:68:0x0252, B:70:0x025b, B:71:0x0264, B:73:0x026d), top: B:308:0x0252 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0287 A[Catch: Exception -> 0x02b6, TRY_LEAVE, TryCatch #9 {Exception -> 0x02b6, blocks: (B:79:0x027e, B:81:0x0287), top: B:306:0x027e }] */
    @TargetApi(11)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
        long j2;
        int i10;
        int i11;
        boolean z7;
        int i12;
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
        int i13;
        boolean z9;
        boolean z10;
        String str7;
        String str8;
        boolean z11;
        Throwable th;
        TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] response=" + str + "isNeedInstall=" + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (TextUtils.isEmpty(str)) {
            tbsDownloadConfig.setDownloadInterruptCode(z ? -108 : -208);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #1,response is empty...");
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        int i14 = jSONObject.getInt("RET");
        if (i14 != 0) {
            tbsDownloadConfig.setDownloadInterruptCode(z ? -109 : -209);
            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #2,returnCode=" + i14);
            return false;
        }
        int i15 = jSONObject.getInt("RESPONSECODE");
        String string = jSONObject.getString("DOWNLOADURL");
        String optString = jSONObject.optString("URLLIST", "");
        int i16 = jSONObject.getInt("TBSAPKSERVERVERSION");
        int i17 = jSONObject.getInt("DOWNLOADMAXFLOW");
        int i18 = jSONObject.getInt("DOWNLOAD_MIN_FREE_SPACE");
        int i19 = jSONObject.getInt("DOWNLOAD_SUCCESS_MAX_RETRYTIMES");
        int i20 = jSONObject.getInt("DOWNLOAD_FAILED_MAX_RETRYTIMES");
        long j3 = jSONObject.getLong("DOWNLOAD_SINGLE_TIMEOUT");
        long j4 = jSONObject.getLong("TBSAPKFILESIZE");
        long optLong = jSONObject.optLong("RETRY_INTERVAL", 0L);
        int optInt = jSONObject.optInt("FLOWCTR", -1);
        try {
            i3 = jSONObject.getInt("USEBBACKUPVER");
        } catch (Exception unused) {
            i3 = 0;
        }
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, Integer.valueOf(i3));
        if (!z || !QbSdk.i || !TbsShareManager.isThirdPartyApp(c)) {
            i4 = i18;
        } else {
            try {
                i4 = i18;
                try {
                    TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.BUGLY_SWITCH_FILE_NAME, jSONObject.optInt("BUGLY", 0) == 1);
                } catch (Throwable th2) {
                    th = th2;
                    TbsLog.i("qbsdk", "throwable:" + th.toString());
                    if (z) {
                    }
                    str8 = jSONObject.getString("PKGMD5");
                    i7 = jSONObject.getInt("RESETX5");
                    i6 = jSONObject.getInt("UPLOADLOG");
                    if (!jSONObject.has("RESETTOKEN")) {
                    }
                    try {
                        if (jSONObject.has("SETTOKEN")) {
                        }
                        if (!jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK")) {
                        }
                        try {
                            if (jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT")) {
                            }
                            z11 = true;
                            str2 = str8;
                            z5 = z10;
                            str3 = optString;
                            z4 = z11;
                            str4 = str7;
                            i5 = i17;
                        } catch (Exception unused2) {
                            str2 = str8;
                            str4 = str7;
                            z5 = z10;
                            str3 = optString;
                            i5 = i17;
                            z4 = true;
                            int i21 = jSONObject.getInt("RESETDECOUPLECORE");
                            int i22 = jSONObject.getInt("RESETTODECOUPLECORE");
                            synchronized (f) {
                            }
                        }
                    } catch (Exception unused3) {
                        z10 = true;
                        str2 = str8;
                        str4 = str7;
                        z5 = z10;
                        str3 = optString;
                        i5 = i17;
                        z4 = true;
                        int i212 = jSONObject.getInt("RESETDECOUPLECORE");
                        int i222 = jSONObject.getInt("RESETTODECOUPLECORE");
                        synchronized (f) {
                        }
                    }
                    int i2122 = jSONObject.getInt("RESETDECOUPLECORE");
                    int i2222 = jSONObject.getInt("RESETTODECOUPLECORE");
                    synchronized (f) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                i4 = i18;
            }
        }
        if (z) {
            try {
                int optInt2 = jSONObject.optInt("TEMPLATESWITCH", 0);
                boolean z12 = (optInt2 & 1) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME, z12);
                TbsLog.w(LOGTAG, "useCookieCompatiable:" + z12);
                boolean z13 = (optInt2 & 2) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_GET_APK_VERSION_SWITCH_FILE_NAME, z13);
                TbsLog.w(LOGTAG, "disableGetApkVersionByReadFile:" + z13);
                boolean z14 = (optInt2 & 4) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_UNPREINIT, z14);
                QbSdk.setDisableUnpreinitBySwitch(z14);
                TbsLog.i(LOGTAG, "disableUnpreinitBySwitch:" + z14);
                boolean z15 = (optInt2 & 8) != 0;
                TbsExtensionFunctionManager.getInstance().setFunctionEnable(c, TbsExtensionFunctionManager.DISABLE_USE_HOST_BACKUP_CORE, z15);
                QbSdk.setDisableUseHostBackupCoreBySwitch(z15);
                TbsLog.i(LOGTAG, "disableUseHostBackupCoreBySwitch:" + z15);
            } catch (Throwable th4) {
                TbsLog.i("qbsdk", "throwable:" + th4.toString());
            }
        }
        try {
            str8 = jSONObject.getString("PKGMD5");
        } catch (Exception unused4) {
            str7 = "";
            z6 = false;
            str8 = null;
        }
        try {
            i7 = jSONObject.getInt("RESETX5");
        } catch (Exception unused5) {
            str7 = "";
            z6 = false;
            i7 = 0;
            i6 = 0;
            z10 = true;
            str2 = str8;
            str4 = str7;
            z5 = z10;
            str3 = optString;
            i5 = i17;
            z4 = true;
            int i21222 = jSONObject.getInt("RESETDECOUPLECORE");
            int i22222 = jSONObject.getInt("RESETTODECOUPLECORE");
            synchronized (f) {
            }
        }
        try {
            i6 = jSONObject.getInt("UPLOADLOG");
            try {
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
            } catch (Exception unused6) {
                str7 = "";
                z6 = false;
            }
        } catch (Exception unused7) {
            str7 = "";
            z6 = false;
            i6 = 0;
            z10 = true;
            str2 = str8;
            str4 = str7;
            z5 = z10;
            str3 = optString;
            i5 = i17;
            z4 = true;
            int i212222 = jSONObject.getInt("RESETDECOUPLECORE");
            int i222222 = jSONObject.getInt("RESETTODECOUPLECORE");
            synchronized (f) {
            }
        }
        if (jSONObject.has("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT")) {
            if (jSONObject.getInt("ENABLE_LOAD_RENAME_FILE_LOCK_WAIT") == 0) {
                z11 = false;
                str2 = str8;
                z5 = z10;
                str3 = optString;
                z4 = z11;
                str4 = str7;
                i5 = i17;
                int i2122222 = jSONObject.getInt("RESETDECOUPLECORE");
                int i2222222 = jSONObject.getInt("RESETTODECOUPLECORE");
                synchronized (f) {
                    if (z6) {
                        i8 = i15;
                        i9 = i16;
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                    } else {
                        i8 = i15;
                        i9 = i16;
                    }
                    if (!TextUtils.isEmpty(str4) && str4.length() == 96) {
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, str4 + "&" + g.c());
                    }
                }
                if (i7 == 1) {
                    tbsDownloadConfig.setDownloadInterruptCode(z ? -110 : -210);
                    QbSdk.reset(c, i2222222 == 1);
                    sb = new StringBuilder();
                    sb.append("[TbsDownloader.readResponse] return #3,needResetTbs=1,isQuery=");
                    sb.append(z);
                } else {
                    if (!z5) {
                        tbsDownloadConfig.setTbsCoreLoadRenameFileLockEnable(z5);
                    }
                    if (!z4) {
                        tbsDownloadConfig.setTbsCoreLoadRenameFileLockWaitEnable(z4);
                    }
                    if (i2122222 == 1) {
                        QbSdk.resetDecoupleCore(c);
                    }
                    if (i6 == 1) {
                        d.removeMessages(104);
                        Message.obtain(d, 104).sendToTarget();
                    }
                    long j5 = TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
                    if (optInt == 1) {
                        j5 = 604800;
                        if (optLong <= 604800) {
                            j5 = optLong;
                        }
                        j2 = 0;
                    } else {
                        j2 = 0;
                    }
                    if (getRetryIntervalInSeconds() >= j2) {
                        j5 = getRetryIntervalInSeconds();
                    }
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RETRY_INTERVAL, Long.valueOf(j5));
                    try {
                        i10 = z ? jSONObject.getInt("DECOUPLECOREVERSION") : TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                    } catch (Exception unused8) {
                        i10 = 0;
                    }
                    try {
                        i11 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0);
                    } catch (Exception unused9) {
                        i11 = 0;
                    }
                    if (z && !TbsShareManager.isThirdPartyApp(c) && i10 == 0) {
                        i10 = o.a().h(c);
                    }
                    TbsLog.i(LOGTAG, "in response decoupleCoreVersion is " + i10);
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, Integer.valueOf(i10));
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(i11));
                    if (!TbsShareManager.isThirdPartyApp(c)) {
                        if (i10 > 0 && i10 != o.a().h(c) && i10 == o.a().i(c)) {
                            o.a().n(c);
                        } else if (i10 == 0) {
                            try {
                                FileUtil.b(o.a().p(c));
                            } catch (Throwable unused10) {
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(string) || !TbsShareManager.isThirdPartyApp(c)) {
                        int i23 = i9;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("in response responseCode is ");
                        int i24 = i8;
                        sb2.append(i24);
                        TbsLog.i(LOGTAG, sb2.toString());
                        if (i24 == 0) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i24));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                            Map<String, Object> map2 = tbsDownloadConfig.mSyncMap;
                            if (z) {
                                map2.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -111);
                            } else {
                                map2.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -211);
                                tbsDownloadConfig.setDownloadInterruptCode(-211);
                            }
                            tbsDownloadConfig.commit();
                            if (!TbsShareManager.isThirdPartyApp(c)) {
                                startDecoupleCoreIfNeeded();
                            }
                            TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] return #5,responseCode=0");
                            return false;
                        }
                        int i25 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
                        if (i25 > i23) {
                            g.c();
                            o.a().o(c);
                        }
                        if (!TbsShareManager.isThirdPartyApp(c)) {
                            int e2 = o.a().e(c, 0);
                            z7 = e2 >= i23;
                            TbsLog.i(LOGTAG, "tmpCoreVersion is " + e2 + " tbsDownloadVersion is" + i23);
                            i12 = i2;
                        } else {
                            i12 = i2;
                            z7 = false;
                        }
                        if ((i12 >= i23 || TextUtils.isEmpty(string) || z7) && i11 != 1) {
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                            if (z) {
                                if (TextUtils.isEmpty(string)) {
                                    map = tbsDownloadConfig.mSyncMap;
                                    i13 = -124;
                                } else {
                                    map = tbsDownloadConfig.mSyncMap;
                                    i13 = i23 <= 0 ? -125 : i12 >= i23 ? -127 : -112;
                                }
                                map.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i13));
                            } else {
                                int i26 = -212;
                                if (TextUtils.isEmpty(string)) {
                                    i26 = -217;
                                } else if (i23 <= 0) {
                                    i26 = -218;
                                } else if (i12 >= i23) {
                                    i26 = -219;
                                }
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(i26));
                                tbsDownloadConfig.setDownloadInterruptCode(i26);
                            }
                            tbsDownloadConfig.commit();
                            sb = new StringBuilder();
                            sb.append("version error or downloadUrl empty ,return ahead tbsLocalVersion=");
                            sb.append(i12);
                            sb.append(" tbsDownloadVersion=");
                            sb.append(i23);
                            sb.append(" tbsLastDownloadVersion=");
                            sb.append(i25);
                            sb.append(" downloadUrl=");
                            sb.append(string);
                        } else {
                            if (!string.equals(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null))) {
                                g.c();
                                num = 0;
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, null);
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, null);
                            } else {
                                num = 0;
                            }
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i23));
                            TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V is " + i23);
                            if (i23 > 0) {
                                if (i11 == 1) {
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 1);
                                } else {
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, num);
                                }
                                TbsLog.i(LOGTAG, "put KEY_TBS_DOWNLOAD_V_TYPE is " + i11);
                            }
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, str3);
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i24));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MAXFLOW, Integer.valueOf(i5));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_MIN_FREE_SPACE, Integer.valueOf(i4));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_MAX_RETRYTIMES, Integer.valueOf(i19));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_MAX_RETRYTIMES, Integer.valueOf(i20));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SINGLE_TIMEOUT, Long.valueOf(j3));
                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j4));
                            tbsDownloadConfig.commit();
                            String str9 = str2;
                            if (str9 != null) {
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, str9);
                            }
                            if (z2 || !z3 || !o.a().b(c, i23)) {
                                if (!z2 && z3) {
                                    if (g.a(z2, i24 == 1 || i24 == 2)) {
                                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                        TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(c).tbsLogInfo();
                                        tbsLogInfo.setErrorCode(100);
                                        tbsLogInfo.setFailDetail("use local backup apk in needDownload" + g.f1835a);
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
                                        tbsDownloadConfig.setDownloadInterruptCode(-216);
                                    }
                                    z8 = true;
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsLog.i(LOGTAG, "[TbsDownloader.readResponse] ##9 set needDownload=true");
                                    if (jSONObject.optInt("stop_pre_oat", 0) == z8) {
                                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, Boolean.valueOf(z8));
                                    }
                                    tbsDownloadConfig.commit();
                                    return z8;
                                }
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(c).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(100);
                                tbsLogInfo2.setFailDetail("installDecoupleCoreFromBackup" + g.f1835a);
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
                                Map<String, Object> map3 = tbsDownloadConfig.mSyncMap;
                                if (z) {
                                    map3.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -113);
                                } else {
                                    map3.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -213);
                                    tbsDownloadConfig.setDownloadInterruptCode(-213);
                                }
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                                str5 = LOGTAG;
                                str6 = "[TbsDownloader.readResponse] ##6 set needDownload=false";
                            }
                            TbsLog.i(str5, str6);
                            z8 = true;
                            if (jSONObject.optInt("stop_pre_oat", 0) == z8) {
                            }
                            tbsDownloadConfig.commit();
                            return z8;
                        }
                    } else {
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
                        tbsDownloadConfig.commit();
                        if (z) {
                            z9 = false;
                            TbsShareManager.writeCoreInfoForThirdPartyApp(c, i9, false);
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
        }
        z11 = true;
        str2 = str8;
        z5 = z10;
        str3 = optString;
        z4 = z11;
        str4 = str7;
        i5 = i17;
        int i21222222 = jSONObject.getInt("RESETDECOUPLECORE");
        int i22222222 = jSONObject.getInt("RESETTODECOUPLECORE");
        synchronized (f) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static File b(int i2) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(Context context) {
        String str;
        String replaceAll;
        String str2;
        if (!TextUtils.isEmpty(f1710b)) {
            return f1710b;
        }
        Locale locale = Locale.getDefault();
        StringBuffer stringBuffer = new StringBuffer();
        String str3 = Build.VERSION.RELEASE;
        try {
            str3 = new String(str3.getBytes("UTF-8"), "ISO8859-1");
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
                    str4 = new String(str4.getBytes("UTF-8"), "ISO8859-1");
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
                f1710b = format;
                return format;
            }
            stringBuffer.append(replaceAll);
            String format2 = String.format("Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1", stringBuffer);
            f1710b = format2;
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
        f1710b = format22;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(35:30|(1:32)(1:33)|34|(1:36)(1:37)|38|(1:40)(1:41)|42|(1:44)|45|(2:47|(1:49)(2:50|(1:52)(2:53|(1:55))))|56|(1:58)|59|(4:61|135|62|(9:67|(3:69|(1:71)(1:72)|73)(1:(1:75)(1:76))|77|79|133|80|(4:86|(3:88|(1:90)(1:91)|92)(1:93)|94|(3:(1:97)(1:(1:100)(1:138))|98|101))(1:84)|85|(10:131|110|(1:112)(7:(1:115)|116|117|129|118|119|137)|113|116|117|129|118|119|137)(3:(1:105)(2:(1:108)|109)|106|109)))|78|79|133|80|(0)|86|(0)(0)|94|(0)|85|(0)|131|110|(0)(0)|113|116|117|129|118|119|137) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0237, code lost:
        r13 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0343 A[Catch: all -> 0x03b3, TryCatch #1 {all -> 0x03b3, blocks: (B:110:0x0322, B:112:0x0343, B:113:0x0367, B:115:0x036d, B:116:0x0392), top: B:131:0x0322 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(final boolean z, boolean z2, boolean z3, boolean z4) {
        Map<String, Object> map;
        boolean z5;
        int i2;
        JSONObject jSONObject;
        boolean z6;
        TbsDownloadUpload tbsDownloadUpload;
        boolean z7;
        Throwable th;
        String str;
        TbsDownloadUpload tbsDownloadUpload2;
        TbsDownloadUpload tbsDownloadUpload3;
        TbsDownloadUpload tbsDownloadUpload4;
        TbsDownloadUpload tbsDownloadUpload5;
        if (z) {
            tbsDownloadUpload5 = TbsDownloadUpload.getInstance(c);
            tbsDownloadUpload5.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 144);
        } else {
            if (!z3) {
                tbsDownloadUpload5 = TbsDownloadUpload.getInstance(c);
                tbsDownloadUpload5.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_5));
            }
            map = QbSdk.n;
            if (map != null || !map.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
                if (!o.a().c(c)) {
                    TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- isTbsLocalInstalled!");
                    if (z) {
                        tbsDownloadUpload3 = TbsDownloadUpload.getInstance(c);
                        tbsDownloadUpload3.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_7));
                    } else {
                        if (!z3) {
                            tbsDownloadUpload3 = TbsDownloadUpload.getInstance(c);
                            tbsDownloadUpload3.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_7));
                        }
                        return false;
                    }
                    tbsDownloadUpload3.commit();
                    return false;
                }
                final TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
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
                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, e);
                    tbsDownloadConfig.commit();
                }
                try {
                    try {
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
                                        tbsDownloadConfig.setDownloadInterruptCode(-104);
                                        tbsLogInfo.setErrorCode(-104);
                                    } else {
                                        tbsDownloadConfig.setDownloadInterruptCode(-205);
                                        tbsLogInfo.setErrorCode(-205);
                                    }
                                    tbsLogInfo.setFailDetail("mycpu is " + e);
                                    TbsLogReport.getInstance(c).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                                } else if (z) {
                                    tbsDownloadConfig.setDownloadInterruptCode(-104);
                                } else {
                                    tbsDownloadConfig.setDownloadInterruptCode(-205);
                                }
                                z5 = true;
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                                tbsDownloadConfig.commit();
                                JSONObject a3 = a(z, z2, z3);
                                i2 = a3.getInt("TBSV");
                                if (!z5 || i2 != -1) {
                                    long currentTimeMillis = System.currentTimeMillis();
                                    if (!TbsShareManager.isThirdPartyApp(c)) {
                                        z6 = z5;
                                        jSONObject = a3;
                                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, Long.valueOf(currentTimeMillis - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L) < tbsDownloadConfig.getRetryInterval() * 1000 ? tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L) + 1 : 1L));
                                    } else {
                                        z6 = z5;
                                        jSONObject = a3;
                                    }
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis));
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, b.a(c, TBS_METADATA));
                                    tbsDownloadConfig.commit();
                                    if (z6) {
                                        if (z) {
                                            tbsDownloadUpload = TbsDownloadUpload.getInstance(c);
                                            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_8));
                                        } else if (z3) {
                                            return false;
                                        } else {
                                            tbsDownloadUpload = TbsDownloadUpload.getInstance(c);
                                            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_8));
                                        }
                                        tbsDownloadUpload.commit();
                                        return false;
                                    }
                                } else {
                                    jSONObject = a3;
                                }
                                if (i2 == -1 || z3) {
                                    String d2 = m.a(c).d();
                                    TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + d2);
                                    if (!z) {
                                        TbsDownloadUpload tbsDownloadUpload6 = TbsDownloadUpload.getInstance(c);
                                        tbsDownloadUpload6.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_9));
                                        tbsDownloadUpload6.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 1);
                                        tbsDownloadUpload6.commit();
                                        str = "sendRequest query 148";
                                    } else {
                                        if (!z3) {
                                            TbsDownloadUpload tbsDownloadUpload7 = TbsDownloadUpload.getInstance(c);
                                            tbsDownloadUpload7.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_9));
                                            tbsDownloadUpload7.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 1);
                                            tbsDownloadUpload7.commit();
                                            str = "sendRequest download 168";
                                        }
                                        z7 = false;
                                        return a(f.a(d2, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new f.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.3
                                            @Override // com.tencent.smtt.utils.f.a
                                            public void a(int i3) {
                                                TbsDownloadConfig tbsDownloadConfig2;
                                                int i4;
                                                TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                                TbsDownloadConfig.this.commit();
                                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i3);
                                                if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i3 == 200) {
                                                    TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                                    TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                                    TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                                    TbsDownloadConfig.this.commit();
                                                }
                                                if (i3 >= 300) {
                                                    if (z) {
                                                        tbsDownloadConfig2 = TbsDownloadConfig.this;
                                                        i4 = -107;
                                                    } else {
                                                        tbsDownloadConfig2 = TbsDownloadConfig.this;
                                                        i4 = -207;
                                                    }
                                                    tbsDownloadConfig2.setDownloadInterruptCode(i4);
                                                }
                                            }
                                        }, false), i2, z, z2, z4);
                                    }
                                    TbsLog.i(LOGTAG, str);
                                    z7 = false;
                                    return a(f.a(d2, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new f.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.3
                                        @Override // com.tencent.smtt.utils.f.a
                                        public void a(int i3) {
                                            TbsDownloadConfig tbsDownloadConfig2;
                                            int i4;
                                            TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                            TbsDownloadConfig.this.commit();
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i3);
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i3 == 200) {
                                                TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                                TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                                TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                                TbsDownloadConfig.this.commit();
                                            }
                                            if (i3 >= 300) {
                                                if (z) {
                                                    tbsDownloadConfig2 = TbsDownloadConfig.this;
                                                    i4 = -107;
                                                } else {
                                                    tbsDownloadConfig2 = TbsDownloadConfig.this;
                                                    i4 = -207;
                                                }
                                                tbsDownloadConfig2.setDownloadInterruptCode(i4);
                                            }
                                        }
                                    }, false), i2, z, z2, z4);
                                }
                                if (z) {
                                    tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                                    tbsDownloadUpload2.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_10));
                                } else {
                                    if (!z3) {
                                        tbsDownloadUpload2 = TbsDownloadUpload.getInstance(c);
                                        tbsDownloadUpload2.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_10));
                                    }
                                    return false;
                                }
                                tbsDownloadUpload2.commit();
                                return false;
                            }
                        }
                        return a(f.a(d2, jSONObject.toString().getBytes(EncryptUtil.CHARSET), new f.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.3
                            @Override // com.tencent.smtt.utils.f.a
                            public void a(int i3) {
                                TbsDownloadConfig tbsDownloadConfig2;
                                int i4;
                                TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_CHECK, Long.valueOf(System.currentTimeMillis()));
                                TbsDownloadConfig.this.commit();
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.sendRequest] httpResponseCode=" + i3);
                                if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && i3 == 200) {
                                    TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_REQUEST_SUCCESS, Long.valueOf(System.currentTimeMillis()));
                                    TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, 0L);
                                    TbsDownloadConfig.this.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_COUNT_REQUEST_FAIL_IN_24HOURS, 0L);
                                    TbsDownloadConfig.this.commit();
                                }
                                if (i3 >= 300) {
                                    if (z) {
                                        tbsDownloadConfig2 = TbsDownloadConfig.this;
                                        i4 = -107;
                                    } else {
                                        tbsDownloadConfig2 = TbsDownloadConfig.this;
                                        i4 = -207;
                                    }
                                    tbsDownloadConfig2.setDownloadInterruptCode(i4);
                                }
                            }
                        }, false), i2, z, z2, z4);
                    } catch (Throwable th2) {
                        th = th2;
                        th.printStackTrace();
                        tbsDownloadConfig.setDownloadInterruptCode(z ? -106 : -206);
                        return z7;
                    }
                    String d22 = m.a(c).d();
                    TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] postUrl=" + d22);
                    if (!z) {
                    }
                    TbsLog.i(LOGTAG, str);
                    z7 = false;
                } catch (Throwable th3) {
                    th = th3;
                    z7 = false;
                }
                z5 = false;
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                tbsDownloadConfig.commit();
                JSONObject a32 = a(z, z2, z3);
                i2 = a32.getInt("TBSV");
                if (!z5) {
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                if (!TbsShareManager.isThirdPartyApp(c)) {
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_REQUEST_FAIL, Long.valueOf(currentTimeMillis2));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, b.c(c));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, Integer.valueOf(b.d(c)));
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, b.a(c, TBS_METADATA));
                tbsDownloadConfig.commit();
                if (z6) {
                }
                if (i2 == -1) {
                }
            } else {
                TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest] -- SET_SENDREQUEST_AND_UPLOAD is false");
                if (z) {
                    tbsDownloadUpload4 = TbsDownloadUpload.getInstance(c);
                    tbsDownloadUpload4.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_6));
                } else {
                    if (!z3) {
                        tbsDownloadUpload4 = TbsDownloadUpload.getInstance(c);
                        tbsDownloadUpload4.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_6));
                    }
                    return false;
                }
                tbsDownloadUpload4.commit();
                return false;
            }
        }
        tbsDownloadUpload5.commit();
        map = QbSdk.n;
        if (map != null) {
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.sendRequest]isQuery: " + z + " forDecoupleCore is " + z3);
        if (!o.a().c(c)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(11)
    public static void c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        l.c(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    private static void c(JSONArray jSONArray) {
        String[] f2;
        StringBuilder sb;
        boolean z;
        if (!TbsPVConfig.getInstance(c).isDisableHostBackupCore()) {
            for (String str : f()) {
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
                    d = new Handler(h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            FileOutputStream fileOutputStream;
                            String str;
                            int i2 = message.what;
                            boolean z = true;
                            if (i2 != 108) {
                                if (i2 != 109) {
                                    switch (i2) {
                                        case 100:
                                            boolean z2 = message.arg1 == 1;
                                            boolean b2 = TbsDownloader.b(true, false, false, message.arg2 == 1);
                                            Object obj = message.obj;
                                            if (obj != null && (obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b2);
                                                String str2 = (TbsDownloader.c == null || TbsDownloader.c.getApplicationContext() == null || TbsDownloader.c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b2 && !z2) {
                                                    if (TbsConfig.APP_WX.equals(str2) || TbsConfig.APP_QQ.equals(str2)) {
                                                        TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b2);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b2, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && b2) {
                                                TbsDownloader.startDownload(TbsDownloader.c);
                                                return;
                                            }
                                            return;
                                        case 101:
                                            break;
                                        case 102:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a2 = TbsShareManager.isThirdPartyApp(TbsDownloader.c) ? TbsShareManager.a(TbsDownloader.c, false) : o.a().m(TbsDownloader.c);
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a2);
                                            TbsDownloader.g.a(a2);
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
                                            QbSdk.m.onDownloadFinish(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING);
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
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.c);
                                if (TbsDownloader.b(false, z3, 108 == message.what, true)) {
                                    if (z3 && o.a().b(TbsDownloader.c, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        QbSdk.m.onDownloadFinish(122);
                                        tbsDownloadConfig.setDownloadInterruptCode(-213);
                                    } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-215);
                                        l lVar = TbsDownloader.g;
                                        if (108 != message.what) {
                                            z = false;
                                        }
                                        lVar.b(z3, z);
                                    }
                                    TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                    FileUtil.a(fileLock, fileOutputStream);
                                    return;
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
        String[] strArr = new String[length + 1];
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
                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    j = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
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
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i2 = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i2 = -116;
        } else if (!FileUtil.b(c)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i2 = -117;
        } else {
            if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= DateUtils.ONE_DAY_MILLIONS) {
                long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j2);
                if (j2 >= tbsDownloadConfig.getDownloadMaxflow()) {
                    TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i2 = -120;
                }
            }
            return true;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    public static boolean isDownloadForeground() {
        l lVar = g;
        return lVar != null && lVar.d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.i(LOGTAG, "[TbsDownloader.isDownloading] is " + f1709a);
            z = f1709a;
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
        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
        tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_1));
        tbsDownloadUpload.commit();
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        TbsLog.initIfNeed(context);
        if (o.f1842b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#1,return false");
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1));
            tbsDownloadUpload.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        c = context.getApplicationContext();
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        if (!a(c, z)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#2,return false");
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 141);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2));
            tbsDownloadUpload.commit();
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
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#3,return false");
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 142);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3));
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a2 = a(c, z2, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a2);
        if (a2) {
            a(z2, tbsDownloaderCallback, z3);
            tbsDownloadConfig.setDownloadInterruptCode(-114);
        } else {
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_4));
            tbsDownloadUpload.commit();
        }
        d.removeMessages(102);
        Message.obtain(d, 102).sendToTarget();
        if (QbSdk.c || !TbsShareManager.isThirdPartyApp(context)) {
            z4 = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + z4);
            z5 = (z4 || TbsShareManager.isThirdPartyApp(context)) ? tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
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
            tbsDownloadConfig.setDownloadInterruptCode(i2);
        } else if (!h()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z5 = false;
        } else {
            tbsDownloadConfig.setDownloadInterruptCode(-118);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#6");
        }
        if (!a2 && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z5);
        tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z5 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4));
        tbsDownloadUpload.commit();
        return z5;
    }

    public static boolean needDownloadDecoupleCore() {
        int i2;
        if (TbsShareManager.isThirdPartyApp(c) || a(c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000 && (i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i2 != o.a().h(c) && TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2;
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
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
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
        long j2 = TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L);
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
            f1709a = true;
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
            TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_1));
            tbsDownloadUpload.commit();
            TbsLog.i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + c);
            if (o.f1842b) {
                tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_2));
                tbsDownloadUpload.commit();
                return;
            }
            int i2 = 1;
            f1709a = true;
            c = context.getApplicationContext();
            TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-200);
            if (Build.VERSION.SDK_INT < 8) {
                QbSdk.m.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-201);
                tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_3));
                tbsDownloadUpload.commit();
                return;
            }
            d();
            if (i) {
                QbSdk.m.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(-202);
                tbsDownloadUpload.f1708a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.STARTDOWNLOAD_4));
                tbsDownloadUpload.commit();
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
