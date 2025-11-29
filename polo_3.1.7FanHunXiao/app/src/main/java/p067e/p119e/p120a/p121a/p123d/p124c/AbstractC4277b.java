package p067e.p119e.p120a.p121a.p123d.p124c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.CapabilityInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import p067e.p119e.p120a.p121a.AbstractC4258a;
import p067e.p119e.p120a.p121a.AbstractC4260b;
import p067e.p119e.p120a.p121a.p122c.C4263a;
import p067e.p119e.p120a.p121a.p123d.p124c.C4269a;

/* renamed from: e.e.a.a.d.c.b */
/* loaded from: classes.dex */
public abstract class AbstractC4277b<T extends IBinder> implements C4269a.AbstractC4275f {

    /* renamed from: n */
    public static final String f13091n = "b";

    /* renamed from: b */
    public Context f13093b;

    /* renamed from: c */
    public CapabilityInfo f13094c;

    /* renamed from: d */
    public Looper f13095d;

    /* renamed from: g */
    public AbstractC4295l f13098g;

    /* renamed from: h */
    public HandlerC4289h f13099h;

    /* renamed from: k */
    public boolean f13102k;

    /* renamed from: l */
    public AbstractC4260b f13103l;

    /* renamed from: a */
    public volatile int f13092a = 4;

    /* renamed from: e */
    public AbstractC4277b<T>.ServiceConnectionC4280c f13096e = null;

    /* renamed from: f */
    public Queue<C4285g> f13097f = new LinkedList();

    /* renamed from: i */
    public HandlerC4290i f13100i = null;

    /* renamed from: j */
    public int f13101j = 3;

    /* renamed from: m */
    public IBinder.DeathRecipient f13104m = new C4279b();

