package b.b.a.a.u;

import android.graphics.Typeface;
import b.b.a.a.r.b;
import b.b.a.a.r.c;

/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: a  reason: collision with root package name */
    public final Typeface f2307a;

    /* renamed from: b  reason: collision with root package name */
    public final AbstractC0046a f2308b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2309c;

    /* renamed from: b.b.a.a.u.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0046a {
    }

    public a(AbstractC0046a aVar, Typeface typeface) {
        this.f2307a = typeface;
        this.f2308b = aVar;
    }

    @Override // b.b.a.a.u.d
    public void a(int i) {
        c(this.f2307a);
    }

    @Override // b.b.a.a.u.d
    public void b(Typeface typeface, boolean z) {
        c(typeface);
    }

    public final void c(Typeface typeface) {
        if (!this.f2309c) {
            c cVar = ((b) this.f2308b).f2236a;
            a aVar = cVar.v;
            boolean z = true;
            if (aVar != null) {
                aVar.f2309c = true;
            }
            if (cVar.s != typeface) {
                cVar.s = typeface;
            } else {
                z = false;
            }
            if (z) {
                cVar.k();
            }
        }
    }
}
