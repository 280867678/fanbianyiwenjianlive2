package e.j.b.t.g;

import java.lang.reflect.Array;

/* compiled from: BarcodeMatrix.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final b[] f11305a;

    /* renamed from: b  reason: collision with root package name */
    public int f11306b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11307c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11308d;

    public a(int i2, int i3) {
        this.f11305a = new b[i2];
        int length = this.f11305a.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.f11305a[i4] = new b(((i3 + 4) * 17) + 1);
        }
        this.f11308d = i3 * 17;
        this.f11307c = i2;
        this.f11306b = -1;
    }

    public b a() {
        return this.f11305a[this.f11306b];
    }

    public void b() {
        this.f11306b++;
    }

    public byte[][] a(int i2, int i3) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f11307c * i3, this.f11308d * i2);
        int i4 = this.f11307c * i3;
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[(i4 - i5) - 1] = this.f11305a[i5 / i3].a(i2);
        }
        return bArr;
    }
}
