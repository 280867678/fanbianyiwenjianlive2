package com.umeng.umcrash;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.launch.LaunchManager;
import com.efs.sdk.memoryinfo.UMMemoryMonitor;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.p318pa.PAFactory;
import com.efs.sdk.p318pa.config.IEfsReporter;
import com.efs.sdk.p318pa.config.PackageLevel;
import com.p385uc.crashsdk.export.CrashApi;
import com.p385uc.crashsdk.export.CustomLogInfo;
import com.p385uc.crashsdk.export.ICrashClient;
import com.p385uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UMCrash {
    private static final boolean DEFAULT_VALUE_CRASH_ANR = true;
    private static final boolean DEFAULT_VALUE_CRASH_JAVA = true;
    private static final boolean DEFAULT_VALUE_CRASH_NATIVE = true;
    private static final boolean DEFAULT_VALUE_CRASH_UNEXP = false;
    private static final boolean DEFAULT_VALUE_LAUNCH = true;
    private static final boolean DEFAULT_VALUE_MEM = true;
    private static final boolean DEFAULT_VALUE_NET = true;
    private static final boolean DEFAULT_VALUE_PA = true;
    private static final String INTEGRATIONTESTING_SP = "itconfig";
    private static final String IT_DEBUGKEY = "apm_debugkey";
    private static final String IT_SENDAGING = "apm_sendaging";
    private static final String KEY_ACTIITY_ON_CREATED = "onCreated";
    private static final String KEY_ACTIITY_ON_DESTROYED = "onDestroyed";
    private static final String KEY_ACTIITY_ON_PAUSED = "onPaused";
    private static final String KEY_ACTIITY_ON_RESUMED = "onResumed";
    private static final String KEY_ACTIITY_ON_STARTED = "onStarted";
    private static final String KEY_ACTIITY_ON_STOPPED = "onStopped";
    public static final String KEY_APM_DEFAULT_SECRET = "NEej8y@anWa*8hep";
    public static final String KEY_APM_ROOT_NAME = "UApm";
    public static final String KEY_CALLBACK_PAGE_ACTION = "um_action_log";
    public static final String KEY_CALLBACK_UMID = "um_umid";
    private static final String KEY_CALLBACK_USER_STRING = "um_user_string";
    public static final String KEY_DEBUGKEY = "um_dk";
    public static final String KEY_ENABLE_ANR = "enableANRLog";
    public static final String KEY_ENABLE_CRASH_JAVA = "enableJavaLog";
    public static final String KEY_ENABLE_CRASH_NATIVE = "enableNativeLog";
    public static final String KEY_ENABLE_CRASH_UNEXP = "enableUnexpLog";
    public static final String KEY_ENABLE_LAUNCH = "enableLaunchLog";
    public static final String KEY_ENABLE_MEM = "enableMemLog";
    public static final String KEY_ENABLE_NET = "enableNetLog";
    public static final String KEY_ENABLE_PA = "enablePaLog";
    public static final String KEY_HEADER_ACCESS = "um_access";
    public static final String KEY_HEADER_ACCESS_SUBTYPE = "um_access_subtype";
    public static final String KEY_HEADER_APPKEY = "um_app_key";
    public static final String KEY_HEADER_BESRIAL = "um_bserial";
    public static final String KEY_HEADER_BSVER = "um_bsver";
    public static final String KEY_HEADER_BVER = "um_bver";
    public static final String KEY_HEADER_CARRIER = "um_app_carrier";
    public static final String KEY_HEADER_CHANNEL = "um_app_channel";
    public static final String KEY_HEADER_CRASH_VERSION = "um_crash_sdk_version";
    public static final String KEY_HEADER_DEBUGKEY = "um_dk";
    public static final String KEY_HEADER_NETWORK_TYPE = "um_network_type";
    public static final String KEY_HEADER_OS = "um_os";
    public static final String KEY_HEADER_PROVIDER = "um_app_provider";
    public static final String KEY_HEADER_PUID = "um_app_puid";
    public static final String KEY_HEADER_START_TIME = "um_app_start_time";
    public static final String KEY_HEADER_UMID = "um_umid_header";
    private static final int KEY_MAX_LENGTH = 256;
    private static final int KEY_MAX_LENGTH_128 = 128;
    public static final String SP_KEY_DEBUG = "debugkey";
    public static final String SP_KEY_TIMESTAMP = "timestamp";
    private static final String TAG = "UMCrash";
    private static String crashSdkVersion = "1.5.2";
    private static boolean isDebug = true;
    private static boolean isEncrypt = false;
    private static boolean isIntl = false;
    private static boolean isZip = true;
    private static Context mContext;
    private static UMCrashCallback mUMCrashCallback;
    public static EfsReporter sReporter;
    private static String userBesrial;
    private static String userBsver;
    private static String userBver;
    private static Object pageArrayLock = new Object();
    private static ArrayList<String> mArrayList = new ArrayList<>(10);
    private static boolean isPA = false;
    private static boolean isLa = false;
    private static boolean isNet = false;
    private static boolean enableJavaLog = true;
    private static boolean enableNativeLog = true;
    private static boolean enableANRLog = true;
    private static boolean enablePaLog = true;
    private static boolean enableLaunchLog = true;
    private static boolean enableMemLog = true;
    private static boolean enableNetLog = true;
    private static int index = 0;

    /* loaded from: classes2.dex */
    private static class CrashClientImpl implements ICrashClient {
        private CrashClientImpl() {
        }

        @Override // com.p385uc.crashsdk.export.ICrashClient
        public void onAddCrashStats(String str, int i, int i2) {
        }

        @Override // com.p385uc.crashsdk.export.ICrashClient
        public File onBeforeUploadLog(File file) {
            return file;
        }

        @Override // com.p385uc.crashsdk.export.ICrashClient
        public void onClientProcessLogGenerated(String str, File file, String str2) {
        }

        @Override // com.p385uc.crashsdk.export.ICrashClient
        public void onCrashRestarting(boolean z) {
        }

        @Override // com.p385uc.crashsdk.export.ICrashClient
        public String onGetCallbackInfo(String str, boolean z) {
            String onCallback;
            String str2 = null;
            if (!UMCrash.KEY_CALLBACK_PAGE_ACTION.equals(str)) {
                if (UMCrash.KEY_CALLBACK_UMID.equals(str)) {
                    return UMCrash.getUMID(UMCrash.mContext);
                }
                if (!UMCrash.KEY_CALLBACK_USER_STRING.equals(str) || UMCrash.mUMCrashCallback == null || (onCallback = UMCrash.mUMCrashCallback.onCallback()) == null) {
                    return null;
                }
                return onCallback.trim().getBytes().length > 256 ? UMCrashUtils.splitByByte(onCallback, 256) : onCallback;
            }
            try {
                if (UMCrash.mArrayList != null && UMCrash.mArrayList.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("source", 0);
                    jSONObject.put("action_name", "page_view");
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < UMCrash.mArrayList.size(); i++) {
                        String str3 = (String) UMCrash.mArrayList.get(i);
                        if (str3 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", str3);
                            jSONArray.put(jSONObject2);
                        }
                    }
                    jSONObject.put("action_parameter", jSONArray);
                    str2 = jSONObject.toString();
                    if (UMCrash.isDebug) {
                        String str4 = UMCrash.TAG;
                        Log.i(str4, "page json is " + str2);
                    }
                }
            } catch (Throwable unused) {
            }
            return str2;
        }

        @Override // com.p385uc.crashsdk.export.ICrashClient
        public void onLogGenerated(File file, String str) {
        }
    }

    static /* synthetic */ int access$808() {
        int i = index;
        index = i + 1;
        return i;
    }

    static /* synthetic */ int access$810() {
        int i = index;
        index = i - 1;
        return i;
    }

    public static void enableANRLog(boolean z) {
        enableANRLog = z;
    }

    public static void enableMemoryMonitor(boolean z) {
        UMMemoryMonitor.get().setEnable(z);
    }

    public static void enableNativeLog(boolean z) {
        enableNativeLog = z;
    }

    public static void generateCustomLog(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e(TAG, "generate custom log failed ! e is null or type is empty");
            return;
        }
        try {
            CustomLogInfo customLogInfo = new CustomLogInfo(null, "exception");
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(KEY_CALLBACK_UMID);
            arrayList.add(KEY_CALLBACK_PAGE_ACTION);
            customLogInfo.mCallbacks = arrayList;
            HashMap hashMap = new HashMap(20);
            hashMap.put(UMCustomLogInfoBuilder.LOG_KEY_CT, "exception");
            hashMap.put(UMCustomLogInfoBuilder.LOG_KEY_AC, str2);
            StringBuffer stringBuffer = new StringBuffer();
            for (Map.Entry entry : hashMap.entrySet()) {
                stringBuffer.append((String) entry.getKey());
                stringBuffer.append(":");
                stringBuffer.append((String) entry.getValue());
                stringBuffer.append("\n");
            }
            String str3 = "Exception message:\nBack traces starts.\n" + str + "\nBack traces ends.";
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append(str3);
                stringBuffer.append("\n");
            }
            customLogInfo.mData = stringBuffer;
            CrashApi crashApi = CrashApi.getInstance();
            if (crashApi == null) {
                Log.e(TAG, "CrashApi is null, not init .");
            } else {
                crashApi.generateCustomLog(customLogInfo);
            }
        } catch (Throwable unused) {
        }
    }

    public static void generateCustomLog(Throwable th, String str) {
        if (th == null || TextUtils.isEmpty(str)) {
            Log.e(TAG, "generate custom log failed ! e is null or type is empty");
            return;
        }
        try {
            CustomLogInfo build = new UMCustomLogInfoBuilder(str).stack(th).build();
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(KEY_CALLBACK_UMID);
            arrayList.add(KEY_CALLBACK_PAGE_ACTION);
            build.mCallbacks = arrayList;
            CrashApi crashApi = CrashApi.getInstance();
            if (crashApi == null) {
                Log.e(TAG, "CrashApi is null, not init .");
            } else {
                crashApi.generateCustomLog(build);
            }
        } catch (Throwable unused) {
        }
    }

    public static EfsReporter getReporter() {
        return sReporter;
    }

    public static String getUMAPMFlag() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 0);
            jSONObject.put("crash", 1);
            if (enableNativeLog) {
                jSONObject.put("crashNative", 1);
            } else {
                jSONObject.put("crashNative", 0);
            }
            if (enableANRLog) {
                jSONObject.put(LogType.ANR_TYPE, 1);
            } else {
                jSONObject.put(LogType.ANR_TYPE, 0);
            }
            if (isPA) {
                jSONObject.put("pa", 1);
            } else {
                jSONObject.put("pa", 0);
            }
            if (isLa) {
                jSONObject.put("la", 1);
            } else {
                jSONObject.put("la", 0);
            }
            if (UMMemoryMonitor.get().isEnable()) {
                jSONObject.put("mem", 1);
            } else {
                jSONObject.put("mem", 0);
            }
            if (isNet) {
                jSONObject.put("net", 1);
            } else {
                jSONObject.put("net", 0);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public static synchronized String getUMID(Context context) {
        Class<?> cls;
        Method method;
        synchronized (UMCrash.class) {
            String str = null;
            if (context == null) {
                return null;
            }
            try {
                cls = Class.forName("com.umeng.commonsdk.UMConfigure");
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
            if (cls != null) {
                try {
                    method = cls.getMethod("getUMIDString", Context.class);
                } catch (NoSuchMethodException unused2) {
                    method = null;
                }
                if (method != null) {
                    try {
                        Object invoke = method.invoke(null, context);
                        if (invoke != null) {
                            str = invoke.toString();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                    }
                }
            }
            return str;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:4|(2:5|6)|(22:8|9|(1:13)|14|(1:16)|17|(1:19)|20|(1:22)|23|24|(1:26)(2:128|(1:130)(1:131))|27|28|(1:30)|31|32|33|(1:35)(1:127)|36|37|(19:39|40|41|42|43|(1:119)(1:47)|48|49|(1:51)(2:114|(1:116))|52|53|(5:55|56|(1:58)|59|(3:105|(1:107)|108))(2:109|(1:111))|63|64|(1:66)(2:100|(1:102))|67|68|(1:70)|(2:72|(2:74|75)(1:77))(2:78|(4:80|(1:82)|83|(3:85|86|(2:88|89)(1:90))(2:91|(2:93|94)(1:95)))(1:96)))(1:125))(1:132)|126|40|41|42|43|(1:45)|119|48|49|(0)(0)|52|53|(0)(0)|63|64|(0)(0)|67|68|(0)|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(24:4|5|6|(22:8|9|(1:13)|14|(1:16)|17|(1:19)|20|(1:22)|23|24|(1:26)(2:128|(1:130)(1:131))|27|28|(1:30)|31|32|33|(1:35)(1:127)|36|37|(19:39|40|41|42|43|(1:119)(1:47)|48|49|(1:51)(2:114|(1:116))|52|53|(5:55|56|(1:58)|59|(3:105|(1:107)|108))(2:109|(1:111))|63|64|(1:66)(2:100|(1:102))|67|68|(1:70)|(2:72|(2:74|75)(1:77))(2:78|(4:80|(1:82)|83|(3:85|86|(2:88|89)(1:90))(2:91|(2:93|94)(1:95)))(1:96)))(1:125))(1:132)|126|40|41|42|43|(1:45)|119|48|49|(0)(0)|52|53|(0)(0)|63|64|(0)(0)|67|68|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x024a, code lost:
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x024b, code lost:
        r12.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022c, code lost:
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x022d, code lost:
        r12.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01d8, code lost:
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01d9, code lost:
        r12.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x019b, code lost:
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x019c, code lost:
        r12.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0164, code lost:
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0165, code lost:
        r12.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x023e A[Catch: all -> 0x024a, TryCatch #8 {all -> 0x024a, blocks: (B:64:0x0230, B:66:0x0234, B:100:0x023e, B:102:0x0242), top: B:63:0x0230 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0220 A[Catch: all -> 0x022c, TryCatch #10 {all -> 0x022c, blocks: (B:53:0x01dc, B:55:0x01e0, B:59:0x01fa, B:61:0x0200, B:105:0x0206, B:107:0x020a, B:108:0x0211, B:109:0x0220, B:111:0x0224, B:56:0x01e5, B:58:0x01eb), top: B:52:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cc A[Catch: all -> 0x01d8, TryCatch #9 {all -> 0x01d8, blocks: (B:49:0x019f, B:51:0x01a3, B:114:0x01cc, B:116:0x01d0), top: B:48:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a3 A[Catch: all -> 0x01d8, TryCatch #9 {all -> 0x01d8, blocks: (B:49:0x019f, B:51:0x01a3, B:114:0x01cc, B:116:0x01d0), top: B:48:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e0 A[Catch: all -> 0x022c, TRY_LEAVE, TryCatch #10 {all -> 0x022c, blocks: (B:53:0x01dc, B:55:0x01e0, B:59:0x01fa, B:61:0x0200, B:105:0x0206, B:107:0x020a, B:108:0x0211, B:109:0x0220, B:111:0x0224, B:56:0x01e5, B:58:0x01eb), top: B:52:0x01dc }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0234 A[Catch: all -> 0x024a, TryCatch #8 {all -> 0x024a, blocks: (B:64:0x0230, B:66:0x0234, B:100:0x023e, B:102:0x0242), top: B:63:0x0230 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x025d A[Catch: all -> 0x02bb, TryCatch #8 {all -> 0x02bb, blocks: (B:68:0x024e, B:70:0x025d, B:72:0x0275, B:74:0x0279, B:80:0x0285, B:82:0x0289, B:83:0x0290, B:85:0x0294, B:91:0x02af, B:93:0x02b3, B:86:0x0299, B:88:0x029f), top: B:67:0x024e }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0275 A[Catch: all -> 0x02bb, TryCatch #8 {all -> 0x02bb, blocks: (B:68:0x024e, B:70:0x025d, B:72:0x0275, B:74:0x0279, B:80:0x0285, B:82:0x0289, B:83:0x0290, B:85:0x0294, B:91:0x02af, B:93:0x02b3, B:86:0x0299, B:88:0x029f), top: B:67:0x024e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0281  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(final Context context, final String str, String str2) {
        int innerConfig;
        CrashApi createInstanceEx;
        String str3;
        String str4;
        String str5 = "2G/3G";
        if (context == null || str == null) {
            Log.e(TAG, "context is null or appkey is null, init failed.");
            return;
        }
        mContext = context;
        final SharedPreferences sharedPreferences = SharedPreferencesUtils.getSharedPreferences(context, INTEGRATIONTESTING_SP);
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("mDebug", isDebug);
            bundle.putBoolean("mEncryptLog", isEncrypt);
            bundle.putBoolean("mZipLog", isZip);
            bundle.putBoolean(KEY_ENABLE_CRASH_JAVA, enableJavaLog);
            bundle.putBoolean(KEY_ENABLE_CRASH_NATIVE, enableNativeLog);
            bundle.putBoolean(KEY_ENABLE_ANR, enableANRLog);
            bundle.putBoolean(KEY_ENABLE_CRASH_UNEXP, false);
            bundle.putBoolean("mIsInternational", isIntl);
            createInstanceEx = CrashApi.createInstanceEx(context, str, isDebug, bundle, new CrashClientImpl());
        } catch (Throwable unused) {
        }
        try {
            if (createInstanceEx != null) {
                createInstanceEx.addHeaderInfo(KEY_HEADER_APPKEY, str);
                createInstanceEx.addHeaderInfo(KEY_HEADER_CHANNEL, str2);
                createInstanceEx.addHeaderInfo(KEY_HEADER_OS, "android");
                createInstanceEx.addHeaderInfo(KEY_HEADER_CRASH_VERSION, crashSdkVersion);
                createInstanceEx.addHeaderInfo(KEY_HEADER_UMID, getUMID(context));
                String[] activeUser = UMCrashUtils.getActiveUser(context);
                if (activeUser != null && activeUser.length == 2) {
                    createInstanceEx.addHeaderInfo(KEY_HEADER_PUID, activeUser[1]);
                    createInstanceEx.addHeaderInfo(KEY_HEADER_PROVIDER, activeUser[0]);
                }
                createInstanceEx.addHeaderInfo(KEY_HEADER_CARRIER, UMCrashUtils.getNetworkOperatorName(context));
                if (!TextUtils.isEmpty(userBver)) {
                    createInstanceEx.addHeaderInfo(KEY_HEADER_BVER, userBver);
                }
                if (!TextUtils.isEmpty(userBsver)) {
                    createInstanceEx.addHeaderInfo(KEY_HEADER_BSVER, userBsver);
                }
                if (!TextUtils.isEmpty(userBesrial)) {
                    createInstanceEx.addHeaderInfo(KEY_HEADER_BESRIAL, userBesrial);
                }
                String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(context);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    str5 = NetworkUtil.NETWORK_TYPE_WIFI;
                } else if (!str5.equals(networkAccessMode[0])) {
                    str5 = "unknow";
                }
                createInstanceEx.addHeaderInfo(KEY_HEADER_ACCESS, str5);
                if (!"".equals(networkAccessMode[1])) {
                    createInstanceEx.addHeaderInfo(KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
                }
                int networkTypeUmeng = NetworkUtil.getNetworkTypeUmeng(context);
                createInstanceEx.addHeaderInfo(KEY_HEADER_NETWORK_TYPE, "" + networkTypeUmeng);
                createInstanceEx.addHeaderInfo("others_OS", UMCrashUtils.isHarmony(context) ? "harmony" : "Android");
                if (context instanceof Application) {
                    ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.umcrash.UMCrash.1
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityCreated(Activity activity, Bundle bundle2) {
                            Intent intent;
                            Uri data;
                            String scheme;
                            long j;
                            boolean z;
                            UMCrash.saveActivityState(activity.getLocalClassName(), UMCrash.KEY_ACTIITY_ON_CREATED);
                            if (UMCrash.index != 0 || (intent = activity.getIntent()) == null || (data = intent.getData()) == null || (scheme = data.getScheme()) == null || scheme.isEmpty()) {
                                return;
                            }
                            if (!scheme.contains("um." + str)) {
                                return;
                            }
                            Set<String> queryParameterNames = data.getQueryParameterNames();
                            if (!queryParameterNames.contains(UMCrash.IT_DEBUGKEY) || !queryParameterNames.contains(UMCrash.IT_SENDAGING)) {
                                return;
                            }
                            String queryParameter = data.getQueryParameter(UMCrash.IT_DEBUGKEY);
                            try {
                                j = Long.parseLong(data.getQueryParameter(UMCrash.IT_SENDAGING));
                            } catch (NumberFormatException unused2) {
                                j = 0;
                            }
                            if (j < 0) {
                                sharedPreferences.edit().clear().apply();
                                z = false;
                            } else {
                                if (j > 6) {
                                    j = 6;
                                }
                                sharedPreferences.edit().putString("debugkey", queryParameter).apply();
                                sharedPreferences.edit().putLong(UMCrash.SP_KEY_TIMESTAMP, System.currentTimeMillis() + (j * 60 * 60 * 1000)).apply();
                                UMCrashUtils.setIntegrationTesingParams(queryParameter);
                                z = true;
                            }
                            IntegrationTestingUtil.setIntegrationTestingInPeriod(z);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityDestroyed(Activity activity) {
                            UMCrash.saveActivityState(activity.getLocalClassName(), UMCrash.KEY_ACTIITY_ON_DESTROYED);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityPaused(Activity activity) {
                            UMCrash.saveActivityState(activity.getLocalClassName(), UMCrash.KEY_ACTIITY_ON_PAUSED);
                            UMCrash.access$810();
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityResumed(Activity activity) {
                            UMCrash.saveActivityState(activity.getLocalClassName(), UMCrash.KEY_ACTIITY_ON_RESUMED);
                            UMMemoryMonitor.get().onActivityResumed(activity);
                            UMCrash.access$808();
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivitySaveInstanceState(Activity activity, Bundle bundle2) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStarted(Activity activity) {
                            UMCrash.saveActivityState(activity.getLocalClassName(), UMCrash.KEY_ACTIITY_ON_STARTED);
                            UMMemoryMonitor.get().onActivityStarted(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public void onActivityStopped(Activity activity) {
                            UMCrash.saveActivityState(activity.getLocalClassName(), UMCrash.KEY_ACTIITY_ON_STOPPED);
                            UMMemoryMonitor.get().onActivityStopped(activity);
                        }
                    });
                    createInstanceEx.registerInfoCallback(KEY_CALLBACK_UMID, 1048593);
                    createInstanceEx.registerInfoCallback(KEY_CALLBACK_PAGE_ACTION, 1048593);
                    initReporter(context, str, str2);
                    String string = sharedPreferences.getString("debugkey", "");
                    if (sharedPreferences.getLong(SP_KEY_TIMESTAMP, 0L) - System.currentTimeMillis() >= 0 || TextUtils.isEmpty(string)) {
                        sharedPreferences.edit().clear().apply();
                        IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
                    } else {
                        IntegrationTestingUtil.setIntegrationTestingInPeriod(true);
                        UMCrashUtils.setIntegrationTesingParams(string);
                    }
                    if (!enablePaLog) {
                        PAFactory.Builder builder = new PAFactory.Builder(context.getApplicationContext(), new IEfsReporter() { // from class: com.umeng.umcrash.UMCrash.2
                            @Override // com.efs.sdk.p318pa.config.IEfsReporter
                            public EfsReporter getReporter() {
                                return UMCrash.sReporter;
                            }
                        });
                        builder.packageLevel(PackageLevel.RELEASE);
                        PAFactory build = builder.build();
                        build.getPaInstance().start();
                        isPA = build.getConfigManager().enableTracer();
                    } else if (isDebug) {
                        Log.e(TAG, "enablePaLog is false");
                    }
                    if (!enableLaunchLog) {
                        LaunchManager.init(context, sReporter);
                        if (LaunchManager.getLaunchConfigManager() != null) {
                            isLa = LaunchManager.getLaunchConfigManager().enableTracer();
                        }
                        String uMId = UMUtils.getUMId(context);
                        if (uMId == null || TextUtils.isEmpty(uMId)) {
                            if (isDebug) {
                                Log.i(TAG, "begin register common callback.  key is umid.");
                            }
                            ImprintHandler.getImprintService(context).registImprintCallback(C6817am.f26963g, new UMImprintChangeCallback() { // from class: com.umeng.umcrash.UMCrash.3
                                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                                public void onImprintValueChanged(String str6, String str7) {
                                    if (UMCrash.isDebug) {
                                        String str8 = UMCrash.TAG;
                                        Log.i(str8, "common callback.  key is " + str6 + "; value is " + str7);
                                    }
                                    try {
                                        if (!C6817am.f26963g.equals(str6)) {
                                            return;
                                        }
                                        LaunchManager.sendLaunchCache(context, str7);
                                        ImprintHandler.getImprintService(context).unregistImprintCallback(C6817am.f26963g, this);
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                }
                            });
                        }
                    } else if (isDebug) {
                        Log.e(TAG, "enableLaunchLog is false");
                    }
                    if (!enableMemLog) {
                        UMMemoryMonitor.get().start(context, sReporter);
                    } else if (isDebug) {
                        Log.e(TAG, "enableMemLog is false");
                    }
                    innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
                    if (isDebug) {
                        String str6 = TAG;
                        Log.i(str6, "inner config : net rate is " + innerConfig);
                    }
                    if (innerConfig != 0) {
                        if (!isDebug) {
                            return;
                        }
                        Log.i(TAG, "inner config : net close.");
                        return;
                    } else if (innerConfig != 100) {
                        return;
                    } else {
                        if (isDebug) {
                            Log.i(TAG, "inner config : net open.");
                        }
                        if (!enableNetLog) {
                            if (!isDebug) {
                                return;
                            }
                            Log.e(TAG, "enableNetLog is false");
                            return;
                        }
                        NetManager.init(context, sReporter);
                        if (NetManager.getNetConfigManager() == null) {
                            return;
                        }
                        isNet = NetManager.getNetConfigManager().enableTracer();
                        return;
                    }
                }
                str3 = TAG;
                str4 = "context not instanceof application.";
            } else {
                str3 = TAG;
                str4 = "create CrashAPI is null.";
            }
            innerConfig = UMCrashUtils.getInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, -1);
            if (isDebug) {
            }
            if (innerConfig != 0) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return;
        }
        Log.e(str3, str4);
        initReporter(context, str, str2);
        String string2 = sharedPreferences.getString("debugkey", "");
        if (sharedPreferences.getLong(SP_KEY_TIMESTAMP, 0L) - System.currentTimeMillis() >= 0) {
        }
        sharedPreferences.edit().clear().apply();
        IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
        if (!enablePaLog) {
        }
        if (!enableLaunchLog) {
        }
        if (!enableMemLog) {
        }
    }

    public static void initConfig(Bundle bundle) {
        if (bundle != null) {
            if (bundle.getBoolean(KEY_ENABLE_CRASH_JAVA, true)) {
                enableJavaLog = true;
            } else {
                enableJavaLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_CRASH_NATIVE, true)) {
                enableNativeLog = true;
            } else {
                enableNativeLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_ANR, true)) {
                enableANRLog = true;
            } else {
                enableANRLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_PA, true)) {
                enablePaLog = true;
            } else {
                enablePaLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_LAUNCH, true)) {
                enableLaunchLog = true;
            } else {
                enableLaunchLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_MEM, true)) {
                enableMemLog = true;
            } else {
                enableMemLog = false;
            }
            if (bundle.getBoolean(KEY_ENABLE_NET, true)) {
                enableNetLog = true;
            } else {
                enableNetLog = false;
            }
        }
    }

    private static void initReporter(final Context context, String str, String str2) {
        HashMap hashMap = new HashMap(1);
        hashMap.put(KEY_HEADER_UMID, getUMID(context));
        hashMap.put(KEY_HEADER_CHANNEL, str2);
        hashMap.put(KEY_HEADER_CARRIER, UMCrashUtils.getNetworkOperatorName(context));
        hashMap.put(KEY_HEADER_OS, "android");
        hashMap.put(KEY_HEADER_CRASH_VERSION, crashSdkVersion);
        try {
            String[] activeUser = UMCrashUtils.getActiveUser(context);
            if (activeUser != null && activeUser.length == 2) {
                hashMap.put(KEY_HEADER_PUID, activeUser[1]);
                hashMap.put(KEY_HEADER_PROVIDER, activeUser[0]);
            }
        } catch (Throwable unused) {
            hashMap.put(KEY_HEADER_PUID, "");
            hashMap.put(KEY_HEADER_PROVIDER, "");
        }
        if (!TextUtils.isEmpty(userBver)) {
            hashMap.put(KEY_HEADER_BVER, userBver);
        }
        if (!TextUtils.isEmpty(userBsver)) {
            hashMap.put(KEY_HEADER_BSVER, userBsver);
        }
        if (!TextUtils.isEmpty(userBesrial)) {
            hashMap.put(KEY_HEADER_BESRIAL, userBesrial);
        }
        try {
            hashMap.put("others_OS", UMCrashUtils.isHarmony(context) ? "harmony" : "Android");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        EfsReporter build = new EfsReporter.Builder(context.getApplicationContext(), str, KEY_APM_DEFAULT_SECRET).debug(isDebug).efsDirRootName(KEY_APM_ROOT_NAME).printLogDetail(isDebug).intl(isIntl).enableWaStat(false).build();
        sReporter = build;
        build.addPublicParams(hashMap);
        try {
            sReporter.getAllSdkConfig(new String[]{UMCrashContent.APM_STATE_NET}, new IConfigCallback() { // from class: com.umeng.umcrash.UMCrash.4
                @Override // com.efs.sdk.base.observer.IConfigCallback
                public void onChange(Map<String, Object> map) {
                    try {
                        Object obj = map.get(UMCrashContent.APM_STATE_NET);
                        if (obj == null) {
                            return;
                        }
                        if (UMCrash.isDebug) {
                            Log.i("efs.config", "callback net rate is " + obj.toString());
                        }
                        UMCrashUtils.saveInnerConfig(context.getApplicationContext(), UMCrashContent.APM_STATE_NET, obj);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            });
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void registerUMCrashCallback(UMCrashCallback uMCrashCallback) {
        String str;
        String str2;
        if (uMCrashCallback != null) {
            mUMCrashCallback = uMCrashCallback;
            if (CrashApi.getInstance() != null) {
                CrashApi.getInstance().registerInfoCallback(KEY_CALLBACK_USER_STRING, 1048593);
                return;
            } else {
                str = TAG;
                str2 = "callback error, instance is null.";
            }
        } else {
            str = TAG;
            str2 = "callback error.";
        }
        Log.e(str, str2);
    }

    public static void saveActivityState(String str, String str2) {
        try {
            ArrayList<String> arrayList = mArrayList;
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() >= 20) {
                mArrayList.remove(0);
            }
            ArrayList<String> arrayList2 = mArrayList;
            arrayList2.add(str + "-" + System.currentTimeMillis() + "-" + str2);
        } catch (Throwable unused) {
        }
    }

    public static void setAppVersion(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.trim().getBytes().length > KEY_MAX_LENGTH_128) {
                    str = UMCrashUtils.splitByByte(str, KEY_MAX_LENGTH_128);
                }
                userBver = str;
            } else if (isDebug) {
                Log.e(TAG, "version is null or empty !");
            }
            if (!TextUtils.isEmpty(str2)) {
                if (str2.trim().getBytes().length > KEY_MAX_LENGTH_128) {
                    str2 = UMCrashUtils.splitByByte(str2, KEY_MAX_LENGTH_128);
                }
                userBsver = str2;
            } else if (isDebug) {
                Log.e(TAG, "sub version is null or empty !");
            }
            if (!TextUtils.isEmpty(str3)) {
                if (str3.trim().getBytes().length > KEY_MAX_LENGTH_128) {
                    str3 = UMCrashUtils.splitByByte(str3, KEY_MAX_LENGTH_128);
                }
                userBesrial = str3;
            } else if (isDebug) {
                Log.e(TAG, "build id is null or empty !");
            }
            CrashApi crashApi = CrashApi.getInstance();
            if (crashApi != null) {
                if (!TextUtils.isEmpty(userBver)) {
                    crashApi.addHeaderInfo(KEY_HEADER_BVER, userBver);
                }
                if (!TextUtils.isEmpty(userBsver)) {
                    crashApi.addHeaderInfo(KEY_HEADER_BSVER, userBsver);
                }
                if (!TextUtils.isEmpty(userBesrial)) {
                    crashApi.addHeaderInfo(KEY_HEADER_BESRIAL, userBesrial);
                }
            } else if (isDebug) {
                Log.e(TAG, "set app version. crashApi is null");
            }
            HashMap hashMap = new HashMap(1);
            if (!TextUtils.isEmpty(userBver)) {
                hashMap.put(KEY_HEADER_BVER, userBver);
            }
            if (!TextUtils.isEmpty(userBsver)) {
                hashMap.put(KEY_HEADER_BSVER, userBsver);
            }
            if (!TextUtils.isEmpty(userBesrial)) {
                hashMap.put(KEY_HEADER_BESRIAL, userBesrial);
            }
            EfsReporter efsReporter = sReporter;
            if (efsReporter != null) {
                efsReporter.addPublicParams(hashMap);
            } else if (isDebug) {
                Log.e(TAG, "set app version.  sReporter is null");
            }
            if (!TextUtils.isEmpty(userBver)) {
                UMCrashUtils.setCommonTag(KEY_HEADER_BVER, userBver);
            }
            if (!TextUtils.isEmpty(userBsver)) {
                UMCrashUtils.setCommonTag(KEY_HEADER_BSVER, userBsver);
            }
            if (TextUtils.isEmpty(userBesrial)) {
                return;
            }
            UMCrashUtils.setCommonTag(KEY_HEADER_BESRIAL, userBesrial);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setDebug(boolean z) {
        isDebug = z;
        LaunchManager.isDebug = z;
    }

    private static void useIntlServices(boolean z) {
        isIntl = z;
        if (isDebug) {
            String str = TAG;
            Log.i(str, "useIntlServices is " + isIntl);
        }
    }
}
