package defpackage;

/* compiled from: Buffer.java */
/* renamed from: za  reason: default package */
/* loaded from: classes.dex */
public abstract class za {
    private int a;

    public void b() {
        this.a = 0;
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

    public final void b(int i) {
        this.a = i | this.a;
    }

    public final void c(int i) {
        this.a = (~i) & this.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean d(int i) {
        return (this.a & i) == i;
    }

    public final void e(int i) {
        this.a = i;
    }
}