    /* renamed from: e.e.a.a.d.c.b$b */
    /* loaded from: classes.dex */
    public class C4279b implements IBinder.DeathRecipient {
        public C4279b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C4263a.m9333d(AbstractC4277b.f13091n, "binderDied()");
            AbstractC4277b.this.f13096e = null;
            if (!(AbstractC4277b.this.f13103l == null || AbstractC4277b.this.f13103l.asBinder() == null || !AbstractC4277b.this.f13103l.asBinder().isBinderAlive())) {
                AbstractC4277b.this.f13103l.asBinder().unlinkToDeath(AbstractC4277b.this.f13104m, 0);
                AbstractC4277b.this.f13103l = null;
            }
            if (AbstractC4277b.this.f13102k && AbstractC4277b.this.f13094c != null) {
                AbstractC4277b.this.f13092a = 13;
                AbstractC4277b.this.connect();
            }
        }
    }

    /* renamed from: e.e.a.a.d.c.b$c */
    /* loaded from: classes.dex */
    public class ServiceConnectionC4280c implements ServiceConnection {
        public ServiceConnectionC4280c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C4263a.m9335b(AbstractC4277b.f13091n, "onServiceConnected");
            AbstractC4277b.this.f13103l = AbstractC4260b.AbstractBinderC4261a.m9341a(iBinder);
            try {
                AbstractC4277b.this.f13103l.asBinder().linkToDeath(AbstractC4277b.this.f13104m, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (AbstractC4277b.this.f13094c == null) {
                C4263a.m9335b(AbstractC4277b.f13091n, "handle authenticate");
                AbstractC4277b.this.f13099h.sendEmptyMessage(3);
                return;
            }
            C4263a.m9335b(AbstractC4277b.f13091n, "handle reconnect");
            Message obtain = Message.obtain();
            obtain.what = 4;
            AbstractC4277b.this.f13099h.sendMessage(obtain);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C4263a.m9333d(AbstractC4277b.f13091n, "onServiceDisconnected()");
            AbstractC4277b.this.f13092a = 13;
            AbstractC4277b.this.f13096e = null;
            AbstractC4277b.this.f13103l = null;
        }

        public /* synthetic */ ServiceConnectionC4280c(AbstractC4277b bVar, byte b) {
            this();
        }
    }

    public AbstractC4277b(Context context, Looper looper) {
        if (context != null) {
            this.f13093b = context;
            if (looper != null) {
                this.f13095d = looper;
                this.f13099h = HandlerC4289h.m9288a(this);
                String str = f13091n;
                StringBuilder sb = new StringBuilder("build client, ");
                sb.append(mo9264f() == null ? "" : mo9264f());
                C4263a.m9335b(str, sb.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    /* renamed from: h */
    public static Intent m9301h() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        C4263a.m9336a(f13091n, "packageName = ".concat("com.coloros.ocs.opencapabilityservice"));
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    public void connect() {
        m9315a(true);
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    public void disconnect() {
        if (this.f13096e != null) {
            C4263a.m9334c(f13091n, "disconnect service.");
            this.f13094c = null;
            this.f13093b.getApplicationContext().unbindService(this.f13096e);
            this.f13092a = 4;
        }
    }

    /* renamed from: f */
    public abstract String mo9264f();

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    public boolean isConnected() {
        return this.f13092a == 1 || this.f13092a == 5;
    }

    /* renamed from: b */
    public final void m9314b() {
        AbstractC4277b<T>.ServiceConnectionC4280c cVar;
        if (!this.f13102k && (cVar = this.f13096e) != null && cVar != null) {
            C4263a.m9335b(f13091n, "disconnect service.");
            this.f13093b.getApplicationContext().unbindService(this.f13096e);
            this.f13092a = 5;
            if (!this.f13102k) {
                this.f13103l = null;
            }
        }
    }

    /* renamed from: c */
    public final void m9310c() {
        while (this.f13097f.size() > 0) {
            C4263a.m9335b(f13091n, "handleQue");
            m9311b(this.f13097f.poll());
        }
        C4263a.m9335b(f13091n, "task queue is end");
    }

    /* renamed from: d */
    public final void m9308d() {
        C4263a.m9335b(f13091n, "onReconnectSucceed");
        this.f13092a = 1;
        try {
            this.f13094c.m20172a(this.f13103l.mo9339b(mo9264f(), "1.0.1"));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        m9310c();
        m9314b();
    }

    /* renamed from: e */
    public final void m9306e() {
        C4263a.m9334c(f13091n, "retry");
        int i = this.f13101j;
        if (i != 0) {
            this.f13101j = i - 1;
            m9315a(false);
            return;
        }
        this.f13094c = m9313b(3);
        m9323a(3);
        AbstractC4295l lVar = this.f13098g;
        if (lVar != null) {
            lVar.mo9274a();
        }
    }

    /* renamed from: a */
    public final void m9315a(boolean z) {
        if (z) {
            this.f13101j = 3;
        }
        C4263a.m9335b(f13091n, "connect");
        this.f13092a = 2;
        this.f13096e = new ServiceConnectionC4280c(this, (byte) 0);
        boolean bindService = this.f13093b.getApplicationContext().bindService(m9301h(), this.f13096e, 1);
        C4263a.m9334c(f13091n, "connect state ".concat(String.valueOf(bindService)));
        if (!bindService) {
            m9306e();
        }
    }

    /* renamed from: e.e.a.a.d.c.b$a */
    /* loaded from: classes.dex */
    public class BinderC4278a extends AbstractC4258a.AbstractBinderC4259a {
        public BinderC4278a() {
        }

        @Override // p067e.p119e.p120a.p121a.AbstractC4258a
        /* renamed from: a */
        public final void mo9299a(CapabilityInfo capabilityInfo) {
            C4263a.m9335b(AbstractC4277b.f13091n, "thread authenticate success");
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = capabilityInfo;
            AbstractC4277b.this.f13099h.sendMessage(obtain);
        }

        @Override // p067e.p119e.p120a.p121a.AbstractC4258a
        /* renamed from: a */
        public final void mo9300a(int i) {
            C4263a.m9334c(AbstractC4277b.f13091n, "errorCode ".concat(String.valueOf(i)));
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.arg1 = i;
            AbstractC4277b.this.f13099h.sendMessage(obtain);
        }
    }

    /* renamed from: b */
    public final void m9311b(C4285g gVar) {
        CapabilityInfo capabilityInfo = this.f13094c;
        if (capabilityInfo != null && capabilityInfo.m20171n() != null) {
            if (this.f13094c.m20171n().m20173n() == 1001) {
                gVar.m9291a(0);
            } else {
                gVar.m9291a(this.f13094c.m20171n().m20173n());
            }
        }
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    /* renamed from: a */
    public AuthResult mo9324a() {
        return this.f13094c.m20171n();
    }

    /* renamed from: a */
    public final void m9322a(Handler handler) {
        HandlerC4290i iVar = this.f13100i;
        if (iVar == null) {
            if (handler == null) {
                this.f13100i = new HandlerC4290i(this.f13095d, this.f13099h);
            } else {
                this.f13100i = new HandlerC4290i(handler.getLooper(), this.f13099h);
            }
        } else if (handler != null && iVar.getLooper() != handler.getLooper()) {
            C4263a.m9335b(f13091n, "the new handler looper is not the same as the old one.");
        }
    }

    /* renamed from: b */
    public static CapabilityInfo m9313b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    /* renamed from: a */
    public void mo9319a(AbstractC4284f fVar, Handler handler) {
        CapabilityInfo capabilityInfo = this.f13094c;
        if (capabilityInfo == null || capabilityInfo.m20171n() == null || this.f13094c.m20171n().m20173n() != 1001) {
            m9322a(handler);
            this.f13100i.f13125c = fVar;
        } else if (fVar != null) {
            fVar.onConnectionSucceed();
        }
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    /* renamed from: a */
    public void mo9316a(AbstractC4295l lVar) {
        this.f13098g = lVar;
    }

    @Override // p067e.p119e.p120a.p121a.p123d.p124c.C4269a.AbstractC4275f
    /* renamed from: a */
    public <T> void mo9318a(C4285g<T> gVar) {
        if (!isConnected()) {
            if (this.f13092a == 13) {
                m9317a((C4285g) gVar, true);
            } else {
                m9317a((C4285g) gVar, false);
            }
        } else if (this.f13102k) {
            AbstractC4260b bVar = this.f13103l;
            if (bVar == null || bVar.asBinder() == null || !this.f13103l.asBinder().isBinderAlive()) {
                m9317a((C4285g) gVar, true);
            } else {
                m9311b(gVar);
            }
        } else {
            m9311b(gVar);
        }
    }

    /* renamed from: a */
    public final void m9317a(C4285g gVar, boolean z) {
        C4263a.m9335b(f13091n, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.f13097f.add(gVar);
        if (z) {
            m9315a(true);
        }
    }

    /* renamed from: a */
    public final void m9323a(int i) {
        C4263a.m9335b(f13091n, "handleAuthenticateFailure");
        if (this.f13100i == null) {
            m9322a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.f13100i.sendMessage(obtain);
    }
}
