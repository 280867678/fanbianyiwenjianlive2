package e.e.a.a.d.c;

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
import e.e.a.a.a;
import e.e.a.a.b;
import e.e.a.a.d.c.a;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes.dex */
public abstract class b<T extends IBinder> implements a.f {
    public static final String n = "b";

    /* renamed from: b  reason: collision with root package name */
    public Context f8628b;

    /* renamed from: c  reason: collision with root package name */
    public CapabilityInfo f8629c;

    /* renamed from: d  reason: collision with root package name */
    public Looper f8630d;

    /* renamed from: g  reason: collision with root package name */
    public l f8633g;

    /* renamed from: h  reason: collision with root package name */
    public h f8634h;
    public boolean k;
    public e.e.a.a.b l;

    /* renamed from: a  reason: collision with root package name */
    public volatile int f8627a = 4;

    /* renamed from: e  reason: collision with root package name */
    public b<T>.c f8631e = null;

    /* renamed from: f  reason: collision with root package name */
    public Queue<g> f8632f = new LinkedList();

    /* renamed from: i  reason: collision with root package name */
    public i f8635i = null;
    public int j = 3;
    public IBinder.DeathRecipient m = new C0083b();

    /* renamed from: e.e.a.a.d.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0083b implements IBinder.DeathRecipient {
        public C0083b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            e.e.a.a.c.a.d(b.n, "binderDied()");
            b.this.f8631e = null;
            if (!(b.this.l == null || b.this.l.asBinder() == null || !b.this.l.asBinder().isBinderAlive())) {
                b.this.l.asBinder().unlinkToDeath(b.this.m, 0);
                b.this.l = null;
            }
            if (b.this.k && b.this.f8629c != null) {
                b.this.f8627a = 13;
                b.this.connect();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            e.e.a.a.c.a.b(b.n, "onServiceConnected");
            b.this.l = b.a.a(iBinder);
            try {
                b.this.l.asBinder().linkToDeath(b.this.m, 0);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
            if (b.this.f8629c == null) {
                e.e.a.a.c.a.b(b.n, "handle authenticate");
                b.this.f8634h.sendEmptyMessage(3);
                return;
            }
            e.e.a.a.c.a.b(b.n, "handle reconnect");
            Message obtain = Message.obtain();
            obtain.what = 4;
            b.this.f8634h.sendMessage(obtain);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            e.e.a.a.c.a.d(b.n, "onServiceDisconnected()");
            b.this.f8627a = 13;
            b.this.f8631e = null;
            b.this.l = null;
        }

        public /* synthetic */ c(b bVar, byte b2) {
            this();
        }
    }

    public b(Context context, Looper looper) {
        if (context != null) {
            this.f8628b = context;
            if (looper != null) {
                this.f8630d = looper;
                this.f8634h = h.a(this);
                String str = n;
                StringBuilder sb = new StringBuilder("build client, ");
                sb.append(f() == null ? "" : f());
                e.e.a.a.c.a.b(str, sb.toString());
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    public static Intent h() {
        Intent intent = new Intent("com.coloros.opencapabilityservice");
        e.e.a.a.c.a.a(n, "packageName = ".concat("com.coloros.ocs.opencapabilityservice"));
        intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
        return intent;
    }

    @Override // e.e.a.a.d.c.a.f
    public void connect() {
        a(true);
    }

    @Override // e.e.a.a.d.c.a.f
    public void disconnect() {
        if (this.f8631e != null) {
            e.e.a.a.c.a.c(n, "disconnect service.");
            this.f8629c = null;
            this.f8628b.getApplicationContext().unbindService(this.f8631e);
            this.f8627a = 4;
        }
    }

    public abstract String f();

    @Override // e.e.a.a.d.c.a.f
    public boolean isConnected() {
        return this.f8627a == 1 || this.f8627a == 5;
    }

    public final void b() {
        b<T>.c cVar;
        if (!this.k && (cVar = this.f8631e) != null && cVar != null) {
            e.e.a.a.c.a.b(n, "disconnect service.");
            this.f8628b.getApplicationContext().unbindService(this.f8631e);
            this.f8627a = 5;
            if (!this.k) {
                this.l = null;
            }
        }
    }

    public final void c() {
        while (this.f8632f.size() > 0) {
            e.e.a.a.c.a.b(n, "handleQue");
            b(this.f8632f.poll());
        }
        e.e.a.a.c.a.b(n, "task queue is end");
    }

    public final void d() {
        e.e.a.a.c.a.b(n, "onReconnectSucceed");
        this.f8627a = 1;
        try {
            this.f8629c.a(this.l.b(f(), "1.0.1"));
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        c();
        b();
    }

    public final void e() {
        e.e.a.a.c.a.c(n, "retry");
        int i2 = this.j;
        if (i2 != 0) {
            this.j = i2 - 1;
            a(false);
            return;
        }
        this.f8629c = b(3);
        a(3);
        l lVar = this.f8633g;
        if (lVar != null) {
            lVar.a();
        }
    }

    public final void a(boolean z) {
        if (z) {
            this.j = 3;
        }
        e.e.a.a.c.a.b(n, "connect");
        this.f8627a = 2;
        this.f8631e = new c(this, (byte) 0);
        boolean bindService = this.f8628b.getApplicationContext().bindService(h(), this.f8631e, 1);
        e.e.a.a.c.a.c(n, "connect state ".concat(String.valueOf(bindService)));
        if (!bindService) {
            e();
        }
    }

    /* loaded from: classes.dex */
    public class a extends a.AbstractBinderC0080a {
        public a() {
        }

        @Override // e.e.a.a.a
        public final void a(CapabilityInfo capabilityInfo) {
            e.e.a.a.c.a.b(b.n, "thread authenticate success");
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = capabilityInfo;
            b.this.f8634h.sendMessage(obtain);
        }

        @Override // e.e.a.a.a
        public final void a(int i2) {
            e.e.a.a.c.a.c(b.n, "errorCode ".concat(String.valueOf(i2)));
            Message obtain = Message.obtain();
            obtain.what = 2;
            obtain.arg1 = i2;
            b.this.f8634h.sendMessage(obtain);
        }
    }

    public final void b(g gVar) {
        CapabilityInfo capabilityInfo = this.f8629c;
        if (capabilityInfo != null && capabilityInfo.n() != null) {
            if (this.f8629c.n().n() == 1001) {
                gVar.a(0);
            } else {
                gVar.a(this.f8629c.n().n());
            }
        }
    }

    @Override // e.e.a.a.d.c.a.f
    public AuthResult a() {
        return this.f8629c.n();
    }

    public final void a(Handler handler) {
        i iVar = this.f8635i;
        if (iVar == null) {
            if (handler == null) {
                this.f8635i = new i(this.f8630d, this.f8634h);
            } else {
                this.f8635i = new i(handler.getLooper(), this.f8634h);
            }
        } else if (handler != null && iVar.getLooper() != handler.getLooper()) {
            e.e.a.a.c.a.b(n, "the new handler looper is not the same as the old one.");
        }
    }

    public static CapabilityInfo b(int i2) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i2, new byte[0]));
    }

    @Override // e.e.a.a.d.c.a.f
    public void a(f fVar, Handler handler) {
        CapabilityInfo capabilityInfo = this.f8629c;
        if (capabilityInfo == null || capabilityInfo.n() == null || this.f8629c.n().n() != 1001) {
            a(handler);
            this.f8635i.f8656c = fVar;
        } else if (fVar != null) {
            fVar.onConnectionSucceed();
        }
    }

    @Override // e.e.a.a.d.c.a.f
    public void a(l lVar) {
        this.f8633g = lVar;
    }

    @Override // e.e.a.a.d.c.a.f
    public <T> void a(g<T> gVar) {
        if (!isConnected()) {
            if (this.f8627a == 13) {
                a((g) gVar, true);
            } else {
                a((g) gVar, false);
            }
        } else if (this.k) {
            e.e.a.a.b bVar = this.l;
            if (bVar == null || bVar.asBinder() == null || !this.l.asBinder().isBinderAlive()) {
                a((g) gVar, true);
            } else {
                b(gVar);
            }
        } else {
            b(gVar);
        }
    }

    public final void a(g gVar, boolean z) {
        e.e.a.a.c.a.b(n, "add taskListenerHolder to queue,but whether is connect ".concat(String.valueOf(z)));
        this.f8632f.add(gVar);
        if (z) {
            a(true);
        }
    }

    public final void a(int i2) {
        e.e.a.a.c.a.b(n, "handleAuthenticateFailure");
        if (this.f8635i == null) {
            a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i2;
        this.f8635i.sendMessage(obtain);
    }
}
