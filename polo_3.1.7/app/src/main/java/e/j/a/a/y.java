package e.j.a.a;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import e.j.a.a.w0.e;

/* compiled from: PlayerMessage.java */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final b f10983a;

    /* renamed from: b  reason: collision with root package name */
    public final a f10984b;

    /* renamed from: c  reason: collision with root package name */
    public final g0 f10985c;

    /* renamed from: d  reason: collision with root package name */
    public int f10986d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public Object f10987e;

    /* renamed from: f  reason: collision with root package name */
    public Handler f10988f;

    /* renamed from: g  reason: collision with root package name */
    public int f10989g;

    /* renamed from: h  reason: collision with root package name */
    public long f10990h = -9223372036854775807L;

    /* renamed from: i  reason: collision with root package name */
    public boolean f10991i = true;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /* compiled from: PlayerMessage.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(y yVar);
    }

    /* compiled from: PlayerMessage.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(int i2, @Nullable Object obj) throws ExoPlaybackException;
    }

    public y(a aVar, b bVar, g0 g0Var, int i2, Handler handler) {
        this.f10984b = aVar;
        this.f10983a = bVar;
        this.f10985c = g0Var;
        this.f10988f = handler;
        this.f10989g = i2;
    }

    public y a(int i2) {
        e.b(!this.j);
        this.f10986d = i2;
        return this;
    }

    public boolean b() {
        return this.f10991i;
    }

    public Handler c() {
        return this.f10988f;
    }

    @Nullable
    public Object d() {
        return this.f10987e;
    }

    public long e() {
        return this.f10990h;
    }

    public b f() {
        return this.f10983a;
    }

    public g0 g() {
        return this.f10985c;
    }

    public int h() {
        return this.f10986d;
    }

    public int i() {
        return this.f10989g;
    }

    public synchronized boolean j() {
        return this.m;
    }

    public y k() {
        e.b(!this.j);
        if (this.f10990h == -9223372036854775807L) {
            e.a(this.f10991i);
        }
        this.j = true;
        this.f10984b.a(this);
        return this;
    }

    public y a(@Nullable Object obj) {
        e.b(!this.j);
        this.f10987e = obj;
        return this;
    }

    public synchronized boolean a() throws InterruptedException {
        e.b(this.j);
        e.b(this.f10988f.getLooper().getThread() != Thread.currentThread());
        while (!this.l) {
            wait();
        }
        return this.k;
    }

    public synchronized void a(boolean z) {
        this.k = z | this.k;
        this.l = true;
        notifyAll();
    }
}
