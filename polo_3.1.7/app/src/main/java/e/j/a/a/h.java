package e.j.a.a;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import e.j.a.a.w0.b0;
import e.j.a.a.w0.g;
import e.j.a.a.w0.q;

/* compiled from: DefaultMediaClock.java */
/* loaded from: classes.dex */
public final class h implements q {

    /* renamed from: b  reason: collision with root package name */
    public final b0 f8918b;

    /* renamed from: c  reason: collision with root package name */
    public final a f8919c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public a0 f8920d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public q f8921e;

    /* compiled from: DefaultMediaClock.java */
    /* loaded from: classes.dex */
    public interface a {
        void onPlaybackParametersChanged(u uVar);
    }

    public h(a aVar, g gVar) {
        this.f8919c = aVar;
        this.f8918b = new b0(gVar);
    }

    public void a(long j) {
        this.f8918b.a(j);
    }

    public void b(a0 a0Var) throws ExoPlaybackException {
        q qVar;
        q k = a0Var.k();
        if (k != null && k != (qVar = this.f8921e)) {
            if (qVar == null) {
                this.f8921e = k;
                this.f8920d = a0Var;
                this.f8921e.a(this.f8918b.b());
                a();
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    public final boolean c() {
        a0 a0Var = this.f8920d;
        return a0Var != null && !a0Var.a() && (this.f8920d.isReady() || !this.f8920d.e());
    }

    @Override // e.j.a.a.w0.q
    public long d() {
        if (c()) {
            return this.f8921e.d();
        }
        return this.f8918b.d();
    }

    public void e() {
        this.f8918b.a();
    }

    public void f() {
        this.f8918b.c();
    }

    public long g() {
        if (!c()) {
            return this.f8918b.d();
        }
        a();
        return this.f8921e.d();
    }

    public void a(a0 a0Var) {
        if (a0Var == this.f8920d) {
            this.f8921e = null;
            this.f8920d = null;
        }
    }

    @Override // e.j.a.a.w0.q
    public u a(u uVar) {
        q qVar = this.f8921e;
        if (qVar != null) {
            uVar = qVar.a(uVar);
        }
        this.f8918b.a(uVar);
        this.f8919c.onPlaybackParametersChanged(uVar);
        return uVar;
    }

    @Override // e.j.a.a.w0.q
    public u b() {
        q qVar = this.f8921e;
        return qVar != null ? qVar.b() : this.f8918b.b();
    }

    public final void a() {
        this.f8918b.a(this.f8921e.d());
        u b2 = this.f8921e.b();
        if (!b2.equals(this.f8918b.b())) {
            this.f8918b.a(b2);
            this.f8919c.onPlaybackParametersChanged(b2);
        }
    }
}
