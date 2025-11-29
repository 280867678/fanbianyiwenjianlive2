package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.InternalAgent;
import com.umeng.analytics.pro.SessionIdManager;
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
/* loaded from: classes2.dex */
public class SessionTracker implements SessionIdManager.AbstractC4980a {

    /* renamed from: a */
    public static String f34242a;

    /* renamed from: b */
    public static Context f34243b;

    /* renamed from: c */
    public static boolean f34244c;

    /* compiled from: SessionTracker.java */
    /* renamed from: com.umeng.analytics.pro.q$a */
    /* loaded from: classes2.dex */
    private static class C4979a {

        /* renamed from: a */
        public static final SessionTracker f34245a = new SessionTracker();
    }

    /* renamed from: a */
    public static SessionTracker m7229a() {
        return C4979a.f34245a;
    }

    /* renamed from: b */
    public void m7219b(Context context, Object obj) {
        long j;
        try {
            if (f34243b == null) {
                f34243b = UMGlobalContext.m6796a(context);
            }
            if (obj == null) {
                j = System.currentTimeMillis();
            } else {
                j = ((Long) obj).longValue();
            }
            SharedPreferences a = PreferenceWrapper.m6519a(f34243b);
            if (a != null) {
                String string = a.getString("versionname", "");
                String b = UMUtils.m6327b(f34243b);
                SharedPreferences.Editor edit = a.edit();
                if (edit != null) {
                    if (!TextUtils.isEmpty(string) && !string.equals(b)) {
                        UMRTLog.m7104c("MobclickRT", "--->>> requestNewInstantSessionIf: version upgrade");
                        edit.putLong("session_start_time", j);
                        edit.commit();
                        CoreProtocolImpl.m7294a(f34243b).m7291a((Object) null, true);
                        String c = SessionIdManager.m7204a().m7197c(f34243b);
                        UMRTLog.m7104c("MobclickRT", "--->>> force generate new session: session id = " + c);
                        f34244c = true;
                        m7226a(f34243b, j, true);
                    } else if (SessionIdManager.m7204a().m7195e(f34243b)) {
                        UMRTLog.m7104c("MobclickRT", "--->>> More then 30 sec from last session.");
                        f34244c = true;
                        edit.putLong("session_start_time", j);
                        edit.commit();
                        m7226a(f34243b, j, false);
                    } else {
                        UMRTLog.m7104c("MobclickRT", "--->>> less then 30 sec from last session, do nothing.");
                        f34244c = false;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m7215c(Context context, Object obj) {
        try {
            if (f34243b == null && context != null) {
                f34243b = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences a = PreferenceWrapper.m6519a(context);
            if (a != null) {
                if (a.getLong("a_start_time", 0L) == 0) {
                    MLog.m6627b("onPause called before onResume");
                    return;
                }
                SharedPreferences.Editor edit = a.edit();
                UMRTLog.m7104c("MobclickRT", "--->>> onEndSessionInternal: write activity end time = " + longValue);
                edit.putLong("a_end_time", longValue);
                edit.putLong("session_end_time", longValue);
                edit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    public SessionTracker() {
        SessionIdManager.m7204a().m7200a(this);
    }

    /* renamed from: a */
    public void m7227a(Context context, long j) {
        SharedPreferences.Editor edit;
        SharedPreferences a = PreferenceWrapper.m6519a(f34243b);
        if (a != null && (edit = a.edit()) != null) {
            edit.putLong("session_start_time", j);
            edit.commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb A[Catch: Throwable -> 0x016e, TryCatch #0 {Throwable -> 0x016e, blocks: (B:3:0x0008, B:6:0x000e, B:7:0x0014, B:10:0x0025, B:13:0x002c, B:16:0x0043, B:17:0x0056, B:19:0x005c, B:21:0x00c9, B:23:0x00d3, B:25:0x00e1, B:27:0x00e7, B:29:0x00eb, B:30:0x0121), top: B:33:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0121 A[Catch: Throwable -> 0x016e, TRY_LEAVE, TryCatch #0 {Throwable -> 0x016e, blocks: (B:3:0x0008, B:6:0x000e, B:7:0x0014, B:10:0x0025, B:13:0x002c, B:16:0x0043, B:17:0x0056, B:19:0x005c, B:21:0x00c9, B:23:0x00d3, B:25:0x00e1, B:27:0x00e7, B:29:0x00eb, B:30:0x0121), top: B:33:0x0008 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7225a(android.content.Context r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.SessionTracker.m7225a(android.content.Context, java.lang.Object):void");
    }

    /* renamed from: c */
    public final void m7217c(Context context) {
        CoreProtocolImpl.m7294a(context).m7285b(context);
        CoreProtocolImpl.m7294a(context).m7276d();
    }

    /* renamed from: c */
    public void m7216c(Context context, long j) {
        if (PreferenceWrapper.m6519a(context) != null) {
            try {
                CoreProtocolImpl.m7294a(f34243b).m7279c((Object) null);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public String m7218c() {
        return m7228a(f34243b);
    }

    /* renamed from: b */
    public final String m7221b(Context context) {
        if (f34243b == null && context != null) {
            f34243b = context.getApplicationContext();
        }
        String d = SessionIdManager.m7204a().m7196d(f34243b);
        try {
            m7217c(context);
            CoreProtocolImpl.m7294a(f34243b).m7275d((Object) null);
        } catch (Throwable unused) {
        }
        return d;
    }

    /* renamed from: b */
    public boolean m7220b(Context context, long j) {
        SharedPreferences a;
        String a2;
        boolean z = false;
        try {
            a = PreferenceWrapper.m6519a(context);
        } catch (Throwable unused) {
        }
        if (a == null || (a2 = SessionIdManager.m7204a().m7202a(f34243b)) == null) {
            return false;
        }
        long j2 = a.getLong("a_start_time", 0L);
        long j3 = a.getLong("a_end_time", 0L);
        if (j2 > 0 && j3 == 0) {
            z = true;
            m7215c(f34243b, Long.valueOf(j));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__f", j);
            JSONObject b = InternalAgent.m7383a().m7380b();
            if (b != null && b.length() > 0) {
                jSONObject.put("__sp", b);
            }
            JSONObject c = InternalAgent.m7383a().m7377c();
            if (c != null && c.length() > 0) {
                jSONObject.put("__pp", c);
            }
            UMStoreManager.m7337a(context).m7332a(a2, jSONObject, UMStoreManager.EnumC4966a.END);
            CoreProtocolImpl.m7294a(f34243b).m7272e();
        }
        return z;
    }

    /* renamed from: b */
    public String m7222b() {
        return f34242a;
    }

    /* renamed from: a */
    public String m7226a(Context context, long j, boolean z) {
        String b = SessionIdManager.m7204a().m7198b(context);
        UMRTLog.m7104c("MobclickRT", "--->>> onInstantSessionInternal: current session id = " + b);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j);
            JSONObject b2 = InternalAgent.m7383a().m7380b();
            if (b2 != null && b2.length() > 0) {
                jSONObject.put("__sp", b2);
            }
            JSONObject c = InternalAgent.m7383a().m7377c();
            if (c != null && c.length() > 0) {
                jSONObject.put("__pp", c);
            }
            UMStoreManager.m7337a(context).m7332a(b, jSONObject, UMStoreManager.EnumC4966a.INSTANTSESSIONBEGIN);
            CoreProtocolImpl.m7294a(context).m7291a(jSONObject, z);
        } catch (Throwable unused) {
        }
        return b;
    }

    /* renamed from: a */
    public String m7228a(Context context) {
        try {
            if (f34242a == null) {
                return PreferenceWrapper.m6519a(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f34242a;
    }

    @Override // com.umeng.analytics.pro.SessionIdManager.AbstractC4980a
    /* renamed from: a */
    public void mo7188a(String str, String str2, long j, long j2) {
        m7224a(f34243b, str2, j, j2);
        UMRTLog.m7104c("MobclickRT", "saveSessionToDB: complete");
        if (AnalyticsConstants.f34723b) {
            Context context = f34243b;
            UMWorkDispatch.m7065a(context, 36945, UMProcessDBDatasSender.m7170a(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.umeng.analytics.pro.SessionIdManager.AbstractC4980a
    /* renamed from: a */
    public void mo7189a(String str, long j, long j2) {
        if (!TextUtils.isEmpty(str)) {
            m7223a(str, j);
        }
    }

    /* renamed from: a */
    public final void m7224a(Context context, String str, long j, long j2) {
        if (TextUtils.isEmpty(f34242a)) {
            f34242a = SessionIdManager.m7204a().m7202a(f34243b);
        }
        if (!TextUtils.isEmpty(str) && !str.equals(f34242a)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("__f", j2);
                JSONObject b = InternalAgent.m7383a().m7380b();
                if (b != null && b.length() > 0) {
                    jSONObject.put("__sp", b);
                }
                JSONObject c = InternalAgent.m7383a().m7377c();
                if (c != null && c.length() > 0) {
                    jSONObject.put("__pp", c);
                }
                UMStoreManager.m7337a(context).m7332a(f34242a, jSONObject, UMStoreManager.EnumC4966a.END);
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("__e", j);
                UMStoreManager.m7337a(context).m7332a(str, jSONObject2, UMStoreManager.EnumC4966a.BEGIN);
            } catch (Exception unused2) {
            }
            f34242a = str;
        }
    }

    /* renamed from: a */
    public final void m7223a(String str, long j) {
        SharedPreferences a = PreferenceWrapper.m6519a(f34243b);
        if (a != null) {
            long j2 = a.getLong("session_end_time", 0L);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("__ii", str);
                jSONObject.put("__e", j);
                jSONObject.put("__f", j2);
                double[] a2 = AnalyticsConfig.m7390a();
                if (a2 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("lat", a2[0]);
                    jSONObject2.put("lng", a2[1]);
                    jSONObject2.put("ts", System.currentTimeMillis());
                    jSONObject.put("__d", jSONObject2);
                }
                Class<?> cls = Class.forName("android.net.TrafficStats");
                Method method = cls.getMethod("getUidRxBytes", Integer.TYPE);
                Method method2 = cls.getMethod("getUidTxBytes", Integer.TYPE);
                int i = f34243b.getApplicationInfo().uid;
                if (i != -1) {
                    long longValue = ((Long) method.invoke(null, Integer.valueOf(i))).longValue();
                    long longValue2 = ((Long) method2.invoke(null, Integer.valueOf(i))).longValue();
                    if (longValue > 0 && longValue2 > 0) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("download_traffic", longValue);
                        jSONObject3.put("upload_traffic", longValue2);
                        jSONObject.put("__c", jSONObject3);
                    }
                    UMStoreManager.m7337a(f34243b).m7332a(str, jSONObject, UMStoreManager.EnumC4966a.NEWSESSION);
                    ViewPageTracker.m7212a(f34243b);
                    AutoViewPageTracker.m7304a(f34243b);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
