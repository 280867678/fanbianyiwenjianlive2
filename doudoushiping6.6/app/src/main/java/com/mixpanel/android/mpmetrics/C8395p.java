package com.mixpanel.android.mpmetrics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.mixpanel.android.util.C8435f;
import com.sensorsdata.analytics.android.sdk.data.PersistentLoader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"CommitPrefEdits"})
/* renamed from: com.mixpanel.android.mpmetrics.p */
/* loaded from: classes3.dex */
public class C8395p {

    /* renamed from: p */
    private static Integer f27116p = null;

    /* renamed from: q */
    private static Boolean f27117q = null;

    /* renamed from: r */
    private static boolean f27118r = true;

    /* renamed from: s */
    private static final Object f27119s = new Object();

    /* renamed from: t */
    private static final String f27120t = ",";

    /* renamed from: u */
    private static final String f27121u = "MixpanelAPI.PIdentity";

    /* renamed from: a */
    private final Future<SharedPreferences> f27122a;

    /* renamed from: b */
    private final Future<SharedPreferences> f27123b;

    /* renamed from: c */
    private final Future<SharedPreferences> f27124c;

    /* renamed from: d */
    private final Future<SharedPreferences> f27125d;

    /* renamed from: j */
    private String f27131j;

    /* renamed from: k */
    private boolean f27132k;

    /* renamed from: l */
    private String f27133l;

    /* renamed from: m */
    private String f27134m;

    /* renamed from: n */
    private boolean f27135n;

    /* renamed from: o */
    private Boolean f27136o;

    /* renamed from: g */
    private Object f27128g = new Object();

    /* renamed from: f */
    private JSONObject f27127f = null;

    /* renamed from: h */
    private Map<String, String> f27129h = null;

    /* renamed from: i */
    private boolean f27130i = false;

