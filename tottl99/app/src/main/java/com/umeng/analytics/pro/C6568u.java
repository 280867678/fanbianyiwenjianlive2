package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C6419b;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6521e;
import com.umeng.analytics.pro.C6541i;
import com.umeng.analytics.pro.C6553o;
import com.umeng.analytics.pro.C6574y;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C6774b;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: com.umeng.analytics.pro.u */
/* loaded from: classes.dex */
public class C6568u implements C6574y.AbstractC6575a {

    /* renamed from: a */
    public static final String f24646a = "session_start_time";

    /* renamed from: b */
    public static final String f24647b = "session_end_time";

    /* renamed from: c */
    public static final String f24648c = "session_id";

    /* renamed from: d */
    public static final String f24649d = "pre_session_id";

    /* renamed from: e */
    public static final String f24650e = "a_start_time";

    /* renamed from: f */
    public static final String f24651f = "a_end_time";

    /* renamed from: g */
    public static final String f24652g = "fg_count";

    /* renamed from: h */
    private static String f24653h = null;

    /* renamed from: i */
    private static Context f24654i = null;

    /* renamed from: j */
    private static boolean f24655j = false;

    /* renamed from: k */
    private static long f24656k = 0;

    /* renamed from: l */
    private static boolean f24657l = true;

    /* renamed from: m */
    private static long f24658m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.u$a */
    /* loaded from: classes.dex */
    public static class C6570a {

        /* renamed from: a */
        private static final C6568u f24659a = new C6568u();

        private C6570a() {
        }
    }

    private C6568u() {
        C6574y.m28778a().mo23864a(this);
    }

    /* renamed from: a */
    public static long m28741a(Context context) {
        try {
            return PreferenceWrapper.getDefault(context).getLong(f24652g, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static C6568u m28742a() {
        return C6570a.f24659a;
    }

    /* renamed from: a */
    private void m28743a(Context context, String str, long j, long j2, long j3) {
        if (TextUtils.isEmpty(f24653h)) {
            f24653h = C6574y.m28778a().mo23861a(f24654i);
        }
        if (TextUtils.isEmpty(str) || str.equals(f24653h)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C6521e.C6531d.C6532a.f24418g, j2);
            jSONObject.put(C6521e.C6531d.C6532a.f24419h, j3);
            JSONObject mo23460b = C6419b.m28020a().mo23460b();
            if (mo23460b != null && mo23460b.length() > 0) {
                jSONObject.put("__sp", mo23460b);
            }
            JSONObject mo23465c = C6419b.m28020a().mo23465c();
            if (mo23465c != null && mo23465c.length() > 0) {
                jSONObject.put("__pp", mo23465c);
            }
            C6541i.m28583a(context).mo23769a(f24653h, jSONObject, C6541i.EnumC6543a.END);
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__e", j);
            C6541i.m28583a(context).mo23769a(str, jSONObject2, C6541i.EnumC6543a.BEGIN);
            if (FieldManager.allow(C6774b.f25344E)) {
                f24658m = j3;
                m28746d(context);
                Context context2 = f24654i;
                UMWorkDispatch.sendEventEx(context2, C6553o.C6555a.f24589C, CoreProtocol.getInstance(context2), null, 0L);
            }
        } catch (Exception unused2) {
        }
        f24653h = str;
    }

    /* renamed from: a */
    private void m28744a(String str, long j) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24654i);
        if (sharedPreferences == null) {
            return;
        }
        long j2 = sharedPreferences.getLong(f24647b, 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j);
            jSONObject.put(C6521e.C6531d.C6532a.f24418g, j2);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(C6520d.f24285C, location[0]);
                jSONObject2.put(C6520d.f24286D, location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put(C6521e.C6531d.C6532a.f24416e, jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("getUidRxBytes", cls2);
            Method method2 = cls.getMethod("getUidTxBytes", cls2);
            int i = f24654i.getApplicationInfo().uid;
            if (i == -1) {
                return;
            }
            long longValue = ((Long) method.invoke(null, Integer.valueOf(i))).longValue();
            long longValue2 = ((Long) method2.invoke(null, Integer.valueOf(i))).longValue();
            if (longValue > 0 && longValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C6520d.f24290H, longValue);
                jSONObject3.put(C6520d.f24289G, longValue2);
                jSONObject.put(C6521e.C6531d.C6532a.f24415d, jSONObject3);
            }
            C6541i.m28583a(f24654i).mo23769a(str, jSONObject, C6541i.EnumC6543a.NEWSESSION);
            C6571v.m28762a(f24654i);
            C6547l.m28630c(f24654i);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m28745b(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24654i);
        if (sharedPreferences != null) {
            long j = sharedPreferences.getLong(f24652g, 0L);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit == null) {
                return;
            }
            edit.putLong(f24652g, j + 1);
            edit.commit();
        }
    }

