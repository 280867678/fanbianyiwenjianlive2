package e.e.a.a.d.c;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import e.e.a.a.d.c.a;
import e.e.a.a.d.c.a.d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class j<O extends a.d> implements Handler.Callback {

    /* renamed from: e  reason: collision with root package name */
    public static volatile j f8658e;

    /* renamed from: f  reason: collision with root package name */
    public static Map<a.g, d> f8659f = new ConcurrentHashMap();

    /* renamed from: g  reason: collision with root package name */
    public static Map<a.g, d> f8660g = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public Context f8661b;

    /* renamed from: c  reason: collision with root package name */
    public e.e.a.a.d.b f8662c;

    /* renamed from: d  reason: collision with root package name */
    public Looper f8663d;

    /* loaded from: classes.dex */
    public class a implements l {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f8664a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ d f8665b;

        public a(j jVar, c cVar, d dVar) {
            this.f8664a = cVar;
            this.f8665b = dVar;
        }

        @Override // e.e.a.a.d.c.l
        public final void a() {
            j.a(this.f8664a.a().b());
            j.f8660g.put(this.f8664a.a().b(), this.f8665b);
        }
    }

    /* loaded from: classes.dex */
    public class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f f8666a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(j jVar, Looper looper, f fVar) {
            super(looper);
            this.f8666a = fVar;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            this.f8666a.onConnectionSucceed();
        }
    }

    public j(Context context, Looper looper) {
        this.f8661b = context.getApplicationContext();
        this.f8663d = looper;
        this.f8662c = new e.e.a.a.d.b(this.f8663d, this);
    }

    public static void b(a.g gVar) {
        f8660g.remove(gVar);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        d dVar;
        c cVar;
        d dVar2;
        e.e.a.a.c.a.b("ColorApiManager", "handle message " + message.what);
        int i2 = message.what;
        if (i2 == 0) {
            e.e.a.a.c.a.b("ColorApiManager", "handle connect");
            c cVar2 = (c) message.obj;
            if (cVar2 == null || cVar2.a().b() == null || (dVar = f8659f.get(cVar2.a().b())) == null) {
                return false;
            }
            e.e.a.a.c.a.a("ColorApiManager", "colorApiClient is not null,will connect");
            dVar.connect();
            return false;
        } else if (i2 != 1 || (cVar = (c) message.obj) == null || cVar.a().b() == null || (dVar2 = f8659f.get(cVar.a().b())) == null) {
            return false;
        } else {
            e.e.a.a.c.a.a("ColorApiManager", "colorApiClient is not null,will disconnect");
            dVar2.disconnect();
            a(cVar.a().b());
            b(cVar.a().b());
            return false;
        }
    }

    public static j a(Context context) {
        if (f8658e == null) {
            synchronized (j.class) {
                if (f8658e == null) {
                    HandlerThread handlerThread = new HandlerThread("ColorApiManager", 9);
                    handlerThread.start();
                    f8658e = new j(context, handlerThread.getLooper());
                }
            }
        }
        return f8658e;
    }

    public final void a(c cVar, e.e.a.a.e.a aVar) {
        e.e.a.a.c.b.a(cVar, "colorApi not be null");
        e.e.a.a.c.b.a(aVar, "clientsettings not be null");
        if (!f8659f.containsKey(cVar.a().b())) {
            e.e.a.a.c.a.b("ColorApiManager", "addColorClient");
            k kVar = new k(this.f8661b, cVar.a(), cVar.f8641c, aVar);
            kVar.a(new a(this, cVar, kVar));
            e.e.a.a.c.a.a("TAG", "getClientKey " + cVar.a().b());
            f8659f.put(cVar.a().b(), kVar);
            e.e.a.a.c.a.b("ColorApiManager", "handlerConnect");
            Message obtainMessage = this.f8662c.obtainMessage();
            obtainMessage.what = 0;
            obtainMessage.obj = cVar;
            this.f8662c.sendMessage(obtainMessage);
        }
    }

    public final void a(c cVar, f fVar, Handler handler) {
        d dVar;
        e.e.a.a.c.b.a(cVar, "colorApi not be null");
        if (f8659f.containsKey(cVar.a().b()) && (dVar = f8659f.get(cVar.a().b())) != null) {
            if (cVar.b()) {
                new b(this, handler == null ? Looper.getMainLooper() : handler.getLooper(), fVar).sendEmptyMessage(0);
            } else {
                dVar.a(fVar, handler);
            }
        }
    }

    public static int a(d dVar) {
        if (dVar.a() != null) {
            return dVar.a().n();
        }
        return -1;
    }

    public static boolean a(c cVar) {
        d dVar;
        e.e.a.a.c.b.a(cVar, "colorApi not be null");
        if (!f8659f.containsKey(cVar.a().b()) || (dVar = f8659f.get(cVar.a().b())) == null) {
            return false;
        }
        return dVar.isConnected();
    }

    public static <T> void a(c cVar, g<T> gVar) {
        d dVar;
        e.e.a.a.c.a.b("ColorApiManager", "addQueue " + cVar.getClass().getSimpleName());
        e.e.a.a.c.b.a(cVar, "colorApi not be null");
        if (f8659f.containsKey(cVar.a().b())) {
            d dVar2 = f8659f.get(cVar.a().b());
            if (dVar2 != null) {
                dVar2.a(gVar);
            }
        } else if (f8660g.containsKey(cVar.a().b()) && (dVar = f8660g.get(cVar.a().b())) != null && gVar.a() != null) {
            int a2 = a(dVar);
            gVar.a().a(gVar.b(), a2, e.e.a.a.d.e.a.a(a2));
        }
    }

    public static void a(a.g gVar) {
        f8659f.remove(gVar);
    }
}
