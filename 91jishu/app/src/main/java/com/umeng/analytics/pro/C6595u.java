package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C6446b;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6548e;
import com.umeng.analytics.pro.C6568i;
import com.umeng.analytics.pro.C6580o;
import com.umeng.analytics.pro.C6601y;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6801b;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.u */
/* loaded from: classes.dex */
public class C6595u implements C6601y.AbstractC6602a {

    /* renamed from: a */
    public static final String f26807a = "session_start_time";

    /* renamed from: b */
    public static final String f26808b = "session_end_time";

    /* renamed from: c */
    public static final String f26809c = "session_id";

    /* renamed from: d */
    public static final String f26810d = "pre_session_id";

    /* renamed from: e */
    public static final String f26811e = "a_start_time";

    /* renamed from: f */
    public static final String f26812f = "a_end_time";

    /* renamed from: g */
    public static final String f26813g = "fg_count";

    /* renamed from: h */
    private static String f26814h = null;

    /* renamed from: i */
    private static Context f26815i = null;

    /* renamed from: j */
    private static boolean f26816j = false;

    /* renamed from: k */
    private static long f26817k = 0;

    /* renamed from: l */
    private static boolean f26818l = true;

    /* renamed from: m */
    private static long f26819m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.u$a */
    /* loaded from: classes.dex */
    public static class C6597a {

        /* renamed from: a */
        private static final C6595u f26820a = new C6595u();

        private C6597a() {
        }
    }

    private C6595u() {
        C6601y.m3487a().m3481a(this);
    }

    /* renamed from: a */
    public static long m3515a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f26813g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static C6595u m3516a() {
        return C6597a.f26820a;
    }

    /* renamed from: a */
    private void m3511a(Context context, String str, long j, long j2, long j3) {
        if (TextUtils.isEmpty(f26814h)) {
            f26814h = C6601y.m3487a().m3484a(f26815i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f26814h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6548e.C6558d.C6559a.f26579g, j2);
            jSONObject.put(C6548e.C6558d.C6559a.f26580h, j3);
            JSONObject m4061b = C6446b.m4084a().m4061b();
            if (m4061b != null && m4061b.length() > 0) {
                jSONObject.put("__sp", m4061b);
            }
            JSONObject m4055c = C6446b.m4084a().m4055c();
            if (m4055c != null && m4055c.length() > 0) {
                jSONObject.put("__pp", m4055c);
            }
            C6568i.m3673a(context).m3667a(f26814h, jSONObject, C6568i.EnumC6570a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j);
            C6568i.m3673a(context).m3667a(str, jSONObject2, C6568i.EnumC6570a.BEGIN);
            if (FieldManager.allow(C6801b.f28193E)) {
                f26819m = j3;
                m3501d(context);
                Context context2 = f26815i;
                UMWorkDispatch.sendEventEx(context2, C6580o.C6582a.f26750C, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f26814h = str;
    }

    /* renamed from: a */
    private void m3510a(String str, long j) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26815i);
        if (sharedPreferences == null) {
            return;
        }
        long j2 = sharedPreferences.getLong(f26808b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j);
            jSONObject.put(C6548e.C6558d.C6559a.f26579g, j2);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(C6547d.f26446C, location[0]);
                jSONObject2.put(C6547d.f26447D, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(C6548e.C6558d.C6559a.f26577e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i = f26815i.getApplicationInfo().uid;
            if (i == -1) {
                return;
            }
            long longValue = ((Long) method.invoke(null, Integer.valueOf(i))).longValue();
            long longValue2 = ((Long) method2.invoke(null, Integer.valueOf(i))).longValue();
            if (longValue > 0 && longValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C6547d.f26451H, longValue);
                jSONObject3.put(C6547d.f26450G, longValue2);
                jSONObject.put(C6548e.C6558d.C6559a.f26576d, jSONObject3);
            }
            C6568i.m3673a(f26815i).m3667a(str, jSONObject, C6568i.EnumC6570a.NEWSESSION);
            C6598v.m3496a(f26815i);
            C6574l.m3624c(f26815i);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m3508b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26815i);
        if (sharedPreferences != null) {
            long j = sharedPreferences.getLong(f26813g, 0L);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit == null) {
                return;
            }
            edit.putLong(f26813g, j + 1);
            edit.commit();
        }
    }

