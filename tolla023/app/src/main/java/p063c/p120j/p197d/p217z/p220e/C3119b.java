package p063c.p120j.p197d.p217z.p220e;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: c.j.d.z.e.b */
/* loaded from: classes.dex */
public final class C3119b {

    /* renamed from: a */
    private final byte[][] f12864a;

    /* renamed from: b */
    private final int f12865b;

    /* renamed from: c */
    private final int f12866c;

    public C3119b(int i, int i2) {
        this.f12864a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f12865b = i;
        this.f12866c = i2;
    }

    /* renamed from: a */
    public void m16135a(byte b) {
        for (byte[] bArr : this.f12864a) {
            Arrays.fill(bArr, b);
        }
    }

    /* renamed from: b */
    public byte m16134b(int i, int i2) {
        return this.f12864a[i2][i];
    }

    /* renamed from: c */
    public byte[][] m16133c() {
        return this.f12864a;
    }

    /* renamed from: d */
    public int m16132d() {
        return this.f12866c;
    }

    /* renamed from: e */
    public int m16131e() {
        return this.f12865b;
    }

    /* renamed from: f */
    public void m16130f(int i, int i2, int i3) {
        this.f12864a[i2][i] = (byte) i3;
    }

    /* renamed from: g */
    public void m16129g(int i, int i2, boolean z) {
        this.f12864a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f12865b * 2 * this.f12866c) + 2);
        for (int i = 0; i < this.f12866c; i++) {
            byte[] bArr = this.f12864a[i];
            for (int i2 = 0; i2 < this.f12865b; i2++) {
                byte b = bArr[i2];
                sb.append(b != 0 ? b != 1 ? "  " : " 1" : " 0");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
