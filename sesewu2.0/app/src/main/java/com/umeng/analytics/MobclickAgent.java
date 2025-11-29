package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.UMLogAnalytics;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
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
        private int f3416a;

        EScenarioType(int i) {
            this.f3416a = i;
        }

        public int toValue() {
            return this.f3416a;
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
        getAgent().m11264g(context);
    }

    private static void disableExceptionCatch() {
        InternalAgent.m11307a().m11286a(false);
        AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    }

    public static void enableEncrypt(boolean z) {
    }

    public static InternalAgent getAgent() {
        return InternalAgent.m11307a();
    }

    public static JSONObject getPreProperties(Context context) {
        return getAgent().m11262h(context);
    }

    private static void init(Context context) {
        InternalAgent.m11307a().m11304a(context);
    }

    public static void onDeepLinkReceived(Context context, String str) {
        InternalAgent.m11307a().m11283b(context, str);
    }

    public static void onEvent(Context context, String str) {
        InternalAgent.m11307a().m11299a(context, str, null, -1L, 1);
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        if (map == null) {
            UMLog.m10994aq(UMLogAnalytics.f3672a, 0, "\\|");
        } else {
            InternalAgent.m11307a().m11297a(context, str, map, -1L);
        }
    }

    public static void onEventValue(Context context, String str, Map<String, String> map, int i) {
        HashMap hashMap;
        if (map == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap(map);
        }
        hashMap.put("__ct__", Integer.valueOf(i));
        InternalAgent.m11307a().m11297a(context, str, hashMap, -1L);
    }

    public static void onKillProcess(Context context) {
        InternalAgent.m11307a().m11273d(context);
    }

    public static void onPageEnd(String str) {
        if (!TextUtils.isEmpty(str)) {
            InternalAgent.m11307a().m11280b(str);
        } else {
            UMLog.m10994aq(UMLogAnalytics.f3649D, 0, "\\|");
        }
    }

    public static void onPageStart(String str) {
        if (!TextUtils.isEmpty(str)) {
            InternalAgent.m11307a().m11290a(str);
        } else {
            UMLog.m10994aq(UMLogAnalytics.f3648C, 0, "\\|");
        }
    }

    public static void onPause(Context context) {
        InternalAgent.m11307a().m11277c(context);
    }

    public static void onProfileSignIn(String str) {
        onProfileSignIn("_adhoc", str);
    }

    public static void onProfileSignOff() {
        InternalAgent.m11307a().m11259j();
    }

    public static void onResume(Context context) {
        if (context == null) {
            UMLog.m10994aq(UMLogAnalytics.f3734n, 0, "\\|");
        } else {
            InternalAgent.m11307a().m11284b(context);
        }
    }

    public static void registerPreProperties(Context context, JSONObject jSONObject) {
        getAgent().m11294a(context, jSONObject);
    }

    public static void reportError(Context context, String str) {
        InternalAgent.m11307a().m11301a(context, str);
    }

    public static void setCatchUncaughtExceptions(boolean z) {
        InternalAgent.m11307a().m11286a(z);
    }

    public static void setCheckDevice(boolean z) {
    }

    public static void setDebugMode(boolean z) {
    }

    public static void setFirstLaunchEvent(Context context, List<String> list) {
        getAgent().m11295a(context, list);
    }

    private static void setGameScenarioType(Context context) {
        InternalAgent.m11307a().m11302a(context, EScenarioType.E_UM_GAME);
    }

    public static void setLatencyWindow(long j) {
    }

    public static void setLocation(double d, double d2) {
        InternalAgent.m11307a().m11306a(d, d2);
    }

    public static void setOpenGLContext(GL10 gl10) {
        InternalAgent.m11307a().m11287a(gl10);
    }

    public static void setPageCollectionMode(PageMode pageMode) {
        InternalAgent.m11307a().m11293a(pageMode);
    }

    public static void setScenarioType(Context context, EScenarioType eScenarioType) {
    }

    public static void setSecret(Context context, String str) {
        InternalAgent.m11307a().m11276c(context, str);
    }

    public static void setSessionContinueMillis(long j) {
        if (j <= UMSysLocationCache.f4302d) {
            j = 30000;
        }
        InternalAgent.m11307a().m11305a(j);
    }

    public static void unregisterPreProperty(Context context, String str) {
        getAgent().m11266f(context, str);
    }

    public static void onEvent(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.m10994aq(UMLogAnalytics.f3731k, 0, "\\|");
        } else {
            InternalAgent.m11307a().m11299a(context, str, str2, -1L, 1);
        }
    }

    public static void onProfileSignIn(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.m10994aq(UMLogAnalytics.f3740t, 0, "\\|");
        } else if (str2.length() > 64) {
            UMLog.m10994aq(UMLogAnalytics.f3741u, 0, "\\|");
        } else if (TextUtils.isEmpty(str)) {
            InternalAgent.m11307a().m11288a("_adhoc", str2);
        } else if (str.length() > 32) {
            UMLog.m10994aq(UMLogAnalytics.f3742v, 0, "\\|");
        } else {
            InternalAgent.m11307a().m11288a(str, str2);
        }
    }

    public static void reportError(Context context, Throwable th) {
        InternalAgent.m11307a().m11296a(context, th);
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        if (map == null) {
            UMLog.m10994aq(UMLogAnalytics.f3672a, 0, "\\|");
        } else {
            InternalAgent.m11307a().m11297a(context, str, new HashMap(map), -1L);
        }
    }
}
