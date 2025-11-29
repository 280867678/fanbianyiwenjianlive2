package tencent.p031ab;

import java.lang.reflect.Array;

/* renamed from: tencent.ab.b */
/* loaded from: classes.dex */
public final class ByteMatrix {

    /* renamed from: a */
    public final byte[][] f5444a;

    /* renamed from: b */
    public final int f5445b;

    /* renamed from: c */
    public final int f5446c;

    public ByteMatrix(int i, int i2) {
        this.f5444a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f5445b = i;
        this.f5446c = i2;
    }

    /* renamed from: a */
    public byte m9900a(int i, int i2) {
        return this.f5444a[i2][i];
    }

    /* renamed from: b */
    public void m9899b(int i, int i2, byte b) {
        this.f5444a[i2][i] = b;
    }

    /* renamed from: c */
    public void m9898c(int i, int i2, int i3) {
        this.f5444a[i2][i] = (byte) i3;
    }

    /* renamed from: d */
    public void m9897d(int i, int i2, boolean z) {
        this.f5444a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f5445b * 2 * this.f5446c) + 2);
        for (int i = 0; i < this.f5446c; i++) {
            for (int i2 = 0; i2 < this.f5445b; i2++) {
                byte b = this.f5444a[i][i2];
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
}
