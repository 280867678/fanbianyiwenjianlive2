package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6545j;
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
        private int f23856a;

        EScenarioType(int i) {
            this.f23856a = i;
        }

        public int toValue() {
            return this.f23856a;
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
        getAgent().mo23478g(context);
    }

    public static void disable() {
        AnalyticsConfig.enable = false;
    }

    private static void disableExceptionCatch() {
        C6419b.m28020a().mo23459a(false);
        AnalyticsConfig.f30280xa025b839 = true;
    }

    public static void enableEncrypt(boolean z) {
    }

    public static C6419b getAgent() {
        return C6419b.m28020a();
    }

    public static JSONObject getPreProperties(Context context) {
        return getAgent().mo23479h(context);
    }

    private static void init(Context context) {
        C6419b.m28020a().mo23441a(context);
    }

    public static void onEvent(Context context, String str) {
        C6419b.m28020a().mo23446a(context, str, (String) null, -1L, 1);
    }

    public static void onEvent(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.m28902aq(C6545j.f24518k, 0, "\\|");
        } else {
            C6419b.m28020a().mo23446a(context, str, str2, -1L, 1);
        }
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        if (map == null) {
            UMLog.m28902aq(C6545j.f24490a, 0, "\\|");
        } else {
            C6419b.m28020a().mo23449a(context, str, new HashMap(map), -1L);
        }
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        if (map == null) {
            UMLog.m28902aq(C6545j.f24490a, 0, "\\|");
        } else {
            C6419b.m28020a().mo23449a(context, str, map, -1L);
        }
    }

    public static void onEventValue(Context context, String str, Map<String, String> map, int i) {
        HashMap hashMap = map == null ? new HashMap() : new HashMap(map);
        hashMap.put("__ct__", Integer.valueOf(i));
        C6419b.m28020a().mo23449a(context, str, hashMap, -1L);
    }

    private static void onGKVEvent(Context context, String str, HashMap<String, Object> hashMap) {
        C6419b.m28020a().mo23447a(context, str, hashMap);
    }

    public static void onKillProcess(Context context) {
        C6419b.m28020a().mo23469d(context);
    }

    public static void onPageEnd(String str) {
        if (!TextUtils.isEmpty(str)) {
            C6419b.m28020a().mo23464b(str);
        } else {
            UMLog.m28902aq(C6545j.f24467D, 0, "\\|");
        }
    }

    public static void onPageStart(String str) {
        if (!TextUtils.isEmpty(str)) {
            C6419b.m28020a().mo23455a(str);
        } else {
            UMLog.m28902aq(C6545j.f24466C, 0, "\\|");
        }
    }

    public static void onPause(Context context) {
        C6419b.m28020a().mo23466c(context);
    }

    public static void onProfileSignIn(String str) {
        onProfileSignIn("_adhoc", str);
    }

    public static void onProfileSignIn(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = C6545j.f24527t;
        } else if (str2.length() > 64) {
            str3 = C6545j.f24528u;
        } else if (TextUtils.isEmpty(str)) {
            C6419b.m28020a().mo23456a("_adhoc", str2);
            return;
        } else if (str.length() <= 32) {
            C6419b.m28020a().mo23456a(str, str2);
            return;
        } else {
            str3 = C6545j.f24529v;
        }
        UMLog.m28902aq(str3, 0, "\\|");
    }

    public static void onProfileSignOff() {
        C6419b.m28020a().mo23482j();
    }

    public static void onResume(Context context) {
        if (context == null) {
            UMLog.m28902aq(C6545j.f24521n, 0, "\\|");
        } else {
            C6419b.m28020a().mo23461b(context);
        }
    }

    public static void registerPreProperties(Context context, JSONObject jSONObject) {
        getAgent().mo23452a(context, jSONObject);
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
        C6419b.m28020a().mo23459a(z);
    }

    public static void setCheckDevice(boolean z) {
    }

    public static void setDebugMode(boolean z) {
    }

    public static void setFirstLaunchEvent(Context context, List<String> list) {
        getAgent().mo23451a(context, list);
    }

    private static void setGameScenarioType(Context context) {
        C6419b.m28020a().mo23443a(context, EScenarioType.E_UM_GAME);
    }

    public static void setLatencyWindow(long j) {
    }

    public static void setLocation(double d, double d2) {
        C6419b.m28020a().mo23439a(d, d2);
    }

    public static void setOpenGLContext(GL10 gl10) {
        C6419b.m28020a().mo23458a(gl10);
    }

    public static void setPageCollectionMode(PageMode pageMode) {
        UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION = pageMode;
    }

    public static void setScenarioType(Context context, EScenarioType eScenarioType) {
    }

    public static void setSecret(Context context, String str) {
        C6419b.m28020a().mo23467c(context, str);
    }

    public static void setSessionContinueMillis(long j) {
        if (j <= 30000) {
            j = 30000;
        }
        C6419b.m28020a().mo23440a(j);
    }

    private static void setSysListener(ISysListener iSysListener) {
        C6419b.m28020a().mo23453a(iSysListener);
    }

    public static void unregisterPreProperty(Context context, String str) {
        getAgent().mo23476f(context, str);
    }
}
