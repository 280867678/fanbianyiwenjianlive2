package androidx.constraintlayout.solver.widgets;

/* renamed from: androidx.constraintlayout.solver.widgets.j */
/* loaded from: classes.dex */
public class Rectangle {

    /* renamed from: a */
    public int f3364a;

    /* renamed from: b */
    public int f3365b;

    /* renamed from: c */
    public int f3366c;

    /* renamed from: d */
    public int f3367d;

    /* renamed from: a */
    public void m40778a(int i, int i2, int i3, int i4) {
        this.f3364a = i;
        this.f3365b = i2;
        this.f3366c = i3;
        this.f3367d = i4;
    }

    /* renamed from: a */
    void m40779a(int i, int i2) {
        this.f3364a -= i;
        this.f3365b -= i2;
        this.f3366c += i * 2;
        this.f3367d += i2 * 2;
    }

    /* renamed from: a */
    boolean m40777a(Rectangle jVar) {
        int i;
        int i2;
        int i3 = this.f3364a;
        int i4 = jVar.f3364a;
        return i3 >= i4 && i3 < i4 + jVar.f3366c && (i = this.f3365b) >= (i2 = jVar.f3365b) && i < i2 + jVar.f3367d;
    }

    /* renamed from: b */
    public boolean m40775b(int i, int i2) {
        int i3;
        int i4 = this.f3364a;
        return i >= i4 && i < i4 + this.f3366c && i2 >= (i3 = this.f3365b) && i2 < i3 + this.f3367d;
    }

    /* renamed from: a */
    public int m40780a() {
        return (this.f3364a + this.f3366c) / 2;
    }

    /* renamed from: b */
    public int m40776b() {
        return (this.f3365b + this.f3367d) / 2;
    }
}
