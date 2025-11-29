package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6572j;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MobclickAgent {

    /* loaded from: classes.dex */
    public enum EScenarioType {
        E_UM_NORMAL(0),
        E_UM_GAME(1);
        

        /* renamed from: a */
        private int f26017a;

        EScenarioType(int i) {
            this.f26017a = i;
        }

        public int toValue() {
            return this.f26017a;
        }
    }

    /* loaded from: classes.dex */
    public enum PageMode {
        AUTO,
        MANUAL,
        LEGACY_AUTO,
        LEGACY_MANUAL
    }

    public static void clearPreProperties(Context context) {
        getAgent().m4041g(context);
    }

    public static void disable() {
        AnalyticsConfig.enable = false;
    }

    private static void disableExceptionCatch() {
        C6446b.m4084a().m4062a(false);
        AnalyticsConfig.f26003xa025b839 = true;
    }

    public static void enableEncrypt(boolean z) {
    }

    public static C6446b getAgent() {
        return C6446b.m4084a();
    }

    public static JSONObject getPreProperties(Context context) {
        return getAgent().m4039h(context);
    }

    private static void init(Context context) {
        C6446b.m4084a().m4081a(context);
    }

    public static void onEvent(Context context, String str) {
        C6446b.m4084a().m4076a(context, str, (String) null, -1L, 1);
    }

    public static void onEvent(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.m3365aq(C6572j.f26679k, 0, "\\|");
        } else {
            C6446b.m4084a().m4076a(context, str, str2, -1L, 1);
        }
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        if (map == null) {
            UMLog.m3365aq(C6572j.f26651a, 0, "\\|");
        } else {
            C6446b.m4084a().m4073a(context, str, new HashMap(map), -1L);
        }
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        if (map == null) {
            UMLog.m3365aq(C6572j.f26651a, 0, "\\|");
        } else {
            C6446b.m4084a().m4073a(context, str, map, -1L);
        }
    }

    public static void onEventValue(Context context, String str, Map<String, String> map, int i) {
        HashMap hashMap = map == null ? new HashMap() : new HashMap(map);
        hashMap.put("__ct__", Integer.valueOf(i));
        C6446b.m4084a().m4073a(context, str, hashMap, -1L);
    }

    private static void onGKVEvent(Context context, String str, HashMap<String, Object> hashMap) {
        C6446b.m4084a().m4075a(context, str, hashMap);
    }

    public static void onKillProcess(Context context) {
        C6446b.m4084a().m4050d(context);
    }

    public static void onPageEnd(String str) {
        if (!TextUtils.isEmpty(str)) {
            C6446b.m4084a().m4057b(str);
        } else {
            UMLog.m3365aq(C6572j.f26628D, 0, "\\|");
        }
    }

    public static void onPageStart(String str) {
        if (!TextUtils.isEmpty(str)) {
            C6446b.m4084a().m4066a(str);
        } else {
            UMLog.m3365aq(C6572j.f26627C, 0, "\\|");
        }
    }

    public static void onPause(Context context) {
        C6446b.m4084a().m4054c(context);
    }

    public static void onProfileSignIn(String str) {
        onProfileSignIn("_adhoc", str);
    }

    public static void onProfileSignIn(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = C6572j.f26688t;
        } else if (str2.length() > 64) {
            str3 = C6572j.f26689u;
        } else if (TextUtils.isEmpty(str)) {
            C6446b.m4084a().m4064a("_adhoc", str2);
            return;
        } else if (str.length() <= 32) {
            C6446b.m4084a().m4064a(str, str2);
            return;
        } else {
            str3 = C6572j.f26690v;
        }
        UMLog.m3365aq(str3, 0, "\\|");
    }

    public static void onProfileSignOff() {
        C6446b.m4084a().m4036j();
    }

    public static void onResume(Context context) {
        if (context == null) {
            UMLog.m3365aq(C6572j.f26682n, 0, "\\|");
        } else {
            C6446b.m4084a().m4060b(context);
        }
    }

    public static void registerPreProperties(Context context, JSONObject jSONObject) {
        getAgent().m4069a(context, jSONObject);
    }

    public static void reportError(Context context, String str) {
        try {
            Class<?> cls = Class.forName("com.umeng.umcrash.UMCrash");
            Method declaredMethod = cls.getDeclaredMethod("generateCustomLog", String.class, String.class);
            if (declaredMethod == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(cls, str, "DEFAULT");
        } catch (Throwable unused) {
        }
    }

    public static void reportError(Context context, Throwable th) {
        try {
            Class<?> cls = Class.forName("com.umeng.umcrash.UMCrash");
            Method declaredMethod = cls.getDeclaredMethod("generateCustomLog", Throwable.class, String.class);
            if (declaredMethod == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(cls, th, "DEFAULT");
        } catch (Throwable unused) {
        }
    }

    public static void setCatchUncaughtExceptions(boolean z) {
        C6446b.m4084a().m4062a(z);
    }

    public static void setCheckDevice(boolean z) {
    }

    public static void setDebugMode(boolean z) {
    }

    public static void setFirstLaunchEvent(Context context, List<String> list) {
        getAgent().m4070a(context, list);
    }

    private static void setGameScenarioType(Context context) {
        C6446b.m4084a().m4079a(context, EScenarioType.E_UM_GAME);
    }

    public static void setLatencyWindow(long j) {
    }

    public static void setLocation(double d, double d2) {
        C6446b.m4084a().m4083a(d, d2);
    }

    public static void setOpenGLContext(GL10 gl10) {
        C6446b.m4084a().m4063a(gl10);
    }

    public static void setPageCollectionMode(PageMode pageMode) {
        UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION = pageMode;
    }

    public static void setScenarioType(Context context, EScenarioType eScenarioType) {
    }

    public static void setSecret(Context context, String str) {
        C6446b.m4084a().m4053c(context, str);
    }

    public static void setSessionContinueMillis(long j) {
        if (j <= 30000) {
            j = 30000;
        }
        C6446b.m4084a().m4082a(j);
    }

    private static void setSysListener(ISysListener iSysListener) {
        C6446b.m4084a().m4068a(iSysListener);
    }

    public static void unregisterPreProperty(Context context, String str) {
        getAgent().m4043f(context, str);
    }
}
