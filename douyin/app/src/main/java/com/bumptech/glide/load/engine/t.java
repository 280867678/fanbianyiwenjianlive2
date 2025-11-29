package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.i.h;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.n.a;
import com.bumptech.glide.util.n.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LockedResource.java */
/* loaded from: classes.dex */
public final class t<Z> implements u<Z>, a.f {
    private static final h.a<t<?>> s0 = com.bumptech.glide.util.n.a.b(20, new a());
    private final c o0 = c.b();
    private u<Z> p0;
    private boolean q0;
    private boolean r0;

    /* compiled from: LockedResource.java */
    /* loaded from: classes.dex */
    class a implements a.d<t<?>> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.util.n.a.d
        public t<?> a() {
            return new t<>();
        }
    }

    t() {
    }

    private void a(u<Z> uVar) {
        this.r0 = false;
        this.q0 = true;
        this.p0 = uVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public static <Z> t<Z> b(u<Z> uVar) {
        t<Z> tVar = (t) k.a(s0.a());
        tVar.a(uVar);
        return tVar;
    }

    private void d() {
        this.p0 = null;
        s0.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c() {
        this.o0.a();
        if (this.q0) {
            this.q0 = false;
            if (this.r0) {
                recycle();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // com.bumptech.glide.util.n.a.f
    @NonNull
    public c f() {
        return this.o0;
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Z get() {
        return this.p0.get();
    }

    @Override // com.bumptech.glide.load.engine.u
    public synchronized void recycle() {
        this.o0.a();
        this.r0 = true;
        if (!this.q0) {
            this.p0.recycle();
            d();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<Z> b() {
        return this.p0.b();
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return this.p0.a();
    }
}
