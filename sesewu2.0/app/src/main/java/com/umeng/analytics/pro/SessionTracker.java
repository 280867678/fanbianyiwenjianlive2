package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.InternalAgent;
import com.umeng.analytics.pro.SessionIdManager;
import com.umeng.analytics.pro.UMDBConfig;
import com.umeng.analytics.pro.UMStoreManager;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.q */
/* loaded from: classes.dex */
public class SessionTracker implements SessionIdManager.AbstractC0645a {

    /* renamed from: a */
    public static final String f3828a = "session_start_time";

    /* renamed from: b */
    public static final String f3829b = "session_end_time";

    /* renamed from: c */
    public static final String f3830c = "session_id";

    /* renamed from: d */
    public static final String f3831d = "pre_session_id";

    /* renamed from: e */
    public static final String f3832e = "a_start_time";

    /* renamed from: f */
    public static final String f3833f = "a_end_time";

    /* renamed from: g */
    private static String f3834g = null;

    /* renamed from: h */
    private static Context f3835h = null;

    /* renamed from: i */
    private static boolean f3836i = false;

    /* compiled from: SessionTracker.java */
    /* renamed from: com.umeng.analytics.pro.q$a */
    /* loaded from: classes.dex */
    public static class C0644a {

        /* renamed from: a */
        private static final SessionTracker f3837a = new SessionTracker();

        private C0644a() {
        }
    }

    /* renamed from: a */
    public static SessionTracker m11094a() {
        return C0644a.f3837a;
    }

