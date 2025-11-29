package f;

import d.j.b.d;

/* loaded from: classes.dex */
public abstract class j implements y {

    /* renamed from: b  reason: collision with root package name */
    public final y f3443b;

    public j(y yVar) {
        d.d(yVar, "delegate");
        this.f3443b = yVar;
    }

    @Override // f.y
    public z b() {
        return this.f3443b.b();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f3443b + ')';
    }
}
