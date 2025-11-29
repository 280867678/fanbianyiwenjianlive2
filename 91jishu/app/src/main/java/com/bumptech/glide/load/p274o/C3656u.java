package com.bumptech.glide.load.p274o;

import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.p296l.AbstractC3968c;
import com.bumptech.glide.p295t.p296l.C3959a;
import p006b.p028g.p037k.AbstractC1078e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.u */
/* loaded from: classes.dex */
public final class C3656u<Z> implements AbstractC3658v<Z>, C3959a.AbstractC3965f {

    /* renamed from: a */
    private static final AbstractC1078e<C3656u<?>> f14381a = C3959a.m12933d(20, new C3657a());

    /* renamed from: b */
    private final AbstractC3968c f14382b = AbstractC3968c.m12920a();

    /* renamed from: c */
    private AbstractC3658v<Z> f14383c;

    /* renamed from: d */
    private boolean f14384d;

    /* renamed from: e */
    private boolean f14385e;

    /* renamed from: com.bumptech.glide.load.o.u$a */
    /* loaded from: classes.dex */
    class C3657a implements C3959a.AbstractC3963d<C3656u<?>> {
        C3657a() {
        }

        @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3963d
        /* renamed from: a */
        public C3656u<?> create() {
            return new C3656u<>();
        }
    }

    C3656u() {
    }

    /* renamed from: a */
    private void m13660a(AbstractC3658v<Z> abstractC3658v) {
        this.f14385e = false;
        this.f14384d = true;
        this.f14383c = abstractC3658v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static <Z> C3656u<Z> m13659d(AbstractC3658v<Z> abstractC3658v) {
        C3656u<Z> c3656u = (C3656u) C3956j.m12961d(f14381a.mo12927b());
        c3656u.m13660a(abstractC3658v);
        return c3656u;
    }

    /* renamed from: e */
    private void m13658e() {
        this.f14383c = null;
        f14381a.mo12928a(this);
    }

    @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3965f
    /* renamed from: b */
    public AbstractC3968c mo12926b() {
        return this.f14382b;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<Z> mo13369c() {
        return this.f14383c.mo13369c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public synchronized void m13657f() {
        this.f14382b.mo12918c();
        if (!this.f14384d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f14384d = false;
        if (this.f14385e) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public Z get() {
        return this.f14383c.get();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public int getSize() {
        return this.f14383c.getSize();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public synchronized void recycle() {
        this.f14382b.mo12918c();
        this.f14385e = true;
        if (!this.f14384d) {
            this.f14383c.recycle();
            m13658e();
        }
    }
}