    /* renamed from: d */
    private void m28746d(Context context) {
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putLong(f24652g, 0L);
            edit.commit();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private String m28747e(Context context) {
        if (f24654i == null && context != null) {
            f24654i = context.getApplicationContext();
        }
        String mo23869d = C6574y.m28778a().mo23869d(f24654i);
        try {
            m28748f(context);
            C6553o.m28652a(f24654i).mo23820d((Object) null);
        } catch (Throwable unused) {
        }
        return mo23869d;
    }

    /* renamed from: f */
    private void m28748f(Context context) {
        C6553o.m28652a(context).mo23815b(context);
        C6553o.m28652a(context).mo23819d();
    }

    /* renamed from: a */
    public String mo23841a(Context context, long j, boolean z) {
        String mo23866b = C6574y.m28778a().mo23866b(context);
        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onInstantSessionInternal: current session id = " + mo23866b);
        if (TextUtils.isEmpty(mo23866b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", j);
            JSONObject mo23460b = C6419b.m28020a().mo23460b();
            if (mo23460b != null && mo23460b.length() > 0) {
                jSONObject.put("__sp", mo23460b);
            }
            JSONObject mo23465c = C6419b.m28020a().mo23465c();
            if (mo23465c != null && mo23465c.length() > 0) {
                jSONObject.put("__pp", mo23465c);
            }
            C6541i.m28583a(context).mo23769a(mo23866b, jSONObject, C6541i.EnumC6543a.INSTANTSESSIONBEGIN);
            C6553o.m28652a(context).mo23810a(jSONObject, z);
        } catch (Throwable unused) {
        }
        return mo23866b;
    }

    /* renamed from: a */
    public void mo23842a(Context context, long j) {
        SharedPreferences.Editor edit;
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24654i);
        if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.putLong(f24646a, j);
        edit.commit();
    }

    /* renamed from: a */
    public void mo23843a(Context context, Object obj) {
        SharedPreferences.Editor edit;
        try {
            if (f24654i == null && context != null) {
                f24654i = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24654i);
            if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
                return;
            }
            String string = sharedPreferences.getString(C6520d.f24343az, "");
            String appVersionName = UMUtils.getAppVersionName(f24654i);
            if (TextUtils.isEmpty(string)) {
                edit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                edit.putString(C6520d.f24343az, appVersionName);
                edit.commit();
            } else if (!string.equals(appVersionName)) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onStartSessionInternal: upgrade version: " + string + "-> " + appVersionName);
                int i = sharedPreferences.getInt("versioncode", 0);
                String string2 = sharedPreferences.getString("pre_date", "");
                String string3 = sharedPreferences.getString("pre_version", "");
                String string4 = sharedPreferences.getString(C6520d.f24343az, "");
                edit.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(context)));
                edit.putString(C6520d.f24343az, appVersionName);
                edit.putString("vers_date", string2);
                edit.putString("vers_pre_version", string3);
                edit.putString("cur_version", string4);
                edit.putInt("vers_code", i);
                edit.putString("vers_name", string);
                edit.commit();
                if (f24657l) {
                    f24657l = false;
                }
                if (!f24655j) {
                    return;
                }
                f24655j = false;
                mo23849b(f24654i, longValue, true);
                mo23847b(f24654i, longValue);
                return;
            }
            if (f24655j) {
                f24655j = false;
                if (f24657l) {
                    f24657l = false;
                }
                f24653h = m28747e(context);
                MLog.m29096d("创建新会话: " + f24653h);
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "mSessionChanged flag has been set, Start new session: " + f24653h);
                return;
            }
            f24653h = sharedPreferences.getString("session_id", null);
            edit.putLong(f24650e, longValue);
            edit.putLong(f24651f, 0L);
            edit.commit();
            MLog.m29096d("延续上一个会话: " + f24653h);
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "Extend current session: " + f24653h);
            if (f24657l) {
                f24657l = false;
                if (FieldManager.allow(C6774b.f25344E)) {
                    Context context2 = f24654i;
                    UMWorkDispatch.sendEventEx(context2, C6553o.C6555a.f24589C, CoreProtocol.getInstance(context2), null, 0L);
                }
            }
            m28748f(context);
            C6553o.m28652a(f24654i).mo23811a(false);
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.C6574y.AbstractC6575a
    /* renamed from: a */
    public void mo23844a(String str, long j, long j2, long j3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m28744a(str, j);
    }

    @Override // com.umeng.analytics.pro.C6574y.AbstractC6575a
    /* renamed from: a */
    public void mo23845a(String str, String str2, long j, long j2, long j3) {
        m28743a(f24654i, str2, j, j2, j3);
        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "saveSessionToDB: complete");
        if (AnalyticsConstants.SUB_PROCESS_EVENT) {
            Context context = f24654i;
            UMWorkDispatch.sendEvent(context, UMProcessDBDatasSender.UM_PROCESS_EVENT_KEY, UMProcessDBDatasSender.getInstance(context), Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: b */
    public String mo23846b() {
        return f24653h;
    }

    /* renamed from: b */
    public void mo23847b(Context context, long j) {
        if (PreferenceWrapper.getDefault(context) == null) {
            return;
        }
        try {
            C6553o.m28652a(f24654i).mo23818c((Object) null);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void mo23848b(Context context, Object obj) {
        try {
            if (f24654i == null) {
                f24654i = UMGlobalContext.getAppContext(context);
            }
            long currentTimeMillis = obj == null ? System.currentTimeMillis() : ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24654i);
            if (sharedPreferences == null) {
                return;
            }
            f24656k = sharedPreferences.getLong(f24651f, 0L);
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime: " + f24656k);
            String string = sharedPreferences.getString(C6520d.f24343az, "");
            String appVersionName = UMUtils.getAppVersionName(f24654i);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (edit == null) {
                return;
            }
            if (TextUtils.isEmpty(string) || string.equals(appVersionName)) {
                if (!C6574y.m28778a().mo23870e(f24654i)) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> less then 30 sec from last session, do nothing.");
                    f24655j = false;
                    return;
                }
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> More then 30 sec from last session.");
                f24655j = true;
                edit.putLong(f24646a, currentTimeMillis);
                edit.commit();
                mo23841a(f24654i, currentTimeMillis, false);
                return;
            }
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> requestNewInstantSessionIf: version upgrade");
            edit.putLong(f24646a, currentTimeMillis);
            edit.commit();
            C6553o.m28652a(f24654i).mo23810a((Object) null, true);
            String mo23868c = C6574y.m28778a().mo23868c(f24654i);
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> force generate new session: session id = " + mo23868c);
            f24655j = true;
            mo23841a(f24654i, currentTimeMillis, true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public boolean mo23849b(Context context, long j, boolean z) {
        SharedPreferences sharedPreferences;
        String mo23861a;
        long j2;
        boolean z2 = false;
        try {
            sharedPreferences = PreferenceWrapper.getDefault(context);
        } catch (Throwable unused) {
        }
        if (sharedPreferences == null || (mo23861a = C6574y.m28778a().mo23861a(f24654i)) == null) {
            return false;
        }
        long j3 = sharedPreferences.getLong(f24650e, 0L);
        long j4 = sharedPreferences.getLong(f24651f, 0L);
        if (j3 > 0 && j4 == 0) {
            z2 = true;
            if (z) {
                j2 = f24656k;
                if (j2 == 0) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = " + j);
                    j2 = j;
                } else {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = " + f24656k);
                }
                mo23852c(f24654i, Long.valueOf(j2));
            } else {
                mo23852c(f24654i, Long.valueOf(j));
                j2 = j;
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put(C6521e.C6531d.C6532a.f24418g, j2);
            } else {
                jSONObject.put(C6521e.C6531d.C6532a.f24418g, j);
            }
            JSONObject mo23460b = C6419b.m28020a().mo23460b();
            if (mo23460b != null && mo23460b.length() > 0) {
                jSONObject.put("__sp", mo23460b);
            }
            JSONObject mo23465c = C6419b.m28020a().mo23465c();
            if (mo23465c != null && mo23465c.length() > 0) {
                jSONObject.put("__pp", mo23465c);
            }
            if (FieldManager.allow(C6774b.f25344E)) {
                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>*** foregroundCount = " + f24658m);
                jSONObject.put(C6521e.C6531d.C6532a.f24419h, f24658m);
                f24658m = 0L;
            } else {
                jSONObject.put(C6521e.C6531d.C6532a.f24419h, 0L);
            }
            C6541i.m28583a(context).mo23769a(mo23861a, jSONObject, C6541i.EnumC6543a.END);
            C6553o.m28652a(f24654i).mo23821e();
        }
        return z2;
    }

    /* renamed from: c */
    public String mo23850c() {
        return mo23851c(f24654i);
    }

    /* renamed from: c */
    public String mo23851c(Context context) {
        try {
            if (f24653h == null) {
                return PreferenceWrapper.getDefault(context).getString("session_id", null);
            }
        } catch (Throwable unused) {
        }
        return f24653h;
    }

    /* renamed from: c */
    public void mo23852c(Context context, Object obj) {
        try {
            if (f24654i == null && context != null) {
                f24654i = context.getApplicationContext();
            }
            long longValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (sharedPreferences == null) {
                return;
            }
            if (sharedPreferences.getLong(f24650e, 0L) == 0) {
                MLog.m29102e("onPause called before onResume");
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> onEndSessionInternal: write activity end time = " + longValue);
            edit.putLong(f24651f, longValue);
            edit.putLong(f24647b, longValue);
            edit.commit();
        } catch (Throwable unused) {
        }
    }
}