    /* renamed from: d */
    private void m3501d(Context context) {
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putLong(f26813g, 0L);
            edit.commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private String m3500e(Context context) {
        if (f26815i == null && context != null) {
            f26815i = context.getApplicationContext();
        }
        String m3476d = C6601y.m3487a().m3476d(f26815i);
        try {
            m3499f(context);
            C6580o.m3602a(f26815i).m3581d((Object) null);
        } catch (Throwable unused) {
        }
        return m3476d;
    }

    /* renamed from: f */
    private void m3499f(Context context) {
        C6580o.m3602a(context).m3591b(context);
        C6580o.m3602a(context).m3582d();
    }

    /* renamed from: a */
    public String m3513a(Context context, long j, boolean z) {
        String m3479b = C6601y.m3487a().m3479b(context);
        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + m3479b);
        if (TextUtils.isEmpty(m3479b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j);
            JSONObject m4061b = C6446b.m4084a().m4061b();
            if (m4061b != null && m4061b.length() > 0) {
                jSONObject.put("__sp", m4061b);
            }
            JSONObject m4055c = C6446b.m4084a().m4055c();
            if (m4055c != null && m4055c.length() > 0) {
                jSONObject.put("__pp", m4055c);
            }
            C6568i.m3673a(context).m3667a(m3479b, jSONObject, C6568i.EnumC6570a.INSTANTSESSIONBEGIN);
            C6580o.m3602a(context).m3599a(jSONObject, z);
        } catch (Throwable unused) {
        }
        return m3479b;
    }