    /* renamed from: b */
    public void m11084b(Context context, Object obj) {
        long j;
        try {
            if (f3835h == null) {
                f3835h = UMGlobalContext.getAppContext(context);
            }
            if (obj == null) {
                j = System.currentTimeMillis();
            } else {
                j = ((Long) obj).longValue();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3835h);
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString(UContent.f3522aw, "");
                String appVersionName = UMUtils.getAppVersionName(f3835h);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                if (edit != null) {
                    if (!TextUtils.isEmpty(string) && !string.equals(appVersionName)) {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
                        edit.putLong(f3828a, j);
                        edit.commit();
                        CoreProtocolImpl.m11175a(f3835h).m11172a((Object) null, true);
                        String c = SessionIdManager.m11068a().m11058c(f3835h);
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + c);
                        f3836i = true;
                        m11091a(f3835h, j, true);
                    } else if (SessionIdManager.m11068a().m11056e(f3835h)) {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                        f3836i = true;
                        edit.putLong(f3828a, j);
                        edit.commit();
                        m11091a(f3835h, j, false);
                    } else {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
                        f3836i = false;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m11080c(Context context, Object obj) {
        try {
            if (f3835h == null && context != null) {
                f3835h = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences != null) {
                if (sharedPreferences.getLong(f3832e, 0L) == 0) {
                    MLog.m10364e("onPause called before onResume");
                    return;
                }
                SharedPreferences.Editor edit = sharedPreferences.edit();
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + longValue);
                edit.putLong(f3833f, longValue);
                edit.putLong(f3829b, longValue);
                edit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    private SessionTracker() {
        SessionIdManager.m11068a().m11062a(this);
    }

    /* renamed from: a */
    public void m11092a(Context context, long j) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3835h);
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null) {
            edit.putLong(f3828a, j);
            edit.commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb A[Catch: all -> 0x016e, TryCatch #0 {all -> 0x016e, blocks: (B:3:0x0008, B:6:0x000e, B:7:0x0014, B:10:0x0025, B:13:0x002c, B:16:0x0043, B:17:0x0056, B:19:0x005c, B:21:0x00c9, B:23:0x00d3, B:25:0x00e1, B:27:0x00e7, B:29:0x00eb, B:30:0x0121), top: B:33:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0121 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #0 {all -> 0x016e, blocks: (B:3:0x0008, B:6:0x000e, B:7:0x0014, B:10:0x0025, B:13:0x002c, B:16:0x0043, B:17:0x0056, B:19:0x005c, B:21:0x00c9, B:23:0x00d3, B:25:0x00e1, B:27:0x00e7, B:29:0x00eb, B:30:0x0121), top: B:33:0x0008 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11090a(android.content.Context r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.SessionTracker.m11090a(android.content.Context, java.lang.Object):void");
    }

    /* renamed from: c */
    private void m11082c(Context context) {
        CoreProtocolImpl.m11175a(context).m11166b(context);
        CoreProtocolImpl.m11175a(context).m11157d();
    }

    /* renamed from: c */
    public void m11081c(Context context, long j) {
        if (PreferenceWrapper.getDefault(context) != null) {
            try {
                CoreProtocolImpl.m11175a(f3835h).m11160c((Object) null);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public String m11083c() {
        return m11093a(f3835h);
    }

    /* renamed from: b */
    private String m11086b(Context context) {
        if (f3835h == null && context != null) {
            f3835h = context.getApplicationContext();
        }
        String d = SessionIdManager.m11068a().m11057d(f3835h);
        try {
            m11082c(context);
            CoreProtocolImpl.m11175a(f3835h).m11156d((Object) null);
        } catch (Throwable unused) {
        }
        return d;
    }

    /* renamed from: b */
    public boolean m11085b(Context context, long j) {
        SharedPreferences sharedPreferences;
        String a;
        boolean z = false;
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
        } catch (Throwable unused) {
        }
        if (sharedPreferences == null || (a = SessionIdManager.m11068a().m11065a(f3835h)) == null) {
            return false;
        }
        long j2 = sharedPreferences.getLong(f3832e, 0L);
        long j3 = sharedPreferences.getLong(f3833f, 0L);
        if (j2 > 0 && j3 == 0) {
            z = true;
            m11080c(f3835h, Long.valueOf(j));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(UMDBConfig.C0622d.C0623a.f3600g, j);
            JSONObject b = InternalAgent.m11307a().m11285b();
            if (b != null && b.length() > 0) {
                jSONObject.put("__sp", b);
            }
            JSONObject c = InternalAgent.m11307a().m11278c();
            if (c != null && c.length() > 0) {
                jSONObject.put("__pp", c);
            }
            UMStoreManager.m11220a(context).m11215a(a, jSONObject, UMStoreManager.EnumC0631a.END);
            CoreProtocolImpl.m11175a(f3835h).m11153e();
        }
        return z;
    }

    /* renamed from: b */
    public String m11087b() {
        return f3834g;
    }

    /* renamed from: a */
    public String m11091a(Context context, long j, boolean z) {
        String b = SessionIdManager.m11068a().m11060b(context);
        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + b);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j);
            JSONObject b2 = InternalAgent.m11307a().m11285b();
            if (b2 != null && b2.length() > 0) {
                jSONObject.put("__sp", b2);
            }
            JSONObject c = InternalAgent.m11307a().m11278c();
            if (c != null && c.length() > 0) {
                jSONObject.put("__pp", c);
            }
            UMStoreManager.m11220a(context).m11215a(b, jSONObject, UMStoreManager.EnumC0631a.INSTANTSESSIONBEGIN);
            CoreProtocolImpl.m11175a(context).m11172a(jSONObject, z);
        } catch (Throwable unused) {
        }
        return b;
    }

    /* renamed from: a */
    public String m11093a(Context context) {
        try {
            if (f3834g == null) {
                return PreferenceWrapper.getDefault(context).getString(f3830c, null);
            }
        } catch (Throwable unused) {
        }
        return f3834g;
    }

    @Override // com.umeng.analytics.pro.SessionIdManager.AbstractC0645a
    /* renamed from: a */
    public void mo11049a(String str, String str2, long j, long j2) {
        m11089a(f3835h, str2, j, j2);
        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f3835h;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.umeng.analytics.pro.SessionIdManager.AbstractC0645a
    /* renamed from: a */
    public void mo11050a(String str, long j, long j2) {
        if (!TextUtils.isEmpty(str)) {
            m11088a(str, j);
        }
    }

    /* renamed from: a */
    private void m11089a(Context context, String str, long j, long j2) {
        if (TextUtils.isEmpty(f3834g)) {
            f3834g = SessionIdManager.m11068a().m11065a(f3835h);
        }
        if (!TextUtils.isEmpty(str) && !str.equals(f3834g)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(UMDBConfig.C0622d.C0623a.f3600g, j2);
                JSONObject b = InternalAgent.m11307a().m11285b();
                if (b != null && b.length() > 0) {
                    jSONObject.put("__sp", b);
                }
                JSONObject c = InternalAgent.m11307a().m11278c();
                if (c != null && c.length() > 0) {
                    jSONObject.put("__pp", c);
                }
                UMStoreManager.m11220a(context).m11215a(f3834g, jSONObject, UMStoreManager.EnumC0631a.END);
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("__e", j);
                UMStoreManager.m11220a(context).m11215a(str, jSONObject2, UMStoreManager.EnumC0631a.BEGIN);
            } catch (Exception unused2) {
            }
            f3834g = str;
        }
    }

    /* renamed from: a */
    private void m11088a(String str, long j) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f3835h);
        if (sharedPreferences != null) {
            long j2 = sharedPreferences.getLong(f3829b, 0L);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("__ii", str);
                jSONObject.put("__e", j);
                jSONObject.put(UMDBConfig.C0622d.C0623a.f3600g, j2);
                double[] location = AnalyticsConfig.getLocation();
                if (location != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("lat", location[0]);
                    jSONObject2.put("lng", location[1]);
                    jSONObject2.put("ts", System.currentTimeMillis());
                    jSONObject.put(UMDBConfig.C0622d.C0623a.f3598e, jSONObject2);
                }
                Class<?> cls = Class.forName("android.net.TrafficStats");
                Class<?> cls2 = Integer.TYPE;
                Method method = cls.getMethod("getUidRxBytes", cls2);
                Method method2 = cls.getMethod("getUidTxBytes", cls2);
                int i = f3835h.getApplicationInfo().uid;
                if (i != -1) {
                    long longValue = ((Long) method.invoke(null, Integer.valueOf(i))).longValue();
                    long longValue2 = ((Long) method2.invoke(null, Integer.valueOf(i))).longValue();
                    if (longValue > 0 && longValue2 > 0) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(UContent.f3474G, longValue);
                        jSONObject3.put(UContent.f3473F, longValue2);
                        jSONObject.put(UMDBConfig.C0622d.C0623a.f3597d, jSONObject3);
                    }
                    UMStoreManager.m11220a(f3835h).m11215a(str, jSONObject, UMStoreManager.EnumC0631a.NEWSESSION);
                    ViewPageTracker.m11077a(f3835h);
                    AutoViewPageTracker.m11185a(f3835h);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
