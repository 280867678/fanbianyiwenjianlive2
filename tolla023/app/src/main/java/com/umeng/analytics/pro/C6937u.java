package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C6788b;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6890e;
import com.umeng.analytics.pro.C6910i;
import com.umeng.analytics.pro.C6922o;
import com.umeng.analytics.pro.C6943y;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C7143b;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.u */
/* loaded from: classes2.dex */
public class C6937u implements C6943y.AbstractC6944a {

    /* renamed from: a */
    public static final String f27565a = "session_start_time";

    /* renamed from: b */
    public static final String f27566b = "session_end_time";

    /* renamed from: c */
    public static final String f27567c = "session_id";

    /* renamed from: d */
    public static final String f27568d = "pre_session_id";

    /* renamed from: e */
    public static final String f27569e = "a_start_time";

    /* renamed from: f */
    public static final String f27570f = "a_end_time";

    /* renamed from: g */
    public static final String f27571g = "fg_count";

    /* renamed from: h */
    private static String f27572h = null;

    /* renamed from: i */
    private static Context f27573i = null;

    /* renamed from: j */
    private static boolean f27574j = false;

    /* renamed from: k */
    private static long f27575k = 0;

    /* renamed from: l */
    private static boolean f27576l = true;

    /* renamed from: m */
    private static long f27577m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.u$a */
    /* loaded from: classes2.dex */
    public static class C6939a {

        /* renamed from: a */
        private static final C6937u f27578a = new C6937u();

        private C6939a() {
        }
    }

    private C6937u() {
        C6943y.m3616a().m3610a(this);
    }

    /* renamed from: a */
    public static long m3644a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f27571g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static C6937u m3645a() {
        return C6939a.f27578a;
    }

    /* renamed from: a */
    private void m3640a(Context context, String str, long j, long j2, long j3) {
        if (TextUtils.isEmpty(f27572h)) {
            f27572h = C6943y.m3616a().m3613a(f27573i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f27572h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6890e.C6900d.C6901a.f27337g, j2);
            jSONObject.put(C6890e.C6900d.C6901a.f27338h, j3);
            JSONObject m4190b = C6788b.m4213a().m4190b();
            if (m4190b != null && m4190b.length() > 0) {
                jSONObject.put("__sp", m4190b);
            }
            JSONObject m4184c = C6788b.m4213a().m4184c();
            if (m4184c != null && m4184c.length() > 0) {
                jSONObject.put("__pp", m4184c);
            }
            C6910i.m3802a(context).m3796a(f27572h, jSONObject, C6910i.EnumC6912a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j);
            C6910i.m3802a(context).m3796a(str, jSONObject2, C6910i.EnumC6912a.BEGIN);
            if (FieldManager.allow(C7143b.f28951E)) {
                f27577m = j3;
                m3630d(context);
                Context context2 = f27573i;
                UMWorkDispatch.sendEventEx(context2, C6922o.C6924a.f27508C, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f27572h = str;
    }

    /* renamed from: a */
    private void m3639a(String str, long j) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27573i);
        if (sharedPreferences == null) {
            return;
        }
        long j2 = sharedPreferences.getLong(f27566b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j);
            jSONObject.put(C6890e.C6900d.C6901a.f27337g, j2);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(C6889d.f27204C, location[0]);
                jSONObject2.put(C6889d.f27205D, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(C6890e.C6900d.C6901a.f27335e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i = f27573i.getApplicationInfo().uid;
            if (i == -1) {
                return;
            }
            long longValue = ((Long) method.invoke(null, Integer.valueOf(i))).longValue();
            long longValue2 = ((Long) method2.invoke(null, Integer.valueOf(i))).longValue();
            if (longValue > 0 && longValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C6889d.f27209H, longValue);
                jSONObject3.put(C6889d.f27208G, longValue2);
                jSONObject.put(C6890e.C6900d.C6901a.f27334d, jSONObject3);
            }
            C6910i.m3802a(f27573i).m3796a(str, jSONObject, C6910i.EnumC6912a.NEWSESSION);
            C6940v.m3625a(f27573i);
            C6916l.m3753c(f27573i);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m3637b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27573i);
        if (sharedPreferences != null) {
            long j = sharedPreferences.getLong(f27571g, 0L);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit == null) {
                return;
            }
            edit.putLong(f27571g, j + 1);
            edit.commit();
        }
    }

