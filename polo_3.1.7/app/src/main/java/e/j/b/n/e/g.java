package e.j.b.n.e;

import e.j.b.o.a;

/* compiled from: Token.java */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: b  reason: collision with root package name */
    public static final g f11047b = new e(null, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final g f11048a;

    public g(g gVar) {
        this.f11048a = gVar;
    }

    public final g a() {
        return this.f11048a;
    }

    public abstract void a(a aVar, byte[] bArr);

    public final g b(int i2, int i3) {
        return new b(this, i2, i3);
    }

    public final g a(int i2, int i3) {
        return new e(this, i2, i3);
    }
}
