package tencent.p305j2;

import java.util.Objects;
import tencent.p212g2.Key;

/* renamed from: tencent.j2.q */
/* loaded from: classes.dex */
public class EngineResource<Z> implements Resource<Z> {

    /* renamed from: a */
    public final boolean f11322a;

    /* renamed from: b */
    public final boolean f11323b;

    /* renamed from: c */
    public final Resource<Z> f11324c;

    /* renamed from: d */
    public final AbstractC2562a f11325d;

    /* renamed from: e */
    public final Key f11326e;

    /* renamed from: f */
    public int f11327f;

    /* renamed from: g */
    public boolean f11328g;

    /* compiled from: EngineResource.java */
    /* renamed from: tencent.j2.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC2562a {
        /* renamed from: a */
        void mo7904a(Key mVar, EngineResource<?> qVar);
    }

    public EngineResource(Resource<Z> wVar, boolean z, boolean z2, Key mVar, AbstractC2562a aVar) {
        Objects.requireNonNull(wVar, "Argument must not be null");
        this.f11324c = wVar;
        this.f11322a = z;
        this.f11323b = z2;
        this.f11326e = mVar;
        Objects.requireNonNull(aVar, "Argument must not be null");
        this.f11325d = aVar;
    }

    /* renamed from: a */
    public synchronized void m7906a() {
        if (!this.f11328g) {
            this.f11327f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<Z> mo3144b() {
        return this.f11324c.mo3144b();
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public synchronized void mo3143c() {
        if (this.f11327f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f11328g) {
            this.f11328g = true;
            if (this.f11323b) {
                this.f11324c.mo3143c();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    /* renamed from: d */
    public void m7905d() {
        boolean z;
        synchronized (this) {
            int i = this.f11327f;
            if (i > 0) {
                z = true;
                int i2 = i - 1;
                this.f11327f = i2;
                if (i2 != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            this.f11325d.mo7904a(this.f11326e, this);
        }
    }

    @Override // tencent.p305j2.Resource
    public Z get() {
        return this.f11324c.get();
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        return this.f11324c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f11322a + ", listener=" + this.f11325d + ", key=" + this.f11326e + ", acquired=" + this.f11327f + ", isRecycled=" + this.f11328g + ", resource=" + this.f11324c + '}';
    }
}
