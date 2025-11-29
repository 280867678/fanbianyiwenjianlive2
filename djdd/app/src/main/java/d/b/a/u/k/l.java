package d.b.a.u.k;

import a.b.a.g0;

/* compiled from: SimpleTarget.java */
/* loaded from: classes.dex */
public abstract class l<Z> extends b<Z> {

    /* renamed from: b  reason: collision with root package name */
    private final int f7210b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7211c;

    public l() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // d.b.a.u.k.n
    public void a(@g0 m mVar) {
    }

    @Override // d.b.a.u.k.n
    public final void b(@g0 m mVar) {
        if (d.b.a.w.l.b(this.f7210b, this.f7211c)) {
            mVar.a(this.f7210b, this.f7211c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f7210b + " and height: " + this.f7211c + ", either provide dimensions in the constructor or call override()");
    }

    public l(int i2, int i3) {
        this.f7210b = i2;
        this.f7211c = i3;
    }
}
