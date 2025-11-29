package e.j.b.u.e;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: ByteMatrix.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final byte[][] f11375a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11376b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11377c;

    public b(int i2, int i3) {
        this.f11375a = (byte[][]) Array.newInstance(byte.class, i3, i2);
        this.f11376b = i2;
        this.f11377c = i3;
    }

    public byte a(int i2, int i3) {
        return this.f11375a[i3][i2];
    }

    public int b() {
        return this.f11377c;
    }

    public int c() {
        return this.f11376b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f11376b * 2 * this.f11377c) + 2);
        for (int i2 = 0; i2 < this.f11377c; i2++) {
            byte[] bArr = this.f11375a[i2];
            for (int i3 = 0; i3 < this.f11376b; i3++) {
                byte b2 = bArr[i3];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public byte[][] a() {
        return this.f11375a;
    }

    public void a(int i2, int i3, int i4) {
        this.f11375a[i3][i2] = (byte) i4;
    }

    public void a(int i2, int i3, boolean z) {
        this.f11375a[i3][i2] = z ? (byte) 1 : (byte) 0;
    }

    public void a(byte b2) {
        for (byte[] bArr : this.f11375a) {
            Arrays.fill(bArr, b2);
        }
    }
}