    /* renamed from: a */
    public void m3514a(Context context, long j) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26815i);
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.putLong(f26807a, j);
        edit.commit();
    }

    /* renamed from: a */
    public void m3512a(Context context, Object obj) {
        SharedPreferences.Editor edit;
        try {
            if (f26815i == null && context != null) {
                f26815i = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26815i);
            if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
                return;
            }
            String string = sharedPreferences.getString(C6547d.f26504az, "");
            String appVersionName = UMUtils.getAppVersionName(f26815i);
            if (TextUtils.isEmpty(string)) {
                edit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                edit.putString(C6547d.f26504az, appVersionName);
                edit.commit();
            } else if (!string.equals(appVersionName)) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                int i = sharedPreferences.getInt("versioncode", 0);
                String string2 = sharedPreferences.getString("pre_date", "");
                String string3 = sharedPreferences.getString("pre_version", "");
                String string4 = sharedPreferences.getString(C6547d.f26504az, "");
                edit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                edit.putString(C6547d.f26504az, appVersionName);
                edit.putString("vers_date", string2);
                edit.putString("vers_pre_version", string3);
                edit.putString("cur_version", string4);
                edit.putInt("vers_code", i);
                edit.putString("vers_name", string);
                edit.commit();
                if (f26818l) {
                    f26818l = false;
                }
                if (!f26816j) {
                    return;
                }
                f26816j = false;
                m3506b(f26815i, longValue, true);
                m3507b(f26815i, longValue);
                return;
            }
            if (f26816j) {
                f26816j = false;
                if (f26818l) {
                    f26818l = false;
                }
                f26814h = m3500e(context);
                MLog.m3170d("创建新会话: " + f26814h);
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f26814h);
                return;
            }
            f26814h = sharedPreferences.getString("session_id", null);
            edit.putLong(f26811e, longValue);
            edit.putLong(f26812f, 0L);
            edit.commit();
            MLog.m3170d("延续上一个会话: " + f26814h);
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "Extend current session: " + f26814h);
            if (f26818l) {
                f26818l = false;
                if (FieldManager.allow(C6801b.f28193E)) {
                    Context context2 = f26815i;
                    UMWorkDispatch.sendEventEx(context2, C6580o.C6582a.f26750C, CoreProtocol.getInstance(context2), null, 0L);
                }
            }
            m3499f(context);
            C6580o.m3602a(f26815i).m3594a(false);
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.C6601y.AbstractC6602a
    /* renamed from: a */
    public void mo3469a(String str, long j, long j2, long j3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m3510a(str, j);
    }

    @Override // com.umeng.analytics.pro.C6601y.AbstractC6602a
    /* renamed from: a */
    public void mo3468a(String str, String str2, long j, long j2, long j3) {
        m3511a(f26815i, str2, j, j2, j3);
        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f26815i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: b */
    public String m3509b() {
        return f26814h;
    }

    /* renamed from: b */
    public void m3507b(Context context, long j) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            C6580o.m3602a(f26815i).m3585c((Object) null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m3505b(Context context, Object obj) {
        try {
            if (f26815i == null) {
                f26815i = UMGlobalContext.getAppContext(context);
            }
            long currentTimeMillis = obj == null ? System.currentTimeMillis() : ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f26815i);
            if (sharedPreferences == null) {
                return;
            }
            f26817k = sharedPreferences.getLong(f26812f, 0L);
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f26817k);
            String string = sharedPreferences.getString(C6547d.f26504az, "");
            String appVersionName = UMUtils.getAppVersionName(f26815i);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit == null) {
                return;
            }
            if (TextUtils.isEmpty(string) || string.equals(appVersionName)) {
                if (!C6601y.m3487a().m3475e(f26815i)) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
                    f26816j = false;
                    return;
                }
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f26816j = true;
                edit.putLong(f26807a, currentTimeMillis);
                edit.commit();
                m3513a(f26815i, currentTimeMillis, false);
                return;
            }
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
            edit.putLong(f26807a, currentTimeMillis);
            edit.commit();
            C6580o.m3602a(f26815i).m3599a((Object) null, true);
            String m3477c = C6601y.m3487a().m3477c(f26815i);
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + m3477c);
            f26816j = true;
            m3513a(f26815i, currentTimeMillis, true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public boolean m3506b(Context context, long j, boolean z) {
        SharedPreferences sharedPreferences;
        String m3484a;
        long j2;
        boolean z2 = false;
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
        } catch (Throwable unused) {
        }
        if (sharedPreferences == null || (m3484a = C6601y.m3487a().m3484a(f26815i)) == null) {
            return false;
        }
        long j3 = sharedPreferences.getLong(f26811e, 0L);
        long j4 = sharedPreferences.getLong(f26812f, 0L);
        if (j3 > 0 && j4 == 0) {
            z2 = true;
            if (z) {
                j2 = f26817k;
                if (j2 == 0) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j);
                    j2 = j;
                } else {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f26817k);
                }
                m3502c(f26815i, Long.valueOf(j2));
            } else {
                m3502c(f26815i, Long.valueOf(j));
                j2 = j;
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put(C6548e.C6558d.C6559a.f26579g, j2);
            } else {
                jSONObject.put(C6548e.C6558d.C6559a.f26579g, j);
            }
            JSONObject m4061b = C6446b.m4084a().m4061b();
            if (m4061b != null && m4061b.length() > 0) {
                jSONObject.put("__sp", m4061b);
            }
            JSONObject m4055c = C6446b.m4084a().m4055c();
            if (m4055c != null && m4055c.length() > 0) {
                jSONObject.put("__pp", m4055c);
            }
            if (FieldManager.allow(C6801b.f28193E)) {
                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f26819m);
                jSONObject.put(C6548e.C6558d.C6559a.f26580h, f26819m);
                f26819m = 0L;
            } else {
                jSONObject.put(C6548e.C6558d.C6559a.f26580h, 0L);
            }
            C6568i.m3673a(context).m3667a(m3484a, jSONObject, C6568i.EnumC6570a.END);
            C6580o.m3602a(f26815i).m3578e();
        }
        return z2;
    }

    /* renamed from: c */
    public String m3504c() {
        return m3503c(f26815i);
    }

    /* renamed from: c */
    public String m3503c(Context context) {
        try {
            if (f26814h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f26814h;
    }

    /* renamed from: c */
    public void m3502c(Context context, Object obj) {
        try {
            if (f26815i == null && context != null) {
                f26815i = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f26811e, 0L) == 0) {
                MLog.m3164e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + longValue);
            edit.putLong(f26812f, longValue);
            edit.putLong(f26808b, longValue);
            edit.commit();
        } catch (Throwable unused) {
        }
    }
}
