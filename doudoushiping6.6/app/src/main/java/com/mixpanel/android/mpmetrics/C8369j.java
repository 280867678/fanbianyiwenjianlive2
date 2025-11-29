package com.mixpanel.android.mpmetrics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentTransaction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.mixpanel.android.C8279R;
import com.mixpanel.android.mpmetrics.C8341a;
import com.mixpanel.android.mpmetrics.C8360f;
import com.mixpanel.android.mpmetrics.C8365h;
import com.mixpanel.android.mpmetrics.C8402t;
import com.mixpanel.android.mpmetrics.InAppNotification;
import com.mixpanel.android.mpmetrics.UpdateDisplayState;
import com.mixpanel.android.takeoverinapp.TakeoverInAppActivity;
import com.mixpanel.android.util.C8428a;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.viewcrawler.AbstractC8463g;
import com.mixpanel.android.viewcrawler.AbstractC8465i;
import com.mixpanel.android.viewcrawler.C8466j;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.mixpanel.android.mpmetrics.j */
/* loaded from: classes3.dex */
public class C8369j {

    /* renamed from: a */
    public static final String f27035a = "5.8.8";

    /* renamed from: r */
    private static final Map<String, Map<Context, C8369j>> f27036r = new HashMap();

    /* renamed from: s */
    private static final C8402t f27037s = new C8402t();

    /* renamed from: t */
    private static final C8409y f27038t = new C8409y();

    /* renamed from: u */
    private static Future<SharedPreferences> f27039u = null;

    /* renamed from: v */
    private static final String f27040v = "MixpanelAPI.API";

    /* renamed from: w */
    private static final String f27041w = "MixpanelAPI.AL";

    /* renamed from: x */
    private static final String f27042x = "yyyy-MM-dd'T'HH:mm:ss";

    /* renamed from: b */
    private final Context f27043b;

    /* renamed from: c */
    private final C8341a f27044c;

    /* renamed from: d */
    private final C8368i f27045d;

    /* renamed from: e */
    private final String f27046e;

    /* renamed from: f */
    private final C8381f f27047f;

    /* renamed from: g */
    private final Map<String, C8377b> f27048g;

    /* renamed from: h */
    private final AbstractC8465i f27049h;

    /* renamed from: i */
    private final C8395p f27050i;

    /* renamed from: j */
    private final AbstractC8386i f27051j;

    /* renamed from: k */
    private final AbstractC8463g f27052k;

    /* renamed from: l */
    private final C8358e f27053l;

    /* renamed from: m */
    private final C8360f f27054m;

    /* renamed from: n */
    private final Map<String, String> f27055n;

    /* renamed from: o */
    private final Map<String, Long> f27056o;

    /* renamed from: p */
    private C8387k f27057p;

    /* renamed from: q */
    private final C8401s f27058q;

    /* renamed from: com.mixpanel.android.mpmetrics.j$a */
    /* loaded from: classes3.dex */
    public interface AbstractC8376a {
        /* renamed from: a */
        void mo42662a();

        /* renamed from: a */
        void mo42660a(String str);

        /* renamed from: a */
        void mo42659a(String str, Object obj);

        /* renamed from: a */
        void mo42658a(String str, JSONArray jSONArray);

        /* renamed from: a */
        void mo42657a(Map<String, Object> map);

        /* renamed from: a */
        void mo42656a(JSONObject jSONObject);

        /* renamed from: b */
        void mo42654b(String str, Object obj);

        /* renamed from: b */
        void mo42653b(Map<String, Object> map);

        /* renamed from: b */
        void mo42652b(JSONObject jSONObject);

        /* renamed from: c */
        void mo42651c(String str, Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.j$c */
    /* loaded from: classes3.dex */
    public interface AbstractC8378c {
        /* renamed from: a */
        void mo42597a(C8369j jVar);
    }

    /* renamed from: com.mixpanel.android.mpmetrics.j$e */
    /* loaded from: classes3.dex */
    public interface AbstractC8380e {
        /* renamed from: a */
        void mo42649a();

        /* renamed from: a */
        void mo42648a(double d, JSONObject jSONObject);

        /* renamed from: a */
        void mo42647a(int i, Activity activity);

        /* renamed from: a */
        void mo42646a(Activity activity);

        /* renamed from: a */
        void mo42645a(InAppNotification inAppNotification);

        /* renamed from: a */
        void mo42644a(InAppNotification inAppNotification, Activity activity);

        /* renamed from: a */
        void mo42618a(String str);

        /* renamed from: a */
        void mo42643a(String str, double d);

        /* renamed from: a */
        void mo42642a(String str, InAppNotification inAppNotification, JSONObject jSONObject);

        /* renamed from: a */
        void mo42641a(String str, Object obj);

        /* renamed from: a */
        void mo42640a(String str, JSONArray jSONArray);

        /* renamed from: a */
        void mo42639a(String str, JSONObject jSONObject);

        /* renamed from: a */
        void mo42638a(Map<String, Object> map);

        /* renamed from: a */
        void mo42637a(JSONObject jSONObject);

        void addOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar);

        void addOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar);

        /* renamed from: b */
        void mo42636b();

        /* renamed from: b */
        void mo42634b(String str);

        /* renamed from: b */
        void mo42633b(String str, Object obj);

        /* renamed from: b */
        void mo42632b(Map<String, Object> map);

        /* renamed from: b */
        void mo42631b(JSONObject jSONObject);

        /* renamed from: c */
        void mo42629c(String str);

        /* renamed from: c */
        void mo42628c(String str, Object obj);

        /* renamed from: c */
        void mo42627c(Map<String, ? extends Number> map);

        /* renamed from: c */
        boolean mo42630c();

        /* renamed from: d */
        String mo42626d();

        /* renamed from: d */
        void mo42625d(String str);

        /* renamed from: d */
        void mo42624d(String str, Object obj);

        /* renamed from: e */
        AbstractC8380e mo42622e(String str);

        /* renamed from: e */
        void mo42623e();

        /* renamed from: f */
        String mo42617f();

        /* renamed from: g */
        void mo42620g();

        /* renamed from: h */
        InAppNotification mo42619h();

        void removeOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar);

