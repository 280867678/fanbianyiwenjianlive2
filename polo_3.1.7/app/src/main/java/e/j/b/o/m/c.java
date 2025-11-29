package e.j.b.o.m;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* compiled from: ReedSolomonDecoder.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final a f11102a;

    public c(a aVar) {
        this.f11102a = aVar;
    }

    public void a(int[] iArr, int i2) throws ReedSolomonException {
        b bVar = new b(this.f11102a, iArr);
        int[] iArr2 = new int[i2];
        boolean z = true;
        for (int i3 = 0; i3 < i2; i3++) {
            a aVar = this.f11102a;
            int a2 = bVar.a(aVar.a(aVar.a() + i3));
            iArr2[(i2 - 1) - i3] = a2;
            if (a2 != 0) {
                z = false;
            }
        }
        if (!z) {
            b[] a3 = a(this.f11102a.a(i2, 1), new b(this.f11102a, iArr2), i2);
            b bVar2 = a3[0];
            b bVar3 = a3[1];
            int[] a4 = a(bVar2);
            int[] a5 = a(bVar3, a4);
            for (int i4 = 0; i4 < a4.length; i4++) {
                int length = (iArr.length - 1) - this.f11102a.c(a4[i4]);
                if (length >= 0) {
                    iArr[length] = a.c(iArr[length], a5[i4]);
                } else {
                    throw new ReedSolomonException("Bad error location");
                }
            }
        }
    }

    public final b[] a(b bVar, b bVar2, int i2) throws ReedSolomonException {
        if (bVar2.b() < bVar2.b()) {
            bVar2 = bVar2;
            bVar2 = bVar2;
        }
        b d2 = this.f11102a.d();
        d2 = this.f11102a.b();
        while (bVar2.b() >= i2 / 2) {
            if (!bVar2.c()) {
                b d3 = this.f11102a.d();
                int b2 = this.f11102a.b(bVar2.b(bVar2.b()));
                while (bVar2.b() >= bVar2.b() && !bVar2.c()) {
                    int b3 = bVar2.b() - bVar2.b();
                    int b4 = this.f11102a.b(bVar2.b(bVar2.b()), b2);
                    d3 = d3.a(this.f11102a.a(b3, b4));
                    bVar2 = bVar2.a(bVar2.a(b3, b4));
                }
                d2 = d3.c(d2).a(d2);
                if (bVar2.b() >= bVar2.b()) {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
            } else {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
        }
        int b5 = d2.b(0);
        if (b5 != 0) {
            int b6 = this.f11102a.b(b5);
            return new b[]{d2.c(b6), bVar2.c(b6)};
        }
        throw new ReedSolomonException("sigmaTilde(0) was zero");
    }

    public final int[] a(b bVar) throws ReedSolomonException {
        int b2 = bVar.b();
        int i2 = 0;
        if (b2 == 1) {
            return new int[]{bVar.b(1)};
        }
        int[] iArr = new int[b2];
        for (int i3 = 1; i3 < this.f11102a.c() && i2 < b2; i3++) {
            if (bVar.a(i3) == 0) {
                iArr[i2] = this.f11102a.b(i3);
                i2++;
            }
        }
        if (i2 == b2) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    public final int[] a(b bVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int b2 = this.f11102a.b(iArr[i2]);
            int i3 = 1;
            for (int i4 = 0; i4 < length; i4++) {
                if (i2 != i4) {
                    int b3 = this.f11102a.b(iArr[i4], b2);
                    i3 = this.f11102a.b(i3, (b3 & 1) == 0 ? b3 | 1 : b3 & (-2));
                }
            }
            iArr2[i2] = this.f11102a.b(bVar.a(b2), this.f11102a.b(i3));
            if (this.f11102a.a() != 0) {
                iArr2[i2] = this.f11102a.b(iArr2[i2], b2);
            }
        }
        return iArr2;
    }
}
