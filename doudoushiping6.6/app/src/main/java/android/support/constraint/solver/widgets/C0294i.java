package android.support.constraint.solver.widgets;

/* renamed from: android.support.constraint.solver.widgets.i */
/* loaded from: classes3.dex */
public class C0294i {

    /* renamed from: a */
    public int f922a;

    /* renamed from: b */
    public int f923b;

    /* renamed from: c */
    public int f924c;

    /* renamed from: d */
    public int f925d;

    /* renamed from: a */
    public void m71721a(int i, int i2, int i3, int i4) {
        this.f922a = i;
        this.f923b = i2;
        this.f924c = i3;
        this.f925d = i4;
    }

    /* renamed from: a */
    void m71722a(int i, int i2) {
        this.f922a -= i;
        this.f923b -= i2;
        this.f924c += i * 2;
        this.f925d += i2 * 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m71720a(C0294i iVar) {
        int i;
        int i2;
        int i3 = this.f922a;
        int i4 = iVar.f922a;
        return i3 >= i4 && i3 < i4 + iVar.f924c && (i = this.f923b) >= (i2 = iVar.f923b) && i < i2 + iVar.f925d;
    }

    /* renamed from: b */
    public boolean m71718b(int i, int i2) {
        int i3;
        int i4 = this.f922a;
        return i >= i4 && i < i4 + this.f924c && i2 >= (i3 = this.f923b) && i2 < i3 + this.f925d;
    }

    /* renamed from: a */
    public int m71723a() {
        return (this.f922a + this.f924c) / 2;
    }

    /* renamed from: b */
    public int m71719b() {
        return (this.f923b + this.f925d) / 2;
    }
}
