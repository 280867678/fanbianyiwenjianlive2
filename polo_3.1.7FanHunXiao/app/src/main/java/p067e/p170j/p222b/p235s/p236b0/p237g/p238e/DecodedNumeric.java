package p067e.p170j.p222b.p235s.p236b0.p237g.p238e;

import com.google.zxing.FormatException;

/* renamed from: e.j.b.s.b0.g.e.o */
/* loaded from: classes.dex */
public final class DecodedNumeric extends DecodedObject {

    /* renamed from: b */
    public final int f16843b;

    /* renamed from: c */
    public final int f16844c;

    public DecodedNumeric(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f16843b = i2;
        this.f16844c = i3;
    }

    /* renamed from: b */
    public int m5538b() {
        return this.f16843b;
    }

    /* renamed from: c */
    public int m5537c() {
        return this.f16844c;
    }

    /* renamed from: d */
    public boolean m5536d() {
        return this.f16843b == 10;
    }

    /* renamed from: e */
    public boolean m5535e() {
        return this.f16844c == 10;
    }
}
