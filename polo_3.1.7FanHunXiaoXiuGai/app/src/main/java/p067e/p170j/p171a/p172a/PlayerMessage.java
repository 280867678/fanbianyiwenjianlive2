package p067e.p170j.p171a.p172a;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.y */
/* loaded from: classes.dex */
public final class PlayerMessage {

    /* renamed from: a */
    public final AbstractC4668b f16601a;

    /* renamed from: b */
    public final AbstractC4667a f16602b;

    /* renamed from: c */
    public final Timeline f16603c;

    /* renamed from: d */
    public int f16604d;
    @Nullable

    /* renamed from: e */
    public Object f16605e;

    /* renamed from: f */
    public Handler f16606f;

    /* renamed from: g */
    public int f16607g;

    /* renamed from: h */
    public long f16608h = -9223372036854775807L;

    /* renamed from: i */
    public boolean f16609i = true;

    /* renamed from: j */
    public boolean f16610j;

    /* renamed from: k */
    public boolean f16611k;

    /* renamed from: l */
    public boolean f16612l;

    /* renamed from: m */
    public boolean f16613m;

    /* compiled from: PlayerMessage.java */
    /* renamed from: e.j.a.a.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC4667a {
        /* renamed from: a */
        void mo5940a(PlayerMessage yVar);
    }

    /* compiled from: PlayerMessage.java */
    /* renamed from: e.j.a.a.y$b */
    /* loaded from: classes.dex */
    public interface AbstractC4668b {
        /* renamed from: a */
        void mo5939a(int i, @Nullable Object obj) throws ExoPlaybackException;
    }

    public PlayerMessage(AbstractC4667a aVar, AbstractC4668b bVar, Timeline g0Var, int i, Handler handler) {
        this.f16602b = aVar;
        this.f16601a = bVar;
        this.f16603c = g0Var;
        this.f16606f = handler;
        this.f16607g = i;
    }

    /* renamed from: a */
    public PlayerMessage m5953a(int i) {
        Assertions.m6341b(!this.f16610j);
        this.f16604d = i;
        return this;
    }

    /* renamed from: b */
    public boolean m5950b() {
        return this.f16609i;
    }

    /* renamed from: c */
    public Handler m5949c() {
        return this.f16606f;
    }

    @Nullable
    /* renamed from: d */
    public Object m5948d() {
        return this.f16605e;
    }

    /* renamed from: e */
    public long m5947e() {
        return this.f16608h;
    }

    /* renamed from: f */
    public AbstractC4668b m5946f() {
        return this.f16601a;
    }

    /* renamed from: g */
    public Timeline m5945g() {
        return this.f16603c;
    }

    /* renamed from: h */
    public int m5944h() {
        return this.f16604d;
    }

    /* renamed from: i */
    public int m5943i() {
        return this.f16607g;
    }

    /* renamed from: j */
    public synchronized boolean m5942j() {
        return this.f16613m;
    }

    /* renamed from: k */
    public PlayerMessage m5941k() {
        Assertions.m6341b(!this.f16610j);
        if (this.f16608h == -9223372036854775807L) {
            Assertions.m6343a(this.f16609i);
        }
        this.f16610j = true;
        this.f16602b.mo5940a(this);
        return this;
    }

    /* renamed from: a */
    public PlayerMessage m5952a(@Nullable Object obj) {
        Assertions.m6341b(!this.f16610j);
        this.f16605e = obj;
        return this;
    }

    /* renamed from: a */
    public synchronized boolean m5954a() throws InterruptedException {
        Assertions.m6341b(this.f16610j);
        Assertions.m6341b(this.f16606f.getLooper().getThread() != Thread.currentThread());
        while (!this.f16612l) {
            wait();
        }
        return this.f16611k;
    }

    /* renamed from: a */
    public synchronized void m5951a(boolean z) {
        this.f16611k = z | this.f16611k;
        this.f16612l = true;
        notifyAll();
    }
}
