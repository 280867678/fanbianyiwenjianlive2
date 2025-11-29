package com.umeng.commonsdk;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C6430aa;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6458aq;
import com.umeng.analytics.pro.C6547l;
import com.umeng.common.C6614b;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMLogCommon;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.C6652b;
import com.umeng.commonsdk.internal.C6653c;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.stateless.C6680a;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C6693a;
import com.umeng.commonsdk.statistics.C6694b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.TagHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.utils.C6774b;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class UMConfigure {
    public static final int DEVICE_TYPE_BOX = 2;
    public static final int DEVICE_TYPE_PHONE = 1;
    private static final String KEY_FILE_NAME_APPKEY = "APPKEY";
    private static final String KEY_FILE_NAME_LOG = "LOG";

    /* renamed from: KEY_METHOD_NAME_PUSH_SETCHANNEL */
    private static final String f30966x1bc8bd90 = "setMessageChannel";

    /* renamed from: KEY_METHOD_NAME_PUSH_SET_SECRET */
    private static final String f30967xf7eff47c = "setSecret";
    private static final String KEY_METHOD_NAME_SETAPPKEY = "setAppkey";
    private static final String KEY_METHOD_NAME_SETCHANNEL = "setChannel";
    private static final String KEY_METHOD_NAME_SETDEBUGMODE = "setDebugMode";
    private static final String TAG = "UMConfigure";
    private static final String WRAPER_TYPE_COCOS2DX_X = "Cocos2d-x";
    private static final String WRAPER_TYPE_COCOS2DX_XLUA = "Cocos2d-x_lua";
    private static final String WRAPER_TYPE_FLUTTER = "flutter";
    private static final String WRAPER_TYPE_HYBRID = "hybrid";
    private static final String WRAPER_TYPE_NATIVE = "native";
    private static final String WRAPER_TYPE_PHONEGAP = "phonegap";
    private static final String WRAPER_TYPE_REACTNATIVE = "react-native";
    private static final String WRAPER_TYPE_UNITY = "Unity";
    private static final String WRAPER_TYPE_WEEX = "weex";
    private static boolean debugLog = false;
    private static OnGetOaidListener mOnGetOaidListener;
    public static UMLog umDebugLog = new UMLog();
    private static boolean preInitComplete = false;
    private static Object PreInitLock = new Object();
    public static String sAppkey = "";
    public static String sChannel = "";
    public static boolean isInit = false;
    private static Object lock = new Object();
    private static int preInitInvokedFlag = 0;
    private static int policyGrantInvokedFlag = 0;
    private static int policyGrantResult = 0;
    private static boolean shouldCheckShareSdk = true;
    public static MobclickAgent.PageMode AUTO_ACTIVITY_PAGE_COLLECTION = MobclickAgent.PageMode.AUTO;
    private static final String[] BUSINESS_TYPE = {"apm", "push", "share", "ulink", "uverify", "usms", "urec", "abtest", "game", C6448am.f24009al};
    private static boolean isFinish = false;
    private static Object lockObject = new Object();

    /* loaded from: classes.dex */
    public enum BS_TYPE {
        APM,
        PUSH,
        SHARE,
        ULINK,
        UVERIFY,
        USMS,
        UREC,
        ABTEST,
        GAME,
        ZID
    }

    private static boolean checkShareSdk(Class<?> cls) {
        try {
            return cls.getDeclaredField("isZyb") != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void deleteModuleTag(BS_TYPE bs_type, String str) {
        String str2;
        if (bs_type == null) {
            str2 = UMLogCommon.SC_10025;
        } else if (!TextUtils.isEmpty(str)) {
            try {
                if (str.trim().getBytes().length > 64) {
                    Log.e("UMLog", UMLogCommon.SC_10021);
                    return;
                }
                int ordinal = bs_type.ordinal();
                String str3 = "";
                String[] strArr = BUSINESS_TYPE;
                if (ordinal < strArr.length) {
                    str3 = strArr[ordinal];
                }
                if (TextUtils.isEmpty(str3)) {
                    Log.e("UMLog", UMLogCommon.SC_10022);
                    return;
                }
                TagHelper.deleteModuleTag(str3 + "_" + str);
                return;
            } catch (Throwable unused) {
                return;
            }
        } else {
            str2 = UMLogCommon.SC_10020;
        }
        Log.e("UMLog", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void enterRTDModeIfNeeded(Context context) {
        long longValue;
        long longValue2;
        if (context == null) {
            return;
        }
        String m28853a = C6614b.m28853a(context, AnalyticsConfig.RTD_SP_FILE, "debugkey");
        if (TextUtils.isEmpty(m28853a)) {
            return;
        }
        String m28853a2 = C6614b.m28853a(context, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_START_TIME);
        String m28853a3 = C6614b.m28853a(context, AnalyticsConfig.RTD_SP_FILE, AnalyticsConfig.RTD_PERIOD);
        if (!TextUtils.isEmpty(m28853a2)) {
            try {
                longValue = Long.valueOf(m28853a2).longValue();
            } catch (Throwable unused) {
            }
            if (!TextUtils.isEmpty(m28853a3)) {
                try {
                    longValue2 = Long.valueOf(m28853a3).longValue();
                } catch (Throwable unused2) {
                }
                if (longValue != 0 || longValue2 == 0) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
                    C6614b.m28854a(context, AnalyticsConfig.RTD_SP_FILE);
                } else if (System.currentTimeMillis() - longValue > longValue2 * 60 * 1000) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值已经超时，清除缓存数据。");
                    C6614b.m28854a(context, AnalyticsConfig.RTD_SP_FILE);
                    if (!AnalyticsConfig.isRealTimeDebugMode()) {
                        return;
                    }
                    AnalyticsConfig.turnOffRealTimeDebug();
                    return;
                } else {
                    HashMap hashMap = new HashMap();
                    hashMap.put("debugkey", m28853a);
                    if (AnalyticsConfig.isRealTimeDebugMode()) {
                        return;
                    }
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值在有效期内，切换到埋点验证模式。");
                    AnalyticsConfig.turnOnRealTimeDebug(hashMap);
                    return;
                }
            }
            longValue2 = 0;
            if (longValue != 0) {
            }
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
            C6614b.m28854a(context, AnalyticsConfig.RTD_SP_FILE);
        }
        longValue = 0;
        if (!TextUtils.isEmpty(m28853a3)) {
        }
        longValue2 = 0;
        if (longValue != 0) {
        }
        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
        C6614b.m28854a(context, AnalyticsConfig.RTD_SP_FILE);
    }

    private static Class<?> getClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static Object getDecInstanceObject(Class<?> cls) {
        Constructor<?> constructor;
        if (cls != null) {
            try {
                constructor = cls.getDeclaredConstructor(new Class[0]);
            } catch (NoSuchMethodException unused) {
                constructor = null;
            }
            if (constructor == null) {
                return null;
            }
            constructor.setAccessible(true);
            try {
                return constructor.newInstance(new Object[0]);
            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused2) {
                return null;
            }
        }
        return null;
    }

    private static Method getDecMethod(Class<?> cls, String str, Class<?>[] clsArr) {
        Method method = null;
        if (cls != null) {
            try {
                method = cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
            if (method != null) {
                method.setAccessible(true);
            }
        }
        return method;
    }

    public static boolean getInitStatus() {
        boolean z;
        synchronized (lockObject) {
            z = isFinish;
        }
        return z;
    }

    private static Map<String, String> getModuleTags() {
        try {
            return TagHelper.getModuleTags();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void getOaid(Context context, OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            if (!debugLog) {
                return;
            }
            Log.e(TAG, "context is null !!!");
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        mOnGetOaidListener = onGetOaidListener;
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMConfigure.4
            @Override // java.lang.Runnable
            public void run() {
                String m28098a = C6430aa.m28098a(applicationContext);
                if (UMConfigure.mOnGetOaidListener != null) {
                    UMConfigure.mOnGetOaidListener.onGetOaid(m28098a);
                }
            }
        }).start();
    }

    public static String[] getTestDeviceInfo(Context context) {
        String[] strArr = new String[2];
        if (context != null) {
            try {
                strArr[0] = DeviceConfig.getDeviceIdForGeneral(context);
                strArr[1] = DeviceConfig.getMac(context);
            } catch (Exception unused) {
            }
        }
        return strArr;
    }

    public static String getUMIDString(Context context) {
        if (context != null) {
            return UMUtils.getUMId(context.getApplicationContext());
        }
        return null;
    }

    public static String getUmengZID(Context context) {
        if (context != null) {
            return UMUtils.getZid(context.getApplicationContext());
        }
        return null;
    }

    private static void ignoreSdkCheck(Context context) {
        shouldCheckShareSdk = false;
    }

    public static void init(Context context, int i, String str) {
        init(context, null, null, i, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(63:20|21|22|(2:24|25)|27|28|(2:32|(1:34))|36|37|(2:41|(1:43))|45|(2:47|(1:49))|50|(3:54|(1:58)|59)|60|(1:62)|63|(2:65|(1:71))|72|(1:74)|75|76|(4:78|(1:80)(1:84)|81|(1:83))|85|(1:87)|88|(1:92)|94|95|(6:99|(2:101|(1:103))|104|(2:106|(1:108))|109|(1:111)(4:112|(1:114)|115|(2:117|(1:119))))|120|121|(2:125|(1:127))|129|130|131|(2:133|(1:135))|137|138|(1:142)|143|(2:145|(1:147))|149|150|151|(1:153)|155|156|(1:158)|160|3ac|165|(3:167|3b8|179)|186|(1:188)(9:208|(1:210)|190|(1:192)|193|194|(1:200)|202|(2:204|205)(1:206))|189|190|(0)|193|194|(3:196|198|200)|202|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0437 A[Catch: all -> 0x043e, Exception -> 0x045a, TRY_LEAVE, TryCatch #11 {Exception -> 0x045a, blocks: (B:3:0x0004, B:5:0x0008, B:7:0x0029, B:9:0x002d, B:13:0x0035, B:15:0x0039, B:17:0x003d, B:20:0x0045, B:45:0x00a3, B:47:0x00a9, B:50:0x00b3, B:52:0x00c5, B:54:0x00cd, B:56:0x00d3, B:58:0x00d7, B:59:0x00de, B:60:0x00e3, B:62:0x00e7, B:63:0x0107, B:65:0x010c, B:67:0x0118, B:69:0x011e, B:71:0x0126, B:72:0x013d, B:74:0x0146, B:129:0x02c4, B:160:0x03aa, B:161:0x03ac, B:165:0x03b0, B:167:0x03b6, B:168:0x03b8, B:185:0x03fb, B:186:0x03fc, B:188:0x0402, B:189:0x0414, B:190:0x0431, B:192:0x0437, B:208:0x0418, B:210:0x0425, B:214:0x043d), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context, String str, String str2, int i, String str3) {
        String str4;
        StringBuilder sb;
        Context applicationContext;
        Method declaredMethod;
        Object invoke;
        Method declaredMethod2;
        int i2;
        C6653c mo23951a;
        Method declaredMethod3;
        Method declaredMethod4;
        Object invoke2;
        Class<?> cls;
        Method declaredMethod5;
        try {
            try {
                if (debugLog) {
                    Log.i(TAG, "common version is 9.4.7");
                    Log.i(TAG, "common type is " + SdkVersion.SDK_TYPE);
                }
            } catch (Exception e) {
                e = e;
                if (debugLog) {
                    str4 = TAG;
                    sb = new StringBuilder();
                    sb.append("init e is ");
                    sb.append(e);
                    Log.e(str4, sb.toString());
                }
            }
        } catch (Throwable th) {
            e = th;
            if (debugLog) {
                str4 = TAG;
                sb = new StringBuilder();
                sb.append("init e is ");
                sb.append(e);
                Log.e(str4, sb.toString());
            }
        }
        if (context == null) {
            if (!debugLog) {
                return;
            }
            Log.e(TAG, "context is null !!!");
        } else if (isInit) {
            if (!debugLog) {
                return;
            }
            Log.e(TAG, "has inited !!!");
        } else {
            final Context applicationContext2 = context.getApplicationContext();
            try {
                if (getClass("com.umeng.umzid.ZIDManager") == null) {
                    Log.e(TAG, "--->>> SDK 初始化失败，请检查是否集成umeng-asms-1.2.x.aar库。<<<--- ");
                    new Thread() { // from class: com.umeng.commonsdk.UMConfigure.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                Looper.prepare();
                                Toast.makeText(applicationContext2, "SDK 初始化失败，请检查是否集成umeng-asms-1.2.X.aar库。", 1).show();
                                Looper.loop();
                            } catch (Throwable unused) {
                            }
                        }
                    }.start();
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                Class<?> cls2 = getClass("com.umeng.message.PushAgent");
                if (cls2 != null && !checkShareSdk(cls2)) {
                    Log.e("UMLog", UMLogCommon.SC_10015);
                    if (shouldCheckShareSdk) {
                        new Thread() { // from class: com.umeng.commonsdk.UMConfigure.2
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                try {
                                    Looper.prepare();
                                    Toast.makeText(applicationContext2, UMLogCommon.SC_10015, 1).show();
                                    Looper.loop();
                                } catch (Throwable unused2) {
                                }
                            }
                        }.start();
                    }
                }
            } catch (Throwable unused2) {
            }
            try {
                Class<?> cls3 = getClass("com.umeng.socialize.UMShareAPI");
                if (cls3 != null && !checkShareSdk(cls3)) {
                    Log.e("UMLog", UMLogCommon.SC_10015);
                    if (shouldCheckShareSdk) {
                        new Thread() { // from class: com.umeng.commonsdk.UMConfigure.3
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                try {
                                    Looper.prepare();
                                    Toast.makeText(applicationContext2, UMLogCommon.SC_10015, 1).show();
                                    Looper.loop();
                                } catch (Throwable unused3) {
                                }
                            }
                        }.start();
                    }
                }
            } catch (Throwable unused3) {
            }
            if (!isPreInit()) {
                preInitInternal(applicationContext2, str, str2);
                if (!isPreInit()) {
                    return;
                }
            }
            UMUtils.setAppkey(applicationContext2, sAppkey);
            String lastAppkey = UMUtils.getLastAppkey(applicationContext2);
            if (!TextUtils.isEmpty(sAppkey) && !sAppkey.equals(lastAppkey)) {
                if (!TextUtils.isEmpty(lastAppkey) && debugLog) {
                    UMLog.mutlInfo(UMLogCommon.SC_10008, 2, "");
                }
                UMUtils.setLastAppkey(applicationContext2, sAppkey);
            }
            if (debugLog) {
                Log.i(TAG, "current appkey is " + sAppkey + ", last appkey is " + lastAppkey);
            }
            if (debugLog) {
                String appkeyByXML = UMUtils.getAppkeyByXML(applicationContext2);
                if (!TextUtils.isEmpty(sAppkey) && !TextUtils.isEmpty(appkeyByXML) && !sAppkey.equals(appkeyByXML)) {
                    UMLog.mutlInfo(UMLogCommon.SC_10011, 3, "", new String[]{"@", "#"}, new String[]{sAppkey, appkeyByXML});
                }
            }
            UMUtils.setChannel(applicationContext2, sChannel);
            if (debugLog) {
                Log.i(TAG, "channel is " + sChannel);
            }
            try {
                Class<?> cls4 = Class.forName("com.umeng.analytics.MobclickAgent");
                Method declaredMethod6 = cls4.getDeclaredMethod("init", Context.class);
                if (declaredMethod6 != null) {
                    declaredMethod6.setAccessible(true);
                    declaredMethod6.invoke(cls4, applicationContext2);
                    if (FieldManager.allow(C6774b.f25345F)) {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> FirstResumeTrigger enabled.");
                        C6547l.m28620a(applicationContext2).mo23787b(applicationContext2);
                    } else {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> FirstResumeTrigger disabled.");
                    }
                    if (debugLog) {
                        UMLog.mutlInfo(UMLogCommon.SC_10003, 2, "");
                    }
                }
                Class.forName("com.umeng.analytics.game.UMGameAgent");
                Method declaredMethod7 = cls4.getDeclaredMethod("setGameScenarioType", Context.class);
                if (declaredMethod7 != null) {
                    declaredMethod7.setAccessible(true);
                    declaredMethod7.invoke(cls4, applicationContext2);
                }
                if (C6694b.f25109a.indexOf("e") >= 0 && (declaredMethod5 = (cls = Class.forName("com.umeng.analytics.MobclickAgent")).getDeclaredMethod("disableExceptionCatch", new Class[0])) != null) {
                    declaredMethod5.setAccessible(true);
                    declaredMethod5.invoke(cls, new Object[0]);
                }
            } catch (Throwable unused4) {
            }
            try {
                Class<?> cls5 = Class.forName("com.umeng.message.MessageSharedPrefs");
                Method declaredMethod8 = cls5.getDeclaredMethod("getInstance", Context.class);
                if (declaredMethod8 != null && (invoke2 = declaredMethod8.invoke(cls5, applicationContext2)) != null) {
                    Method declaredMethod9 = cls5.getDeclaredMethod("setMessageAppKey", String.class);
                    if (declaredMethod9 != null) {
                        declaredMethod9.setAccessible(true);
                        declaredMethod9.invoke(invoke2, sAppkey);
                        if (debugLog) {
                            UMLog.mutlInfo(UMLogCommon.SC_10004, 2, "");
                        }
                    }
                    Method declaredMethod10 = cls5.getDeclaredMethod(f30966x1bc8bd90, String.class);
                    if (declaredMethod10 != null) {
                        declaredMethod10.setAccessible(true);
                        declaredMethod10.invoke(invoke2, sChannel);
                        if (debugLog) {
                            UMLog.mutlInfo(UMLogCommon.SC_10005, 2, "");
                        }
                    }
                    if (TextUtils.isEmpty(str3)) {
                        boolean z = debugLog;
                    } else {
                        if (debugLog) {
                            Log.i(TAG, "push secret is " + str3);
                        }
                        Method declaredMethod11 = cls5.getDeclaredMethod("setMessageAppSecret", String.class);
                        if (declaredMethod11 != null) {
                            declaredMethod11.setAccessible(true);
                            declaredMethod11.invoke(invoke2, str3);
                            if (debugLog) {
                                UMLog.mutlInfo(UMLogCommon.SC_10009, 2, "");
                            }
                        }
                    }
                }
            } catch (Exception unused5) {
            }
            try {
                Class<?> cls6 = getClass("com.umeng.socialize.UMShareAPI");
                setFile(cls6, KEY_FILE_NAME_APPKEY, sAppkey);
                if (cls6 != null && (declaredMethod4 = cls6.getDeclaredMethod("init", Context.class, String.class)) != null) {
                    declaredMethod4.setAccessible(true);
                    declaredMethod4.invoke(cls6, applicationContext2, sAppkey);
                    if (debugLog) {
                        UMLog.mutlInfo(UMLogCommon.SC_10006, 2, "");
                    }
                }
            } catch (Throwable unused6) {
            }
            AnalyticsConstants.setDeviceType(i);
            try {
                Class<?> cls7 = Class.forName("com.umeng.error.UMError");
                Method declaredMethod12 = cls7.getDeclaredMethod("init", Context.class);
                if (declaredMethod12 != null) {
                    declaredMethod12.setAccessible(true);
                    declaredMethod12.invoke(cls7, applicationContext2);
                    if (debugLog) {
                        UMLog.mutlInfo(UMLogCommon.SC_10010, 2, "");
                    }
                }
            } catch (Throwable unused7) {
            }
            try {
                Class<?> cls8 = Class.forName("com.umeng.umcrash.UMCrash");
                if (SdkVersion.SDK_TYPE == 1 && (declaredMethod3 = cls8.getDeclaredMethod("useIntlServices", Boolean.TYPE)) != null) {
                    declaredMethod3.setAccessible(true);
                    declaredMethod3.invoke(cls8, Boolean.TRUE);
                }
                Method declaredMethod13 = cls8.getDeclaredMethod("init", Context.class, String.class, String.class);
                if (declaredMethod13 != null) {
                    declaredMethod13.setAccessible(true);
                    declaredMethod13.invoke(cls8, applicationContext2, sAppkey, sChannel);
                    if (debugLog) {
                        UMLog.mutlInfo(UMLogCommon.SC_10014, 2, "");
                    }
                }
            } catch (Throwable unused8) {
            }
            try {
                Method declaredMethod14 = Class.forName("com.umeng.vt.facade.EventFacade").getDeclaredMethod("init", Application.class, String.class, String.class, Integer.TYPE, String.class);
                if (declaredMethod14 != null) {
                    declaredMethod14.invoke(null, applicationContext2, sAppkey, sChannel, Integer.valueOf(i), str3);
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>>初始化 EventFacade 成功.");
                }
            } catch (Throwable unused9) {
            }
            try {
                Method declaredMethod15 = Class.forName("com.umeng.vt.common.VTTracker").getDeclaredMethod("init", Application.class, String.class);
                if (declaredMethod15 != null) {
                    declaredMethod15.invoke(null, applicationContext2, sAppkey);
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>>初始化 VTTracker 成功.");
                }
            } catch (Throwable unused10) {
            }
            synchronized (lockObject) {
                isFinish = true;
            }
            if (needCheckPolicyResult(applicationContext2)) {
                synchronized (lock) {
                    if (preInitInvokedFlag == 0) {
                        Log.e(TAG, UMLogCommon.SC_10026);
                    }
                    if (policyGrantResult == 0) {
                        Log.e(TAG, UMLogCommon.SC_10028);
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(C6651a.f24985G, preInitInvokedFlag);
                        jSONObject.put(C6651a.f24986H, policyGrantInvokedFlag);
                        jSONObject.put("policyGrantResult", policyGrantResult);
                        UMWorkDispatch.sendEvent(applicationContext2, C6651a.f24979A, C6652b.m28945a(applicationContext2).mo23951a(), jSONObject);
                    } catch (Throwable unused11) {
                    }
                }
            }
            if (!needSendZcfgEnv(applicationContext2)) {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 走正常逻辑.");
                if (FieldManager.m28880b()) {
                    i2 = C6651a.f25012y;
                    mo23951a = C6652b.m28945a(applicationContext2).mo23951a();
                }
                if (isDebugLog()) {
                    UMConfigureInternation.doSelfCheck(applicationContext2);
                }
                applicationContext = context.getApplicationContext();
                Class<?> cls9 = Class.forName("com.umeng.cconfig.UMRemoteConfig");
                declaredMethod = cls9.getDeclaredMethod("getInstance", new Class[0]);
                if (declaredMethod != null && (invoke = declaredMethod.invoke(cls9, new Object[0])) != null && (declaredMethod2 = cls9.getDeclaredMethod("init", Context.class)) != null) {
                    declaredMethod2.setAccessible(true);
                    declaredMethod2.invoke(invoke, applicationContext);
                }
                enterRTDModeIfNeeded(context.getApplicationContext());
                if (!isInit) {
                    return;
                }
                isInit = true;
                return;
            }
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 走零号报文发送逻辑");
            i2 = C6651a.f25003p;
            mo23951a = C6652b.m28945a(applicationContext2).mo23951a();
            UMWorkDispatch.sendEvent(applicationContext2, i2, mo23951a, null);
            if (isDebugLog()) {
            }
            applicationContext = context.getApplicationContext();
            Class<?> cls92 = Class.forName("com.umeng.cconfig.UMRemoteConfig");
            declaredMethod = cls92.getDeclaredMethod("getInstance", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(invoke, applicationContext);
            }
            enterRTDModeIfNeeded(context.getApplicationContext());
            if (!isInit) {
            }
        }
    }

    private static void invoke(Method method, Object obj, Object[] objArr) {
        if (method == null || obj == null) {
            return;
        }
        try {
            method.invoke(obj, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
        }
    }

    private static void invoke(Method method, Object[] objArr) {
        if (method != null) {
            try {
                method.invoke(null, objArr);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public static boolean isDebugLog() {
        return debugLog;
    }

    private static boolean isPreInit() {
        boolean z;
        synchronized (PreInitLock) {
            z = preInitComplete;
        }
        return z;
    }

    private static boolean needCheckPolicyResult(Context context) {
        File filesDir = context.getFilesDir();
        StringBuilder sb = new StringBuilder();
        sb.append(filesDir.getAbsolutePath());
        sb.append(File.separator);
        sb.append(C6458aq.f24132m);
        return !new File(sb.toString()).exists();
    }

    public static boolean needSendZcfgEnv(Context context) {
        File filesDir = context.getFilesDir();
        StringBuilder sb = new StringBuilder();
        sb.append(filesDir.getAbsolutePath());
        sb.append(File.separator);
        sb.append(C6458aq.f24131l);
        return !new File(sb.toString()).exists();
    }

    public static void preInit(Context context, String str, String str2) {
        synchronized (lock) {
            preInitInvokedFlag = 1;
        }
        preInitInternal(context, str, str2);
    }

    private static void preInitInternal(Context context, String str, String str2) {
        if (context == null) {
            if (!debugLog) {
                return;
            }
            Log.e(TAG, "preInit: context is null, pls check!");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            str = UMUtils.getAppkeyByXML(applicationContext);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = UMUtils.getChannelByXML(applicationContext);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "Unknown";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sAppkey = str;
        sChannel = str2;
        UMGlobalContext.getInstance(applicationContext);
        C6547l.m28620a(applicationContext);
        if (!needSendZcfgEnv(applicationContext)) {
            FieldManager.m28879a().mo23937a(applicationContext);
        }
        synchronized (PreInitLock) {
            preInitComplete = true;
        }
    }

    private static void setCheckDevice(boolean z) {
        AnalyticsConstants.CHECK_DEVICE = z;
    }

    public static void setEncryptEnabled(boolean z) {
        C6694b.m29087a(z);
    }

    private static void setFile(Class<?> cls, String str, String str2) {
        if (cls != null) {
            try {
                cls.getField(str).set(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    private static void setFile(Class<?> cls, String str, boolean z) {
        if (cls != null) {
            try {
                cls.getField(str).set(str, Boolean.valueOf(z));
            } catch (Exception unused) {
            }
        }
    }

    private static void setLatencyWindow(long j) {
        C6693a.f25108c = ((int) j) * IjkMediaCodecInfo.RANK_MAX;
    }

    public static void setLogEnabled(boolean z) {
        StringBuilder sb;
        try {
            debugLog = z;
            MLog.DEBUG = z;
            Class<?> cls = getClass("com.umeng.message.PushAgent");
            Object decInstanceObject = getDecInstanceObject(cls);
            Class cls2 = Boolean.TYPE;
            invoke(getDecMethod(cls, KEY_METHOD_NAME_SETDEBUGMODE, new Class[]{cls2}), decInstanceObject, new Object[]{Boolean.valueOf(z)});
            setFile(getClass("com.umeng.socialize.Config"), "DEBUG", z);
            invoke(getDecMethod(getClass("com.umeng.umcrash.UMCrash"), "setDebug", new Class[]{cls2}), new Object[]{Boolean.valueOf(z)});
        } catch (Exception e) {
            e = e;
            if (!debugLog) {
                return;
            }
            sb = new StringBuilder();
            sb.append("set log enabled e is ");
            sb.append(e);
            Log.e(TAG, sb.toString());
        } catch (Throwable th) {
            e = th;
            if (!debugLog) {
                return;
            }
            sb = new StringBuilder();
            sb.append("set log enabled e is ");
            sb.append(e);
            Log.e(TAG, sb.toString());
        }
    }

    private static void setModuleTag(BS_TYPE bs_type, String str, String str2) {
        try {
            if (bs_type == null) {
                Log.e("UMLog", UMLogCommon.SC_10024);
                return;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.trim().getBytes().length > 64) {
                    Log.e("UMLog", UMLogCommon.SC_10017);
                    return;
                } else if (str2.trim().getBytes().length > 128) {
                    Log.e("UMLog", UMLogCommon.SC_10018);
                    return;
                } else {
                    int ordinal = bs_type.ordinal();
                    String str3 = "";
                    String[] strArr = BUSINESS_TYPE;
                    if (ordinal < strArr.length) {
                        str3 = strArr[ordinal];
                    }
                    if (TextUtils.isEmpty(str3)) {
                        Log.e("UMLog", UMLogCommon.SC_10019);
                        return;
                    }
                    TagHelper.setModuleTag(str3 + "_" + str, str2);
                    return;
                }
            }
            Log.e("UMLog", UMLogCommon.SC_10016);
        } catch (Throwable unused) {
        }
    }

    public static void setProcessEvent(boolean z) {
        AnalyticsConstants.SUB_PROCESS_EVENT = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        if (r2.equals(r0) != false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void setWraperType(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            String str3 = WRAPER_TYPE_NATIVE;
            if (!str.equals(str3)) {
                str3 = WRAPER_TYPE_COCOS2DX_X;
                if (!str.equals(str3)) {
                    str3 = WRAPER_TYPE_COCOS2DX_XLUA;
                    if (!str.equals(str3)) {
                        str3 = WRAPER_TYPE_UNITY;
                        if (!str.equals(str3)) {
                            str3 = WRAPER_TYPE_REACTNATIVE;
                            if (!str.equals(str3)) {
                                str3 = WRAPER_TYPE_PHONEGAP;
                                if (!str.equals(str3)) {
                                    str3 = WRAPER_TYPE_WEEX;
                                    if (!str.equals(str3)) {
                                        str3 = WRAPER_TYPE_HYBRID;
                                        if (!str.equals(str3)) {
                                            str3 = WRAPER_TYPE_FLUTTER;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C6680a.f25074a = str3;
            C6693a.f25106a = str3;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        C6680a.f25075b = str2;
        C6693a.f25107b = str2;
    }

    public static void submitPolicyGrantResult(Context context, boolean z) {
        UMWorkDispatch.sendEvent(context, C6651a.f24980B, C6652b.m28945a(context).mo23951a(), null);
        synchronized (lock) {
            policyGrantInvokedFlag = 1;
            if (z) {
                policyGrantResult = 1;
            } else {
                policyGrantResult = 2;
            }
        }
        UMWorkDispatch.sendEvent(context, C6651a.f25013z, C6652b.m28945a(context).mo23951a(), Integer.valueOf(policyGrantResult));
    }
}
