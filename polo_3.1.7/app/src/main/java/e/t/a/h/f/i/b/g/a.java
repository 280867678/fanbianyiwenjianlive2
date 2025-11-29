package e.t.a.h.f.i.b.g;

/* compiled from: IMGHoming.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public float f13116a;

    /* renamed from: b  reason: collision with root package name */
    public float f13117b;

    /* renamed from: c  reason: collision with root package name */
    public float f13118c;

    /* renamed from: d  reason: collision with root package name */
    public float f13119d;

    public a(float f2, float f3, float f4, float f5) {
        this.f13116a = f2;
        this.f13117b = f3;
        this.f13118c = f4;
        this.f13119d = f5;
    }

    public void a(float f2, float f3, float f4, float f5) {
        this.f13116a = f2;
        this.f13117b = f3;
        this.f13118c = f4;
        this.f13119d = f5;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f13116a + ", y=" + this.f13117b + ", scale=" + this.f13118c + ", rotate=" + this.f13119d + '}';
    }

    public void a(a aVar) {
        this.f13118c *= aVar.f13118c;
        this.f13116a -= aVar.f13116a;
        this.f13117b -= aVar.f13117b;
    }

    public static boolean a(a aVar, a aVar2) {
        return Float.compare(aVar.f13119d, aVar2.f13119d) != 0;
    }
}
