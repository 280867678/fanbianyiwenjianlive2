package androidx.constraintlayout.solver.widgets;

/* renamed from: androidx.constraintlayout.solver.widgets.k */
/* loaded from: classes.dex */
public class Rectangle {

    /* renamed from: a */
    public int f2261a;

    /* renamed from: b */
    public int f2262b;

    /* renamed from: c */
    public int f2263c;

    /* renamed from: d */
    public int f2264d;

    /* renamed from: a */
    public void m36765a(int i, int i2, int i3, int i4) {
        this.f2261a = i;
        this.f2262b = i2;
        this.f2263c = i3;
        this.f2264d = i4;
    }

    /* renamed from: a */
    void m36766a(int i, int i2) {
        this.f2261a -= i;
        this.f2262b -= i2;
        this.f2263c += i * 2;
        this.f2264d += i2 * 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36764a(Rectangle kVar) {
        int i;
        int i2;
        int i3 = this.f2261a;
        int i4 = kVar.f2261a;
        return i3 >= i4 && i3 < i4 + kVar.f2263c && (i = this.f2262b) >= (i2 = kVar.f2262b) && i < i2 + kVar.f2264d;
    }

    /* renamed from: b */
    public boolean m36762b(int i, int i2) {
        int i3;
        int i4 = this.f2261a;
        return i >= i4 && i < i4 + this.f2263c && i2 >= (i3 = this.f2262b) && i2 < i3 + this.f2264d;
    }

    /* renamed from: a */
    public int m36767a() {
        return (this.f2261a + this.f2263c) / 2;
    }

    /* renamed from: b */
    public int m36763b() {
        return (this.f2262b + this.f2264d) / 2;
    }
}
