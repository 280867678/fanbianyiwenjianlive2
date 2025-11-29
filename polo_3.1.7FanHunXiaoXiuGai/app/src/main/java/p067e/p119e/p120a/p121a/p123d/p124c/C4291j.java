package p067e.p119e.p120a.p121a.p123d.p124c;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p122c.C4264b;
import p067e.p119e.p120a.p121a.p123d.HandlerC4268b;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4273d;
import p067e.p119e.p120a.p121a.p123d.p125e.C4297a;
import p067e.p119e.p120a.p121a.p126e.C4298a;

/* renamed from: e.e.a.a.d.c.j */
/* loaded from: classes.dex */
public class C4291j<O extends C4269a.AbstractC4273d> implements Handler.Callback {

    /* renamed from: e */
    public static volatile C4291j f13127e;

    /* renamed from: f */
    public static Map<C4269a.C4276g, AbstractC4282d> f13128f = new ConcurrentHashMap();

    /* renamed from: g */
    public static Map<C4269a.C4276g, AbstractC4282d> f13129g = new ConcurrentHashMap();

    /* renamed from: b */
    public Context f13130b;

    /* renamed from: c */
    public HandlerC4268b f13131c;

    /* renamed from: d */
    public Looper f13132d;

    /* renamed from: e.e.a.a.d.c.j$a */
    /* loaded from: classes.dex */
    public class C4292a implements AbstractC4295l {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4281c f13133a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC4282d f13134b;

        public C4292a(C4291j jVar, AbstractC4281c cVar, AbstractC4282d dVar) {
            this.f13133a = cVar;
            this.f13134b = dVar;
        }

        @Override // p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4295l
        /* renamed from: a */
        public final void mo9274a() {
            C4291j.m9285a(this.f13133a.m9298a().m9325b());
            C4291j.f13129g.put(this.f13133a.m9298a().m9325b(), this.f13134b);
        }
    }

    /* renamed from: e.e.a.a.d.c.j$b */
    /* loaded from: classes.dex */
    public class HandlerC4293b extends Handler {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4284f f13135a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC4293b(C4291j jVar, Looper looper, AbstractC4284f fVar) {
            super(looper);
            this.f13135a = fVar;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            this.f13135a.onConnectionSucceed();
        }
    }

    public C4291j(Context context, Looper looper) {
        this.f13130b = context.getApplicationContext();
        this.f13132d = looper;
        this.f13131c = new HandlerC4268b(this.f13132d, this);
    }

    /* renamed from: b */
    public static void m9279b(C4269a.C4276g gVar) {
        f13129g.remove(gVar);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        AbstractC4282d dVar;
        AbstractC4281c cVar;
        AbstractC4282d dVar2;
        C4263a.m9335b("ColorApiManager", "handle message " + message.what);
        int i = message.what;
        if (i == 0) {
            C4263a.m9335b("ColorApiManager", "handle connect");
            AbstractC4281c cVar2 = (AbstractC4281c) message.obj;
            if (cVar2 == null || cVar2.m9298a().m9325b() == null || (dVar = f13128f.get(cVar2.m9298a().m9325b())) == null) {
                return false;
            }
            C4263a.m9336a("ColorApiManager", "colorApiClient is not null,will connect");
            dVar.connect();
            return false;
        } else if (i != 1 || (cVar = (AbstractC4281c) message.obj) == null || cVar.m9298a().m9325b() == null || (dVar2 = f13128f.get(cVar.m9298a().m9325b())) == null) {
            return false;
        } else {
            C4263a.m9336a("ColorApiManager", "colorApiClient is not null,will disconnect");
            dVar2.disconnect();
            m9285a(cVar.m9298a().m9325b());
            m9279b(cVar.m9298a().m9325b());
            return false;
        }
    }

    /* renamed from: a */
    public static C4291j m9286a(Context context) {
        if (f13127e == null) {
            synchronized (C4291j.class) {
                if (f13127e == null) {
                    HandlerThread handlerThread = new HandlerThread("ColorApiManager", 9);
                    handlerThread.start();
                    f13127e = new C4291j(context, handlerThread.getLooper());
                }
            }
        }
        return f13127e;
    }

    /* renamed from: a */
    public final void m9281a(AbstractC4281c cVar, C4298a aVar) {
        C4264b.m9332a(cVar, "colorApi not be null");
        C4264b.m9332a(aVar, "clientsettings not be null");
        if (!f13128f.containsKey(cVar.m9298a().m9325b())) {
            C4263a.m9335b("ColorApiManager", "addColorClient");
            C4294k kVar = new C4294k(this.f13130b, cVar.m9298a(), cVar.f13110c, aVar);
            kVar.mo9275a(new C4292a(this, cVar, kVar));
            C4263a.m9336a("TAG", "getClientKey " + cVar.m9298a().m9325b());
            f13128f.put(cVar.m9298a().m9325b(), kVar);
            C4263a.m9335b("ColorApiManager", "handlerConnect");
            Message obtainMessage = this.f13131c.obtainMessage();
            obtainMessage.what = 0;
            obtainMessage.obj = cVar;
            this.f13131c.sendMessage(obtainMessage);
        }
    }

    /* renamed from: a */
    public final void m9283a(AbstractC4281c cVar, AbstractC4284f fVar, Handler handler) {
        AbstractC4282d dVar;
        C4264b.m9332a(cVar, "colorApi not be null");
        if (f13128f.containsKey(cVar.m9298a().m9325b()) && (dVar = f13128f.get(cVar.m9298a().m9325b())) != null) {
            if (cVar.m9294b()) {
                new HandlerC4293b(this, handler == null ? Looper.getMainLooper() : handler.getLooper(), fVar).sendEmptyMessage(0);
            } else {
                dVar.mo9277a(fVar, handler);
            }
        }
    }

    /* renamed from: a */
    public static int m9280a(AbstractC4282d dVar) {
        if (dVar.mo9278a() != null) {
            return dVar.mo9278a().m20173n();
        }
        return -1;
    }

    /* renamed from: a */
    public static boolean m9284a(AbstractC4281c cVar) {
        AbstractC4282d dVar;
        C4264b.m9332a(cVar, "colorApi not be null");
        if (!f13128f.containsKey(cVar.m9298a().m9325b()) || (dVar = f13128f.get(cVar.m9298a().m9325b())) == null) {
            return false;
        }
        return dVar.isConnected();
    }

    /* renamed from: a */
    public static <T> void m9282a(AbstractC4281c cVar, C4285g<T> gVar) {
        AbstractC4282d dVar;
        C4263a.m9335b("ColorApiManager", "addQueue " + cVar.getClass().getSimpleName());
        C4264b.m9332a(cVar, "colorApi not be null");
        if (f13128f.containsKey(cVar.m9298a().m9325b())) {
            AbstractC4282d dVar2 = f13128f.get(cVar.m9298a().m9325b());
            if (dVar2 != null) {
                dVar2.mo9276a(gVar);
            }
        } else if (f13129g.containsKey(cVar.m9298a().m9325b()) && (dVar = f13129g.get(cVar.m9298a().m9325b())) != null && gVar.m9292a() != null) {
            int a = m9280a(dVar);
            gVar.m9292a().mo9247a(gVar.m9289b(), a, C4297a.m9273a(a));
        }
    }

    /* renamed from: a */
    public static void m9285a(C4269a.C4276g gVar) {
        f13128f.remove(gVar);
    }
}
