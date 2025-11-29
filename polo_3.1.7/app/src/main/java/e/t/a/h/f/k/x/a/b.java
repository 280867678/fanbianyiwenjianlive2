package e.t.a.h.f.k.x.a;

/* compiled from: NumericWheelAdapter.java */
/* loaded from: classes2.dex */
public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public int f13665a;

    /* renamed from: b  reason: collision with root package name */
    public int f13666b;

    public b(int i2, int i3) {
        this.f13665a = i2;
        this.f13666b = i3;
    }

    @Override // e.t.a.h.f.k.x.a.c
    public int a() {
        return (this.f13666b - this.f13665a) + 1;
    }

    @Override // e.t.a.h.f.k.x.a.c
    public Object getItem(int i2) {
        if (i2 < 0 || i2 >= a()) {
            return 0;
        }
        return Integer.valueOf(this.f13665a + i2);
    }
}
