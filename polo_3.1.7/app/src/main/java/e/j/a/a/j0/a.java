package e.j.a.a.j0;

/* compiled from: Buffer.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: b  reason: collision with root package name */
    public int f9074b;

    public void b() {
        this.f9074b = 0;
    }

    public final boolean c() {
        return d(Integer.MIN_VALUE);
    }

    public final boolean d() {
        return d(4);
    }

    public final boolean e() {
        return d(1);
    }

    public final void b(int i2) {
        this.f9074b = i2 | this.f9074b;
    }

    public final void c(int i2) {
        this.f9074b = (i2 ^ (-1)) & this.f9074b;
    }

    public final boolean d(int i2) {
        return (this.f9074b & i2) == i2;
    }

    public final void e(int i2) {
        this.f9074b = i2;
    }
}
