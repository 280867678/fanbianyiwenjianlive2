package androidx.constraintlayout.solver.widgets;

/* compiled from: Rectangle.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public int f507a;

    /* renamed from: b  reason: collision with root package name */
    public int f508b;

    /* renamed from: c  reason: collision with root package name */
    public int f509c;

    /* renamed from: d  reason: collision with root package name */
    public int f510d;

    public void a(int i, int i2, int i3, int i4) {
        this.f507a = i;
        this.f508b = i2;
        this.f509c = i3;
        this.f510d = i4;
    }

    void b(int i, int i2) {
        this.f507a -= i;
        this.f508b -= i2;
        this.f509c += i * 2;
        this.f510d += i2 * 2;
    }

    boolean a(j jVar) {
        int i;
        int i2;
        int i3 = this.f507a;
        int i4 = jVar.f507a;
        return i3 >= i4 && i3 < i4 + jVar.f509c && (i = this.f508b) >= (i2 = jVar.f508b) && i < i2 + jVar.f510d;
    }

    public int b() {
        return (this.f508b + this.f510d) / 2;
    }

    public boolean a(int i, int i2) {
        int i3;
        int i4 = this.f507a;
        return i >= i4 && i < i4 + this.f509c && i2 >= (i3 = this.f508b) && i2 < i3 + this.f510d;
    }

    public int a() {
        return (this.f507a + this.f509c) / 2;
    }
}