        void removeOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar);
    }

    /* renamed from: com.mixpanel.android.mpmetrics.j$i */
    /* loaded from: classes3.dex */
    private interface AbstractC8386i extends C8360f.AbstractC8361a {
        void addOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar);

        void removeOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar);
    }

    /* renamed from: a */
    public static AbstractC8408x<String> m42726a(String str, String str2) {
        return f27038t.m42462a(str, str2);
    }

    /* renamed from: a */
    public static AbstractC8408x<Boolean> m42719a(String str, boolean z) {
        return f27038t.m42460a(str, z);
    }

    /* renamed from: a */
    public static AbstractC8408x<Double> m42736a(String str, double d) {
        return f27038t.m42473a(str, d);
    }

    /* renamed from: a */
    public static AbstractC8408x<Double> m42735a(String str, double d, double d2, double d3) {
        return f27038t.m42472a(str, d, d2, d3);
    }

    /* renamed from: a */
    public static AbstractC8408x<Float> m42734a(String str, float f) {
        return f27038t.m42471a(str, f);
    }

    /* renamed from: a */
    public static AbstractC8408x<Float> m42733a(String str, float f, float f2, float f3) {
        return f27038t.m42470a(str, f, f2, f3);
    }

    /* renamed from: a */
    public static AbstractC8408x<Long> m42730a(String str, long j) {
        return f27038t.m42467a(str, j);
    }

    /* renamed from: a */
    public static AbstractC8408x<Long> m42729a(String str, long j, long j2, long j3) {
        return f27038t.m42466a(str, j, j2, j3);
    }

    /* renamed from: a */
    public static AbstractC8408x<Integer> m42732a(String str, int i) {
        return f27038t.m42469a(str, i);
    }

    /* renamed from: a */
    public static AbstractC8408x<Integer> m42731a(String str, int i, int i2, int i3) {
        return f27038t.m42468a(str, i, i2, i3);
    }

    /* renamed from: a */
    public static AbstractC8408x<Short> m42720a(String str, short s) {
        return f27038t.m42461a(str, s);
    }

    /* renamed from: a */
    public static AbstractC8408x<Byte> m42737a(String str, byte b) {
        return f27038t.m42474a(str, b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42753a(Context context, Intent intent, String str) {
        m42752a(context, intent, str, new JSONObject());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42752a(Context context, Intent intent, String str, JSONObject jSONObject) {
        if (!intent.hasExtra(MixpanelNotificationData.f26798b) || !intent.hasExtra("mp_campaign_id") || !intent.hasExtra("mp_message_id")) {
            C8435f.m42385e(f27040v, "Intent is missing Mixpanel notification metadata, not tracking event: \"" + str + "\"");
            return;
        }
        String stringExtra = intent.getStringExtra("mp_message_id");
        String stringExtra2 = intent.getStringExtra("mp_campaign_id");
        m42750a(context, Integer.valueOf(stringExtra2), Integer.valueOf(stringExtra), intent.getStringExtra("mp_canonical_notification_id"), intent.getStringExtra(MixpanelNotificationData.f26798b), str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42750a(Context context, Integer num, Integer num2, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(str2);
            if (jSONObject2.optString("token") == null) {
                C8435f.m42385e(f27040v, "\"token\" not found in mp payload, not tracking event: \"" + str3 + "\"");
                return;
            }
            jSONObject2.remove("token");
            if (jSONObject2.optString("distinct_id") == null) {
                C8435f.m42385e(f27040v, "\"distinct_id\" not found in mp payload, not tracking event: \"" + str3 + "\"");
                return;
            }
            jSONObject2.remove("distinct_id");
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
                jSONObject2.put("message_id", num2);
                jSONObject2.put("campaign_id", num);
                jSONObject2.put("$android_notification_id", str);
            } catch (JSONException e) {
                C8435f.m42384e(f27040v, "Error setting tracking JSON properties.", e);
            }
            C8369j a = m42749a(context, str2);
            if (a == null) {
                C8435f.m42385e(f27040v, "Got null instance, not tracking \"" + str3 + "\"");
                return;
            }
            a.m42722a(str3, jSONObject2);
            a.m42665v();
        } catch (JSONException e2) {
            C8435f.m42384e(f27040v, "Exception parsing mp payload from intent extras, not tracking event: \"" + str3 + "\"", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C8369j m42749a(Context context, String str) {
        try {
            String optString = new JSONObject(str).optString("token");
            if (optString == null) {
                return null;
            }
            return m42715b(context, optString);
        } catch (JSONException unused) {
            return null;
        }
    }

    C8369j(Context context, Future<SharedPreferences> future, String str, boolean z, JSONObject jSONObject) {
        this(context, future, str, C8368i.m42788a(context), z, jSONObject);
    }

    C8369j(Context context, Future<SharedPreferences> future, String str, C8368i iVar, boolean z, JSONObject jSONObject) {
        this.f27043b = context;
        this.f27046e = str;
        this.f27047f = new C8381f();
        this.f27048g = new HashMap();
        this.f27045d = iVar;
        HashMap hashMap = new HashMap();
        hashMap.put("$android_lib_version", "5.8.8");
        hashMap.put("$android_os", "Android");
        String str2 = "UNKNOWN";
        hashMap.put("$android_os_version", Build.VERSION.RELEASE == null ? str2 : Build.VERSION.RELEASE);
        hashMap.put("$android_manufacturer", Build.MANUFACTURER == null ? str2 : Build.MANUFACTURER);
        hashMap.put("$android_brand", Build.BRAND == null ? str2 : Build.BRAND);
        hashMap.put("$android_model", Build.MODEL != null ? Build.MODEL : str2);
        try {
            PackageInfo packageInfo = this.f27043b.getPackageManager().getPackageInfo(this.f27043b.getPackageName(), 0);
            hashMap.put("$android_app_version", packageInfo.versionName);
            hashMap.put("$android_app_version_code", Integer.toString(packageInfo.versionCode));
        } catch (PackageManager.NameNotFoundException e) {
            C8435f.m42384e(f27040v, "Exception getting app version name", e);
        }
        this.f27055n = Collections.unmodifiableMap(hashMap);
        this.f27058q = new C8401s();
        this.f27049h = m42704c(context, str);
        this.f27052k = m42667t();
        this.f27044c = m42670q();
        this.f27050i = m42745a(context, future, str);
        this.f27056o = this.f27050i.m42517n();
        if (z && (m42676l() || !this.f27050i.m42518m(str))) {
            m42680j();
        }
        if (jSONObject != null) {
            m42717a(jSONObject);
        }
        this.f27051j = m42668s();
        this.f27054m = m42728a(str, this.f27051j, this.f27049h);
        this.f27053l = new C8358e(this, this.f27043b);
        String i = this.f27050i.m42527i();
        this.f27054m.m42818a(i == null ? this.f27050i.m42533f() : i);
        boolean exists = MPDbAdapter.m43025a(this.f27043b).m43017b().exists();
        m42674m();
        if (C8357d.m42830a(f27039u)) {
            new C8365h(m42664w(), new C8365h.AbstractC8367a() { // from class: com.mixpanel.android.mpmetrics.j.1
                @Override // com.mixpanel.android.mpmetrics.C8365h.AbstractC8367a
                /* renamed from: a */
                public void mo42663a() {
                    C8369j.this.f27044c.m42875a(new C8341a.C8349h(C8369j.this.f27046e, C8369j.this.f27050i.m42544b()));
                }
            }).m42802b();
        }
        if (this.f27050i.m42545a(exists, this.f27046e)) {
            m42721a(C8352b.f26934a, (JSONObject) null, true);
            this.f27050i.m42524j(this.f27046e);
        }
        if (!this.f27045d.m42760v()) {
            this.f27044c.m42872a(this.f27054m);
        }
        if (m42666u()) {
            m42722a("$app_open", (JSONObject) null);
        }
        if (!this.f27050i.m42530g(this.f27046e)) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("mp_lib", "Android");
                jSONObject2.put("lib", "Android");
                jSONObject2.put("distinct_id", str);
                jSONObject2.put("$lib_version", "5.8.8");
                jSONObject2.put("$user_id", str);
                this.f27044c.m42881a(new C8341a.C8342a("Integration", jSONObject2, "85053bf24bba75239b16a601d9387e17"));
                this.f27044c.m42880a(new C8341a.C8343b("85053bf24bba75239b16a601d9387e17", false));
                this.f27050i.m42528h(this.f27046e);
            } catch (JSONException unused) {
            }
        }
        if (this.f27050i.m42526i((String) hashMap.get("$android_app_version_code"))) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(C8352b.f26940g, hashMap.get("$android_app_version"));
                m42721a(C8352b.f26939f, jSONObject3, true);
            } catch (JSONException unused2) {
            }
        }
        this.f27049h.mo42321a();
        if (!this.f27045d.m42798A()) {
            C8362g.m42808a();
        }
    }

    /* renamed from: b */
    public static C8369j m42715b(Context context, String str) {
        return m42746a(context, str, false, (JSONObject) null);
    }

    /* renamed from: a */
    public static C8369j m42747a(Context context, String str, boolean z) {
        return m42746a(context, str, z, (JSONObject) null);
    }

    /* renamed from: a */
    public static C8369j m42748a(Context context, String str, JSONObject jSONObject) {
        return m42746a(context, str, false, jSONObject);
    }

    /* renamed from: a */
    public static C8369j m42746a(Context context, String str, boolean z, JSONObject jSONObject) {
        C8369j jVar;
        if (str == null || context == null) {
            return null;
        }
        synchronized (f27036r) {
            Context applicationContext = context.getApplicationContext();
            if (f27039u == null) {
                f27039u = f27037s.m42495a(context, "com.mixpanel.android.mpmetrics.ReferralInfo", null);
            }
            Map<Context, C8369j> map = f27036r.get(str);
            if (map == null) {
                map = new HashMap<>();
                f27036r.put(str, map);
            }
            jVar = map.get(applicationContext);
            if (jVar == null && C8357d.m42831a(applicationContext)) {
                C8369j jVar2 = new C8369j(applicationContext, f27039u, str, z, jSONObject);
                m42751a(context, jVar2);
                map.put(applicationContext, jVar2);
                if (C8357d.m42828c(applicationContext)) {
                    try {
                        C8389l.m42606a();
                    } catch (Exception e) {
                        C8435f.m42384e(f27040v, "Push notification could not be initialized", e);
                    }
                }
                jVar = jVar2;
            }
            m42754a(context);
        }
        return jVar;
    }

    /* renamed from: b */
    public void m42710b(String str, String str2) {
        if (!m42676l()) {
            if (str2 == null) {
                str2 = m42705c();
            }
            if (str.equals(str2)) {
                C8435f.m42387d(f27040v, "Attempted to alias identical distinct_ids " + str + ". Alias message will not be sent.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alias", str);
                jSONObject.put("original", str2);
                m42722a("$create_alias", jSONObject);
            } catch (JSONException e) {
                C8435f.m42384e(f27040v, "Failed to alias", e);
            }
            m42755a();
        }
    }

    /* renamed from: a */
    public void m42738a(String str) {
        m42708b(str, true);
    }

    /* renamed from: b */
    private void m42708b(String str, boolean z) {
        if (!m42676l()) {
            if (str == null) {
                C8435f.m42385e(f27040v, "Can't identify with null distinct_id.");
                return;
            }
            synchronized (this.f27050i) {
                String f = this.f27050i.m42533f();
                this.f27050i.m42543b(f);
                this.f27050i.m42539c(str);
                if (z) {
                    this.f27050i.m42529h();
                }
                String i = this.f27050i.m42527i();
                if (i == null) {
                    i = this.f27050i.m42533f();
                }
                this.f27054m.m42818a(i);
                if (!str.equals(f)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("$anon_distinct_id", f);
                        m42722a("$identify", jSONObject);
                    } catch (JSONException unused) {
                        C8435f.m42385e(f27040v, "Could not track $identify event");
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m42712b(String str) {
        if (!m42676l()) {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (this.f27056o) {
                this.f27056o.put(str, Long.valueOf(currentTimeMillis));
                this.f27050i.m42548a(str, Long.valueOf(currentTimeMillis));
            }
        }
    }

    /* renamed from: c */
    public double m42702c(String str) {
        Long l;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f27056o) {
            l = this.f27056o.get(str);
        }
        if (l == null) {
            return 0.0d;
        }
        return (currentTimeMillis - l.longValue()) / 1000;
    }

    /* renamed from: a */
    public void m42724a(String str, Map<String, Object> map) {
        if (!m42676l()) {
            if (map == null) {
                m42722a(str, (JSONObject) null);
                return;
            }
            try {
                m42722a(str, new JSONObject(map));
            } catch (NullPointerException unused) {
                C8435f.m42387d(f27040v, "Can't have null keys in the properties of trackMap!");
            }
        }
    }

    /* renamed from: a */
    public void m42723a(String str, Map<String, Object> map, Map<String, Object> map2) {
        if (!m42676l()) {
            if (map2 == null) {
                m42724a(str, map);
            } else if (map == null) {
                m42724a(str, map2);
            } else {
                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                    if (entry.getValue() != null) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
                m42724a(str, map);
            }
        }
    }

    /* renamed from: a */
    public void m42722a(String str, JSONObject jSONObject) {
        if (!m42676l()) {
            m42721a(str, jSONObject, false);
        }
    }

    /* renamed from: d */
    public void m42697d(String str) {
        if (!m42676l()) {
            m42722a(str, (JSONObject) null);
        }
    }

    /* renamed from: a */
    public void m42755a() {
        if (!m42676l()) {
            this.f27044c.m42880a(new C8341a.C8343b(this.f27046e));
        }
    }

    /* renamed from: b */
    public JSONObject m42716b() {
        JSONObject jSONObject = new JSONObject();
        this.f27050i.m42547a(jSONObject);
        return jSONObject;
    }

    /* renamed from: c */
    public String m42705c() {
        return this.f27050i.m42533f();
    }

    /* renamed from: d */
    protected String m42699d() {
        return this.f27050i.m42537d();
    }

    /* renamed from: e */
    protected String m42694e() {
        return this.f27050i.m42531g();
    }

    /* renamed from: a */
    public void m42718a(Map<String, Object> map) {
        if (!m42676l()) {
            if (map == null) {
                C8435f.m42385e(f27040v, "registerSuperPropertiesMap does not accept null properties");
                return;
            }
            try {
                m42717a(new JSONObject(map));
            } catch (NullPointerException unused) {
                C8435f.m42387d(f27040v, "Can't have null keys in the properties of registerSuperPropertiesMap");
            }
        }
    }

    /* renamed from: a */
    public void m42717a(JSONObject jSONObject) {
        if (!m42676l()) {
            this.f27050i.m42542b(jSONObject);
        }
    }

    /* renamed from: e */
    public void m42692e(String str) {
        if (!m42676l()) {
            this.f27050i.m42549a(str);
        }
    }

    /* renamed from: b */
    public void m42707b(Map<String, Object> map) {
        if (!m42676l()) {
            if (map == null) {
                C8435f.m42385e(f27040v, "registerSuperPropertiesOnceMap does not accept null properties");
                return;
            }
            try {
                m42706b(new JSONObject(map));
            } catch (NullPointerException unused) {
                C8435f.m42387d(f27040v, "Can't have null keys in the properties of registerSuperPropertiesOnce!");
            }
        }
    }

    /* renamed from: b */
    public void m42706b(JSONObject jSONObject) {
        if (!m42676l()) {
            this.f27050i.m42538c(jSONObject);
        }
    }

    /* renamed from: f */
    public void m42690f() {
        this.f27050i.m42556a();
    }

    /* renamed from: a */
    public void m42739a(AbstractC8405u uVar) {
        if (!m42676l()) {
            this.f27050i.m42551a(uVar);
        }
    }

    /* renamed from: a */
    public void m42727a(String str, Object obj) {
        if (!m42676l()) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(obj);
            m42725a(str, (List<Object>) arrayList);
        }
    }

    /* renamed from: a */
    public void m42725a(String str, List<Object> list) {
        if (!m42676l()) {
            JSONArray jSONArray = new JSONArray();
            for (Object obj : list) {
                if (obj == null) {
                    C8435f.m42387d(f27040v, "groupID must be non-null");
                } else {
                    jSONArray.put(obj);
                }
            }
            try {
                m42717a(new JSONObject().put(str, jSONArray));
                this.f27047f.mo42641a(str, (Object) jSONArray);
            } catch (JSONException unused) {
                C8435f.m42387d(f27040v, "groupKey must be non-null");
            }
        }
    }

    /* renamed from: b */
    public void m42711b(final String str, final Object obj) {
        if (!m42676l()) {
            m42739a(new AbstractC8405u() { // from class: com.mixpanel.android.mpmetrics.j.2
                @Override // com.mixpanel.android.mpmetrics.AbstractC8405u
                /* renamed from: a */
                public JSONObject mo42269a(JSONObject jSONObject) {
                    try {
                        jSONObject.accumulate(str, obj);
                    } catch (JSONException e) {
                        C8435f.m42384e(C8369j.f27040v, "Failed to add groups superProperty", e);
                    }
                    return jSONObject;
                }
            });
            this.f27047f.mo42640a(str, new JSONArray().put(obj));
        }
    }

    /* renamed from: c */
    public void m42701c(final String str, final Object obj) {
        if (!m42676l()) {
            m42739a(new AbstractC8405u() { // from class: com.mixpanel.android.mpmetrics.j.3
                @Override // com.mixpanel.android.mpmetrics.AbstractC8405u
                /* renamed from: a */
                public JSONObject mo42269a(JSONObject jSONObject) {
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        JSONArray jSONArray2 = new JSONArray();
                        if (jSONArray.length() <= 1) {
                            jSONObject.remove(str);
                            C8369j.this.f27047f.mo42634b(str);
                        } else {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                if (!jSONArray.get(i).equals(obj)) {
                                    jSONArray2.put(jSONArray.get(i));
                                }
                            }
                            jSONObject.put(str, jSONArray2);
                            C8369j.this.f27047f.mo42624d(str, obj);
                        }
                    } catch (JSONException unused) {
                        jSONObject.remove(str);
                        C8369j.this.f27047f.mo42634b(str);
                    }
                    return jSONObject;
                }
            });
        }
    }

    /* renamed from: g */
    public AbstractC8380e m42687g() {
        return this.f27047f;
    }

    /* renamed from: d */
    public AbstractC8376a m42696d(String str, Object obj) {
        String e = m42691e(str, obj);
        C8377b bVar = this.f27048g.get(e);
        if (bVar == null) {
            bVar = new C8377b(str, obj);
            this.f27048g.put(e, bVar);
        }
        if (bVar.f27070b.equals(str) && bVar.f27071c.equals(obj)) {
            return bVar;
        }
        C8435f.m42389c(f27040v, "groups map key collision " + e);
        C8377b bVar2 = new C8377b(str, obj);
        this.f27048g.put(e, bVar2);
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public String m42691e(String str, Object obj) {
        return str + '_' + obj;
    }

    /* renamed from: h */
    public void m42684h() {
        this.f27050i.m42525j();
        m42670q().m42878a(new C8341a.C8345d(this.f27046e));
        m42708b(m42705c(), false);
        this.f27053l.m42827a();
        this.f27049h.mo42318a(new JSONArray());
        this.f27049h.mo42317b();
        m42755a();
    }

    /* renamed from: i */
    public Map<String, String> m42682i() {
        return this.f27055n;
    }

    /* renamed from: j */
    public void m42680j() {
        m42670q().m42867b(new C8341a.C8345d(this.f27046e));
        if (m42687g().mo42630c()) {
            m42687g().mo42636b();
            m42687g().mo42649a();
        }
        this.f27050i.m42525j();
        synchronized (this.f27056o) {
            this.f27056o.clear();
            this.f27050i.m42523k();
        }
        this.f27050i.m42540c();
        this.f27050i.m42541b(true, this.f27046e);
    }

    /* renamed from: k */
    public void m42678k() {
        m42709b((String) null, (JSONObject) null);
    }

    /* renamed from: f */
    public void m42688f(String str) {
        m42709b(str, (JSONObject) null);
    }

    /* renamed from: b */
    public void m42709b(String str, JSONObject jSONObject) {
        this.f27050i.m42541b(false, this.f27046e);
        if (str != null) {
            m42738a(str);
        }
        m42722a("$opt_in", jSONObject);
    }

    /* renamed from: l */
    public boolean m42676l() {
        return this.f27050i.m42522k(this.f27046e);
    }

    @TargetApi(14)
    /* renamed from: m */
    void m42674m() {
        if (Build.VERSION.SDK_INT < 14) {
            return;
        }
        if (this.f27043b.getApplicationContext() instanceof Application) {
            this.f27057p = new C8387k(this, this.f27045d);
            ((Application) this.f27043b.getApplicationContext()).registerActivityLifecycleCallbacks(this.f27057p);
            return;
        }
        C8435f.m42389c(f27040v, "Context is not an Application, Mixpanel will not automatically show in-app notifications or A/B test experiments. We won't be able to automatically flush on an app background.");
    }

    /* renamed from: n */
    public boolean m42673n() {
        if (Build.VERSION.SDK_INT >= 14) {
            C8387k kVar = this.f27057p;
            if (kVar != null) {
                return kVar.m42615a();
            }
            return false;
        }
        C8435f.m42385e(f27040v, "Your build version is below 14. This method will always return false.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m42672o() {
        if (this.f27045d.m42781c()) {
            m42755a();
        }
        this.f27049h.mo42317b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m42671p() {
        this.f27058q.m42499a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42744a(AbstractC8378c cVar) {
        synchronized (f27036r) {
            for (Map<Context, C8369j> map : f27036r.values()) {
                for (C8369j jVar : map.values()) {
                    cVar.mo42597a(jVar);
                }
            }
        }
    }

    /* renamed from: q */
    C8341a m42670q() {
        return C8341a.m42882a(this.f27043b);
    }

    /* renamed from: r */
    C8360f m42669r() {
        return this.f27054m;
    }

    /* renamed from: a */
    C8395p m42745a(Context context, Future<SharedPreferences> future, String str) {
        C8402t.AbstractC8404b bVar = new C8402t.AbstractC8404b() { // from class: com.mixpanel.android.mpmetrics.j.4
            @Override // com.mixpanel.android.mpmetrics.C8402t.AbstractC8404b
            /* renamed from: a */
            public void mo42493a(SharedPreferences sharedPreferences) {
                String a = C8395p.m42553a(sharedPreferences);
                if (a != null) {
                    C8369j.this.m42685g(a);
                }
            }
        };
        Future<SharedPreferences> a = f27037s.m42495a(context, "com.mixpanel.android.mpmetrics.MixpanelAPI_" + str, bVar);
        return new C8395p(future, a, f27037s.m42495a(context, "com.mixpanel.android.mpmetrics.MixpanelAPI.TimeEvents_" + str, null), f27037s.m42495a(context, "com.mixpanel.android.mpmetrics.Mixpanel", null));
    }

    /* renamed from: a */
    C8360f m42728a(String str, C8360f.AbstractC8361a aVar, AbstractC8465i iVar) {
        return new C8360f(this.f27043b, str, aVar, iVar, this.f27050i.m42515o());
    }

    /* renamed from: s */
    AbstractC8386i m42668s() {
        if (Build.VERSION.SDK_INT >= 16) {
            return new RunnableC8384g();
        }
        C8435f.m42389c(f27040v, "Notifications are not supported on this Android OS Version");
        return new C8385h();
    }

    /* renamed from: c */
    AbstractC8465i m42704c(Context context, String str) {
        if (Build.VERSION.SDK_INT < 16) {
            C8435f.m42389c(f27040v, "SDK version is lower than 16. Web Configuration, A/B Testing, and Dynamic Tweaks are disabled.");
            return new C8379d(f27038t);
        } else if (!this.f27045d.m42773i() && !Arrays.asList(this.f27045d.m42772j()).contains(str)) {
            return new C8466j(this.f27043b, this.f27046e, this, f27038t);
        } else {
            C8435f.m42389c(f27040v, "DisableViewCrawler is set to true. Web Configuration, A/B Testing, and Dynamic Tweaks are disabled.");
            return new C8379d(f27038t);
        }
    }

    /* renamed from: t */
    AbstractC8463g m42667t() {
        AbstractC8465i iVar = this.f27049h;
        if (iVar instanceof C8466j) {
            return (AbstractC8463g) iVar;
        }
        return null;
    }

    /* renamed from: u */
    boolean m42666u() {
        return !this.f27045d.m42774h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.mpmetrics.j$f */
    /* loaded from: classes3.dex */
    public class C8381f implements AbstractC8380e {
        private C8381f() {
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42618a(String str) {
            if (!C8369j.this.m42676l()) {
                if (str == null) {
                    C8435f.m42385e(C8369j.f27040v, "Can't identify with null distinct_id.");
                    return;
                }
                synchronized (C8369j.this.f27050i) {
                    C8369j.this.f27050i.m42536d(str);
                    C8369j.this.f27054m.m42818a(str);
                }
                C8369j.this.m42685g(str);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42638a(Map<String, Object> map) {
            if (!C8369j.this.m42676l()) {
                if (map == null) {
                    C8435f.m42385e(C8369j.f27040v, "setMap does not accept null properties");
                    return;
                }
                try {
                    mo42637a(new JSONObject(map));
                } catch (NullPointerException unused) {
                    C8435f.m42387d(C8369j.f27040v, "Can't have null keys in the properties of setMap!");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42637a(JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject2 = new JSONObject(C8369j.this.f27055n);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject2.put(next, jSONObject.get(next));
                    }
                    C8369j.this.m42700c(m42621e("$set", jSONObject2));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception setting people properties", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42641a(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    mo42637a(new JSONObject().put(str, obj));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "set", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: b */
        public void mo42632b(Map<String, Object> map) {
            if (!C8369j.this.m42676l()) {
                if (map == null) {
                    C8435f.m42385e(C8369j.f27040v, "setOnceMap does not accept null properties");
                    return;
                }
                try {
                    mo42631b(new JSONObject(map));
                } catch (NullPointerException unused) {
                    C8435f.m42387d(C8369j.f27040v, "Can't have null keys in the properties setOnceMap!");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: b */
        public void mo42631b(JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                try {
                    C8369j.this.m42700c(m42621e("$set_once", jSONObject));
                } catch (JSONException unused) {
                    C8435f.m42385e(C8369j.f27040v, "Exception setting people properties");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: b */
        public void mo42633b(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    mo42631b(new JSONObject().put(str, obj));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "set", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: c */
        public void mo42627c(Map<String, ? extends Number> map) {
            if (!C8369j.this.m42676l()) {
                try {
                    C8369j.this.m42700c(m42621e("$add", new JSONObject(map)));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception incrementing properties", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42639a(String str, JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(str, jSONObject);
                    C8369j.this.m42700c(m42621e("$merge", jSONObject2));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception merging a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42643a(String str, double d) {
            if (!C8369j.this.m42676l()) {
                HashMap hashMap = new HashMap();
                hashMap.put(str, Double.valueOf(d));
                mo42627c(hashMap);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: c */
        public void mo42628c(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, obj);
                    C8369j.this.m42700c(m42621e("$append", jSONObject));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception appending a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42640a(String str, JSONArray jSONArray) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, jSONArray);
                    C8369j.this.m42700c(m42621e("$union", jSONObject));
                } catch (JSONException unused) {
                    C8435f.m42385e(C8369j.f27040v, "Exception unioning a property");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: d */
        public void mo42624d(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, obj);
                    C8369j.this.m42700c(m42621e("$remove", jSONObject));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception appending a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: b */
        public void mo42634b(String str) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(str);
                    C8369j.this.m42700c(m42621e("$unset", jSONArray));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception unsetting a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: h */
        public InAppNotification mo42619h() {
            return C8369j.this.f27054m.m42816a(C8369j.this.f27045d.m42771k());
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42645a(InAppNotification inAppNotification) {
            if (inAppNotification != null) {
                C8369j.this.f27050i.m42550a(Integer.valueOf(inAppNotification.m43040c()));
                if (!C8369j.this.m42676l()) {
                    mo42642a("$campaign_delivery", inAppNotification, null);
                    AbstractC8380e e = C8369j.this.m42687g().mo42622e(mo42617f());
                    if (e != null) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C8369j.f27042x, Locale.US);
                        JSONObject b = inAppNotification.m43041b();
                        try {
                            b.put("$time", simpleDateFormat.format(new Date()));
                        } catch (JSONException e2) {
                            C8435f.m42384e(C8369j.f27040v, "Exception trying to track an in-app notification seen", e2);
                        }
                        e.mo42628c("$campaigns", Integer.valueOf(inAppNotification.m43040c()));
                        e.mo42628c("$notifications", b);
                        return;
                    }
                    C8435f.m42385e(C8369j.f27040v, "No identity found. Make sure to call getPeople().identify() before showing in-app notifications.");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42646a(Activity activity) {
            if (Build.VERSION.SDK_INT >= 16) {
                m42635b((InAppNotification) null, activity);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42647a(int i, Activity activity) {
            mo42644a(C8369j.this.f27054m.m42821a(i, C8369j.this.f27045d.m42771k()), activity);
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42644a(InAppNotification inAppNotification, Activity activity) {
            if (inAppNotification != null) {
                m42635b(inAppNotification, activity);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42642a(String str, InAppNotification inAppNotification, JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                JSONObject b = inAppNotification.m43041b();
                if (jSONObject != null) {
                    try {
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            b.put(next, jSONObject.get(next));
                        }
                    } catch (JSONException e) {
                        C8435f.m42384e(C8369j.f27040v, "Exception merging provided properties with notification properties", e);
                    }
                }
                C8369j.this.m42722a(str, b);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: g */
        public void mo42620g() {
            C8369j.this.f27049h.mo42312c(C8369j.this.f27054m.m42814c());
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42648a(double d, JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                Date date = new Date();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C8369j.f27042x, Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("$amount", d);
                    jSONObject2.put("$time", simpleDateFormat.format(date));
                    if (jSONObject != null) {
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            jSONObject2.put(next, jSONObject.get(next));
                        }
                    }
                    mo42628c("$transactions", jSONObject2);
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception creating new charge", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: a */
        public void mo42649a() {
            mo42634b("$transactions");
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: b */
        public void mo42636b() {
            try {
                C8369j.this.m42700c(m42621e("$delete", JSONObject.NULL));
            } catch (JSONException unused) {
                C8435f.m42385e(C8369j.f27040v, "Exception deleting a user");
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: d */
        public String mo42626d() {
            return C8369j.this.f27050i.m42519m();
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: c */
        public void mo42629c(String str) {
            synchronized (C8369j.this.f27050i) {
                C8435f.m42391b(C8369j.f27040v, "Setting push token on people profile: " + str);
                C8369j.this.f27050i.m42534e(str);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str);
                mo42640a("$android_devices", jSONArray);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: e */
        public void mo42623e() {
            C8369j.this.f27050i.m42521l();
            mo42641a("$android_devices", (Object) new JSONArray());
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: d */
        public void mo42625d(String str) {
            if (str != null) {
                if (str.equals(C8369j.this.f27050i.m42519m())) {
                    C8369j.this.f27050i.m42521l();
                }
                mo42624d("$android_devices", str);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: f */
        public String mo42617f() {
            return C8369j.this.f27050i.m42527i();
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: e */
        public AbstractC8380e mo42622e(final String str) {
            if (str == null) {
                return null;
            }
            return new C8381f() { // from class: com.mixpanel.android.mpmetrics.j.f.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.mixpanel.android.mpmetrics.C8369j.C8381f, com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
                /* renamed from: f */
                public String mo42617f() {
                    return str;
                }

                @Override // com.mixpanel.android.mpmetrics.C8369j.C8381f, com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
                /* renamed from: a */
                public void mo42618a(String str2) {
                    throw new RuntimeException("This MixpanelPeople object has a fixed, constant distinctId");
                }
            };
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        public void addOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar) {
            C8369j.this.f27051j.addOnMixpanelUpdatesReceivedListener(oVar);
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        public void removeOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar) {
            C8369j.this.f27051j.removeOnMixpanelUpdatesReceivedListener(oVar);
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        public void addOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar) {
            if (nVar != null) {
                C8369j.this.f27049h.addOnMixpanelTweaksUpdatedListener(nVar);
                return;
            }
            throw new NullPointerException("Listener cannot be null");
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        public void removeOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar) {
            C8369j.this.f27049h.removeOnMixpanelTweaksUpdatedListener(nVar);
        }

        /* renamed from: e */
        private JSONObject m42621e(String str, Object obj) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            String f = mo42617f();
            String d = C8369j.this.m42699d();
            jSONObject.put(str, obj);
            jSONObject.put("$token", C8369j.this.f27046e);
            jSONObject.put("$time", System.currentTimeMillis());
            jSONObject.put("$had_persisted_distinct_id", C8369j.this.f27050i.m42535e());
            if (d != null) {
                jSONObject.put("$device_id", d);
            }
            if (f != null) {
                jSONObject.put("$distinct_id", f);
                jSONObject.put("$user_id", f);
            }
            jSONObject.put("$mp_metadata", C8369j.this.f27058q.m42496c());
            return jSONObject;
        }

        /* renamed from: b */
        private void m42635b(final InAppNotification inAppNotification, final Activity activity) {
            if (Build.VERSION.SDK_INT < 16) {
                C8435f.m42394a(C8369j.f27040v, "Will not show notifications, os version is too low.");
            } else {
                activity.runOnUiThread(new Runnable() { // from class: com.mixpanel.android.mpmetrics.j.f.2
                    @Override // java.lang.Runnable
                    @TargetApi(16)
                    public void run() {
                        ReentrantLock a = UpdateDisplayState.m42905a();
                        a.lock();
                        try {
                            if (UpdateDisplayState.m42902b()) {
                                C8435f.m42394a(C8369j.f27040v, "DisplayState is locked, will not show notifications.");
                                return;
                            }
                            InAppNotification inAppNotification2 = inAppNotification;
                            if (inAppNotification2 == null) {
                                inAppNotification2 = C8381f.this.mo42619h();
                            }
                            if (inAppNotification2 == null) {
                                C8435f.m42394a(C8369j.f27040v, "No notification available, will not show.");
                                return;
                            }
                            InAppNotification.Type e = inAppNotification2.mo42914e();
                            if (e != InAppNotification.Type.TAKEOVER || C8357d.m42829b(activity.getApplicationContext())) {
                                int a2 = UpdateDisplayState.m42903a(new UpdateDisplayState.DisplayState.InAppNotificationState(inAppNotification2, C8428a.m42412a(activity)), C8381f.this.mo42617f(), C8369j.this.f27046e);
                                if (a2 <= 0) {
                                    C8435f.m42385e(C8369j.f27040v, "DisplayState Lock in inconsistent state! Please report this issue to Mixpanel");
                                    return;
                                }
                                int i = C83756.f27068a[e.ordinal()];
                                if (i == 1) {
                                    UpdateDisplayState b = UpdateDisplayState.m42901b(a2);
                                    if (b == null) {
                                        C8435f.m42394a(C8369j.f27040v, "Notification's display proposal was already consumed, no notification will be shown.");
                                        return;
                                    }
                                    InAppFragment inAppFragment = new InAppFragment();
                                    inAppFragment.m43052a(C8369j.this, a2, (UpdateDisplayState.DisplayState.InAppNotificationState) b.m42900c());
                                    inAppFragment.setRetainInstance(true);
                                    C8435f.m42394a(C8369j.f27040v, "Attempting to show mini notification.");
                                    FragmentTransaction beginTransaction = activity.getFragmentManager().beginTransaction();
                                    beginTransaction.setCustomAnimations(0, C8279R.animator.com_mixpanel_android_slide_down);
                                    beginTransaction.add(16908290, inAppFragment);
                                    try {
                                        beginTransaction.commit();
                                    } catch (IllegalStateException unused) {
                                        C8435f.m42394a(C8369j.f27040v, "Unable to show notification.");
                                        C8369j.this.f27054m.m42820a(inAppNotification2);
                                    }
                                } else if (i != 2) {
                                    C8435f.m42385e(C8369j.f27040v, "Unrecognized notification type " + e + " can't be shown");
                                } else {
                                    C8435f.m42394a(C8369j.f27040v, "Sending intent for takeover notification.");
                                    Intent intent = new Intent(activity.getApplicationContext(), TakeoverInAppActivity.class);
                                    intent.addFlags(C16398a.f51297ad);
                                    intent.addFlags(131072);
                                    intent.putExtra(TakeoverInAppActivity.f27214a, a2);
                                    activity.startActivity(intent);
                                }
                                if (!C8369j.this.f27045d.m42771k()) {
                                    C8381f.this.mo42645a(inAppNotification2);
                                }
                                return;
                            }
                            C8435f.m42394a(C8369j.f27040v, "Application is not configured to show takeover notifications, none will be shown.");
                        } finally {
                            a.unlock();
                        }
                    }
                });
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8380e
        /* renamed from: c */
        public boolean mo42630c() {
            return mo42617f() != null;
        }
    }

    /* renamed from: com.mixpanel.android.mpmetrics.j$6 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C83756 {

        /* renamed from: a */
        static final /* synthetic */ int[] f27068a = new int[InAppNotification.Type.values().length];

        static {
            try {
                f27068a[InAppNotification.Type.MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27068a[InAppNotification.Type.TAKEOVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.mpmetrics.j$h */
    /* loaded from: classes3.dex */
    public class C8385h implements AbstractC8386i {
        @Override // com.mixpanel.android.mpmetrics.C8360f.AbstractC8361a
        /* renamed from: a */
        public void mo42616a() {
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8386i
        public void addOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar) {
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8386i
        public void removeOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar) {
        }

        private C8385h() {
        }
    }

    /* renamed from: com.mixpanel.android.mpmetrics.j$b */
    /* loaded from: classes3.dex */
    private class C8377b implements AbstractC8376a {

        /* renamed from: b */
        private String f27070b;

        /* renamed from: c */
        private Object f27071c;

        public C8377b(String str, Object obj) {
            this.f27070b = str;
            this.f27071c = obj;
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: a */
        public void mo42657a(Map<String, Object> map) {
            if (!C8369j.this.m42676l()) {
                if (map == null) {
                    C8435f.m42385e(C8369j.f27040v, "setMap does not accept null properties");
                } else {
                    mo42656a(new JSONObject(map));
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: a */
        public void mo42656a(JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject2.put(next, jSONObject.get(next));
                    }
                    C8369j.this.m42695d(m42650d("$set", jSONObject2));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception setting group properties", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: a */
        public void mo42659a(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    mo42656a(new JSONObject().put(str, obj));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "set", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: b */
        public void mo42653b(Map<String, Object> map) {
            if (!C8369j.this.m42676l()) {
                if (map == null) {
                    C8435f.m42385e(C8369j.f27040v, "setOnceMap does not accept null properties");
                    return;
                }
                try {
                    mo42652b(new JSONObject(map));
                } catch (NullPointerException unused) {
                    C8435f.m42387d(C8369j.f27040v, "Can't have null keys in the properties for setOnceMap!");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: b */
        public void mo42652b(JSONObject jSONObject) {
            if (!C8369j.this.m42676l()) {
                try {
                    C8369j.this.m42695d(m42650d("$set_once", jSONObject));
                } catch (JSONException unused) {
                    C8435f.m42385e(C8369j.f27040v, "Exception setting group properties");
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: b */
        public void mo42654b(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    mo42652b(new JSONObject().put(str, obj));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Property name cannot be null", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: a */
        public void mo42658a(String str, JSONArray jSONArray) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, jSONArray);
                    C8369j.this.m42695d(m42650d("$union", jSONObject));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception unioning a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: c */
        public void mo42651c(String str, Object obj) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, obj);
                    C8369j.this.m42695d(m42650d("$remove", jSONObject));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception removing a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: a */
        public void mo42660a(String str) {
            if (!C8369j.this.m42676l()) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(str);
                    C8369j.this.m42695d(m42650d("$unset", jSONArray));
                } catch (JSONException e) {
                    C8435f.m42384e(C8369j.f27040v, "Exception unsetting a property", e);
                }
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8376a
        /* renamed from: a */
        public void mo42662a() {
            try {
                C8369j.this.m42695d(m42650d("$delete", JSONObject.NULL));
                C8369j.this.f27048g.remove(C8369j.this.m42691e(this.f27070b, this.f27071c));
            } catch (JSONException e) {
                C8435f.m42384e(C8369j.f27040v, "Exception deleting a group", e);
            }
        }

        /* renamed from: d */
        private JSONObject m42650d(String str, Object obj) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put("$token", C8369j.this.f27046e);
            jSONObject.put("$time", System.currentTimeMillis());
            jSONObject.put("$group_key", this.f27070b);
            jSONObject.put("$group_id", this.f27071c);
            jSONObject.put("$mp_metadata", C8369j.this.f27058q.m42496c());
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mixpanel.android.mpmetrics.j$g */
    /* loaded from: classes3.dex */
    public class RunnableC8384g implements AbstractC8386i, Runnable {

        /* renamed from: b */
        private final Set<AbstractC8394o> f27081b;

        /* renamed from: c */
        private final Executor f27082c;

        private RunnableC8384g() {
            this.f27081b = Collections.newSetFromMap(new ConcurrentHashMap());
            this.f27082c = Executors.newSingleThreadExecutor();
        }

        @Override // com.mixpanel.android.mpmetrics.C8360f.AbstractC8361a
        /* renamed from: a */
        public void mo42616a() {
            this.f27082c.execute(this);
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8386i
        public void addOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar) {
            this.f27081b.add(oVar);
            if (C8369j.this.f27054m.m42812e()) {
                mo42616a();
            }
        }

        @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8386i
        public void removeOnMixpanelUpdatesReceivedListener(AbstractC8394o oVar) {
            this.f27081b.remove(oVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            for (AbstractC8394o oVar : this.f27081b) {
                oVar.m42557a();
            }
            C8369j.this.f27053l.m42825a(C8369j.this.f27054m.m42813d());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.j$d */
    /* loaded from: classes3.dex */
    public class C8379d implements AbstractC8465i {

        /* renamed from: b */
        private final C8409y f27073b;

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        /* renamed from: a */
        public void mo42321a() {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        /* renamed from: a */
        public void mo42318a(JSONArray jSONArray) {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        public void addOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar) {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        /* renamed from: b */
        public void mo42317b() {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        /* renamed from: b */
        public void mo42315b(JSONArray jSONArray) {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        /* renamed from: c */
        public void mo42312c(JSONArray jSONArray) {
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        public void removeOnMixpanelTweaksUpdatedListener(AbstractC8393n nVar) {
        }

        public C8379d(C8409y yVar) {
            this.f27073b = yVar;
        }

        @Override // com.mixpanel.android.viewcrawler.AbstractC8465i
        /* renamed from: c */
        public C8409y mo42314c() {
            return this.f27073b;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public void m42665v() {
        if (!m42676l()) {
            this.f27044c.m42880a(new C8341a.C8343b(this.f27046e, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m42721a(String str, JSONObject jSONObject, boolean z) {
        Long l;
        if (m42676l()) {
            return;
        }
        if (!z || this.f27054m.m42809h()) {
            synchronized (this.f27056o) {
                l = this.f27056o.get(str);
                this.f27056o.remove(str);
                this.f27050i.m42532f(str);
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, String> entry : this.f27050i.m42544b().entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                this.f27050i.m42547a(jSONObject2);
                double currentTimeMillis = System.currentTimeMillis();
                Double.isNaN(currentTimeMillis);
                double d = currentTimeMillis / 1000.0d;
                long j = (long) d;
                String c = m42705c();
                String d2 = m42699d();
                String e = m42694e();
                jSONObject2.put(AopConstants.TIME_KEY, j);
                jSONObject2.put("distinct_id", c);
                jSONObject2.put("$had_persisted_distinct_id", this.f27050i.m42535e());
                if (d2 != null) {
                    jSONObject2.put("$device_id", d2);
                }
                if (e != null) {
                    jSONObject2.put("$user_id", e);
                }
                if (l != null) {
                    double longValue = l.longValue();
                    Double.isNaN(longValue);
                    jSONObject2.put("$duration", d - (longValue / 1000.0d));
                }
                if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!jSONObject.isNull(next)) {
                            jSONObject2.put(next, jSONObject.get(next));
                        }
                    }
                }
                C8341a.C8342a aVar = new C8341a.C8342a(str, jSONObject2, this.f27046e, z, this.f27058q.m42497b());
                this.f27044c.m42881a(aVar);
                if (this.f27057p.m42611b() != null) {
                    m42687g().mo42644a(this.f27054m.m42819a(aVar, this.f27045d.m42771k()), this.f27057p.m42611b());
                }
                if (this.f27052k != null) {
                    this.f27052k.mo42319a(str);
                }
            } catch (JSONException e2) {
                C8435f.m42384e(f27040v, "Exception tracking event " + str, e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m42700c(JSONObject jSONObject) {
        if (!m42676l()) {
            this.f27044c.m42877a(new C8341a.C8347f(jSONObject, this.f27046e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m42695d(JSONObject jSONObject) {
        if (!m42676l()) {
            if (!jSONObject.has("$group_key") || !jSONObject.has("$group_id")) {
                C8435f.m42385e(f27040v, "Attempt to update group without key and value--this should not happen.");
            } else {
                this.f27044c.m42879a(new C8341a.C8344c(jSONObject, this.f27046e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m42685g(String str) {
        this.f27044c.m42876a(new C8341a.C8348g(str, this.f27046e));
    }

    /* renamed from: a */
    private static void m42751a(Context context, C8369j jVar) {
        try {
            Class<?> cls = Class.forName("android.support.v4.content.LocalBroadcastManager");
            cls.getMethod("registerReceiver", BroadcastReceiver.class, IntentFilter.class).invoke(cls.getMethod("getInstance", Context.class).invoke(null, context), new BroadcastReceiver() { // from class: com.mixpanel.android.mpmetrics.j.5
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    JSONObject jSONObject = new JSONObject();
                    Bundle bundleExtra = intent.getBundleExtra("event_args");
                    if (bundleExtra != null) {
                        for (String str : bundleExtra.keySet()) {
                            try {
                                jSONObject.put(str, bundleExtra.get(str));
                            } catch (JSONException e) {
                                C8435f.m42384e(C8369j.f27041w, "failed to add key \"" + str + "\" to properties for tracking bolts event", e);
                            }
                        }
                    }
                    C8369j jVar2 = C8369j.this;
                    jVar2.m42722a("$" + intent.getStringExtra("event_name"), jSONObject);
                }
            }, new IntentFilter("com.parse.bolts.measurement_event"));
        } catch (ClassNotFoundException e) {
            C8435f.m42391b(f27041w, "To enable App Links tracking android.support.v4 must be installed: " + e.getMessage());
        } catch (IllegalAccessException e2) {
            C8435f.m42391b(f27041w, "App Links tracking will not be enabled due to this exception: " + e2.getMessage());
        } catch (NoSuchMethodException e3) {
            C8435f.m42391b(f27041w, "To enable App Links tracking android.support.v4 must be installed: " + e3.getMessage());
        } catch (InvocationTargetException e4) {
            C8435f.m42390b(f27041w, "Failed to invoke LocalBroadcastManager.registerReceiver() -- App Links tracking will not be enabled due to this exception", e4);
        }
    }

    /* renamed from: a */
    private static void m42754a(Context context) {
        if (context instanceof Activity) {
            try {
                Class.forName("bolts.AppLinks").getMethod("getTargetUrlFromInboundIntent", Context.class, Intent.class).invoke(null, context, ((Activity) context).getIntent());
            } catch (ClassNotFoundException e) {
                C8435f.m42391b(f27041w, "Please install the Bolts library >= 1.1.2 to track App Links: " + e.getMessage());
            } catch (IllegalAccessException e2) {
                C8435f.m42391b(f27041w, "Unable to detect inbound App Links: " + e2.getMessage());
            } catch (NoSuchMethodException e3) {
                C8435f.m42391b(f27041w, "Please install the Bolts library >= 1.1.2 to track App Links: " + e3.getMessage());
            } catch (InvocationTargetException e4) {
                C8435f.m42390b(f27041w, "Failed to invoke bolts.AppLinks.getTargetUrlFromInboundIntent() -- Unable to detect inbound App Links", e4);
            }
        } else {
            C8435f.m42391b(f27041w, "Context is not an instance of Activity. To detect inbound App Links, pass an instance of an Activity to getInstance.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public Context m42664w() {
        return this.f27043b;
    }
}
