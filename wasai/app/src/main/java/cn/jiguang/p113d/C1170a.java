package cn.jiguang.p113d;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.analytics.page.ActivityLifecycle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p096bb.C1026a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.d.a */
/* loaded from: classes.dex */
public class C1170a {
    /* renamed from: a */
    public static Object m19598a() {
        return ActionManager.getActionMap();
    }

    /* renamed from: a */
    public static JSONObject m19594a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                C1037c.m20344c("JBridgeHelper", "file_name is null , give up read ");
                return null;
            }
            String d = C1184c.m19447d(C1184c.m19460a(context, str));
            if (!C1189g.m19424a(d)) {
                return new JSONObject(d.trim());
            }
            C1037c.m20344c("JBridgeHelper", "read String is empty");
            return null;
        } catch (Throwable th) {
            C1037c.m20344c("JBridgeHelper", "can't build " + str + " into JsonObject, give up read :" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static JSONObject m19593a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("itime", C1171b.m19577b(context));
            jSONObject.put("type", str);
            jSONObject.put("account_id", C1193b.m19325a(context, C1192a.m19337p()));
        } catch (JSONException e) {
            C1037c.m20337g("JBridgeHelper", "fillBase exception:" + e);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static synchronized void m19597a(Context context) {
        String str;
        String str2;
        synchronized (C1170a.class) {
            try {
                if (JConstants.isInstrumentationHookFailed && Build.VERSION.SDK_INT >= 14 && (context instanceof Application)) {
                    String a = C1180a.m19505a(context);
                    String packageName = context.getPackageName();
                    if (a == null || packageName == null || !context.getPackageName().equals(a)) {
                        str = "JBridgeHelper";
                        str2 = "need not registerActivityLifecycleCallbacks in other process :" + a;
                    } else {
                        JConstants.isInstrumentationHookFailed = false;
                        ActivityLifecycle activityLifecycle = new ActivityLifecycle();
                        ((Application) context).registerActivityLifecycleCallbacks(activityLifecycle);
                        Activity q = C1180a.m19467q(context);
                        if (q != null && ActivityLifecycle.activityTaskCount == 0) {
                            activityLifecycle.onActivityCreated(q, null);
                            activityLifecycle.onActivityStarted(q);
                            activityLifecycle.onActivityResumed(q);
                        }
                        str = "JBridgeHelper";
                        str2 = "registerActivityLifecycleCallbacks in main process,packageName:" + packageName + ",currentProcessName:" + a;
                    }
                    C1037c.m20344c(str, str2);
                }
            } catch (Throwable th) {
                C1037c.m20336h("JBridgeHelper", "registerActivityLifecycleCallbacks failed:" + th);
                JConstants.isInstrumentationHookFailed = true;
            }
        }
    }

    /* renamed from: a */
    public static void m19596a(Context context, Intent intent) {
        if (intent != null) {
            try {
                if ("asm".equals(intent.getAction())) {
                    JCoreManager.onEvent(context, JConstants.SDK_TYPE, 3, "asm", intent.getExtras(), new Object[0]);
                    return;
                }
            } catch (Throwable th) {
                C1037c.m20337g("JBridgeHelper", "shareActionRun error:" + th.getMessage());
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("shareActionRun intent error:");
        sb.append(intent == null ? "null" : intent.getAction());
        C1037c.m20344c("JBridgeHelper", sb.toString());
    }

    /* renamed from: a */
    public static void m19595a(Context context, Object obj) {
        JCoreManager.onEvent(context, JConstants.SDK_TYPE, 14, null, null, obj);
    }

    /* renamed from: a */
    public static void m19592a(String str, String str2) {
        ActionManager.addAction(str, str2);
    }

    /* renamed from: b */
    public static String m19591b(Context context) {
        return (String) C1193b.m19325a(context, C1192a.m19349g());
    }

    /* renamed from: c */
    public static String m19590c(Context context) {
        return (String) C1193b.m19318b(context, C1192a.m19338o());
    }

    /* renamed from: d */
    public static String m19589d(Context context) {
        return (String) C1193b.m19325a(context, C1192a.m19337p());
    }

    /* renamed from: e */
    public static String m19588e(Context context) {
        return C1026a.m20418a(context);
    }

    /* renamed from: f */
    public static long m19587f(Context context) {
        return ((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue();
    }

    /* renamed from: g */
    public static String m19586g(Context context) {
        return C1026a.m20414c(context);
    }

    /* renamed from: h */
    public static String m19585h(Context context) {
        return (String) C1193b.m19325a(context, C1192a.m19366a());
    }

    /* renamed from: i */
    public static String m19584i(Context context) {
        return (String) C1193b.m19325a(context, C1192a.m19347h());
    }

    /* renamed from: j */
    public static Object m19583j(Context context) {
        HashMap hashMap = new HashMap();
        long longValue = ((Long) C1193b.m19325a(context, C1192a.m19340m())).longValue();
        int intValue = ((Integer) C1193b.m19325a(context, C1192a.m19339n())).intValue();
        hashMap.put("uuid", (String) C1193b.m19325a(context, C1192a.m19341l()));
        hashMap.put("ct", Long.valueOf(longValue));
        hashMap.put("state", Integer.valueOf(intValue));
        return hashMap;
    }

    /* renamed from: k */
    public static int m19582k(Context context) {
        return ((Integer) C1193b.m19325a(context, C1192a.m19345i())).intValue();
    }

    /* renamed from: l */
    public static boolean m19581l(Context context) {
        C1037c.m20344c("JBridgeHelper", "canShowLbsPermissionDialog");
        Boolean bool = (Boolean) C1193b.m19325a(context, C1192a.m19388C());
        if (bool == null || bool.booleanValue()) {
            long longValue = ((Long) C1193b.m19325a(context, C1192a.m19389B())).longValue();
            long longValue2 = ((Long) C1193b.m19325a(context, C1192a.m19390A())).longValue();
            C1037c.m20344c("JBridgeHelper", "lbs permission dialog shield, firstInit=" + longValue2 + ", delay=" + longValue);
            if (longValue2 > 0) {
                return longValue <= 0 || System.currentTimeMillis() > longValue2 + longValue;
            }
            C1193b.m19321a(context, C1192a.m19390A().m19365a((C1192a<Long>) Long.valueOf(System.currentTimeMillis())));
            return longValue <= 0;
        }
        C1037c.m20342d("JBridgeHelper", "lbs disable");
        return false;
    }

    /* renamed from: m */
    public static int m19580m(Context context) {
        return ((Integer) C1193b.m19325a(context, C1192a.m19339n())).intValue();
    }
}
