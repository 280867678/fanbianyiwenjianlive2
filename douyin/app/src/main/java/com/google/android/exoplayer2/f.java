package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.v;

/* compiled from: DefaultMediaClock.java */
/* loaded from: classes.dex */
final class f implements m {
    private final v o0;
    private final a p0;
    @Nullable
    private Renderer q0;
    @Nullable
    private m r0;

    /* compiled from: DefaultMediaClock.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(s sVar);
    }

    public f(a aVar, c cVar) {
        this.p0 = aVar;
        this.o0 = new v(cVar);
    }

    private void f() {
        this.o0.a(this.r0.a());
        s c2 = this.r0.c();
        if (!c2.equals(this.o0.c())) {
            this.o0.a(c2);
            this.p0.a(c2);
        }
    }

    private boolean g() {
        Renderer renderer = this.q0;
        return renderer != null && !renderer.b() && (this.q0.isReady() || !this.q0.f());
    }

    public void a(long j) {
        this.o0.a(j);
    }

    public void b() {
        this.o0.b();
    }

    @Override // com.google.android.exoplayer2.util.m
    public s c() {
        m mVar = this.r0;
        return mVar != null ? mVar.c() : this.o0.c();
    }

    public void d() {
        this.o0.d();
    }

    public long e() {
        if (!g()) {
            return this.o0.a();
        }
        f();
        return this.r0.a();
    }

    public void a(Renderer renderer) {
        if (renderer == this.q0) {
            this.r0 = null;
            this.q0 = null;
        }
    }

    public void b(Renderer renderer) throws ExoPlaybackException {
        m mVar;
        m l = renderer.l();
        if (l != null && l != (mVar = this.r0)) {
            if (mVar == null) {
                this.r0 = l;
                this.q0 = renderer;
                this.r0.a(this.o0.c());
                f();
                return;
            }
            throw ExoPlaybackException.a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    @Override // com.google.android.exoplayer2.util.m
    public long a() {
        if (g()) {
            return this.r0.a();
        }
        return this.o0.a();
    }

    @Override // com.google.android.exoplayer2.util.m
    public s a(s sVar) {
        m mVar = this.r0;
        if (mVar != null) {
            sVar = mVar.a(sVar);
        }
        this.o0.a(sVar);
        this.p0.a(sVar);
        return sVar;
    }
}
