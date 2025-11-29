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
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C13264a;
import com.tencent.smtt.utils.C13265b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.umeng.socialize.bean.C16300c;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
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

    /* renamed from: a */
    static boolean f45949a;

    /* renamed from: b */
    private static String f45950b;

    /* renamed from: c */
    private static Context f45951c;

    /* renamed from: d */
    private static Handler f45952d;

    /* renamed from: e */
    private static String f45953e;

    /* renamed from: g */
    private static C13213l f45955g;

    /* renamed from: h */
    private static HandlerThread f45956h;

    /* renamed from: f */
    private static Object f45954f = new byte[0];

    /* renamed from: i */
    private static boolean f45957i = false;

    /* renamed from: j */
    private static boolean f45958j = false;

    /* renamed from: k */
    private static boolean f45959k = false;

    /* renamed from: l */
    private static long f45960l = -1;

    /* loaded from: classes3.dex */
    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static File m27215a(int i) {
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
            if (!str2.equals(f45951c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.m26632a(f45951c, str2, 4, false), getOverSea(f45951c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                if (!file.exists()) {
                    str = "can not find local backup core file";
                } else if (C13264a.m26582a(f45951c, file) == i) {
                    TbsLog.m26595i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                    break;
                } else {
                    str = "version is not match";
                }
                TbsLog.m26595i(LOGTAG, str);
            }
            i2++;
        }
        return file;
    }

    /* renamed from: a */
    private static String m27210a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    private static JSONArray m27207a(boolean z) {
        String[] coreProviderAppList;
        boolean z2;
        JSONArray jSONArray = new JSONArray();
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            File file = z ? new File(FileUtil.m26632a(f45951c, str, 4, false), getOverSea(f45951c) ? "x5.oversea.tbs.org" : getBackupFileName(false)) : new File(FileUtil.m26632a(f45951c, str, 4, false), "x5.tbs.decouple");
            if (file.exists()) {
                long a = C13264a.m26582a(f45951c, file);
                if (a > 0) {
                    int i = 0;
                    while (true) {
                        if (i >= jSONArray.length()) {
                            z2 = false;
                            break;
                        } else if (jSONArray.optInt(i) == a) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (!z2) {
                        jSONArray.put(a);
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    private static JSONObject m27205a(boolean z, boolean z2, boolean z3) {
        int i;
        int i2;
        int i3;
        int i4;
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.postJsonData]isQuery: " + z + " forDecoupleCore is " + z3);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f45951c);
        String b = m27201b(f45951c);
        String g = C13265b.m26557g(f45951c);
        String f = C13265b.m26558f(f45951c);
        String i5 = C13265b.m26555i(f45951c);
        String id = TimeZone.getDefault().getID();
        String str = id != null ? id : "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) f45951c.getSystemService("phone");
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
            if (C13215m.m26955a(f45951c).m26944c("tpatch_num") < 5) {
                jSONObject.put("REQUEST_TPATCH", 1);
            } else {
                jSONObject.put("REQUEST_TPATCH", 0);
            }
            jSONObject.put("TIMEZONEID", str);
            jSONObject.put("COUNTRYISO", id);
            if (C13265b.m26561d()) {
                i = 1;
                jSONObject.put("REQUEST_64", 1);
            } else {
                i = 1;
            }
            jSONObject.put("PROTOCOLVERSION", i);
            if (TbsShareManager.isThirdPartyApp(f45951c)) {
                i2 = QbSdk.f45833c ? TbsShareManager.m27143a(f45951c, false) : TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            } else {
                i2 = z3 ? C13217o.m26933a().m26879i(f45951c) : C13217o.m26933a().m26873m(f45951c);
                if (i2 == 0 && C13217o.m26933a().m26874l(f45951c)) {
                    i2 = -1;
                    if (TbsConfig.APP_QQ.equals(f45951c.getApplicationInfo().packageName)) {
                        TbsDownloadUpload.clear();
                        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(f45951c);
                        tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_LOCAL_CORE_VERSION, -1);
                        tbsDownloadUpload.commit();
                        TbsPVConfig.releaseInstance();
                        if (TbsPVConfig.getInstance(f45951c).getLocalCoreVersionMoreTimes() == 1) {
                            i2 = C13217o.m26933a().m26879i(f45951c);
                        }
                    }
                }
                TbsLog.m26595i(LOGTAG, "[TbsDownloader.postJsonData] tbsLocalVersion=" + i2 + " isDownloadForeground=" + z2);
                if (z2 && !C13217o.m26933a().m26874l(f45951c)) {
                    i2 = 0;
                }
            }
            if (z) {
                jSONObject.put("FUNCTION", 2);
            } else {
                jSONObject.put("FUNCTION", i2 == 0 ? 0 : 1);
            }
            if (TbsShareManager.isThirdPartyApp(f45951c)) {
                JSONArray g2 = m27192g();
                jSONObject.put("TBSVLARR", g2);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, g2.toString());
                tbsDownloadConfig.commit();
                if (QbSdk.f45833c) {
                    jSONObject.put("THIRDREQ", 1);
                }
            } else {
                JSONArray a = m27207a(z3);
                if (Apn.getApnType(f45951c) != 3 && a.length() != 0 && i2 == 0 && z) {
                    jSONObject.put("TBSBACKUPARR", a);
                }
            }
            jSONObject.put("APPN", f45951c.getPackageName());
            jSONObject.put("APPVN", m27210a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONNAME, null)));
            jSONObject.put("APPVC", tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_APP_VERSIONCODE, 0));
            jSONObject.put("APPMETA", m27210a(tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_APP_METADATA, null)));
            jSONObject.put("TBSSDKV", 43967);
            jSONObject.put("TBSV", i2);
            jSONObject.put("DOWNLOADDECOUPLECORE", z3 ? 1 : 0);
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, Integer.valueOf(z3 ? 1 : 0));
            tbsDownloadConfig.commit();
            if (i2 != 0) {
                jSONObject.put("TBSBACKUPV", f45955g.m26975c(z3));
            }
            jSONObject.put("CPU", f45953e);
            jSONObject.put("UA", b);
            jSONObject.put("IMSI", m27210a(g));
            jSONObject.put("IMEI", m27210a(f));
            jSONObject.put("ANDROID_ID", m27210a(i5));
            jSONObject.put("GUID", C13265b.m26559e(f45951c));
            if (!TbsShareManager.isThirdPartyApp(f45951c)) {
                if (i2 != 0) {
                    jSONObject.put("STATUS", QbSdk.m27243a(f45951c, i2) ? 0 : 1);
                } else {
                    jSONObject.put("STATUS", 0);
                }
                jSONObject.put("TBSDV", C13217o.m26933a().m26881h(f45951c));
            }
            boolean z5 = TbsDownloadConfig.getInstance(f45951c).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
            Object a2 = QbSdk.m27238a(f45951c, "can_unlzma", (Bundle) null);
            if ((a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
                i3 = 1;
                z4 = !z5;
            } else {
                i3 = 1;
            }
            if (z4) {
                jSONObject.put("REQUEST_LZMA", i3);
            }
            if (getOverSea(f45951c)) {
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
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.postJsonData] jsonData=" + jSONObject.toString());
        return jSONObject;
    }

    /* renamed from: a */
    private static void m27208a(JSONArray jSONArray) {
        String[] f;
        boolean z;
        String[] f2 = m27193f();
        int length = f2.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= length) {
                break;
            }
            String str = f2[i];
            int sharedTbsCoreVersion = TbsShareManager.getSharedTbsCoreVersion(f45951c, str);
            if (sharedTbsCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(f45951c, str, true);
                if (packageContext != null && !C13217o.m26933a().m26887f(packageContext)) {
                    TbsLog.m26597e(LOGTAG, "host check failed,packageName = " + str);
                } else if (m27213a(f45951c, sharedTbsCoreVersion)) {
                    TbsLog.m26595i(LOGTAG, "add CoreVersionToJsonData,version+" + sharedTbsCoreVersion + " is in black list");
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
        for (String str2 : m27193f()) {
            int coreShareDecoupleCoreVersion = TbsShareManager.getCoreShareDecoupleCoreVersion(f45951c, str2);
            if (coreShareDecoupleCoreVersion > 0) {
                Context packageContext2 = TbsShareManager.getPackageContext(f45951c, str2, true);
                if (packageContext2 == null || C13217o.m26933a().m26887f(packageContext2)) {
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
                    TbsLog.m26597e(LOGTAG, "host check failed,packageName = " + str2);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m27206a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.queryConfig]");
        f45952d.removeMessages(100);
        Message obtain = Message.obtain(f45952d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = 0;
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m27214a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m27213a(Context context, int i) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i > 0 && i < 45114;
    }

    /* renamed from: a */
    private static boolean m27212a(Context context, boolean z) {
        int i;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        if (Build.VERSION.SDK_INT < 8) {
            i = -102;
        } else if (!QbSdk.f45833c && TbsShareManager.isThirdPartyApp(f45951c) && !m27198c()) {
            return false;
        } else {
            if (!tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                if (z && !"com.tencent.mm".equals(context.getApplicationInfo().packageName)) {
                    TbsLog.m26595i(LOGTAG, "needDownload-oversea is true, but not WX");
                    z = false;
                }
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
                tbsDownloadConfig.commit();
                f45958j = z;
                TbsLog.m26595i(LOGTAG, "needDownload-first-called--isoversea = " + z);
            }
            if (!getOverSea(context) || Build.VERSION.SDK_INT == 16 || Build.VERSION.SDK_INT == 17 || Build.VERSION.SDK_INT == 18) {
                Matcher matcher = null;
                f45953e = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
                if (TextUtils.isEmpty(f45953e)) {
                    return true;
                }
                try {
                    matcher = Pattern.compile("i686|mips|x86_64").matcher(f45953e);
                } catch (Exception unused) {
                }
                if (matcher == null || !matcher.find()) {
                    return true;
                }
                TbsLog.m26597e(LOGTAG, "can not support x86 devices!!");
                i = -104;
            } else {
                TbsLog.m26595i(LOGTAG, "needDownload- return false,  because of  version is " + Build.VERSION.SDK_INT + ", and overea");
                i = C16300c.f50857b;
            }
        }
        tbsDownloadConfig.setDownloadInterruptCode(i);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0187, code lost:
        if (r9.equals(r6) != false) goto L44;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m27211a(android.content.Context r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m27211a(android.content.Context, boolean, boolean):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:16|300|17|19|(1:35)(6:308|25|26|(1:28)(1:29)|304|30)|(10:288|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)(1:48)|49|(1:51)(1:52)|53)|56|296|57|298|58|286|59|292|60|(3:62|(1:64)(1:65)|66)(1:67)|(7:312|68|(1:70)|71|(3:73|(1:75)(1:76)|77)(1:78)|306|79)|(2:81|(12:83|85|302|94|316|96|98|29d|109|(4:(1:112)(1:113)|114|(1:116)(1:117)|118)(21:(1:122)|(1:124)|125|(1:127)|(1:129)|130|(3:132|(1:134)|135)(1:137)|138|139|(1:141)|142|314|(1:144)(1:146)|145|290|148|(1:154)|155|(1:(1:(2:310|164))(1:162))|166|(2:176|(6:178|(1:180)(1:181)|182|(1:184)|185|186)(5:187|(1:189)|190|(3:192|(1:194)(1:195)|196)(1:197)|(3:204|(3:206|(1:208)(1:(1:211)(1:(1:213)(1:214)))|209)(3:215|(1:217)(1:(1:219)(1:(1:221)))|222)|223)(13:224|(1:226)(1:227)|228|(3:230|(1:232)(1:233)|234)|235|(1:237)|238|(4:248|(4:251|(1:256)(1:255)|257|(3:259|(1:261)(1:262)|263))|264|(6:(1:274)|275|276|(1:278)|279|280)(3:268|(1:270)(1:271)|272))(2:(1:244)(1:245)|246)|247|276|(0)|279|280)))(4:170|(1:172)(1:173)|174|175))|119|120))|84|85|302|94|316|96|98|29d) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:16|300|17|19|(1:35)(6:308|25|26|(1:28)(1:29)|304|30)|(10:288|37|(1:39)(1:40)|41|(1:43)(1:44)|45|(1:47)(1:48)|49|(1:51)(1:52)|53)|56|296|57|298|58|286|59|292|60|(3:62|(1:64)(1:65)|66)(1:67)|312|68|(1:70)|71|(3:73|(1:75)(1:76)|77)(1:78)|306|79|(2:81|(12:83|85|302|94|316|96|98|29d|109|(4:(1:112)(1:113)|114|(1:116)(1:117)|118)(21:(1:122)|(1:124)|125|(1:127)|(1:129)|130|(3:132|(1:134)|135)(1:137)|138|139|(1:141)|142|314|(1:144)(1:146)|145|290|148|(1:154)|155|(1:(1:(2:310|164))(1:162))|166|(2:176|(6:178|(1:180)(1:181)|182|(1:184)|185|186)(5:187|(1:189)|190|(3:192|(1:194)(1:195)|196)(1:197)|(3:204|(3:206|(1:208)(1:(1:211)(1:(1:213)(1:214)))|209)(3:215|(1:217)(1:(1:219)(1:(1:221)))|222)|223)(13:224|(1:226)(1:227)|228|(3:230|(1:232)(1:233)|234)|235|(1:237)|238|(4:248|(4:251|(1:256)(1:255)|257|(3:259|(1:261)(1:262)|263))|264|(6:(1:274)|275|276|(1:278)|279|280)(3:268|(1:270)(1:271)|272))(2:(1:244)(1:245)|246)|247|276|(0)|279|280)))(4:170|(1:172)(1:173)|174|175))|119|120))|84|85|302|94|316|96|98|29d) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0346, code lost:
        if (r0 > 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0292, code lost:
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x029a, code lost:
        r1 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x012c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0211 A[Catch: Exception -> 0x026c, TRY_LEAVE, TryCatch #3 {Exception -> 0x026c, blocks: (B:60:0x0209, B:62:0x0211), top: B:292:0x0209 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022a A[Catch: Exception -> 0x027e, TryCatch #13 {Exception -> 0x027e, blocks: (B:68:0x0222, B:70:0x022a, B:71:0x0232, B:73:0x023a), top: B:312:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x023a A[Catch: Exception -> 0x027e, TRY_LEAVE, TryCatch #13 {Exception -> 0x027e, blocks: (B:68:0x0222, B:70:0x022a, B:71:0x0232, B:73:0x023a), top: B:312:0x0222 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0252 A[Catch: Exception -> 0x0280, TRY_LEAVE, TryCatch #10 {Exception -> 0x0280, blocks: (B:79:0x024a, B:81:0x0252), top: B:306:0x024a }] */
    @android.annotation.TargetApi(11)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m27209a(java.lang.String r33, int r34, boolean r35, boolean r36, boolean r37) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1963
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m27209a(java.lang.String, int, boolean, boolean, boolean):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static File m27202b(int i) {
        StringBuilder sb;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i2 = 0;
        while (i2 < length) {
            String str = coreProviderAppList[i2];
            File file2 = new File(FileUtil.m26632a(f45951c, str, 4, false), getOverSea(f45951c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            if (!file2.exists() || C13264a.m26582a(f45951c, file2) != i) {
                file2 = new File(FileUtil.m26632a(f45951c, str, 4, false), "x5.tbs.decouple");
                if (!file2.exists() || C13264a.m26582a(f45951c, file2) != i) {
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
            TbsLog.m26595i(LOGTAG, sb.toString());
            return file2;
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m27201b(android.content.Context r6) {
        /*
            java.lang.String r6 = "ISO8859-1"
            java.lang.String r0 = "UTF-8"
            java.lang.String r1 = com.tencent.smtt.sdk.TbsDownloader.f45950b
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lf
            java.lang.String r6 = com.tencent.smtt.sdk.TbsDownloader.f45950b
            return r6
        Lf:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            java.lang.String r3 = android.os.Build.VERSION.RELEASE
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Exception -> L24
            byte[] r5 = r3.getBytes(r0)     // Catch: java.lang.Exception -> L24
            r4.<init>(r5, r6)     // Catch: java.lang.Exception -> L24
            r3 = r4
        L24:
            java.lang.String r4 = "1.0"
            if (r3 != 0) goto L2c
        L28:
            r2.append(r4)
            goto L35
        L2c:
            int r5 = r3.length()
            if (r5 <= 0) goto L28
            r2.append(r3)
        L35:
            java.lang.String r3 = "; "
            r2.append(r3)
            java.lang.String r4 = r1.getLanguage()
            if (r4 == 0) goto L57
            java.lang.String r4 = r4.toLowerCase()
            r2.append(r4)
            java.lang.String r1 = r1.getCountry()
            if (r1 == 0) goto L5c
            java.lang.String r4 = "-"
            r2.append(r4)
            java.lang.String r1 = r1.toLowerCase()
            goto L59
        L57:
            java.lang.String r1 = "en"
        L59:
            r2.append(r1)
        L5c:
            java.lang.String r1 = android.os.Build.VERSION.CODENAME
            java.lang.String r4 = "REL"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L84
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Exception -> L72
            byte[] r0 = r1.getBytes(r0)     // Catch: java.lang.Exception -> L72
            r4.<init>(r0, r6)     // Catch: java.lang.Exception -> L72
            r1 = r4
        L72:
            if (r1 != 0) goto L78
            r2.append(r3)
            goto L84
        L78:
            int r6 = r1.length()
            if (r6 <= 0) goto L84
            r2.append(r3)
            r2.append(r1)
        L84:
            java.lang.String r6 = android.os.Build.ID
            java.lang.String r0 = ""
            if (r6 != 0) goto L8c
            r6 = r0
            goto L8e
        L8c:
            java.lang.String r6 = android.os.Build.ID
        L8e:
            java.lang.String r1 = "[一-龥]"
            java.lang.String r6 = r6.replaceAll(r1, r0)
            java.lang.String r0 = " Build/"
            if (r6 != 0) goto La1
            r2.append(r0)
            java.lang.String r6 = "00"
        L9d:
            r2.append(r6)
            goto Lab
        La1:
            int r1 = r6.length()
            if (r1 <= 0) goto Lab
            r2.append(r0)
            goto L9d
        Lab:
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r0 = 0
            r6[r0] = r2
            java.lang.String r0 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1"
            java.lang.String r6 = java.lang.String.format(r0, r6)
            com.tencent.smtt.sdk.TbsDownloader.f45950b = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m27201b(android.content.Context):java.lang.String");
    }

    /* renamed from: b */
    private static void m27200b(JSONArray jSONArray) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            int a = C13217o.m26933a().m26914a(TbsShareManager.getHostCorePathAppDefined());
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(25:30|(1:32)(1:33)|34|(1:36)(1:37)|38|(1:40)(1:41)|42|(1:44)|45|(2:47|(1:49)(2:50|(1:52)(2:53|(1:55))))|56|(1:58)|59|(11:(4:61|129|62|(9:66|(3:68|(1:70)(1:71)|72)(1:(1:74)(1:75))|76|78|131|79|(4:85|(3:87|(1:89)(1:90)|91)(1:92)|93|(3:(1:96)(1:(1:99)(1:138))|97|100))(1:83)|84|(10:135|109|(1:111)(7:(1:114)|115|116|133|117|118|137)|112|115|116|133|117|118|137)(3:(1:104)(2:(1:107)|108)|105|108)))|135|109|(0)(0)|112|115|116|133|117|118|137)|77|78|131|79|(0)|85|(0)(0)|93|(0)|84|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0227, code lost:
        r13 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x032e A[Catch: Throwable -> 0x0399, TryCatch #3 {Throwable -> 0x0399, blocks: (B:109:0x030e, B:111:0x032e, B:112:0x0350, B:114:0x0356, B:115:0x0379), top: B:135:0x030e }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ae  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m27199b(final boolean r25, boolean r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 937
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.m27199b(boolean, boolean, boolean, boolean):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(11)
    /* renamed from: c */
    public static void m27197c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        C13213l.m26976c(context);
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_extension_config", 4) : context.getSharedPreferences("tbs_extension_config", 0)).edit().clear().commit();
        (Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).edit().clear().commit();
    }

    /* renamed from: c */
    private static void m27196c(JSONArray jSONArray) {
        String[] f;
        StringBuilder sb;
        boolean z;
        if (!TbsPVConfig.getInstance(f45951c).isDisableHostBackupCore()) {
            for (String str : m27193f()) {
                int backupCoreVersion = TbsShareManager.getBackupCoreVersion(f45951c, str);
                boolean z2 = true;
                if (backupCoreVersion > 0) {
                    Context packageContext = TbsShareManager.getPackageContext(f45951c, str, false);
                    if (packageContext != null && !C13217o.m26933a().m26887f(packageContext)) {
                        sb = new StringBuilder();
                        sb.append("host check failed,packageName = ");
                        sb.append(str);
                        TbsLog.m26597e(LOGTAG, sb.toString());
                    } else if (m27213a(f45951c, backupCoreVersion)) {
                        TbsLog.m26595i(LOGTAG, "add addBackupVersionToJsonData,version+" + backupCoreVersion + " is in black list");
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
                int backupDecoupleCoreVersion = TbsShareManager.getBackupDecoupleCoreVersion(f45951c, str);
                if (backupDecoupleCoreVersion > 0) {
                    Context packageContext2 = TbsShareManager.getPackageContext(f45951c, str, false);
                    if (packageContext2 == null || C13217o.m26933a().m26887f(packageContext2)) {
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
                        TbsLog.m26597e(LOGTAG, sb.toString());
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static boolean m27198c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(f45951c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: d */
    private static synchronized void m27195d() {
        synchronized (TbsDownloader.class) {
            if (f45956h == null) {
                f45956h = HandlerThreadC13216n.m26939a();
                try {
                    f45955g = new C13213l(f45951c);
                    f45952d = new Handler(f45956h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.2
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
                                            boolean b = TbsDownloader.m27199b(true, false, false, message.arg2 == 1);
                                            if (message.obj != null && (message.obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.m26595i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b);
                                                String str2 = (TbsDownloader.f45951c == null || TbsDownloader.f45951c.getApplicationContext() == null || TbsDownloader.f45951c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.f45951c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b && !z2) {
                                                    if ("com.tencent.mm".equals(str2) || TbsConfig.APP_QQ.equals(str2)) {
                                                        TbsLog.m26595i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b, TbsDownloadConfig.getInstance(TbsDownloader.f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.f45951c) && b) {
                                                TbsDownloader.startDownload(TbsDownloader.f45951c);
                                                return;
                                            }
                                            return;
                                        case 101:
                                            break;
                                        case 102:
                                            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a = TbsShareManager.isThirdPartyApp(TbsDownloader.f45951c) ? TbsShareManager.m27143a(TbsDownloader.f45951c, false) : C13217o.m26933a().m26873m(TbsDownloader.f45951c);
                                            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a);
                                            TbsDownloader.f45955g.m26999a(a);
                                            TbsLogReport.getInstance(TbsDownloader.f45951c).dailyReport();
                                            return;
                                        case 103:
                                            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                            if (message.arg1 == 0) {
                                                C13217o.m26933a().m26920a((Context) message.obj, true);
                                                return;
                                            } else {
                                                C13217o.m26933a().m26920a((Context) message.obj, false);
                                                return;
                                            }
                                        case 104:
                                            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                            TbsLogReport.getInstance(TbsDownloader.f45951c).reportTbsLog();
                                            return;
                                        default:
                                            return;
                                    }
                                } else if (TbsDownloader.f45955g != null) {
                                    TbsDownloader.f45955g.m26969f();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            if (Apn.getApnType(TbsDownloader.f45951c) == 3 || QbSdk.getDownloadWithoutWifi()) {
                                FileLock fileLock = null;
                                if (!TbsShareManager.isThirdPartyApp(TbsDownloader.f45951c)) {
                                    fileOutputStream = FileUtil.m26614b(TbsDownloader.f45951c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (fileOutputStream != null) {
                                        fileLock = FileUtil.m26634a(TbsDownloader.f45951c, fileOutputStream);
                                        if (fileLock == null) {
                                            QbSdk.f45843m.onDownloadFinish(177);
                                            TbsLog.m26595i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                                            TbsDownloadConfig.getInstance(TbsDownloader.f45951c).setDownloadInterruptCode(-203);
                                            str = "MSG_START_DOWNLOAD_DECOUPLECORE return #1";
                                        }
                                    } else if (FileUtil.m26636a(TbsDownloader.f45951c)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f45951c).setDownloadInterruptCode(-204);
                                        str = "MSG_START_DOWNLOAD_DECOUPLECORE return #2";
                                    }
                                } else {
                                    fileOutputStream = null;
                                }
                                boolean z3 = message.arg1 == 1;
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.f45951c);
                                if (TbsDownloader.m27199b(false, z3, 108 == message.what, true)) {
                                    if (z3 && C13217o.m26933a().m26910b(TbsDownloader.f45951c, TbsDownloadConfig.getInstance(TbsDownloader.f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        QbSdk.f45843m.onDownloadFinish(122);
                                        tbsDownloadConfig.setDownloadInterruptCode(-213);
                                    } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.f45951c).setDownloadInterruptCode(-215);
                                        C13213l lVar = TbsDownloader.f45955g;
                                        if (108 != message.what) {
                                            z = false;
                                        }
                                        lVar.m26978b(z3, z);
                                    }
                                    TbsLog.m26595i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                    FileUtil.m26617a(fileLock, fileOutputStream);
                                    return;
                                }
                                QbSdk.f45843m.onDownloadFinish(110);
                                TbsLog.m26595i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                FileUtil.m26617a(fileLock, fileOutputStream);
                                return;
                            }
                            str = "not wifi,no need send request";
                            TbsLog.m26595i(TbsDownloader.LOGTAG, str);
                        }
                    };
                } catch (Exception unused) {
                    f45957i = true;
                    TbsLog.m26597e(LOGTAG, "TbsApkDownloader init has Exception");
                }
            }
        }
    }

    /* renamed from: e */
    private static boolean m27194e() {
        try {
            return TbsDownloadConfig.getInstance(f45951c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(m27192g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    private static String[] m27193f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{f45951c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = f45951c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.m27135f(f45951c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[length + 1];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    /* renamed from: g */
    private static JSONArray m27192g() {
        if (!TbsShareManager.isThirdPartyApp(f45951c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        m27208a(jSONArray);
        m27196c(jSONArray);
        m27200b(jSONArray);
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return z ? C13265b.m26561d() ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : C13265b.m26561d() ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return C13217o.m26933a().m26881h(f45951c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return C13217o.m26933a().m26881h(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            if (!f45959k) {
                f45959k = true;
                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                    f45958j = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                    TbsLog.m26595i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + f45958j);
                }
                TbsLog.m26595i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + f45958j);
            }
            z = f45958j;
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return f45960l;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return f45956h;
    }

    /* renamed from: h */
    private static boolean m27191h() {
        int i;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f45951c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.m26594i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.m26594i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i = -116;
        } else if (!FileUtil.m26616b(f45951c)) {
            TbsLog.m26594i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i = -117;
        } else {
            if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                long j = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                TbsLog.m26595i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j);
                if (j >= tbsDownloadConfig.getDownloadMaxflow()) {
                    TbsLog.m26594i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                    i = -120;
                }
            }
            return true;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i);
        return false;
    }

    public static boolean isDownloadForeground() {
        C13213l lVar = f45955g;
        return lVar != null && lVar.m26973d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.isDownloading] is " + f45949a);
            z = f45949a;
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
        TbsLog.m26595i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        TbsDownloadUpload.clear();
        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
        tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 140);
        tbsDownloadUpload.commit();
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        TbsLog.initIfNeed(context);
        if (C13217o.f46250b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#1,return false");
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 171);
            tbsDownloadUpload.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        f45951c = context.getApplicationContext();
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f45951c);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        if (!m27212a(f45951c, z)) {
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#2,return false");
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 141);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 172);
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        m27195d();
        if (f45957i) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#3,return false");
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 142);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 173);
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a = m27211a(f45951c, z2, false);
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a);
        if (a) {
            m27206a(z2, tbsDownloaderCallback, z3);
            tbsDownloadConfig.setDownloadInterruptCode(-114);
        } else {
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 143);
            tbsDownloadUpload.commit();
        }
        f45952d.removeMessages(102);
        Message.obtain(f45952d, 102).sendToTarget();
        if (QbSdk.f45833c || !TbsShareManager.isThirdPartyApp(context)) {
            z4 = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + z4);
            z5 = (z4 || TbsShareManager.isThirdPartyApp(context)) ? tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z5 = false;
            z4 = false;
        }
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z5 + ",hasNeedDownloadKey=" + z4);
        if (!z5) {
            int m = C13217o.m26933a().m26873m(f45951c);
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + m + ",needSendRequest=" + a);
            if (a || m <= 0) {
                f45952d.removeMessages(103);
                ((m > 0 || a) ? Message.obtain(f45952d, 103, 1, 0, f45951c) : Message.obtain(f45952d, 103, 0, 0, f45951c)).sendToTarget();
                i = -121;
            } else {
                i = -119;
            }
            tbsDownloadConfig.setDownloadInterruptCode(i);
        } else if (!m27191h()) {
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z5 = false;
        } else {
            tbsDownloadConfig.setDownloadInterruptCode(-118);
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload]#6");
        }
        if (!a && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needDownload] needDownload=" + z5);
        tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z5 ? 170 : 174));
        tbsDownloadUpload.commit();
        return z5;
    }

    public static boolean needDownloadDecoupleCore() {
        int i;
        if (TbsShareManager.isThirdPartyApp(f45951c) || m27214a(f45951c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(f45951c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(f45951c).getRetryInterval() * 1000 && (i = TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i != C13217o.m26933a().m26881h(f45951c) && TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        f45951c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        if (!m27212a(f45951c, z)) {
            return false;
        }
        int m = C13217o.m26933a().m26873m(context);
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + m);
        if (m > 0) {
            return false;
        }
        boolean z2 = true;
        if (m27211a(f45951c, false, true)) {
            return true;
        }
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(f45951c);
        boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z3);
        if (!z3 || !m27191h()) {
            z2 = false;
        }
        TbsLog.m26595i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z2);
        return z2;
    }

    public static void pauseDownload() {
        TbsLog.m26595i(LOGTAG, "called pauseDownload,downloader=" + f45955g);
        C13213l lVar = f45955g;
        if (lVar != null) {
            lVar.m26971e();
        }
    }

    public static void resumeDownload() {
        TbsLog.m26595i(LOGTAG, "called resumeDownload,downloader=" + f45955g);
        Handler handler = f45952d;
        if (handler != null) {
            handler.removeMessages(109);
            f45952d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            f45951c = context.getApplicationContext();
        }
    }

    public static void setRetryIntervalInSeconds(Context context, long j) {
        if (context != null) {
            if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
                f45960l = j;
            }
            TbsLog.m26595i(LOGTAG, "mRetryIntervalInSeconds is " + f45960l);
        }
    }

    public static boolean startDecoupleCoreIfNeeded() {
        StringBuilder sb;
        int i;
        TbsLog.m26595i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(f45951c)) {
            return false;
        }
        TbsLog.m26595i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        if (m27214a(f45951c) || f45952d == null) {
            return false;
        }
        TbsLog.m26595i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        long j = TbsDownloadConfig.getInstance(f45951c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L);
        if (System.currentTimeMillis() - j < TbsDownloadConfig.getInstance(f45951c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.m26595i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i2 = TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        if (i2 <= 0 || i2 == C13217o.m26933a().m26881h(f45951c)) {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" getTbsCoreShareDecoupleCoreVersion is ");
            i = C13217o.m26933a().m26881h(f45951c);
        } else if (TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2 || TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
            TbsLog.m26595i(LOGTAG, "startDecoupleCoreIfNeeded #4");
            f45949a = true;
            f45952d.removeMessages(108);
            Message obtain = Message.obtain(f45952d, 108, QbSdk.f45843m);
            obtain.arg1 = 0;
            obtain.sendToTarget();
            TbsDownloadConfig.getInstance(f45951c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
            return true;
        } else {
            sb = new StringBuilder();
            sb.append("startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is ");
            sb.append(TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            sb.append(" deCoupleCoreVersion is ");
            sb.append(i2);
            sb.append(" KEY_TBS_DOWNLOAD_V_TYPE is ");
            i = TbsDownloadConfig.getInstance(f45951c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        sb.append(i);
        TbsLog.m26595i(LOGTAG, sb.toString());
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 160);
            tbsDownloadUpload.commit();
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + f45951c);
            if (C13217o.f46250b) {
                tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 161);
                tbsDownloadUpload.commit();
                return;
            }
            int i = 1;
            f45949a = true;
            f45951c = context.getApplicationContext();
            TbsDownloadConfig.getInstance(f45951c).setDownloadInterruptCode(-200);
            if (Build.VERSION.SDK_INT < 8) {
                QbSdk.f45843m.onDownloadFinish(110);
                TbsDownloadConfig.getInstance(f45951c).setDownloadInterruptCode(-201);
                tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 162);
                tbsDownloadUpload.commit();
                return;
            }
            m27195d();
            if (f45957i) {
                QbSdk.f45843m.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(f45951c).setDownloadInterruptCode(-202);
                tbsDownloadUpload.f45941a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 163);
                tbsDownloadUpload.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            f45952d.removeMessages(101);
            f45952d.removeMessages(100);
            Message obtain = Message.obtain(f45952d, 101, QbSdk.f45843m);
            if (!z) {
                i = 0;
            }
            obtain.arg1 = i;
            obtain.sendToTarget();
        }
    }

    public static void stopDownload() {
        if (!f45957i) {
            TbsLog.m26595i(LOGTAG, "[TbsDownloader.stopDownload]");
            C13213l lVar = f45955g;
            if (lVar != null) {
                lVar.m26982b();
            }
            Handler handler = f45952d;
            if (handler != null) {
                handler.removeMessages(100);
                f45952d.removeMessages(101);
                f45952d.removeMessages(108);
            }
        }
    }
}
