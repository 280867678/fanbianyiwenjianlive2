package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.util.k;

/* compiled from: EngineResource.java */
/* loaded from: classes.dex */
class p<Z> implements u<Z> {
    private final boolean o0;
    private final boolean p0;
    private final u<Z> q0;
    private final a r0;
    private final c s0;
    private int t0;
    private boolean u0;

    /* compiled from: EngineResource.java */
    /* loaded from: classes.dex */
    interface a {
        void a(c cVar, p<?> pVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(u<Z> uVar, boolean z, boolean z2, c cVar, a aVar) {
        this.q0 = (u) k.a(uVar);
        this.o0 = z;
        this.p0 = z2;
        this.s0 = cVar;
        this.r0 = (a) k.a(aVar);
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return this.q0.a();
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<Z> b() {
        return this.q0.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c() {
        if (!this.u0) {
            this.t0++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u<Z> d() {
        return this.q0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.o0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        boolean z;
        synchronized (this) {
            if (this.t0 > 0) {
                z = true;
                int i = this.t0 - 1;
                this.t0 = i;
                if (i != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.r0.a(this.s0, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Z get() {
        return this.q0.get();
    }

    @Override // com.bumptech.glide.load.engine.u
    public synchronized void recycle() {
        if (this.t0 > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.u0) {
            this.u0 = true;
            if (this.p0) {
                this.q0.recycle();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.o0 + ", listener=" + this.r0 + ", key=" + this.s0 + ", acquired=" + this.t0 + ", isRecycled=" + this.u0 + ", resource=" + this.q0 + '}';
    }
}
