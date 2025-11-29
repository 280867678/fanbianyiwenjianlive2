package p063c.p118i.p119a.p166b.p177v;

import android.graphics.Typeface;

/* renamed from: c.i.a.b.v.a */
/* loaded from: classes.dex */
public final class C2566a extends AbstractC2574f {

    /* renamed from: a */
    private final Typeface f11792a;

    /* renamed from: b */
    private final AbstractC2567a f11793b;

    /* renamed from: c */
    private boolean f11794c;

    /* renamed from: c.i.a.b.v.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2567a {
        /* renamed from: a */
        void mo9247a(Typeface typeface);
    }

    public C2566a(AbstractC2567a abstractC2567a, Typeface typeface) {
        this.f11792a = typeface;
        this.f11793b = abstractC2567a;
    }

    /* renamed from: d */
    private void m12764d(Typeface typeface) {
        if (!this.f11794c) {
            this.f11793b.mo9247a(typeface);
        }
    }

    @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
    /* renamed from: a */
    public void mo9244a(int i) {
        m12764d(this.f11792a);
    }

    @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2574f
    /* renamed from: b */
    public void mo9245b(Typeface typeface, boolean z) {
        m12764d(typeface);
    }

    /* renamed from: c */
    public void mo9246c() {
        this.f11794c = true;
    }
}
