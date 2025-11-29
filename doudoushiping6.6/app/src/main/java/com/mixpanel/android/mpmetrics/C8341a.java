package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.support.p019v4.app.NotificationCompat;
import android.util.DisplayMetrics;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mixpanel.android.mpmetrics.MPDbAdapter;
import com.mixpanel.android.util.C8430c;
import com.mixpanel.android.util.C8435f;
import com.mixpanel.android.util.RemoteService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.a */
/* loaded from: classes3.dex */
public class C8341a {

    /* renamed from: d */
    private static final int f26897d = 0;

    /* renamed from: e */
    private static final int f26898e = 1;

    /* renamed from: f */
    private static final int f26899f = 2;

    /* renamed from: g */
    private static final int f26900g = 3;

    /* renamed from: h */
    private static final int f26901h = 4;

    /* renamed from: i */
    private static final int f26902i = 5;

    /* renamed from: j */
    private static final int f26903j = 6;

    /* renamed from: k */
    private static final int f26904k = 7;

    /* renamed from: l */
    private static final int f26905l = 8;

    /* renamed from: m */
    private static final int f26906m = 12;

    /* renamed from: n */
    private static final String f26907n = "MixpanelAPI.Messages";

    /* renamed from: o */
    private static final Map<Context, C8341a> f26908o = new HashMap();

    /* renamed from: a */
    protected final Context f26909a;

    /* renamed from: b */
    protected final C8368i f26910b;

    /* renamed from: c */
    private final C8350i f26911c = m42883a();

    C8341a(Context context) {
        this.f26909a = context;
        this.f26910b = m42865c(context);
        m42864d().mo42403a();
    }

    /* renamed from: a */
    protected C8350i m42883a() {
        return new C8350i();
    }

