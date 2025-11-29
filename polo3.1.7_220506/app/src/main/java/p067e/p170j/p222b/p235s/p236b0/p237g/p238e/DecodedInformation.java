package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

/* renamed from: e.j.b.s.b0.g.e.n */
/* loaded from: classes.dex */
public final class DecodedInformation extends DecodedObject {

    /* renamed from: b */
    public final String f16840b;

    /* renamed from: c */
    public final int f16841c;

    /* renamed from: d */
    public final boolean f16842d;

    public DecodedInformation(int i, String str) {
        super(i);
        this.f16840b = str;
        this.f16842d = false;
        this.f16841c = 0;
    }

    /* renamed from: b */
    public String m5541b() {
        return this.f16840b;
    }

    /* renamed from: c */
    public int m5540c() {
        return this.f16841c;
    }

    /* renamed from: d */
    public boolean m5539d() {
        return this.f16842d;
    }

    public DecodedInformation(int i, String str, int i2) {
        super(i);
        this.f16842d = true;
        this.f16841c = i2;
        this.f16840b = str;
    }
}
