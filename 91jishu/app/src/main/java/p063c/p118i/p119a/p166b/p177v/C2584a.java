package p063c.p118i.p119a.p166b.p177v;

import android.graphics.Typeface;

/* renamed from: c.i.a.b.v.a */
/* loaded from: classes.dex */
public final class C2584a extends AbstractC2592f {

    /* renamed from: a */
    private final Typeface f11798a;

    /* renamed from: b */
    private final AbstractC2585a f11799b;

    /* renamed from: c */
    private boolean f11800c;

    /* renamed from: c.i.a.b.v.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2585a {
        /* renamed from: a */
        void mo9403a(Typeface typeface);
    }

    public C2584a(AbstractC2585a abstractC2585a, Typeface typeface) {
        this.f11798a = typeface;
        this.f11799b = abstractC2585a;
    }

    /* renamed from: d */
    private void m16651d(Typeface typeface) {
        if (!this.f11800c) {
            this.f11799b.mo9403a(typeface);
        }
    }

    @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
    /* renamed from: a */
    public void mo9318a(int i) {
        m16651d(this.f11798a);
    }

    @Override // p063c.p118i.p119a.p166b.p177v.AbstractC2592f
    /* renamed from: b */
    public void mo9317b(Typeface typeface, boolean z) {
        m16651d(typeface);
    }

    /* renamed from: c */
    public void m16652c() {
        this.f11800c = true;
    }
}
