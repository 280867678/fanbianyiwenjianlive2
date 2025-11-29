package cn.jiguang.api;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreInternalHelper;
import cn.jiguang.p096bb.C1026a;
import cn.jiguang.p096bb.C1032f;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class JCoreManager {
    private static final String TAG = "JCoreManager";
    private static final AtomicBoolean isInited = new AtomicBoolean();

    public static void addDispatchAction(String str, String str2) {
        C1170a.m19592a(str, str2);
    }

    public static void changeLiveStatus(boolean z) {
    }

    public static Context getAppContext(Context context) {
        return JConstants.getAppContext(context);
    }

    @Deprecated
    public static boolean getConnectionState(Context context) {
        Object onEvent = JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 67, false, null, null, new Object[0]);
        if (onEvent instanceof Boolean) {
            return ((Boolean) onEvent).booleanValue();
        }
        return false;
    }

    public static boolean getDebugMode() {
        return JConstants.DEBUG_MODE;
    }

    public static void init(Context context) {
        Context appContext = JConstants.getAppContext(context);
        if (appContext != null) {
            JConstants.isCallInit.set(true);
            if (!isInited.get()) {
                isInited.set(true);
                try {
                    if (C1032f.m20365a(appContext)) {
                        isInited.set(false);
                        JConstants.isCallInit.set(false);
                        return;
                    }
                    C1170a.m19597a(appContext);
                    JCoreInternalHelper.getInstance().onEvent(appContext, JConstants.SDK_TYPE, 10, true, "tcp_a1", null, new Object[0]);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void initCrashHandler(Context context) {
        onEvent(context, JConstants.SDK_TYPE, 70, true, null, null, new Object[0]);
    }

    public static boolean isInternal() {
        return JConstants.INTERNAL_USE;
    }

    public static boolean isTestEnv() {
        return JConstants.isTestEnv();
    }

    public static Object onEvent(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        boolean z;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 13:
            case 18:
            case 19:
            case 20:
            case 21:
            case 25:
            case 26:
            case 32:
            case 33:
            case 34:
            case 42:
            case 43:
            case 45:
            case 46:
            case 47:
            case 49:
            case 52:
            case 53:
            case 58:
            case 60:
            case 63:
            case 64:
            case 67:
            case 68:
            case 69:
            case 82:
                z = false;
                break;
            default:
                z = true;
                break;
        }
        return onEvent(context, str, i, z, str2, bundle, objArr);
    }

    public static Object onEvent(Context context, String str, int i, boolean z, String str2, Bundle bundle, Object... objArr) {
        if (!(i == 18 || i == 13)) {
            init(context);
        }
        return JCoreInternalHelper.getInstance().onEvent(context, str, i, z, str2, bundle, objArr);
    }

    public static void register(Context context, String str) {
        try {
            if (C1032f.m20365a(context)) {
                JConstants.isCallInit.set(false);
                return;
            }
            JConstants.isCallInit.set(true);
            C1170a.m19597a(context);
            String b = C1026a.m20415b(context);
            if (!TextUtils.isEmpty(b) && !b.equals(str)) {
                C1037c.m20336h(TAG, "[register] not same appkey with manifest,please check it");
                Bundle bundle = new Bundle();
                bundle.putString("appkey", str);
                JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "a5", bundle, new Object[0]);
            }
            JConstants.APP_KEY = str;
            Bundle bundle2 = new Bundle();
            bundle2.putString("appkey", str);
            JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "a5", bundle2, new Object[0]);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void reportWakedData(Context context, Bundle bundle, int i) {
        if (context == null) {
            C1037c.m20336h(TAG, "[reportWakedData] context was null");
        } else if (bundle == null) {
            C1037c.m20336h(TAG, "[reportWakedData] bundle was null");
        } else {
            int i2 = bundle.getInt("type", -1);
            if (i2 != -1) {
                i = i2;
            }
            if (i == 8 || i == 16) {
                bundle.putInt("type", i);
                C1037c.m20344c(TAG, "action - reportWakedData" + bundle.toString());
                onEvent(context, null, 74, null, bundle, new Object[0]);
                return;
            }
            C1037c.m20336h(TAG, "[reportWakedData] wrong type:" + i);
        }
    }

    public static void requestPermission(Context context) {
        String str;
        String str2;
        if (context == null) {
            str = TAG;
            str2 = "[requestPermission] context was null";
        } else if (!(context instanceof Activity)) {
            str = TAG;
            str2 = "[requestPermission] context must instanceof Activity";
        } else if (Build.VERSION.SDK_INT < 23) {
            str = TAG;
            str2 = "[requestPermission] android.os.Build.VERSION.SDK_INT<23";
        } else if (context.getApplicationInfo().targetSdkVersion < 23) {
            str = TAG;
            str2 = "[requestPermission] app targetSdkVersion<23";
        } else if (Build.VERSION.SDK_INT >= 23 && context.getApplicationInfo().targetSdkVersion >= 23) {
            try {
                LinkedList linkedList = new LinkedList();
                linkedList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                linkedList.add("android.permission.READ_EXTERNAL_STORAGE");
                linkedList.add("android.permission.ACCESS_FINE_LOCATION");
                linkedList.add("android.permission.READ_PHONE_STATE");
                if (JConstants.isAndroidQ(context, false, "will request background location permission")) {
                    linkedList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                }
                List<String> a = C1180a.m19497a(context, linkedList);
                if (a != null && !a.isEmpty()) {
                    C1037c.m20348a(TAG, "lackPermissions:" + a);
                    Class.forName("android.app.Activity").getDeclaredMethod("requestPermissions", String[].class, Integer.TYPE).invoke(context, a.toArray(new String[a.size()]), 1);
                    return;
                }
                return;
            } catch (Exception e) {
                C1037c.m20336h(TAG, "#unexcepted - requestPermission e:" + e);
                return;
            }
        } else {
            return;
        }
        C1037c.m20336h(str, str2);
    }

    public static void setAnalysisAction(JAnalyticsAction jAnalyticsAction) {
        JConstants.jAnalyticsAction = jAnalyticsAction;
    }

    public static void setDebugMode(boolean z) {
        JConstants.DEBUG_MODE = z;
    }

    public static void setLBSEnable(Context context, boolean z) {
        C1037c.m20344c(TAG, "action - setLBSEnable-control:" + z);
        if (!z) {
            try {
                C1193b.m19321a(context, C1192a.m19388C().m19365a((C1192a<Boolean>) false));
            } catch (Throwable unused) {
            }
        }
        onEvent(context, null, 27, null, null, Boolean.valueOf(z));
    }

    public static void setSDKConfigs(Context context, Bundle bundle) {
        JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 55, true, null, bundle, new Object[0]);
    }

    public static void stopCrashHandler(Context context) {
        onEvent(context, JConstants.SDK_TYPE, 71, true, null, null, new Object[0]);
    }

    public static void unRegister(Context context) {
        JConstants.isCallInit.set(true);
        C1170a.m19597a(context);
        JCoreInternalHelper.getInstance().onEvent(context, JConstants.SDK_TYPE, 10, true, "tcp_a23", null, new Object[0]);
    }
}
