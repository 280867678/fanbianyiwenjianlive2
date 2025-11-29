package p063c.p120j.p197d.p217z.p220e;

import p063c.p120j.p197d.p217z.p218c.C3106j;
import p063c.p120j.p197d.p217z.p218c.EnumC3102f;
import p063c.p120j.p197d.p217z.p218c.EnumC3104h;

/* renamed from: c.j.d.z.e.f */
/* loaded from: classes.dex */
public final class C3124f {

    /* renamed from: a */
    private EnumC3104h f12873a;

    /* renamed from: b */
    private EnumC3102f f12874b;

    /* renamed from: c */
    private C3106j f12875c;

    /* renamed from: d */
    private int f12876d = -1;

    /* renamed from: e */
    private C3119b f12877e;

    /* renamed from: b */
    public static boolean m16078b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public C3119b m16079a() {
        return this.f12877e;
    }

    /* renamed from: c */
    public void m16077c(EnumC3102f enumC3102f) {
        this.f12874b = enumC3102f;
    }

    /* renamed from: d */
    public void m16076d(int i) {
        this.f12876d = i;
    }

    /* renamed from: e */
    public void m16075e(C3119b c3119b) {
        this.f12877e = c3119b;
    }

    /* renamed from: f */
    public void m16074f(EnumC3104h enumC3104h) {
        this.f12873a = enumC3104h;
    }

    /* renamed from: g */
    public void m16073g(C3106j c3106j) {
        this.f12875c = c3106j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f12873a);
        sb.append("\n ecLevel: ");
        sb.append(this.f12874b);
        sb.append("\n version: ");
        sb.append(this.f12875c);
        sb.append("\n maskPattern: ");
        sb.append(this.f12876d);
        if (this.f12877e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f12877e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
