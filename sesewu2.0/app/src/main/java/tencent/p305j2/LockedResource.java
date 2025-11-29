package tencent.p305j2;

import java.util.Objects;
import tencent.p150e3.FactoryPools;
import tencent.p150e3.StateVerifier;
import tencent.p427n0.Pools;

/* renamed from: tencent.j2.v */
/* loaded from: classes.dex */
public final class LockedResource<Z> implements Resource<Z>, FactoryPools.AbstractC1691d {

    /* renamed from: e */
    public static final Pools<LockedResource<?>> f11337e = FactoryPools.m8952a(20, new C2564a());

    /* renamed from: a */
    public final StateVerifier f11338a = new StateVerifier.C1696b();

    /* renamed from: b */
    public Resource<Z> f11339b;

    /* renamed from: c */
    public boolean f11340c;

    /* renamed from: d */
    public boolean f11341d;

    /* compiled from: LockedResource.java */
    /* renamed from: tencent.j2.v$a */
    /* loaded from: classes.dex */
    public class C2564a implements FactoryPools.AbstractC1689b<LockedResource<?>> {
        @Override // tencent.p150e3.FactoryPools.AbstractC1689b
        /* renamed from: a */
        public LockedResource<?> mo7249a() {
            return new LockedResource<>();
        }
    }

    /* renamed from: a */
    public static <Z> LockedResource<Z> m7892a(Resource<Z> wVar) {
        LockedResource<Z> vVar = (LockedResource<Z>) f11337e.mo6910b();
        Objects.requireNonNull(vVar, "Argument must not be null");
        vVar.f11341d = false;
        vVar.f11340c = true;
        vVar.f11339b = wVar;
        return vVar;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<Z> mo3144b() {
        return this.f11339b.mo3144b();
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public synchronized void mo3143c() {
        this.f11338a.mo8950a();
        this.f11341d = true;
        if (!this.f11340c) {
            this.f11339b.mo3143c();
            this.f11339b = null;
            f11337e.mo6911a(this);
        }
    }

    /* renamed from: d */
    public synchronized void m7891d() {
        this.f11338a.mo8950a();
        if (this.f11340c) {
            this.f11340c = false;
            if (this.f11341d) {
                mo3143c();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    @Override // tencent.p150e3.FactoryPools.AbstractC1691d
    /* renamed from: g */
    public StateVerifier mo7248g() {
        return this.f11338a;
    }

    @Override // tencent.p305j2.Resource
    public Z get() {
        return this.f11339b.get();
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        return this.f11339b.getSize();
    }
}