    /* renamed from: e */
    private final SharedPreferences.OnSharedPreferenceChangeListener f27126e = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.mixpanel.android.mpmetrics.p.1
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            synchronized (C8395p.f27119s) {
                C8395p.this.m42510s();
                boolean unused = C8395p.f27118r = false;
            }
        }
    };

    /* renamed from: a */
    public static String m42553a(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("people_distinct_id", null);
    }

    /* renamed from: a */
    public static void m42555a(Context context, String str, Map<String, String> map) {
        synchronized (f27119s) {
            SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
            edit.clear();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                edit.putString(entry.getKey(), entry.getValue());
            }
            m42554a(edit);
            f27118r = true;
        }
    }

    public C8395p(Future<SharedPreferences> future, Future<SharedPreferences> future2, Future<SharedPreferences> future3, Future<SharedPreferences> future4) {
        this.f27123b = future;
        this.f27122a = future2;
        this.f27124c = future3;
        this.f27125d = future4;
    }

    /* renamed from: a */
    public void m42547a(JSONObject jSONObject) {
        synchronized (this.f27128g) {
            JSONObject q = m42512q();
            Iterator<String> keys = q.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    jSONObject.put(next, q.get(next));
                } catch (JSONException e) {
                    C8435f.m42384e(f27121u, "Object read from one JSON Object cannot be written to another", e);
                }
            }
        }
    }

    /* renamed from: a */
    public void m42551a(AbstractC8405u uVar) {
        synchronized (this.f27128g) {
            JSONObject q = m42512q();
            JSONObject jSONObject = new JSONObject();
            try {
                Iterator<String> keys = q.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, q.get(next));
                }
                JSONObject a = uVar.mo42269a(jSONObject);
                if (a == null) {
                    C8435f.m42387d(f27121u, "An update to Mixpanel's super properties returned null, and will have no effect.");
                    return;
                }
                this.f27127f = a;
                m42509t();
            } catch (JSONException e) {
                C8435f.m42384e(f27121u, "Can't copy from one JSONObject to another", e);
            }
        }
    }

    /* renamed from: b */
    public void m42542b(JSONObject jSONObject) {
        synchronized (this.f27128g) {
            JSONObject q = m42512q();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    q.put(next, jSONObject.get(next));
                } catch (JSONException e) {
                    C8435f.m42384e(f27121u, "Exception registering super property.", e);
                }
            }
            m42509t();
        }
    }

    /* renamed from: a */
    public void m42549a(String str) {
        synchronized (this.f27128g) {
            m42512q().remove(str);
            m42509t();
        }
    }

    /* renamed from: c */
    public void m42538c(JSONObject jSONObject) {
        synchronized (this.f27128g) {
            JSONObject q = m42512q();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!q.has(next)) {
                    try {
                        q.put(next, jSONObject.get(next));
                    } catch (JSONException e) {
                        C8435f.m42384e(f27121u, "Exception registering super property.", e);
                    }
                }
            }
            m42509t();
        }
    }

    /* renamed from: a */
    public void m42556a() {
        synchronized (this.f27128g) {
            this.f27127f = new JSONObject();
            m42509t();
        }
    }

    /* renamed from: b */
    public Map<String, String> m42544b() {
        synchronized (f27119s) {
            if (f27118r || this.f27129h == null) {
                m42510s();
                f27118r = false;
            }
        }
        return this.f27129h;
    }

    /* renamed from: c */
    public void m42540c() {
        synchronized (f27119s) {
            try {
                try {
                    SharedPreferences.Editor edit = this.f27123b.get().edit();
                    edit.clear();
                    m42554a(edit);
                } catch (ExecutionException e) {
                    C8435f.m42384e(f27121u, "Cannot load referrer properties from shared preferences.", e.getCause());
                }
            } catch (InterruptedException e2) {
                C8435f.m42384e(f27121u, "Cannot load referrer properties from shared preferences.", e2);
            }
        }
    }

    /* renamed from: d */
    public synchronized String m42537d() {
        if (!this.f27130i) {
            m42508u();
        }
        return this.f27134m;
    }

    /* renamed from: e */
    public synchronized boolean m42535e() {
        if (!this.f27130i) {
            m42508u();
        }
        return this.f27135n;
    }

    /* renamed from: f */
    public synchronized String m42533f() {
        if (!this.f27130i) {
            m42508u();
        }
        return this.f27131j;
    }

    /* renamed from: g */
    public synchronized String m42531g() {
        if (!this.f27130i) {
            m42508u();
        }
        if (!this.f27132k) {
            return null;
        }
        return this.f27131j;
    }

    /* renamed from: b */
    public synchronized void m42543b(String str) {
        if (!this.f27130i) {
            m42508u();
        }
        if (this.f27134m == null) {
            this.f27134m = str;
            this.f27135n = true;
            m42507v();
        }
    }

    /* renamed from: c */
    public synchronized void m42539c(String str) {
        if (!this.f27130i) {
            m42508u();
        }
        this.f27131j = str;
        m42507v();
    }

    /* renamed from: h */
    public synchronized void m42529h() {
        if (!this.f27130i) {
            m42508u();
        }
        this.f27132k = true;
        m42507v();
    }

    /* renamed from: i */
    public synchronized String m42527i() {
        if (!this.f27130i) {
            m42508u();
        }
        return this.f27133l;
    }

    /* renamed from: d */
    public synchronized void m42536d(String str) {
        if (!this.f27130i) {
            m42508u();
        }
        this.f27133l = str;
        m42507v();
    }

    /* renamed from: j */
    public synchronized void m42525j() {
        try {
            SharedPreferences.Editor edit = this.f27122a.get().edit();
            edit.clear();
            m42554a(edit);
            m42511r();
            m42508u();
        } catch (InterruptedException e) {
            throw new RuntimeException(e.getCause());
        } catch (ExecutionException e2) {
            throw new RuntimeException(e2.getCause());
        }
    }

    /* renamed from: k */
    public void m42523k() {
        try {
            SharedPreferences.Editor edit = this.f27124c.get().edit();
            edit.clear();
            m42554a(edit);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    public synchronized void m42534e(String str) {
        try {
            try {
                SharedPreferences.Editor edit = this.f27122a.get().edit();
                edit.putString("push_id", str);
                m42554a(edit);
            } catch (ExecutionException e) {
                C8435f.m42384e(f27121u, "Can't write push id to shared preferences", e.getCause());
            }
        } catch (InterruptedException e2) {
            C8435f.m42384e(f27121u, "Can't write push id to shared preferences", e2);
        }
    }

    /* renamed from: l */
    public synchronized void m42521l() {
        try {
            try {
                SharedPreferences.Editor edit = this.f27122a.get().edit();
                edit.remove("push_id");
                m42554a(edit);
            } catch (ExecutionException e) {
                C8435f.m42384e(f27121u, "Can't write push id to shared preferences", e.getCause());
            }
        } catch (InterruptedException e2) {
            C8435f.m42384e(f27121u, "Can't write push id to shared preferences", e2);
        }
    }

    /* renamed from: m */
    public synchronized String m42519m() {
        String str;
        str = null;
        try {
            try {
                str = this.f27122a.get().getString("push_id", null);
            } catch (InterruptedException e) {
                C8435f.m42384e(f27121u, "Can't write push id to shared preferences", e);
            }
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Can't write push id to shared preferences", e2.getCause());
        }
        return str;
    }

    /* renamed from: n */
    public Map<String, Long> m42517n() {
        HashMap hashMap = new HashMap();
        try {
            for (Map.Entry<String, ?> entry : this.f27124c.get().getAll().entrySet()) {
                hashMap.put(entry.getKey(), Long.valueOf(entry.getValue().toString()));
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e2) {
            e2.printStackTrace();
        }
        return hashMap;
    }

    /* renamed from: f */
    public void m42532f(String str) {
        try {
            SharedPreferences.Editor edit = this.f27124c.get().edit();
            edit.remove(str);
            m42554a(edit);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m42548a(String str, Long l) {
        try {
            SharedPreferences.Editor edit = this.f27124c.get().edit();
            edit.putLong(str, l.longValue());
            m42554a(edit);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: g */
    public synchronized boolean m42530g(String str) {
        boolean z;
        z = false;
        try {
            z = this.f27125d.get().getBoolean(str, false);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Couldn't read internal Mixpanel from shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Couldn't read internal Mixpanel shared preferences.", e2.getCause());
        }
        return z;
    }

    /* renamed from: h */
    public synchronized void m42528h(String str) {
        try {
            try {
                SharedPreferences.Editor edit = this.f27125d.get().edit();
                edit.putBoolean(str, true);
                m42554a(edit);
            } catch (ExecutionException e) {
                C8435f.m42384e(f27121u, "Couldn't write internal Mixpanel shared preferences.", e.getCause());
            }
        } catch (InterruptedException e2) {
            C8435f.m42384e(f27121u, "Couldn't write internal Mixpanel from shared preferences.", e2);
        }
    }

    /* renamed from: i */
    public synchronized boolean m42526i(String str) {
        if (str == null) {
            return false;
        }
        Integer valueOf = Integer.valueOf(str);
        try {
            if (f27116p == null) {
                f27116p = Integer.valueOf(this.f27125d.get().getInt("latest_version_code", -1));
                if (f27116p.intValue() == -1) {
                    f27116p = valueOf;
                    SharedPreferences.Editor edit = this.f27125d.get().edit();
                    edit.putInt("latest_version_code", valueOf.intValue());
                    m42554a(edit);
                }
            }
            if (f27116p.intValue() < valueOf.intValue()) {
                SharedPreferences.Editor edit2 = this.f27125d.get().edit();
                edit2.putInt("latest_version_code", valueOf.intValue());
                m42554a(edit2);
                return true;
            }
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Couldn't write internal Mixpanel from shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Couldn't write internal Mixpanel shared preferences.", e2.getCause());
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m42545a(boolean z, String str) {
        if (f27117q == null) {
            try {
                if (this.f27125d.get().getBoolean("has_launched_" + str, false)) {
                    f27117q = false;
                } else {
                    f27117q = Boolean.valueOf(!z);
                    if (!f27117q.booleanValue()) {
                        m42524j(str);
                    }
                }
            } catch (InterruptedException unused) {
                f27117q = false;
            } catch (ExecutionException unused2) {
                f27117q = false;
            }
        }
        return f27117q.booleanValue();
    }

    /* renamed from: j */
    public synchronized void m42524j(String str) {
        try {
            try {
                SharedPreferences.Editor edit = this.f27125d.get().edit();
                edit.putBoolean("has_launched_" + str, true);
                m42554a(edit);
            } catch (ExecutionException e) {
                C8435f.m42384e(f27121u, "Couldn't write internal Mixpanel shared preferences.", e.getCause());
            }
        } catch (InterruptedException e2) {
            C8435f.m42384e(f27121u, "Couldn't write internal Mixpanel shared preferences.", e2);
        }
    }

    /* renamed from: o */
    public synchronized HashSet<Integer> m42515o() {
        HashSet<Integer> hashSet;
        hashSet = new HashSet<>();
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(this.f27122a.get().getString("seen_campaign_ids", ""), ",");
            while (stringTokenizer.hasMoreTokens()) {
                hashSet.add(Integer.valueOf(stringTokenizer.nextToken()));
            }
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Couldn't read Mixpanel shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Couldn't read Mixpanel shared preferences.", e2.getCause());
        }
        return hashSet;
    }

    /* renamed from: a */
    public synchronized void m42550a(Integer num) {
        try {
            SharedPreferences sharedPreferences = this.f27122a.get();
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String string = sharedPreferences.getString("seen_campaign_ids", "");
            edit.putString("seen_campaign_ids", string + num + ",");
            m42554a(edit);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Can't write campaign id to shared preferences", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Can't write campaign d to shared preferences", e2.getCause());
        }
    }

    /* renamed from: b */
    public synchronized void m42541b(boolean z, String str) {
        this.f27136o = Boolean.valueOf(z);
        m42514o(str);
    }

    /* renamed from: k */
    public synchronized boolean m42522k(String str) {
        if (this.f27136o == null) {
            m42516n(str);
        }
        return this.f27136o.booleanValue();
    }

    /* renamed from: q */
    private JSONObject m42512q() {
        if (this.f27127f == null) {
            m42511r();
        }
        return this.f27127f;
    }

    /* renamed from: r */
    private void m42511r() {
        JSONObject jSONObject;
        try {
            try {
                try {
                    String string = this.f27122a.get().getString(PersistentLoader.PersistentName.SUPER_PROPERTIES, "{}");
                    C8435f.m42394a(f27121u, "Loading Super Properties " + string);
                    this.f27127f = new JSONObject(string);
                } catch (JSONException unused) {
                    C8435f.m42385e(f27121u, "Cannot parse stored superProperties");
                    m42509t();
                    if (this.f27127f == null) {
                        jSONObject = new JSONObject();
                    } else {
                        return;
                    }
                }
            } catch (InterruptedException e) {
                C8435f.m42384e(f27121u, "Cannot load superProperties from SharedPreferences.", e);
                if (this.f27127f == null) {
                    jSONObject = new JSONObject();
                } else {
                    return;
                }
            } catch (ExecutionException e2) {
                C8435f.m42384e(f27121u, "Cannot load superProperties from SharedPreferences.", e2.getCause());
                if (this.f27127f == null) {
                    jSONObject = new JSONObject();
                } else {
                    return;
                }
            }
            if (this.f27127f == null) {
                jSONObject = new JSONObject();
                this.f27127f = jSONObject;
            }
        } catch (Throwable th) {
            if (this.f27127f == null) {
                this.f27127f = new JSONObject();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m42510s() {
        this.f27129h = new HashMap();
        try {
            SharedPreferences sharedPreferences = this.f27123b.get();
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this.f27126e);
            sharedPreferences.registerOnSharedPreferenceChangeListener(this.f27126e);
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                Object value = entry.getValue();
                this.f27129h.put(entry.getKey(), value.toString());
            }
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Cannot load referrer properties from shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Cannot load referrer properties from shared preferences.", e2.getCause());
        }
    }

    /* renamed from: t */
    private void m42509t() {
        JSONObject jSONObject = this.f27127f;
        if (jSONObject == null) {
            C8435f.m42385e(f27121u, "storeSuperProperties should not be called with uninitialized superPropertiesCache.");
            return;
        }
        String jSONObject2 = jSONObject.toString();
        C8435f.m42394a(f27121u, "Storing Super Properties " + jSONObject2);
        try {
            SharedPreferences.Editor edit = this.f27122a.get().edit();
            edit.putString(PersistentLoader.PersistentName.SUPER_PROPERTIES, jSONObject2);
            m42554a(edit);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Cannot store superProperties in shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Cannot store superProperties in shared preferences.", e2.getCause());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m42508u() {
        /*
            r4 = this;
            java.lang.String r0 = "Cannot read distinct ids from sharedPreferences."
            java.lang.String r1 = "MixpanelAPI.PIdentity"
            r2 = 0
            java.util.concurrent.Future<android.content.SharedPreferences> r3 = r4.f27122a     // Catch: java.lang.InterruptedException -> Le java.util.concurrent.ExecutionException -> L13
            java.lang.Object r3 = r3.get()     // Catch: java.lang.InterruptedException -> Le java.util.concurrent.ExecutionException -> L13
            android.content.SharedPreferences r3 = (android.content.SharedPreferences) r3     // Catch: java.lang.InterruptedException -> Le java.util.concurrent.ExecutionException -> L13
            goto L1c
        Le:
            r3 = move-exception
            com.mixpanel.android.util.C8435f.m42384e(r1, r0, r3)
            goto L1b
        L13:
            r3 = move-exception
            java.lang.Throwable r3 = r3.getCause()
            com.mixpanel.android.util.C8435f.m42384e(r1, r0, r3)
        L1b:
            r3 = r2
        L1c:
            if (r3 != 0) goto L1f
            return
        L1f:
            java.lang.String r0 = "events_distinct_id"
            java.lang.String r0 = r3.getString(r0, r2)
            r4.f27131j = r0
            r0 = 0
            java.lang.String r1 = "events_user_id_present"
            boolean r1 = r3.getBoolean(r1, r0)
            r4.f27132k = r1
            java.lang.String r1 = "people_distinct_id"
            java.lang.String r1 = r3.getString(r1, r2)
            r4.f27133l = r1
            java.lang.String r1 = "anonymous_id"
            java.lang.String r1 = r3.getString(r1, r2)
            r4.f27134m = r1
            java.lang.String r1 = "had_persisted_distinct_id"
            boolean r1 = r3.getBoolean(r1, r0)
            r4.f27135n = r1
            java.lang.String r1 = r4.f27131j
            if (r1 != 0) goto L5f
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            r4.f27134m = r1
            java.lang.String r1 = r4.f27134m
            r4.f27131j = r1
            r4.f27132k = r0
            r4.m42507v()
        L5f:
            r0 = 1
            r4.f27130i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8395p.m42508u():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m42516n(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "Cannot read opt out flag from sharedPreferences."
            java.lang.String r1 = "MixpanelAPI.PIdentity"
            java.util.concurrent.Future<android.content.SharedPreferences> r2 = r3.f27125d     // Catch: java.lang.InterruptedException -> Ld java.util.concurrent.ExecutionException -> L12
            java.lang.Object r2 = r2.get()     // Catch: java.lang.InterruptedException -> Ld java.util.concurrent.ExecutionException -> L12
            android.content.SharedPreferences r2 = (android.content.SharedPreferences) r2     // Catch: java.lang.InterruptedException -> Ld java.util.concurrent.ExecutionException -> L12
            goto L1b
        Ld:
            r2 = move-exception
            com.mixpanel.android.util.C8435f.m42384e(r1, r0, r2)
            goto L1a
        L12:
            r2 = move-exception
            java.lang.Throwable r2 = r2.getCause()
            com.mixpanel.android.util.C8435f.m42384e(r1, r0, r2)
        L1a:
            r2 = 0
        L1b:
            if (r2 != 0) goto L1e
            return
        L1e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "opt_out_"
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r0 = 0
            boolean r4 = r2.getBoolean(r4, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.f27136o = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8395p.m42516n(java.lang.String):void");
    }

    /* renamed from: o */
    private void m42514o(String str) {
        try {
            SharedPreferences.Editor edit = this.f27125d.get().edit();
            edit.putBoolean("opt_out_" + str, this.f27136o.booleanValue());
            m42554a(edit);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Can't write opt-out shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Can't write opt-out shared preferences.", e2.getCause());
        }
    }

    /* renamed from: l */
    protected void m42520l(String str) {
        try {
            SharedPreferences.Editor edit = this.f27125d.get().edit();
            edit.clear();
            m42554a(edit);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Can't remove opt-out shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Can't remove opt-out shared preferences.", e2.getCause());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public boolean m42518m(String str) {
        try {
            return this.f27125d.get().contains("opt_out_" + str);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Can't read opt-out shared preferences.", e);
            return false;
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Can't read opt-out shared preferences.", e2.getCause());
            return false;
        }
    }

    /* renamed from: v */
    private void m42507v() {
        try {
            SharedPreferences.Editor edit = this.f27122a.get().edit();
            edit.putString(PersistentLoader.PersistentName.DISTINCT_ID, this.f27131j);
            edit.putBoolean("events_user_id_present", this.f27132k);
            edit.putString("people_distinct_id", this.f27133l);
            edit.putString("anonymous_id", this.f27134m);
            edit.putBoolean("had_persisted_distinct_id", this.f27135n);
            m42554a(edit);
        } catch (InterruptedException e) {
            C8435f.m42384e(f27121u, "Can't write distinct ids to shared preferences.", e);
        } catch (ExecutionException e2) {
            C8435f.m42384e(f27121u, "Can't write distinct ids to shared preferences.", e2.getCause());
        }
    }

    /* renamed from: a */
    private static void m42554a(SharedPreferences.Editor editor) {
        editor.apply();
    }
}