    /* renamed from: d */
    private void m3630d(Context context) {
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putLong(f27571g, 0L);
            edit.commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private String m3629e(Context context) {
        if (f27573i == null && context != null) {
            f27573i = context.getApplicationContext();
        }
        String m3605d = C6943y.m3616a().m3605d(f27573i);
        try {
            m3628f(context);
            C6922o.m3731a(f27573i).m3710d((Object) null);
        } catch (Throwable unused) {
        }
        return m3605d;
    }

    /* renamed from: f */
    private void m3628f(Context context) {
        C6922o.m3731a(context).m3720b(context);
        C6922o.m3731a(context).m3711d();
    }

    /* renamed from: a */
    public String m3642a(Context context, long j, boolean z) {
        String m3608b = C6943y.m3616a().m3608b(context);
        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + m3608b);
        if (TextUtils.isEmpty(m3608b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j);
            JSONObject m4190b = C6788b.m4213a().m4190b();
            if (m4190b != null && m4190b.length() > 0) {
                jSONObject.put("__sp", m4190b);
            }
            JSONObject m4184c = C6788b.m4213a().m4184c();
            if (m4184c != null && m4184c.length() > 0) {
                jSONObject.put("__pp", m4184c);
            }
            C6910i.m3802a(context).m3796a(m3608b, jSONObject, C6910i.EnumC6912a.INSTANTSESSIONBEGIN);
            C6922o.m3731a(context).m3728a(jSONObject, z);
        } catch (Throwable unused) {
        }
        return m3608b;
    }

