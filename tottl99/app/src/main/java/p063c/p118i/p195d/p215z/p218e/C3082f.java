package p063c.p118i.p195d.p215z.p218e;

import p063c.p118i.p195d.p215z.p216c.C3064j;
import p063c.p118i.p195d.p215z.p216c.EnumC3060f;
import p063c.p118i.p195d.p215z.p216c.EnumC3062h;

/* renamed from: c.i.d.z.e.f */
/* loaded from: classes.dex */
public final class C3082f {

    /* renamed from: a */
    private EnumC3062h f12839a;

    /* renamed from: b */
    private EnumC3060f f12840b;

    /* renamed from: c */
    private C3064j f12841c;

    /* renamed from: d */
    private int f12842d = -1;

    /* renamed from: e */
    private C3077b f12843e;

    /* renamed from: b */
    public static boolean m14687b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public C3077b mo10503a() {
        return this.f12843e;
    }

    /* renamed from: c */
    public void mo10504c(EnumC3060f enumC3060f) {
        this.f12840b = enumC3060f;
    }

    /* renamed from: d */
    public void mo10505d(int i) {
        this.f12842d = i;
    }

    /* renamed from: e */
    public void mo10506e(C3077b c3077b) {
        this.f12843e = c3077b;
    }

    /* renamed from: f */
    public void mo10507f(EnumC3062h enumC3062h) {
        this.f12839a = enumC3062h;
    }

    /* renamed from: g */
    public void mo10508g(C3064j c3064j) {
        this.f12841c = c3064j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f12839a);
        sb.append("\n ecLevel: ");
        sb.append(this.f12840b);
        sb.append("\n version: ");
        sb.append(this.f12841c);
        sb.append("\n maskPattern: ");
        sb.append(this.f12842d);
        if (this.f12843e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f12843e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
