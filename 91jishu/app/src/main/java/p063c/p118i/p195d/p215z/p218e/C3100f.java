package p063c.p118i.p195d.p215z.p218e;

import p063c.p118i.p195d.p215z.p216c.C3082j;
import p063c.p118i.p195d.p215z.p216c.EnumC3078f;
import p063c.p118i.p195d.p215z.p216c.EnumC3080h;

/* renamed from: c.i.d.z.e.f */
/* loaded from: classes.dex */
public final class C3100f {

    /* renamed from: a */
    private EnumC3080h f12845a;

    /* renamed from: b */
    private EnumC3078f f12846b;

    /* renamed from: c */
    private C3082j f12847c;

    /* renamed from: d */
    private int f12848d = -1;

    /* renamed from: e */
    private C3095b f12849e;

    /* renamed from: b */
    public static boolean m15071b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public C3095b m15072a() {
        return this.f12849e;
    }

    /* renamed from: c */
    public void m15070c(EnumC3078f enumC3078f) {
        this.f12846b = enumC3078f;
    }

    /* renamed from: d */
    public void m15069d(int i) {
        this.f12848d = i;
    }

    /* renamed from: e */
    public void m15068e(C3095b c3095b) {
        this.f12849e = c3095b;
    }

    /* renamed from: f */
    public void m15067f(EnumC3080h enumC3080h) {
        this.f12845a = enumC3080h;
    }

    /* renamed from: g */
    public void m15066g(C3082j c3082j) {
        this.f12847c = c3082j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f12845a);
        sb.append("\n ecLevel: ");
        sb.append(this.f12846b);
        sb.append("\n version: ");
        sb.append(this.f12847c);
        sb.append("\n maskPattern: ");
        sb.append(this.f12848d);
        if (this.f12849e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f12849e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