    /* renamed from: a */
    public void m3643a(Context context, long j) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27573i);
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.putLong(f27565a, j);
        edit.commit();
    }

    /* renamed from: a */
    public void m3641a(Context context, Object obj) {
        SharedPreferences.Editor edit;
        try {
            if (f27573i == null && context != null) {
                f27573i = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27573i);
            if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
                return;
            }
            String string = sharedPreferences.getString(C6889d.f27262az, "");
            String appVersionName = UMUtils.getAppVersionName(f27573i);
            if (TextUtils.isEmpty(string)) {
                edit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                edit.putString(C6889d.f27262az, appVersionName);
                edit.commit();
            } else if (!string.equals(appVersionName)) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                int i = sharedPreferences.getInt("versioncode", 0);
                String string2 = sharedPreferences.getString("pre_date", "");
                String string3 = sharedPreferences.getString("pre_version", "");
                String string4 = sharedPreferences.getString(C6889d.f27262az, "");
                edit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                edit.putString(C6889d.f27262az, appVersionName);
                edit.putString("vers_date", string2);
                edit.putString("vers_pre_version", string3);
                edit.putString("cur_version", string4);
                edit.putInt("vers_code", i);
                edit.putString("vers_name", string);
                edit.commit();
                if (f27576l) {
                    f27576l = false;
                }
                if (!f27574j) {
                    return;
                }
                f27574j = false;
                m3635b(f27573i, longValue, true);
                m3636b(f27573i, longValue);
                return;
            }
            if (f27574j) {
                f27574j = false;
                if (f27576l) {
                    f27576l = false;
                }
                f27572h = m3629e(context);
                MLog.m3299d("创建新会话: " + f27572h);
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f27572h);
                return;
            }
            f27572h = sharedPreferences.getString("session_id", null);
            edit.putLong(f27569e, longValue);
            edit.putLong(f27570f, 0L);
            edit.commit();
            MLog.m3299d("延续上一个会话: " + f27572h);
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "Extend current session: " + f27572h);
            if (f27576l) {
                f27576l = false;
                if (FieldManager.allow(C7143b.f28951E)) {
                    Context context2 = f27573i;
                    UMWorkDispatch.sendEventEx(context2, C6922o.C6924a.f27508C, CoreProtocol.getInstance(context2), null, 0L);
                }
            }
            m3628f(context);
            C6922o.m3731a(f27573i).m3723a(false);
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.C6943y.AbstractC6944a
    /* renamed from: a */
    public void mo3598a(String str, long j, long j2, long j3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m3639a(str, j);
    }

    @Override // com.umeng.analytics.pro.C6943y.AbstractC6944a
    /* renamed from: a */
    public void mo3597a(String str, String str2, long j, long j2, long j3) {
        m3640a(f27573i, str2, j, j2, j3);
        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f27573i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: b */
    public String m3638b() {
        return f27572h;
    }

    /* renamed from: b */
    public void m3636b(Context context, long j) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            C6922o.m3731a(f27573i).m3714c((Object) null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m3634b(Context context, Object obj) {
        try {
            if (f27573i == null) {
                f27573i = UMGlobalContext.getAppContext(context);
            }
            long currentTimeMillis = obj == null ? System.currentTimeMillis() : ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f27573i);
            if (sharedPreferences == null) {
                return;
            }
            f27575k = sharedPreferences.getLong(f27570f, 0L);
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f27575k);
            String string = sharedPreferences.getString(C6889d.f27262az, "");
            String appVersionName = UMUtils.getAppVersionName(f27573i);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit == null) {
                return;
            }
            if (TextUtils.isEmpty(string) || string.equals(appVersionName)) {
                if (!C6943y.m3616a().m3604e(f27573i)) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
                    f27574j = false;
                    return;
                }
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f27574j = true;
                edit.putLong(f27565a, currentTimeMillis);
                edit.commit();
                m3642a(f27573i, currentTimeMillis, false);
                return;
            }
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
            edit.putLong(f27565a, currentTimeMillis);
            edit.commit();
            C6922o.m3731a(f27573i).m3728a((Object) null, true);
            String m3606c = C6943y.m3616a().m3606c(f27573i);
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + m3606c);
            f27574j = true;
            m3642a(f27573i, currentTimeMillis, true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public boolean m3635b(Context context, long j, boolean z) {
        SharedPreferences sharedPreferences;
        String m3613a;
        long j2;
        boolean z2 = false;
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
        } catch (Throwable unused) {
        }
        if (sharedPreferences == null || (m3613a = C6943y.m3616a().m3613a(f27573i)) == null) {
            return false;
        }
        long j3 = sharedPreferences.getLong(f27569e, 0L);
        long j4 = sharedPreferences.getLong(f27570f, 0L);
        if (j3 > 0 && j4 == 0) {
            z2 = true;
            if (z) {
                j2 = f27575k;
                if (j2 == 0) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j);
                    j2 = j;
                } else {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f27575k);
                }
                m3631c(f27573i, Long.valueOf(j2));
            } else {
                m3631c(f27573i, Long.valueOf(j));
                j2 = j;
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put(C6890e.C6900d.C6901a.f27337g, j2);
            } else {
                jSONObject.put(C6890e.C6900d.C6901a.f27337g, j);
            }
            JSONObject m4190b = C6788b.m4213a().m4190b();
            if (m4190b != null && m4190b.length() > 0) {
                jSONObject.put("__sp", m4190b);
            }
            JSONObject m4184c = C6788b.m4213a().m4184c();
            if (m4184c != null && m4184c.length() > 0) {
                jSONObject.put("__pp", m4184c);
            }
            if (FieldManager.allow(C7143b.f28951E)) {
                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f27577m);
                jSONObject.put(C6890e.C6900d.C6901a.f27338h, f27577m);
                f27577m = 0L;
            } else {
                jSONObject.put(C6890e.C6900d.C6901a.f27338h, 0L);
            }
            C6910i.m3802a(context).m3796a(m3613a, jSONObject, C6910i.EnumC6912a.END);
            C6922o.m3731a(f27573i).m3707e();
        }
        return z2;
    }

    /* renamed from: c */
    public String m3633c() {
        return m3632c(f27573i);
    }

    /* renamed from: c */
    public String m3632c(Context context) {
        try {
            if (f27572h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f27572h;
    }

    /* renamed from: c */
    public void m3631c(Context context, Object obj) {
        try {
            if (f27573i == null && context != null) {
                f27573i = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f27569e, 0L) == 0) {
                MLog.m3293e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + longValue);
            edit.putLong(f27570f, longValue);
            edit.putLong(f27566b, longValue);
            edit.commit();
        } catch (Throwable unused) {
        }
    }
}
