package e.j.b.p.c;

import e.j.b.p.c.d;

/* compiled from: DataBlock.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f11110a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f11111b;

    public b(int i2, byte[] bArr) {
        this.f11110a = i2;
        this.f11111b = bArr;
    }

    public static b[] a(byte[] bArr, d dVar) {
        d.c c2 = dVar.c();
        d.b[] a2 = c2.a();
        int i2 = 0;
        for (d.b bVar : a2) {
            i2 += bVar.a();
        }
        b[] bVarArr = new b[i2];
        int length = a2.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            d.b bVar2 = a2[i3];
            int i5 = i4;
            for (int i6 = 0; i6 < bVar2.a(); i6++) {
                int b2 = bVar2.b();
                i5++;
                bVarArr[i5] = new b(b2, new byte[c2.b() + b2]);
            }
            i3++;
            i4 = i5;
        }
        int length2 = bVarArr[0].f11111b.length - c2.b();
        int i7 = length2 - 1;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i7) {
            int i10 = i9;
            for (int i11 = 0; i11 < i4; i11++) {
                i10++;
                bVarArr[i11].f11111b[i8] = bArr[i10];
            }
            i8++;
            i9 = i10;
        }
        boolean z = dVar.g() == 24;
        int i12 = z ? 8 : i4;
        int i13 = i9;
        for (int i14 = 0; i14 < i12; i14++) {
            i13++;
            bVarArr[i14].f11111b[i7] = bArr[i13];
        }
        int length3 = bVarArr[0].f11111b.length;
        while (length2 < length3) {
            for (int i15 = 0; i15 < i4; i15++) {
                int i16 = z ? (i15 + 8) % i4 : i15;
                i13++;
                bVarArr[i16].f11111b[(!z || i16 <= 7) ? length2 : length2 - 1] = bArr[i13];
            }
            length2++;
        }
        if (i13 == bArr.length) {
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    public int b() {
        return this.f11110a;
    }

    public byte[] a() {
        return this.f11111b;
    }
}
