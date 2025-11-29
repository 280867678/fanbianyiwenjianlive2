package e.j.b.s.b0.g.e;

import com.google.zxing.FormatException;

/* compiled from: DecodedNumeric.java */
/* loaded from: classes.dex */
public final class o extends p {

    /* renamed from: b  reason: collision with root package name */
    public final int f11202b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11203c;

    public o(int i2, int i3, int i4) throws FormatException {
        super(i2);
        if (i3 < 0 || i3 > 10 || i4 < 0 || i4 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f11202b = i3;
        this.f11203c = i4;
    }

    public int b() {
        return this.f11202b;
    }

    public int c() {
        return this.f11203c;
    }

    public boolean d() {
        return this.f11202b == 10;
    }

    public boolean e() {
        return this.f11203c == 10;
    }
}
