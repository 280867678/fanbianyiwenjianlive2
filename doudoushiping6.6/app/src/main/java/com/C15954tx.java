package com;

import arm.f9;
import arm.j7;
import arm.z8;

/* compiled from: ۖۢۖۢۖۖۢۢۖۢۖۢۢۖۢۖۢۖۢۢۖۢۖۢۢۖۖۖۖۢ */
/* renamed from: com.tx */
/* loaded from: classes6.dex */
public class C15954tx<Z> implements f9<Z> {

    /* renamed from: a */
    public final boolean f49482a;

    /* renamed from: b */
    public final boolean f49483b;

    /* renamed from: c */
    public final f9<Z> f49484c;

    /* renamed from: d */
    public final AbstractC11363pw f49485d;

    /* renamed from: e */
    public final AbstractC4545dz f49486e;

    /* renamed from: f */
    public int f49487f;

    /* renamed from: g */
    public boolean f49488g;

    public C15954tx(f9<Z> f9Var, boolean z, boolean z2, j7 j7Var, z8.a aVar) {
        C11458rl.m33503a(f9Var, "Argument must not be null");
        this.f49484c = f9Var;
        this.f49482a = z;
        this.f49483b = z2;
        this.f49486e = j7Var;
        C11458rl.m33503a(aVar, "Argument must not be null");
        this.f49485d = aVar;
    }

    /* renamed from: a */
    public synchronized void m24764a() {
        if (!this.f49488g) {
            this.f49487f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    /* renamed from: b */
    public int m24763b() {
        return this.f49484c.mo67803b();
    }

    /* renamed from: c */
    public Class<Z> m24762c() {
        return this.f49484c.mo67802c();
    }

    /* renamed from: d */
    public Z m24761d() {
        return (Z) this.f49484c.mo67801d();
    }

    /* renamed from: e */
    public synchronized void m24760e() {
        if (this.f49487f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f49488g) {
            this.f49488g = true;
            if (this.f49483b) {
                this.f49484c.mo67800e();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    /* renamed from: f */
    public void m24759f() {
        boolean z;
        synchronized (this) {
            if (this.f49487f > 0) {
                z = true;
                int i = this.f49487f - 1;
                this.f49487f = i;
                if (i != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.f49485d.mo33747a(this.f49486e, this);
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f49482a + ", listener=" + this.f49485d + ", key=" + this.f49486e + ", acquired=" + this.f49487f + ", isRecycled=" + this.f49488g + ", resource=" + this.f49484c + '}';
    }
}
