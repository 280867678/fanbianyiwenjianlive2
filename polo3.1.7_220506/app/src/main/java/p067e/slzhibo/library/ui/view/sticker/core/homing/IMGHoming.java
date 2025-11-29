package p067e.slzhibo.library.ui.view.sticker.core.homing;

/* renamed from: e.t.a.h.f.i.b.g.a */
/* loaded from: classes2.dex */
public class IMGHoming {

    /* renamed from: a */
    public float f19039a;

    /* renamed from: b */
    public float f19040b;

    /* renamed from: c */
    public float f19041c;

    /* renamed from: d */
    public float f19042d;

    public IMGHoming(float f, float f2, float f3, float f4) {
        this.f19039a = f;
        this.f19040b = f2;
        this.f19041c = f3;
        this.f19042d = f4;
    }

    /* renamed from: a */
    public void m2868a(float f, float f2, float f3, float f4) {
        this.f19039a = f;
        this.f19040b = f2;
        this.f19041c = f3;
        this.f19042d = f4;
    }

    public String toString() {
        return "IMGHoming{x=" + this.f19039a + ", y=" + this.f19040b + ", scale=" + this.f19041c + ", rotate=" + this.f19042d + '}';
    }

    /* renamed from: a */
    public void m2867a(IMGHoming aVar) {
        this.f19041c *= aVar.f19041c;
        this.f19039a -= aVar.f19039a;
        this.f19040b -= aVar.f19040b;
    }

    /* renamed from: a */
    public static boolean m2866a(IMGHoming aVar, IMGHoming aVar2) {
        return Float.compare(aVar.f19042d, aVar2.f19042d) != 0;
    }
}
