package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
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
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C3788a;
import com.tencent.smtt.utils.C3789b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";

    /* renamed from: a */
    public static boolean f10897a = false;

    /* renamed from: b */
    public static String f10898b = null;

    /* renamed from: c */
    public static Context f10899c = null;

    /* renamed from: d */
    public static Handler f10900d = null;

    /* renamed from: e */
    public static String f10901e = null;

    /* renamed from: f */
    public static Object f10902f = new byte[0];

    /* renamed from: g */
    public static C3737l f10903g = null;

    /* renamed from: h */
    public static HandlerThread f10904h = null;

    /* renamed from: i */
    public static boolean f10905i = false;

    /* renamed from: j */
    public static boolean f10906j = false;

    /* renamed from: k */
    public static boolean f10907k = false;

    /* renamed from: l */
    public static long f10908l = -1;

    /* loaded from: classes2.dex */
    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    /* renamed from: a */
    public static File m11954a(int i) {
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
            if (!str2.equals(f10899c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.m11371a(f10899c, str2, 4, false), getOverSea(f10899c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                if (!file.exists()) {
                    str = "can not find local backup core file";
                } else if (C3788a.m11321a(f10899c, file) == i) {
                    TbsLog.m11334i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                    break;
                } else {
                    str = "version is not match";
                }
                TbsLog.m11334i(LOGTAG, str);
            }
            i2++;
        }
        return file;
    }

    /* renamed from: a */
    public static String m11949a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static JSONArray m11946a(boolean z) {
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            String a = FileUtil.m11371a(f10899c, str, 4, false);
            File file = z ? new File(a, getOverSea(f10899c) ? "x5.oversea.tbs.org" : getBackupFileName(false)) : new File(a, "x5.tbs.decouple");
            if (file.exists()) {
                long a2 = C3788a.m11321a(f10899c, file);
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

    /* renamed from: a */
    public static JSONObject m11944a(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        int i3;
        int i4;
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.postJsonData]isQuery: " + z + " forDecoupleCore is " + z3);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f10899c);
        String b = m11940b(f10899c);
        String g = C3789b.m11296g(f10899c);
        String f = C3789b.m11297f(f10899c);
        String i5 = C3789b.m11294i(f10899c);
        String id = TimeZone.getDefault().getID();
        String str = id != null ? id : "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) f10899c.getSystemService("phone");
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
            if (C3739m.m11694a(f10899c).m11683c("tpatch_num") < 5) {
                jSONObject.put("REQUEST_TPATCH", 1);
            } else {
                jSONObject.put("REQUEST_TPATCH", 0);
            }
            jSONObject.put("TIMEZONEID", str);
            jSONObject.put("COUNTRYISO", id);
            if (C3789b.m11300d()) {
                i = 1;
                jSONObject.put("REQUEST_64", 1);
            } else {
                i = 1;
            }
            jSONObject.put("PROTOCOLVERSION", i);
            if (TbsShareManager.isThirdPartyApp(f10899c)) {
                i2 = QbSdk.f10781c ? TbsShareManager.m11882a(f10899c, false) : TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            } else {
                i2 = z3 ? C3741o.m11672a().m11618i(f10899c) : C3741o.m11672a().m11612m(f10899c);
                if (i2 == 0 && C3741o.m11672a().m11613l(f10899c)) {
                    i2 = -1;
                    if (TbsConfig.APP_QQ.equals(f10899c.getApplicationInfo().packageName)) {
                        TbsDownloadUpload.clear();
                        TbsDownloadUpload instance2 = TbsDownloadUpload.getInstance(f10899c);
                        instance2.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_LOCAL_CORE_VERSION, -1);
                        instance2.commit();
                        TbsPVConfig.releaseInstance();
                        if (TbsPVConfig.getInstance(f10899c).getLocalCoreVersionMoreTimes() == 1) {
                            i2 = C3741o.m11672a().m11618i(f10899c);
                        }
                    }
                }
                TbsLog.m11334i(LOGTAG, "[TbsDownloader.postJsonData] tbsLocalVersion=" + i2 + " isDownloadForeground=" + z2);
                if (z2 && !C3741o.m11672a().m11613l(f10899c)) {
                    i2 = 0;
                }
            }
            if (z) {
                jSONObject.put("FUNCTION", 2);
            } else {
                jSONObject.put("FUNCTION", i2 == 0 ? 0 : 1);
            }
            if (TbsShareManager.isThirdPartyApp(f10899c)) {
                JSONArray g2 = m11931g();
                jSONObject.put("TBSVLARR", g2);
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, g2.toString());
                instance.commit();
                if (QbSdk.f10781c) {
                    jSONObject.put("THIRDREQ", 1);
                }
            } else {
                JSONArray a = m11946a(z3);
                if (Apn.getApnType(f10899c) != 3 && a.length() != 0 && i2 == 0 && z) {
                    jSONObject.put("TBSBACKUPARR", a);
                }
            }
            jSONObject.put("APPN", f10899c.getPackageName());
            jSONObject.put("APPVN", m11949a(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
            jSONObject.put("APPVC", instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
            jSONObject.put("APPMETA", m11949a(instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
            jSONObject.put("TBSSDKV", 43967);
            jSONObject.put("TBSV", i2);
            jSONObject.put("DOWNLOADDECOUPLECORE", z3 ? 1 : 0);
            instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(z3 ? 1 : 0));
            instance.commit();
            if (i2 != 0) {
                jSONObject.put("TBSBACKUPV", f10903g.m11714c(z3));
            }
            jSONObject.put("CPU", f10901e);
            jSONObject.put("UA", b);
            jSONObject.put("IMSI", m11949a(g));
            jSONObject.put("IMEI", m11949a(f));
            jSONObject.put("ANDROID_ID", m11949a(i5));
            jSONObject.put("GUID", C3789b.m11298e(f10899c));
            if (!TbsShareManager.isThirdPartyApp(f10899c)) {
                if (i2 != 0) {
                    jSONObject.put("STATUS", QbSdk.m11982a(f10899c, i2) ? 0 : 1);
                } else {
                    jSONObject.put("STATUS", 0);
                }
                jSONObject.put("TBSDV", C3741o.m11672a().m11620h(f10899c));
            }
            boolean z5 = TbsDownloadConfig.getInstance(f10899c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
            Object a2 = QbSdk.m11977a(f10899c, "can_unlzma", (Bundle) null);
            if ((a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
                i3 = 1;
                z4 = !z5;
            } else {
                i3 = 1;
            }
            if (z4) {
                jSONObject.put("REQUEST_LZMA", i3);
            }
            if (getOverSea(f10899c)) {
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
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
        return jSONObject;
    }

    /* renamed from: a */
    public static void m11947a(JSONArray jSONArray) {
        String[] f;
        boolean z;
        String[] f2 = m11932f();
        int length = f2.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            String str = f2[i];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(f10899c, str);
            if (sharedTbsCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(f10899c, str, true);
                if (packageContext != null && !C3741o.m11672a().m11626f(packageContext)) {
                    TbsLog.m11336e(LOGTAG, "host check failed,packageName = " + str);
                } else if (m11952a(f10899c, sharedTbsCoreVersion)) {
                    TbsLog.m11334i(LOGTAG, "add CoreVersionToJsonData,version+" + sharedTbsCoreVersion + " is in black list");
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
        for (String str2 : m11932f()) {
            int coreShareDecoupleCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(f10899c, str2);
            if (coreShareDecoupleCoreVersion > 0) {
                Context packageContext2 = TbsShareManager.getPackageContext(f10899c, str2, true);
                if (packageContext2 == null || C3741o.m11672a().m11626f(packageContext2)) {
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
                    TbsLog.m11336e(LOGTAG, "host check failed,packageName = " + str2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m11945a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.queryConfig]");
        f10900d.removeMessages(100);
        Message obtain = Message.obtain(f10900d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    /* renamed from: a */
    public static boolean m11953a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    /* renamed from: a */
    public static boolean m11952a(Context context, int i) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i > 0 && i < 45114;
    }

    /* renamed from: a */
    public static boolean m11951a(Context context, boolean z) {
        int i;
        int i2;
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i = -102;
        } else if (!QbSdk.f10781c && TbsShareManager.isThirdPartyApp(f10899c) && !m11937c()) {
            return false;
        } else {
            if (!instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !TbsConfig.APP_WX.equals(context.getApplicationInfo().packageName)) {
                    TbsLog.m11334i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                instance.commit();
                f10906j = z;
                TbsLog.m11334i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || (i2 = Build.VERSION.SDK_INT) == 16 || i2 == 17 || i2 == 18) {
                Matcher matcher = null;
                f10901e = instance.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                if (TextUtils.isEmpty(f10901e)) {
                    return true;
                }
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(f10901e);
                } catch (Exception unused) {
                }
                if (matcher == null || !matcher.find()) {
                    return true;
                }
                TbsLog.m11336e(LOGTAG, "can not support x86 devices!!");
                i = -104;
            } else {
                TbsLog.m11334i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i = -103;
            }
        }
        instance.setDownloadInterruptCode(i);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0187, code lost:
        if (r9.equals(r6) != false) goto L_0x01f3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m11950a(android.content.Context r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m11950a(android.content.Context, boolean, boolean):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:16|304|17|19|(1:35)(6:298|25|26|(1:28)(1:29)|296|30)|(10:316|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)(1:48)|49|(1:51)(1:52)|53)|56|294|57|300|58|288|59|292|60|(3:62|(1:64)(1:65)|66)(1:67)|(7:310|68|(1:70)|71|(3:73|(1:75)(1:76)|77)(1:78)|308|79)|(2:81|(12:83|85|306|94|314|96|98|29d|109|(4:(1:112)(1:113)|114|(1:116)(1:117)|118)(21:(1:122)|(1:124)|125|(1:127)|(1:129)|130|(3:132|(1:134)|135)(1:137)|138|139|(1:141)|142|312|(1:144)(1:146)|145|290|148|(1:154)|155|(1:(1:(2:302|164))(1:162))|166|(2:176|(6:178|(1:180)(1:181)|182|(1:184)|185|186)(5:187|(1:189)|190|(3:192|(1:194)(1:195)|196)(1:197)|(3:204|(3:206|(1:208)(2:210|(1:212)(1:(1:214)(1:215)))|209)(3:216|(1:218)(1:(1:220)(1:(1:222)))|223)|224)(13:225|(1:227)(1:228)|229|(3:231|(1:233)(1:234)|235)|236|(1:238)|239|(4:250|(4:253|(1:258)(1:257)|259|(3:261|(1:263)(1:264)|265))|266|(6:(1:276)|277|278|(1:280)|281|282)(3:270|(1:272)(1:273)|274))(3:244|(1:246)(1:247)|248)|249|278|(0)|281|282)))(4:170|(1:172)(1:173)|174|175))|119|120))|84|85|306|94|314|96|98|29d) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:16|304|17|19|(1:35)(6:298|25|26|(1:28)(1:29)|296|30)|(10:316|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)(1:48)|49|(1:51)(1:52)|53)|56|294|57|300|58|288|59|292|60|(3:62|(1:64)(1:65)|66)(1:67)|310|68|(1:70)|71|(3:73|(1:75)(1:76)|77)(1:78)|308|79|(2:81|(12:83|85|306|94|314|96|98|29d|109|(4:(1:112)(1:113)|114|(1:116)(1:117)|118)(21:(1:122)|(1:124)|125|(1:127)|(1:129)|130|(3:132|(1:134)|135)(1:137)|138|139|(1:141)|142|312|(1:144)(1:146)|145|290|148|(1:154)|155|(1:(1:(2:302|164))(1:162))|166|(2:176|(6:178|(1:180)(1:181)|182|(1:184)|185|186)(5:187|(1:189)|190|(3:192|(1:194)(1:195)|196)(1:197)|(3:204|(3:206|(1:208)(2:210|(1:212)(1:(1:214)(1:215)))|209)(3:216|(1:218)(1:(1:220)(1:(1:222)))|223)|224)(13:225|(1:227)(1:228)|229|(3:231|(1:233)(1:234)|235)|236|(1:238)|239|(4:250|(4:253|(1:258)(1:257)|259|(3:261|(1:263)(1:264)|265))|266|(6:(1:276)|277|278|(1:280)|281|282)(3:270|(1:272)(1:273)|274))(3:244|(1:246)(1:247)|248)|249|278|(0)|281|282)))(4:170|(1:172)(1:173)|174|175))|119|120))|84|85|306|94|314|96|98|29d) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0346, code lost:
        if (r0 > 0) goto L_0x034c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0292, code lost:
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x029a, code lost:
        r1 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0211 A[Catch: Exception -> 0x026c, TRY_LEAVE, TryCatch #2 {Exception -> 0x026c, blocks: (B:60:0x0209, B:62:0x0211), top: B:292:0x0209 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022a A[Catch: Exception -> 0x027e, TryCatch #11 {Exception -> 0x027e, blocks: (B:68:0x0222, B:70:0x022a, B:71:0x0232, B:73:0x023a), top: B:310:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023a A[Catch: Exception -> 0x027e, TRY_LEAVE, TryCatch #11 {Exception -> 0x027e, blocks: (B:68:0x0222, B:70:0x022a, B:71:0x0232, B:73:0x023a), top: B:310:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0252 A[Catch: Exception -> 0x0280, TRY_LEAVE, TryCatch #10 {Exception -> 0x0280, blocks: (B:79:0x024a, B:81:0x0252), top: B:308:0x024a }] */
    @android.annotation.TargetApi(11)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m11948a(java.lang.String r33, int r34, boolean r35, boolean r36, boolean r37) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m11948a(java.lang.String, int, boolean, boolean, boolean):boolean");
    }

    /* renamed from: b */
    public static File m11941b(int i) {
        StringBuilder sb;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i2 = 0;
        while (i2 < length) {
            String str = coreProviderAppList[i2];
            File file2 = new File(FileUtil.m11371a(f10899c, str, 4, false), getOverSea(f10899c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            if (!file2.exists() || C3788a.m11321a(f10899c, file2) != i) {
                file2 = new File(FileUtil.m11371a(f10899c, str, 4, false), "x5.tbs.decouple");
                if (!file2.exists() || C3788a.m11321a(f10899c, file2) != i) {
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
            TbsLog.m11334i(LOGTAG, sb.toString());
            return file2;
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m11940b(android.content.Context r6) {
        /*
            java.lang.String r6 = "ISO8859-1"
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = com.tencent.smtt.sdk.TbsDownloader.f10898b
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x000f
            java.lang.String r6 = com.tencent.smtt.sdk.TbsDownloader.f10898b
            return r6
        L_0x000f:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r3 = android.os.Build.VERSION.RELEASE
            java.lang.String r4 = new java.lang.String     // Catch: Exception -> 0x0025
            byte[] r5 = r3.getBytes(r0)     // Catch: Exception -> 0x0025
            r4.<init>(r5, r6)     // Catch: Exception -> 0x0025
            r3 = r4
            goto L_0x0026
        L_0x0025:
        L_0x0026:
            java.lang.String r4 = "1.0"
            if (r3 != 0) goto L_0x002e
        L_0x002a:
            r2.append(r4)
            goto L_0x0037
        L_0x002e:
            int r5 = r3.length()
            if (r5 <= 0) goto L_0x002a
            r2.append(r3)
        L_0x0037:
            java.lang.String r3 = "; "
            r2.append(r3)
            java.lang.String r4 = r1.getLanguage()
            if (r4 == 0) goto L_0x0059
            java.lang.String r4 = r4.toLowerCase()
            r2.append(r4)
            java.lang.String r1 = r1.getCountry()
            if (r1 == 0) goto L_0x005e
            java.lang.String r4 = "-"
            r2.append(r4)
            java.lang.String r1 = r1.toLowerCase()
            goto L_0x005b
        L_0x0059:
            java.lang.String r1 = "en"
        L_0x005b:
            r2.append(r1)
        L_0x005e:
            java.lang.String r1 = android.os.Build.VERSION.CODENAME
            java.lang.String r4 = "REL"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x0088
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r4 = new java.lang.String     // Catch: Exception -> 0x0075
            byte[] r0 = r1.getBytes(r0)     // Catch: Exception -> 0x0075
            r4.<init>(r0, r6)     // Catch: Exception -> 0x0075
            r1 = r4
            goto L_0x0076
        L_0x0075:
        L_0x0076:
            if (r1 != 0) goto L_0x007c
            r2.append(r3)
            goto L_0x0088
        L_0x007c:
            int r6 = r1.length()
            if (r6 <= 0) goto L_0x0088
            r2.append(r3)
            r2.append(r1)
        L_0x0088:
            java.lang.String r6 = android.os.Build.ID
            java.lang.String r0 = ""
            if (r6 != 0) goto L_0x008f
            r6 = r0
        L_0x008f:
            java.lang.String r1 = "[一-龥]"
            java.lang.String r6 = r6.replaceAll(r1, r0)
            java.lang.String r0 = " Build/"
            if (r6 != 0) goto L_0x00a2
            r2.append(r0)
            java.lang.String r6 = "00"
        L_0x009e:
            r2.append(r6)
            goto L_0x00ac
        L_0x00a2:
            int r1 = r6.length()
            if (r1 <= 0) goto L_0x00ac
            r2.append(r0)
            goto L_0x009e
        L_0x00ac:
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r0 = 0
            r6[r0] = r2
            java.lang.String r0 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1"
            java.lang.String r6 = java.lang.String.format(r0, r6)
            com.tencent.smtt.sdk.TbsDownloader.f10898b = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m11940b(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    public static void m11939b(JSONArray jSONArray) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int a = C3741o.m11672a().m11653a(TbsShareManager.getHostCorePathAppDefined());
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

    /* JADX WARN: Can't wrap try/catch for region: R(35:30|(1:32)(1:33)|34|(1:36)(1:37)|38|(1:40)(1:41)|42|(1:44)|45|(2:47|(1:49)(2:50|(1:52)(2:53|(1:55))))|56|(1:58)|59|(4:61|133|62|(9:67|(3:69|(1:71)(1:72)|73)(1:(1:75)(1:76))|77|79|135|80|(4:86|(3:88|(1:90)(1:91)|92)(1:93)|94|(3:(1:97)(1:(1:100)(1:138))|98|101))(1:84)|85|(10:131|110|(1:112)(7:(1:115)|116|117|129|118|119|137)|113|116|117|129|118|119|137)(3:(1:105)(2:(1:108)|109)|106|109)))|78|79|135|80|(0)|86|(0)(0)|94|(0)|85|(0)|131|110|(0)(0)|113|116|117|129|118|119|137) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0226, code lost:
        r13 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032d A[Catch: all -> 0x0398, TryCatch #1 {all -> 0x0398, blocks: (B:110:0x030d, B:112:0x032d, B:113:0x034f, B:115:0x0355, B:116:0x0378), top: B:131:0x030d }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ad  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m11938b(final boolean r25, boolean r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m11938b(boolean, boolean, boolean, boolean):boolean");
    }

    @TargetApi(11)
    /* renamed from: c */
    public static void m11936c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        C3737l.m11715c(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    /* renamed from: c */
    public static void m11935c(JSONArray jSONArray) {
        String[] f;
        StringBuilder sb;
        boolean z;
        if (!TbsPVConfig.getInstance(f10899c).isDisableHostBackupCore()) {
            for (String str : m11932f()) {
                int backupCoreVersion = TbsShareManager.getBackupCoreVersion(f10899c, str);
                boolean z2 = true;
                if (backupCoreVersion > 0) {
                    Context packageContext = TbsShareManager.getPackageContext(f10899c, str, false);
                    if (packageContext != null && !C3741o.m11672a().m11626f(packageContext)) {
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str);
                        TbsLog.m11336e(LOGTAG, sb.toString());
                    } else if (m11952a(f10899c, backupCoreVersion)) {
                        TbsLog.m11334i(LOGTAG, "add addBackupVersionToJsonData,version+" + backupCoreVersion + " is in black list");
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
                int backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(f10899c, str);
                if (backupDecoupleCoreVersion > 0) {
                    Context packageContext2 = TbsShareManager.getPackageContext(f10899c, str, false);
                    if (packageContext2 == null || C3741o.m11672a().m11626f(packageContext2)) {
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
                        TbsLog.m11336e(LOGTAG, sb.toString());
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static boolean m11937c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(f10899c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: d */
    public static synchronized void m11934d() {
        synchronized (TbsDownloader.class) {
            if (f10904h == null) {
                f10904h = HandlerThreadC3740n.m11678a();
                try {
                    f10903g = new C3737l(f10899c);
                    f10900d = new Handler(f10904h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.2
                        @Override // android.os.Handler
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
                                            boolean b = TbsDownloader.m11938b(true, false, false, message.arg2 == 1);
                                            Object obj = message.obj;
                                            if (obj != null && (obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.m11334i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b);
                                                String str2 = (TbsDownloader.f10899c == null || TbsDownloader.f10899c.getApplicationContext() == null || TbsDownloader.f10899c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.f10899c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b && !z2) {
                                                    if (TbsConfig.APP_WX.equals(str2) || TbsConfig.APP_QQ.equals(str2)) {
                                                        TbsLog.m11334i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b, TbsDownloadConfig.getInstance(TbsDownloader.f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.f10899c) && b) {
                                                TbsDownloader.startDownload(TbsDownloader.f10899c);
                                                return;
                                            }
                                            return;
                                        case 101:
                                            break;
                                        case 102:
                                            TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a = TbsShareManager.isThirdPartyApp(TbsDownloader.f10899c) ? TbsShareManager.m11882a(TbsDownloader.f10899c, false) : C3741o.m11672a().m11612m(TbsDownloader.f10899c);
                                            TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a);
                                            TbsDownloader.f10903g.m11738a(a);
                                            TbsLogReport.getInstance(TbsDownloader.f10899c).dailyReport();
                                            return;
                                        case 103:
                                            TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                            if (message.arg1 == 0) {
                                                C3741o.m11672a().m11659a((Context) message.obj, true);
                                                return;
                                            } else {
                                                C3741o.m11672a().m11659a((Context) message.obj, false);
                                                return;
                                            }
                                        case 104:
                                            TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                            TbsLogReport.getInstance(TbsDownloader.f10899c).reportTbsLog();
                                            return;
                                        default:
                                            return;
                                    }
                                } else if (TbsDownloader.f10903g != null) {
                                    TbsDownloader.f10903g.m11708f();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            if (Apn.getApnType(TbsDownloader.f10899c) == 3 || QbSdk.getDownloadWithoutWifi()) {
                                FileLock fileLock = null;
                                if (!TbsShareManager.isThirdPartyApp(TbsDownloader.f10899c)) {
                                    fileOutputStream = FileUtil.m11353b(TbsDownloader.f10899c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (fileOutputStream != null) {
                                        fileLock = FileUtil.m11373a(TbsDownloader.f10899c, fileOutputStream);
                                        if (fileLock == null) {
                                            QbSdk.f10791m.onDownloadFinish(177);
                                            TbsLog.m11334i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                                            TbsDownloadConfig.getInstance(TbsDownloader.f10899c).setDownloadInterruptCode(-203);
                                            str = "MSG_START_DOWNLOAD_DECOUPLECORE return #1";
                                        }
                                    } else if (FileUtil.m11375a(TbsDownloader.f10899c)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f10899c).setDownloadInterruptCode(-204);
                                        str = "MSG_START_DOWNLOAD_DECOUPLECORE return #2";
                                    }
                                } else {
                                    fileOutputStream = null;
                                }
                                boolean z3 = message.arg1 == 1;
                                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(TbsDownloader.f10899c);
                                if (TbsDownloader.m11938b(false, z3, 108 == message.what, true)) {
                                    if (z3 && C3741o.m11672a().m11649b(TbsDownloader.f10899c, TbsDownloadConfig.getInstance(TbsDownloader.f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        QbSdk.f10791m.onDownloadFinish(122);
                                        instance.setDownloadInterruptCode(-213);
                                    } else if (instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f10899c).setDownloadInterruptCode(-215);
                                        C3737l lVar = TbsDownloader.f10903g;
                                        if (108 != message.what) {
                                            z = false;
                                        }
                                        lVar.m11717b(z3, z);
                                    }
                                    TbsLog.m11334i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                    FileUtil.m11356a(fileLock, fileOutputStream);
                                    return;
                                }
                                QbSdk.f10791m.onDownloadFinish(110);
                                TbsLog.m11334i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                FileUtil.m11356a(fileLock, fileOutputStream);
                                return;
                            }
                            str = "not wifi,no need send request";
                            TbsLog.m11334i(TbsDownloader.LOGTAG, str);
                        }
                    };
                } catch (Exception unused) {
                    f10905i = true;
                    TbsLog.m11336e(LOGTAG, "TbsApkDownloader init has Exception");
                }
            }
        }
    }

    /* renamed from: e */
    public static boolean m11933e() {
        try {
            return TbsDownloadConfig.getInstance(f10899c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(m11931g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static String[] m11932f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{f10899c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = f10899c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.m11874f(f10899c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[length + 1];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    /* renamed from: g */
    public static JSONArray m11931g() {
        if (!TbsShareManager.isThirdPartyApp(f10899c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        m11947a(jSONArray);
        m11935c(jSONArray);
        m11939b(jSONArray);
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return z ? C3789b.m11300d() ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : C3789b.m11300d() ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return C3741o.m11672a().m11620h(f10899c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return C3741o.m11672a().m11620h(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!f10907k) {
                f10907k = true;
                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(context);
                if (instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    f10906j = instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                    TbsLog.m11334i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + f10906j);
                }
                TbsLog.m11334i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + f10906j);
            }
            z = f10906j;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return f10908l;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return f10904h;
    }

    /* renamed from: h */
    public static boolean m11930h() {
        int i;
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f10899c);
        if (instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= instance.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.m11333i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i = -115;
        } else if (instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= instance.getDownloadFailedMaxRetrytimes()) {
            TbsLog.m11333i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i = -116;
        } else if (!FileUtil.m11355b(f10899c)) {
            TbsLog.m11333i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i = -117;
        } else {
            if (System.currentTimeMillis() - instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                long j = instance.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                TbsLog.m11334i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j);
                if (j >= instance.getDownloadMaxflow()) {
                    TbsLog.m11333i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i = -120;
                }
            }
            return true;
        }
        instance.setDownloadInterruptCode(i);
        return false;
    }

    public static boolean isDownloadForeground() {
        C3737l lVar = f10903g;
        return lVar != null && lVar.m11712d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.isDownloading] is " + f10897a);
            z = f10897a;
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
        TbsLog.m11334i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        TbsDownloadUpload.clear();
        TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
        instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_1));
        instance.commit();
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        TbsLog.initIfNeed(context);
        if (C3741o.f11198b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#1,return false");
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1));
            instance.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        f10899c = context.getApplicationContext();
        TbsDownloadConfig instance2 = TbsDownloadConfig.getInstance(f10899c);
        instance2.setDownloadInterruptCode(-100);
        if (!m11951a(f10899c, z)) {
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#2,return false");
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_2));
            instance.commit();
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2));
            instance.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        m11934d();
        if (f10905i) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            instance2.setDownloadInterruptCode(-105);
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#3,return false");
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_3));
            instance.commit();
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3));
            instance.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a = m11950a(f10899c, z2, false);
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a);
        if (a) {
            m11945a(z2, tbsDownloaderCallback, z3);
            instance2.setDownloadInterruptCode(-114);
        } else {
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, Integer.valueOf((int) TbsListener.ErrorCode.NEEDDOWNLOAD_4));
            instance.commit();
        }
        f10900d.removeMessages(102);
        Message.obtain(f10900d, 102).sendToTarget();
        if (QbSdk.f10781c || !TbsShareManager.isThirdPartyApp(context)) {
            z4 = instance2.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + z4);
            z5 = (z4 || TbsShareManager.isThirdPartyApp(context)) ? instance2.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z5 = false;
            z4 = false;
        }
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z5 + ",hasNeedDownloadKey=" + z4);
        if (!z5) {
            int m = C3741o.m11672a().m11612m(f10899c);
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + m + ",needSendRequest=" + a);
            if (a || m <= 0) {
                f10900d.removeMessages(103);
                ((m > 0 || a) ? Message.obtain(f10900d, 103, 1, 0, f10899c) : Message.obtain(f10900d, 103, 0, 0, f10899c)).sendToTarget();
                i = -121;
            } else {
                i = -119;
            }
            instance2.setDownloadInterruptCode(i);
        } else if (!m11930h()) {
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z5 = false;
        } else {
            instance2.setDownloadInterruptCode(-118);
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload]#6");
        }
        if (!a && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z5);
        instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z5 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4));
        instance.commit();
        return z5;
    }

    public static boolean needDownloadDecoupleCore() {
        int i;
        if (TbsShareManager.isThirdPartyApp(f10899c) || m11953a(f10899c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(f10899c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(f10899c).getRetryInterval() * 1000 && (i = TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i != C3741o.m11672a().m11620h(f10899c) && TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        f10899c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        if (!m11951a(f10899c, z)) {
            return false;
        }
        int m = C3741o.m11672a().m11612m(context);
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + m);
        if (m > 0) {
            return false;
        }
        boolean z2 = true;
        if (m11950a(f10899c, false, true)) {
            return true;
        }
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(f10899c);
        boolean contains = instance.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : instance.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z3);
        if (!z3 || !m11930h()) {
            z2 = false;
        }
        TbsLog.m11334i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z2);
        return z2;
    }

    public static void pauseDownload() {
        TbsLog.m11334i(LOGTAG, "called pauseDownload,downloader=" + f10903g);
        C3737l lVar = f10903g;
        if (lVar != null) {
            lVar.m11710e();
        }
    }

    public static void resumeDownload() {
        TbsLog.m11334i(LOGTAG, "called resumeDownload,downloader=" + f10903g);
        Handler handler = f10900d;
        if (handler != null) {
            handler.removeMessages(109);
            f10900d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            f10899c = context.getApplicationContext();
        }
    }

    public static void setRetryIntervalInSeconds(Context context, long j) {
        if (context != null) {
            if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
                f10908l = j;
            }
            TbsLog.m11334i(LOGTAG, "mRetryIntervalInSeconds is " + f10908l);
        }
    }

    public static boolean startDecoupleCoreIfNeeded() {
        StringBuilder sb;
        int i;
        TbsLog.m11334i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(f10899c)) {
            return false;
        }
        TbsLog.m11334i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        if (m11953a(f10899c) || f10900d == null) {
            return false;
        }
        TbsLog.m11334i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        long j = TbsDownloadConfig.getInstance(f10899c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L);
        if (System.currentTimeMillis() - j < TbsDownloadConfig.getInstance(f10899c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.m11334i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i2 = TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        if (i2 <= 0 || i2 == C3741o.m11672a().m11620h(f10899c)) {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" getTbsCoreShareDecoupleCoreVersion is ");
            i = C3741o.m11672a().m11620h(f10899c);
        } else if (TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2 || TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
            TbsLog.m11334i(LOGTAG, "startDecoupleCoreIfNeeded #4");
            f10897a = true;
            f10900d.removeMessages(108);
            Message obtain = Message.obtain(f10900d, 108, QbSdk.f10791m);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(f10899c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
            return true;
        } else {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is ");
            sb.append(TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            sb.append(" deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" KEY_TBS_DOWNLOAD_V_TYPE is ");
            i = TbsDownloadConfig.getInstance(f10899c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        sb.append(i);
        TbsLog.m11334i(LOGTAG, sb.toString());
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsDownloadUpload instance = TbsDownloadUpload.getInstance(context);
            instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 160);
            instance.commit();
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + f10899c);
            if (C3741o.f11198b) {
                instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 161);
                instance.commit();
                return;
            }
            int i = 1;
            f10897a = true;
            f10899c = context.getApplicationContext();
            TbsDownloadConfig.getInstance(f10899c).setDownloadInterruptCode(-200);
            if (Build.VERSION.SDK_INT < 8) {
                QbSdk.f10791m.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(f10899c).setDownloadInterruptCode(-201);
                instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 162);
                instance.commit();
                return;
            }
            m11934d();
            if (f10905i) {
                QbSdk.f10791m.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(f10899c).setDownloadInterruptCode(-202);
                instance.f10889a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 163);
                instance.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            f10900d.removeMessages(101);
            f10900d.removeMessages(100);
            Message obtain = Message.obtain(f10900d, 101, QbSdk.f10791m);
            if (!z) {
                i = 0;
            }
            obtain.arg1 = i;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (!f10905i) {
            TbsLog.m11334i(LOGTAG, "[TbsDownloader.stopDownload]");
            C3737l lVar = f10903g;
            if (lVar != null) {
                lVar.m11721b();
            }
            Handler handler = f10900d;
            if (handler != null) {
                handler.removeMessages(100);
                f10900d.removeMessages(101);
                f10900d.removeMessages(108);
            }
        }
    }
}
