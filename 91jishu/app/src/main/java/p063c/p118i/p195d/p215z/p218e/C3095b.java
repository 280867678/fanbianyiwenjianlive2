package p063c.p118i.p195d.p215z.p218e;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: c.i.d.z.e.b */
/* loaded from: classes.dex */
public final class C3095b {

    /* renamed from: a */
    private final byte[][] f12836a;

    /* renamed from: b */
    private final int f12837b;

    /* renamed from: c */
    private final int f12838c;

    public C3095b(int i, int i2) {
        this.f12836a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f12837b = i;
        this.f12838c = i2;
    }

    /* renamed from: a */
    public void m15128a(byte b) {
        for (byte[] bArr : this.f12836a) {
            Arrays.fill(bArr, b);
        }
    }

    /* renamed from: b */
    public byte m15127b(int i, int i2) {
        return this.f12836a[i2][i];
    }

    /* renamed from: c */
    public byte[][] m15126c() {
        return this.f12836a;
    }

    /* renamed from: d */
    public int m15125d() {
        return this.f12838c;
    }

    /* renamed from: e */
    public int m15124e() {
        return this.f12837b;
    }

    /* renamed from: f */
    public void m15123f(int i, int i2, int i3) {
        this.f12836a[i2][i] = (byte) i3;
    }

    /* renamed from: g */
    public void m15122g(int i, int i2, boolean z) {
        this.f12836a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f12837b * 2 * this.f12838c) + 2);
        for (int i = 0; i < this.f12838c; i++) {
            byte[] bArr = this.f12836a[i];
            for (int i2 = 0; i2 < this.f12837b; i2++) {
                byte b = bArr[i2];
                sb.append(b != 0 ? b != 1 ? "  " : " 1" : " 0");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
