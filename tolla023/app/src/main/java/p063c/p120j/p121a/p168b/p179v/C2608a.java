package p063c.p120j.p121a.p168b.p179v;

import android.graphics.Typeface;

/* renamed from: c.j.a.b.v.a */
/* loaded from: classes.dex */
public final class C2608a extends AbstractC2616f {

    /* renamed from: a */
    private final Typeface f11826a;

    /* renamed from: b */
    private final AbstractC2609a f11827b;

    /* renamed from: c */
    private boolean f11828c;

    /* renamed from: c.j.a.b.v.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2609a {
        /* renamed from: a */
        void mo10313a(Typeface typeface);
    }

    public C2608a(AbstractC2609a abstractC2609a, Typeface typeface) {
        this.f11826a = typeface;
        this.f11827b = abstractC2609a;
    }

    /* renamed from: d */
    private void m17658d(Typeface typeface) {
        if (!this.f11828c) {
            this.f11827b.mo10313a(typeface);
        }
    }

    @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
    /* renamed from: a */
    public void mo10228a(int i) {
        m17658d(this.f11826a);
    }

    @Override // p063c.p120j.p121a.p168b.p179v.AbstractC2616f
    /* renamed from: b */
    public void mo10227b(Typeface typeface, boolean z) {
        m17658d(typeface);
    }

    /* renamed from: c */
    public void m17659c() {
        this.f11828c = true;
    }
}
