package p067e.p170j.p222b.p239t.p240e.p241j;

import com.google.zxing.ChecksumException;

/* compiled from: ErrorCorrection.java */
/* renamed from: e.j.b.t.e.j.a */
/* loaded from: classes.dex */
public final class C4682a {

    /* renamed from: a */
    public final ModulusGF f16934a = ModulusGF.f16935f;

    /* renamed from: a */
    public int m5342a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        ModulusPoly cVar = new ModulusPoly(this.f16934a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int a = cVar.m5330a(this.f16934a.m5340a(i2));
            iArr3[i - i2] = a;
            if (a != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        ModulusPoly a2 = this.f16934a.m5341a();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int a3 = this.f16934a.m5340a((iArr.length - 1) - i3);
                ModulusGF bVar = this.f16934a;
                a2 = a2.m5325b(new ModulusPoly(bVar, new int[]{bVar.m5332d(0, a3), 1}));
            }
        }
        ModulusPoly[] a4 = m5344a(this.f16934a.m5336b(i, 1), new ModulusPoly(this.f16934a, iArr3), i);
        ModulusPoly cVar2 = a4[0];
        ModulusPoly cVar3 = a4[1];
        int[] a5 = m5345a(cVar2);
        int[] a6 = m5343a(cVar3, cVar2, a5);
        for (int i4 = 0; i4 < a5.length; i4++) {
            int length = (iArr.length - 1) - this.f16934a.m5334c(a5[i4]);
            if (length >= 0) {
                iArr[length] = this.f16934a.m5332d(iArr[length], a6[i4]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return a5.length;
    }

    /* renamed from: a */
    public final ModulusPoly[] m5344a(ModulusPoly cVar, ModulusPoly cVar2, int i) throws ChecksumException {
        if (cVar2.m5331a() < cVar2.m5331a()) {
            cVar2 = cVar2;
            cVar2 = cVar2;
        }
        ModulusPoly c = this.f16934a.m5335c();
        c = this.f16934a.m5341a();
        while (cVar2.m5331a() >= i / 2) {
            if (!cVar2.m5327b()) {
                ModulusPoly c2 = this.f16934a.m5335c();
                int b = this.f16934a.m5337b(cVar2.m5326b(cVar2.m5331a()));
                while (cVar2.m5331a() >= cVar2.m5331a() && !cVar2.m5327b()) {
                    int a = cVar2.m5331a() - cVar2.m5331a();
                    int c3 = this.f16934a.m5333c(cVar2.m5326b(cVar2.m5331a()), b);
                    c2 = c2.m5328a(this.f16934a.m5336b(a, c3));
                    cVar2 = cVar2.m5322c(cVar2.m5329a(a, c3));
                }
                c = c2.m5325b(c).m5322c(c).m5324c();
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        int b2 = c.m5326b(0);
        if (b2 != 0) {
            int b3 = this.f16934a.m5337b(b2);
            return new ModulusPoly[]{c.m5323c(b3), cVar2.m5323c(b3)};
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    public final int[] m5345a(ModulusPoly cVar) throws ChecksumException {
        int a = cVar.m5331a();
        int[] iArr = new int[a];
        int i = 0;
        for (int i2 = 1; i2 < this.f16934a.m5338b() && i < a; i2++) {
            if (cVar.m5330a(i2) == 0) {
                iArr[i] = this.f16934a.m5337b(i2);
                i++;
            }
        }
        if (i == a) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: a */
    public final int[] m5343a(ModulusPoly cVar, ModulusPoly cVar2, int[] iArr) {
        int a = cVar2.m5331a();
        int[] iArr2 = new int[a];
        for (int i = 1; i <= a; i++) {
            iArr2[a - i] = this.f16934a.m5333c(i, cVar2.m5326b(i));
        }
        ModulusPoly cVar3 = new ModulusPoly(this.f16934a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int b = this.f16934a.m5337b(iArr[i2]);
            iArr3[i2] = this.f16934a.m5333c(this.f16934a.m5332d(0, cVar.m5330a(b)), this.f16934a.m5337b(cVar3.m5330a(b)));
        }
        return iArr3;
    }
}
