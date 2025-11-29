package p067e.p170j.p222b.p244u.p247e;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: e.j.b.u.e.b */
/* loaded from: classes.dex */
public final class ByteMatrix {

    /* renamed from: a */
    public final byte[][] f17019a;

    /* renamed from: b */
    public final int f17020b;

    /* renamed from: c */
    public final int f17021c;

    public ByteMatrix(int i, int i2) {
        this.f17019a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f17020b = i;
        this.f17021c = i2;
    }

    /* renamed from: a */
    public byte m5199a(int i, int i2) {
        return this.f17019a[i2][i];
    }

    /* renamed from: b */
    public int m5196b() {
        return this.f17021c;
    }

    /* renamed from: c */
    public int m5195c() {
        return this.f17020b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f17020b * 2 * this.f17021c) + 2);
        for (int i = 0; i < this.f17021c; i++) {
            byte[] bArr = this.f17019a[i];
            for (int i2 = 0; i2 < this.f17020b; i2++) {
                byte b = bArr[i2];
                if (b == 0) {
                    sb.append(" 0");
                } else if (b != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /* renamed from: a */
    public byte[][] m5201a() {
        return this.f17019a;
    }

    /* renamed from: a */
    public void m5198a(int i, int i2, int i3) {
        this.f17019a[i2][i] = (byte) i3;
    }

    /* renamed from: a */
    public void m5197a(int i, int i2, boolean z) {
        this.f17019a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m5200a(byte b) {
        for (byte[] bArr : this.f17019a) {
            Arrays.fill(bArr, b);
        }
    }
}
