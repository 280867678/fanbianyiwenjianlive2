package e.t.a.d;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.slzhibo.library.analytics.SensorsDataAPI;
import e.t.a.d.x.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: AnalyticsMessages.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: e  reason: collision with root package name */
    public static final Map<Context, b> f11739e = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Context f11741b;

    /* renamed from: d  reason: collision with root package name */
    public f f11743d;

    /* renamed from: c  reason: collision with root package name */
    public final e.t.a.d.v.a f11742c = e.t.a.d.v.a.i();

    /* renamed from: a  reason: collision with root package name */
    public final a f11740a = new a();

    public b(Context context) {
        this.f11741b = context;
    }

    public final void c() {
        List<JSONObject> c2;
        f fVar;
        if (SensorsDataAPI.a(this.f11741b).p() && SensorsDataAPI.v && c.a(this.f11741b)) {
            if (!c.a(c.b(this.f11741b), SensorsDataAPI.a(this.f11741b).k())) {
                return;
            }
            synchronized (this.f11742c) {
                c2 = this.f11742c.c();
            }
            if ((c2 != null || c2.size() != 0) && (fVar = this.f11743d) != null) {
                fVar.a(c2);
            }
        }
    }

    public void a(f fVar) {
        this.f11743d = fVar;
    }

    public void b() {
        Message obtain = Message.obtain();
        obtain.what = 3;
        this.f11740a.a(obtain);
    }

    public static b a(Context context) {
        b bVar;
        synchronized (f11739e) {
            Context applicationContext = context.getApplicationContext();
            if (!f11739e.containsKey(applicationContext)) {
                bVar = new b(applicationContext);
                f11739e.put(applicationContext, bVar);
            } else {
                bVar = f11739e.get(applicationContext);
            }
        }
        return bVar;
    }

    /* compiled from: AnalyticsMessages.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public final Object f11744a = new Object();

        /* renamed from: b  reason: collision with root package name */
        public Handler f11745b;

        /* compiled from: AnalyticsMessages.java */
        /* renamed from: e.t.a.d.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class HandlerC0124a extends Handler {
            public HandlerC0124a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    if (message.what == 3) {
                        b.this.c();
                    } else if (message.what == 4) {
                        b.this.f11742c.b();
                    }
                } catch (RuntimeException | Exception unused) {
                }
            }
        }

        public a() {
            HandlerThread handlerThread = new HandlerThread("com.slzhibo.live.analytics.AnalyticsMessages.Worker", 1);
            handlerThread.start();
            this.f11745b = new HandlerC0124a(handlerThread.getLooper());
        }

        public void a(Message message) {
            synchronized (this.f11744a) {
                if (this.f11745b != null) {
                    this.f11745b.sendMessage(message);
                }
            }
        }

        public void a(Message message, long j) {
            synchronized (this.f11744a) {
                if (this.f11745b != null && !this.f11745b.hasMessages(message.what)) {
                    this.f11745b.sendMessageDelayed(message, j);
                }
            }
        }
    }

    public void a(JSONObject jSONObject) {
        try {
            synchronized (this.f11742c) {
                this.f11742c.a(jSONObject);
                Message obtain = Message.obtain();
                obtain.what = 3;
                this.f11740a.a(obtain, SensorsDataAPI.a(this.f11741b).j());
            }
        } catch (Exception unused) {
        }
    }

    public void a() {
        Message obtain = Message.obtain();
        obtain.what = 4;
        this.f11740a.a(obtain);
    }
}
