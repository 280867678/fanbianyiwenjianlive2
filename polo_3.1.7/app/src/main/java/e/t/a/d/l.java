package e.t.a.d;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.analytics.util.AopUtil;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import e.t.a.d.x.d;
import e.t.a.d.x.e;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: SensorsDataActivityLifecycleCallbacks.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class l implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b  reason: collision with root package name */
    public final SensorsDataAPI f11756b;

    /* renamed from: c  reason: collision with root package name */
    public Context f11757c;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11763i;
    public int j;
    public int k;
    public Handler l;
    public d o;

    /* renamed from: d  reason: collision with root package name */
    public boolean f11758d = false;

    /* renamed from: g  reason: collision with root package name */
    public JSONObject f11761g = new JSONObject();

    /* renamed from: h  reason: collision with root package name */
    public JSONObject f11762h = new JSONObject();
    public long m = 0;
    public Runnable n = new a();

    /* renamed from: f  reason: collision with root package name */
    public e.t.a.d.v.a f11760f = e.t.a.d.v.a.i();

    /* renamed from: e  reason: collision with root package name */
    public int f11759e = this.f11760f.h();

    /* compiled from: SensorsDataActivityLifecycleCallbacks.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.this.f11756b.n() && l.this.c()) {
                l.this.a();
            }
        }
    }

    /* compiled from: SensorsDataActivityLifecycleCallbacks.java */
    /* loaded from: classes2.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (l.this.m == 0 || SystemClock.elapsedRealtime() - l.this.m >= l.this.f11759e) {
                l.this.m = SystemClock.elapsedRealtime();
                if (message != null) {
                    Bundle data = message.getData();
                    long j = data.getLong("app_start_time");
                    long j2 = data.getLong("app_end_time");
                    String string = data.getString("app_end_data");
                    if (data.getBoolean("app_reset_state")) {
                        l.this.e();
                    } else {
                        j2 += 10000;
                    }
                    l.this.a(j, j2, string);
                }
            }
        }
    }

    /* compiled from: SensorsDataActivityLifecycleCallbacks.java */
    /* loaded from: classes2.dex */
    public class c extends ContentObserver {
        public c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            try {
                if (e.t.a.d.v.b.g().f().equals(uri)) {
                    l.this.f11759e = l.this.f11760f.h();
                }
            } catch (Exception unused) {
            }
        }
    }

    public l(SensorsDataAPI sensorsDataAPI, Context context) {
        this.f11756b = sensorsDataAPI;
        this.f11757c = context;
        this.f11763i = this.f11756b.o();
        b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        JSONObject b2;
        try {
            if (this.f11756b.n() && !this.f11756b.a(activity.getClass()) && !this.f11756b.a(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
                JSONObject jSONObject = new JSONObject();
                SensorsDataUtils.a(this.f11761g, jSONObject);
                jSONObject.put("resumeFromBackground", d.a(this.f11758d));
                if ((activity instanceof j) && (b2 = ((j) activity).b()) != null) {
                    SensorsDataUtils.a(b2, jSONObject);
                }
                String a2 = SensorsDataUtils.a((Object) activity);
                if (this.o != null) {
                    String a3 = this.o.a();
                    if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(a2) && !a2.startsWith(a3)) {
                        return;
                    }
                }
                this.f11756b.c(a2, jSONObject);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            this.f11761g = AopUtil.a(activity);
            if (this.o != null) {
                String a2 = this.o.a();
                if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(this.f11761g.optString("screenName")) && !this.f11761g.optString("screenName").startsWith(a2)) {
                    this.f11761g.put("screenName", "unknown");
                    this.f11761g.put("title", "unknown");
                }
            }
            SensorsDataUtils.a(this.f11761g, this.f11762h);
            if (this.f11763i) {
                this.j = this.f11760f.d();
                e.t.a.d.v.a aVar = this.f11760f;
                int i2 = this.j + 1;
                this.j = i2;
                aVar.a(i2);
            } else {
                this.j++;
            }
            if (this.j == 1) {
                this.l.removeMessages(0);
                if (d()) {
                    this.l.sendMessage(a(false));
                    try {
                        this.f11756b.b();
                    } catch (Exception unused) {
                    }
                    if (this.f11758d) {
                        this.f11756b.e();
                        this.f11756b.q();
                    }
                    try {
                        if (this.f11756b.n() && !this.f11756b.a(SensorsDataAPI.AutoTrackEventType.APP_START)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("resumeFromBackground", d.a(this.f11758d));
                            SensorsDataUtils.a(this.f11761g, jSONObject);
                            this.f11756b.a("AppStart", jSONObject);
                        }
                        try {
                            this.f11760f.b(SystemClock.elapsedRealtime());
                        } catch (Exception unused2) {
                            this.f11760f.b(SystemClock.elapsedRealtime());
                        }
                    } catch (Exception unused3) {
                    }
                    this.f11758d = true;
                }
            }
            int i3 = this.k;
            this.k = i3 + 1;
            if (i3 == 0) {
                e.c().a(this.n, 0L, 10000L);
            }
        } catch (Exception unused4) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i2;
        try {
            this.k--;
            if (this.k == 0) {
                e.c().b();
            }
            if (this.f11756b.o()) {
                this.j = this.f11760f.d();
                if (this.j > 0) {
                    i2 = this.j - 1;
                    this.j = i2;
                } else {
                    i2 = 0;
                }
                this.j = i2;
                this.f11760f.a(this.j);
            } else {
                this.j--;
            }
            if (this.j <= 0) {
                a();
                this.l.sendMessageDelayed(a(true), this.f11759e);
            }
        } catch (Exception unused) {
        }
    }

    public final void b() {
        try {
            HandlerThread handlerThread = new HandlerThread("app_end_timer");
            handlerThread.start();
            this.l = new b(handlerThread.getLooper());
            this.f11757c.getContentResolver().registerContentObserver(e.t.a.d.v.b.g().f(), false, new c(this.l));
        } catch (Exception unused) {
        }
    }

    public final boolean c() {
        return !this.f11756b.a(SensorsDataAPI.AutoTrackEventType.APP_END);
    }

    public final boolean d() {
        long j = 946656000000L;
        if (System.currentTimeMillis() > 946656000000L) {
            j = System.currentTimeMillis();
        }
        return Math.abs(j - this.f11760f.f()) > ((long) this.f11759e);
    }

    public final void e() {
        try {
            this.f11756b.r();
            this.f11756b.c();
            this.f11758d = true;
            this.f11756b.f();
        } catch (Exception unused) {
        }
    }

    public final void a(long j, long j2, String str) {
        try {
            if (this.f11756b.n() && c() && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                long optLong = jSONObject.optLong("event_timer");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("screenName", jSONObject.optString("screenName"));
                jSONObject2.put("title", jSONObject.optString("title"));
                jSONObject2.put(LocalMediaLoader.DURATION, a(j, optLong));
                this.f11756b.a("AppEnd", jSONObject2);
                this.f11760f.b("");
                this.f11756b.i();
            }
        } catch (Exception unused) {
        }
    }

    public final String a(long j, long j2) {
        long j3 = j2 - j;
        try {
            if (j3 < 0 || j3 > 86400000) {
                return String.valueOf(0);
            }
            float f2 = ((float) j3) / 1000.0f;
            return f2 < 0.0f ? String.valueOf(0) : String.format(Locale.CHINA, "%.3f", Float.valueOf(f2));
        } catch (Exception unused) {
            return String.valueOf(0);
        }
    }

    public final void a() {
        try {
            this.f11762h.put("event_timer", SystemClock.elapsedRealtime());
            this.f11760f.b(this.f11762h.toString());
            this.f11760f.a(System.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    public final Message a(boolean z) {
        Message obtain = Message.obtain(this.l);
        obtain.what = 0;
        Bundle bundle = new Bundle();
        bundle.putLong("app_start_time", e.t.a.d.v.a.i().g());
        bundle.putLong("app_end_time", e.t.a.d.v.a.i().f());
        bundle.putString("app_end_data", e.t.a.d.v.a.i().e());
        bundle.putBoolean("app_reset_state", z);
        obtain.setData(bundle);
        return obtain;
    }

    public void a(d dVar) {
        this.o = dVar;
    }
}
