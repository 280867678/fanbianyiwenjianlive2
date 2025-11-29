package f;

import d.j.b.d;

/* loaded from: classes.dex */
public abstract class i implements w {

    /* renamed from: b  reason: collision with root package name */
    public final w f3442b;

    public i(w wVar) {
        d.d(wVar, "delegate");
        this.f3442b = wVar;
    }

    @Override // f.w
    public z b() {
        return this.f3442b.b();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f3442b + ')';
    }
}