    /* renamed from: a */
    public static C8341a m42882a(Context context) {
        C8341a aVar;
        synchronized (f26908o) {
            Context applicationContext = context.getApplicationContext();
            if (!f26908o.containsKey(applicationContext)) {
                aVar = new C8341a(applicationContext);
                f26908o.put(applicationContext, aVar);
            } else {
                aVar = f26908o.get(applicationContext);
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public void m42881a(C8342a aVar) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = aVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42877a(C8347f fVar) {
        Message obtain = Message.obtain();
        obtain.what = 0;
        obtain.obj = fVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42879a(C8344c cVar) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = cVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42876a(C8348g gVar) {
        Message obtain = Message.obtain();
        obtain.what = 4;
        obtain.obj = gVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42878a(C8345d dVar) {
        Message obtain = Message.obtain();
        obtain.what = 7;
        obtain.obj = dVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42880a(C8343b bVar) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = bVar.m42857e();
        obtain.arg1 = bVar.m42858a() ? 1 : 0;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42872a(C8360f fVar) {
        Message obtain = Message.obtain();
        obtain.what = 12;
        obtain.obj = fVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: b */
    public void m42867b(C8345d dVar) {
        Message obtain = Message.obtain();
        obtain.what = 6;
        obtain.obj = dVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: a */
    public void m42875a(C8349h hVar) {
        Message obtain = Message.obtain();
        obtain.what = 8;
        obtain.obj = hVar;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: b */
    public void m42869b() {
        Message obtain = Message.obtain();
        obtain.what = 5;
        this.f26911c.m42851a(obtain);
    }

    /* renamed from: c */
    boolean m42866c() {
        return this.f26911c.m42852a();
    }

    /* renamed from: b */
    protected MPDbAdapter m42868b(Context context) {
        return MPDbAdapter.m43025a(context);
    }

    /* renamed from: c */
    protected C8368i m42865c(Context context) {
        return C8368i.m42788a(context);
    }

    /* renamed from: d */
    protected RemoteService m42864d() {
        return new C8430c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$a */
    /* loaded from: classes3.dex */
    public static class C8342a extends C8346e {

        /* renamed from: a */
        private final String f26912a;

        /* renamed from: b */
        private final JSONObject f26913b;

        /* renamed from: c */
        private final boolean f26914c;

        public C8342a(String str, JSONObject jSONObject, String str2) {
            this(str, jSONObject, str2, false, new JSONObject());
        }

        public C8342a(String str, JSONObject jSONObject, String str2, boolean z, JSONObject jSONObject2) {
            super(str2, jSONObject);
            this.f26912a = str;
            this.f26914c = z;
            this.f26913b = jSONObject2;
        }

        /* renamed from: a */
        public String m42862a() {
            return this.f26912a;
        }

        /* renamed from: b */
        public JSONObject m42861b() {
            return m42856f();
        }

        /* renamed from: c */
        public JSONObject m42860c() {
            return this.f26913b;
        }

        /* renamed from: d */
        public boolean m42859d() {
            return this.f26914c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$f */
    /* loaded from: classes3.dex */
    public static class C8347f extends C8346e {
        public C8347f(JSONObject jSONObject, String str) {
            super(str, jSONObject);
        }

        public String toString() {
            return m42856f().toString();
        }

        /* renamed from: a */
        public boolean m42855a() {
            return !m42856f().has("$distinct_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$c */
    /* loaded from: classes3.dex */
    public static class C8344c extends C8346e {
        public C8344c(JSONObject jSONObject, String str) {
            super(str, jSONObject);
        }

        public String toString() {
            return m42856f().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$g */
    /* loaded from: classes3.dex */
    public static class C8348g extends C8345d {

        /* renamed from: a */
        private final String f26918a;

        public C8348g(String str, String str2) {
            super(str2);
            this.f26918a = str;
        }

        public String toString() {
            return this.f26918a;
        }

        /* renamed from: a */
        public String m42854a() {
            return this.f26918a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$b */
    /* loaded from: classes3.dex */
    public static class C8343b extends C8345d {

        /* renamed from: a */
        private final boolean f26915a;

        public C8343b(String str) {
            this(str, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public C8343b(String str, boolean z) {
            super(str);
            this.f26915a = z;
        }

        /* renamed from: a */
        public boolean m42858a() {
            return this.f26915a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$e */
    /* loaded from: classes3.dex */
    public static class C8346e extends C8345d {

        /* renamed from: a */
        private final JSONObject f26917a;

        public C8346e(String str, JSONObject jSONObject) {
            super(str);
            if (jSONObject != null && jSONObject.length() > 0) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        jSONObject.get(next).toString();
                    } catch (AssertionError e) {
                        jSONObject.remove(next);
                        C8435f.m42384e(C8341a.f26907n, "Removing people profile property from update (see https://github.com/mixpanel/mixpanel-android/issues/567)", e);
                    } catch (JSONException unused) {
                    }
                }
            }
            this.f26917a = jSONObject;
        }

        /* renamed from: f */
        public JSONObject m42856f() {
            return this.f26917a;
        }
    }

    /* renamed from: com.mixpanel.android.mpmetrics.a$h */
    /* loaded from: classes3.dex */
    static class C8349h extends C8345d {

        /* renamed from: a */
        private Map<String, String> f26919a;

        public C8349h(String str, Map<String, String> map) {
            super(str);
            this.f26919a = map;
        }

        /* renamed from: a */
        public Map<String, String> m42853a() {
            return this.f26919a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$d */
    /* loaded from: classes3.dex */
    public static class C8345d {

        /* renamed from: a */
        private final String f26916a;

        public C8345d(String str) {
            this.f26916a = str;
        }

        /* renamed from: e */
        public String m42857e() {
            return this.f26916a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m42871a(String str) {
        C8435f.m42394a(f26907n, str + " (Thread " + Thread.currentThread().getId() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m42870a(String str, Throwable th) {
        C8435f.m42393a(f26907n, str + " (Thread " + Thread.currentThread().getId() + ")", th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.a$i */
    /* loaded from: classes3.dex */
    public class C8350i {

        /* renamed from: g */
        private C8407w f26926g;

        /* renamed from: b */
        private final Object f26921b = new Object();

        /* renamed from: d */
        private long f26923d = 0;

        /* renamed from: e */
        private long f26924e = 0;

        /* renamed from: f */
        private long f26925f = -1;

        /* renamed from: c */
        private Handler f26922c = m42847b();

        public C8350i() {
        }

        /* renamed from: a */
        public boolean m42852a() {
            boolean z;
            synchronized (this.f26921b) {
                z = this.f26922c == null;
            }
            return z;
        }

        /* renamed from: a */
        public void m42851a(Message message) {
            synchronized (this.f26921b) {
                if (this.f26922c == null) {
                    C8341a aVar = C8341a.this;
                    aVar.m42871a("Dead mixpanel worker dropping a message: " + message.what);
                } else {
                    this.f26922c.sendMessage(message);
                }
            }
        }

        /* renamed from: b */
        protected Handler m42847b() {
            HandlerThread handlerThread = new HandlerThread("com.mixpanel.android.AnalyticsWorker", 10);
            handlerThread.start();
            return new HandlerC8351a(handlerThread.getLooper());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.mixpanel.android.mpmetrics.a$i$a */
        /* loaded from: classes3.dex */
        public class HandlerC8351a extends Handler {

            /* renamed from: b */
            private MPDbAdapter f26928b = null;

            /* renamed from: c */
            private final DecideChecker f26929c = m42842a();

            /* renamed from: d */
            private final long f26930d;

            /* renamed from: e */
            private long f26931e;

            /* renamed from: f */
            private long f26932f;

            /* renamed from: g */
            private int f26933g;

            public HandlerC8351a(Looper looper) {
                super(looper);
                C8350i.this.f26926g = C8407w.m42488a(C8341a.this.f26909a);
                this.f26930d = C8341a.this.f26910b.m42784b();
            }

            /* renamed from: a */
            protected DecideChecker m42842a() {
                return new DecideChecker(C8341a.this.f26909a, C8341a.this.f26910b);
            }

            /* JADX WARN: Removed duplicated region for block: B:113:0x037a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:115:0x030a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:80:0x02cd  */
            @Override // android.os.Handler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void handleMessage(android.os.Message r12) {
                /*
                    Method dump skipped, instructions count: 923
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8341a.C8350i.HandlerC8351a.handleMessage(android.os.Message):void");
            }

            /* renamed from: b */
            protected long m42838b() {
                return this.f26932f;
            }

            /* renamed from: a */
            private void m42841a(MPDbAdapter mPDbAdapter, String str) {
                if (!C8341a.this.m42864d().mo42402a(C8341a.this.f26909a, C8341a.this.f26910b.m42791H())) {
                    C8341a.this.m42871a("Not flushing data to Mixpanel because the device is not connected to the internet.");
                    return;
                }
                m42840a(mPDbAdapter, str, MPDbAdapter.Table.EVENTS, C8341a.this.f26910b.m42770l());
                m42840a(mPDbAdapter, str, MPDbAdapter.Table.PEOPLE, C8341a.this.f26910b.m42768n());
                m42840a(mPDbAdapter, str, MPDbAdapter.Table.GROUPS, C8341a.this.f26910b.m42766p());
            }

            /* JADX WARN: Removed duplicated region for block: B:60:0x01a0  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01c3 A[SYNTHETIC] */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private void m42840a(com.mixpanel.android.mpmetrics.MPDbAdapter r18, java.lang.String r19, com.mixpanel.android.mpmetrics.MPDbAdapter.Table r20, java.lang.String r21) {
                /*
                    Method dump skipped, instructions count: 541
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.mpmetrics.C8341a.C8350i.HandlerC8351a.m42840a(com.mixpanel.android.mpmetrics.MPDbAdapter, java.lang.String, com.mixpanel.android.mpmetrics.MPDbAdapter$Table, java.lang.String):void");
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008d -> B:66:0x0098). Please submit an issue!!! */
            /* renamed from: c */
            private JSONObject m42837c() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mp_lib", "android");
                jSONObject.put("$lib_version", "5.8.8");
                jSONObject.put("$os", "Android");
                String str = "UNKNOWN";
                jSONObject.put("$os_version", Build.VERSION.RELEASE == null ? str : Build.VERSION.RELEASE);
                jSONObject.put("$manufacturer", Build.MANUFACTURER == null ? str : Build.MANUFACTURER);
                jSONObject.put("$brand", Build.BRAND == null ? str : Build.BRAND);
                if (Build.MODEL != null) {
                    str = Build.MODEL;
                }
                jSONObject.put("$model", str);
                try {
                    try {
                        int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(C8341a.this.f26909a);
                        if (isGooglePlayServicesAvailable == 0) {
                            jSONObject.put("$google_play_services", "available");
                        } else if (isGooglePlayServicesAvailable == 1) {
                            jSONObject.put("$google_play_services", "missing");
                        } else if (isGooglePlayServicesAvailable == 2) {
                            jSONObject.put("$google_play_services", "out of date");
                        } else if (isGooglePlayServicesAvailable == 3) {
                            jSONObject.put("$google_play_services", "disabled");
                        } else if (isGooglePlayServicesAvailable == 9) {
                            jSONObject.put("$google_play_services", "invalid");
                        }
                    } catch (RuntimeException unused) {
                        jSONObject.put("$google_play_services", "not configured");
                    }
                } catch (NoClassDefFoundError unused2) {
                    jSONObject.put("$google_play_services", "not included");
                }
                DisplayMetrics f = C8350i.this.f26926g.m42482f();
                jSONObject.put("$screen_dpi", f.densityDpi);
                jSONObject.put("$screen_height", f.heightPixels);
                jSONObject.put("$screen_width", f.widthPixels);
                String a = C8350i.this.f26926g.m42489a();
                if (a != null) {
                    jSONObject.put("$app_version", a);
                    jSONObject.put("$app_version_string", a);
                }
                Integer b = C8350i.this.f26926g.m42487b();
                if (b != null) {
                    String valueOf = String.valueOf(b);
                    jSONObject.put("$app_release", valueOf);
                    jSONObject.put("$app_build_number", valueOf);
                }
                Boolean valueOf2 = Boolean.valueOf(C8350i.this.f26926g.m42484d());
                if (valueOf2 != null) {
                    jSONObject.put("$has_nfc", valueOf2.booleanValue());
                }
                Boolean valueOf3 = Boolean.valueOf(C8350i.this.f26926g.m42483e());
                if (valueOf3 != null) {
                    jSONObject.put("$has_telephone", valueOf3.booleanValue());
                }
                String g = C8350i.this.f26926g.m42481g();
                if (g != null && !g.trim().isEmpty()) {
                    jSONObject.put("$carrier", g);
                }
                Boolean h = C8350i.this.f26926g.m42480h();
                if (h != null) {
                    jSONObject.put("$wifi", h.booleanValue());
                }
                String b2 = C8350i.this.f26926g.m42486b(C8341a.this.f26909a);
                if (b2 != null) {
                    jSONObject.put("$radio", b2);
                }
                Boolean i = C8350i.this.f26926g.m42479i();
                if (i != null) {
                    jSONObject.put("$bluetooth_enabled", i);
                }
                String j = C8350i.this.f26926g.m42478j();
                if (j != null) {
                    jSONObject.put("$bluetooth_version", j);
                }
                return jSONObject;
            }

            /* renamed from: a */
            private JSONObject m42839a(C8342a aVar) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JSONObject b = aVar.m42861b();
                JSONObject c = m42837c();
                c.put("token", aVar.m42857e());
                if (b != null) {
                    Iterator<String> keys = b.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        c.put(next, b.get(next));
                    }
                }
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, aVar.m42862a());
                jSONObject.put("properties", c);
                jSONObject.put("$mp_metadata", aVar.m42860c());
                return jSONObject;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m42845c() {
            long currentTimeMillis = System.currentTimeMillis();
            long j = this.f26923d;
            long j2 = 1 + j;
            long j3 = this.f26925f;
            if (j3 > 0) {
                this.f26924e = ((currentTimeMillis - j3) + (this.f26924e * j)) / j2;
                C8341a aVar = C8341a.this;
                aVar.m42871a("Average send frequency approximately " + (this.f26924e / 1000) + " seconds.");
            }
            this.f26925f = currentTimeMillis;
            this.f26923d = j2;
        }
    }

    /* renamed from: e */
    public long m42863e() {
        return ((C8350i.HandlerC8351a) this.f26911c.f26922c).m42838b();
    }
}
