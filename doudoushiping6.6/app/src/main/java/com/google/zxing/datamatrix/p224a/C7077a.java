package com.google.zxing.datamatrix.p224a;

import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.AbstractC7067h;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.C7065f;
import com.google.zxing.common.p223a.C7060c;

/* renamed from: com.google.zxing.datamatrix.a.a */
/* loaded from: classes4.dex */
public final class C7077a {

    /* renamed from: a */
    private final C7061b f23292a;

    /* renamed from: b */
    private final C7060c f23293b;

    public C7077a(C7061b bVar) throws NotFoundException {
        this.f23292a = bVar;
        this.f23293b = new C7060c(bVar);
    }

    /* renamed from: a */
    public C7065f m46701a() throws NotFoundException {
        int i;
        int i2;
        C7108l[] b = m46694b(m46695a(this.f23293b.m46798a()));
        b[3] = m46693c(b);
        if (b[3] != null) {
            C7108l[] d = m46692d(b);
            C7108l lVar = d[0];
            C7108l lVar2 = d[1];
            C7108l lVar3 = d[2];
            C7108l lVar4 = d[3];
            int a = m46697a(lVar, lVar4) + 1;
            int a2 = m46697a(lVar3, lVar4) + 1;
            if ((a & 1) == 1) {
                a++;
            }
            if ((a2 & 1) == 1) {
                a2++;
            }
            if (a * 4 >= a2 * 7 || a2 * 4 >= a * 7) {
                i2 = a;
                i = a2;
            } else {
                i2 = Math.max(a, a2);
                i = i2;
            }
            return new C7065f(m46700a(this.f23292a, lVar, lVar2, lVar3, lVar4, i2, i), new C7108l[]{lVar, lVar2, lVar3, lVar4});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static C7108l m46696a(C7108l lVar, C7108l lVar2, int i) {
        float f = i + 1;
        return new C7108l(lVar.m46545a() + ((lVar2.m46545a() - lVar.m46545a()) / f), lVar.m46541b() + ((lVar2.m46541b() - lVar.m46541b()) / f));
    }

    /* renamed from: a */
    private static C7108l m46698a(C7108l lVar, float f, float f2) {
        float a = lVar.m46545a();
        float b = lVar.m46541b();
        return new C7108l(a < f ? a - 1.0f : a + 1.0f, b < f2 ? b - 1.0f : b + 1.0f);
    }

    /* renamed from: a */
    private C7108l[] m46695a(C7108l[] lVarArr) {
        C7108l lVar = lVarArr[0];
        C7108l lVar2 = lVarArr[1];
        C7108l lVar3 = lVarArr[3];
        C7108l lVar4 = lVarArr[2];
        int a = m46697a(lVar, lVar2);
        int a2 = m46697a(lVar2, lVar3);
        int a3 = m46697a(lVar3, lVar4);
        int a4 = m46697a(lVar4, lVar);
        C7108l[] lVarArr2 = {lVar4, lVar, lVar2, lVar3};
        if (a > a2) {
            lVarArr2[0] = lVar;
            lVarArr2[1] = lVar2;
            lVarArr2[2] = lVar3;
            lVarArr2[3] = lVar4;
            a = a2;
        }
        if (a > a3) {
            lVarArr2[0] = lVar2;
            lVarArr2[1] = lVar3;
            lVarArr2[2] = lVar4;
            lVarArr2[3] = lVar;
            a = a3;
        }
        if (a > a4) {
            lVarArr2[0] = lVar3;
            lVarArr2[1] = lVar4;
            lVarArr2[2] = lVar;
            lVarArr2[3] = lVar2;
        }
        return lVarArr2;
    }

    /* renamed from: b */
    private C7108l[] m46694b(C7108l[] lVarArr) {
        C7108l lVar = lVarArr[0];
        C7108l lVar2 = lVarArr[1];
        C7108l lVar3 = lVarArr[2];
        C7108l lVar4 = lVarArr[3];
        int a = (m46697a(lVar, lVar4) + 1) << 2;
        if (m46697a(m46696a(lVar2, lVar3, a), lVar) < m46697a(m46696a(lVar3, lVar2, a), lVar4)) {
            lVarArr[0] = lVar;
            lVarArr[1] = lVar2;
            lVarArr[2] = lVar3;
            lVarArr[3] = lVar4;
        } else {
            lVarArr[0] = lVar2;
            lVarArr[1] = lVar3;
            lVarArr[2] = lVar4;
            lVarArr[3] = lVar;
        }
        return lVarArr;
    }

    /* renamed from: c */
    private C7108l m46693c(C7108l[] lVarArr) {
        C7108l lVar = lVarArr[0];
        C7108l lVar2 = lVarArr[1];
        C7108l lVar3 = lVarArr[2];
        C7108l lVar4 = lVarArr[3];
        int a = m46697a(lVar, lVar4);
        C7108l a2 = m46696a(lVar, lVar2, (m46697a(lVar2, lVar4) + 1) << 2);
        C7108l a3 = m46696a(lVar3, lVar2, (a + 1) << 2);
        int a4 = m46697a(a2, lVar4);
        int a5 = m46697a(a3, lVar4);
        float f = a4 + 1;
        C7108l lVar5 = new C7108l(lVar4.m46545a() + ((lVar3.m46545a() - lVar2.m46545a()) / f), lVar4.m46541b() + ((lVar3.m46541b() - lVar2.m46541b()) / f));
        float f2 = a5 + 1;
        C7108l lVar6 = new C7108l(lVar4.m46545a() + ((lVar.m46545a() - lVar2.m46545a()) / f2), lVar4.m46541b() + ((lVar.m46541b() - lVar2.m46541b()) / f2));
        if (m46699a(lVar5)) {
            return (m46699a(lVar6) && m46697a(a2, lVar5) + m46697a(a3, lVar5) <= m46697a(a2, lVar6) + m46697a(a3, lVar6)) ? lVar6 : lVar5;
        }
        if (m46699a(lVar6)) {
            return lVar6;
        }
        return null;
    }

    /* renamed from: d */
    private C7108l[] m46692d(C7108l[] lVarArr) {
        C7108l lVar = lVarArr[0];
        C7108l lVar2 = lVarArr[1];
        C7108l lVar3 = lVarArr[2];
        C7108l lVar4 = lVarArr[3];
        C7108l a = m46696a(lVar, lVar2, (m46697a(lVar3, lVar4) + 1) << 2);
        C7108l a2 = m46696a(lVar3, lVar2, (m46697a(lVar, lVar4) + 1) << 2);
        int a3 = m46697a(a, lVar4) + 1;
        int a4 = m46697a(a2, lVar4) + 1;
        if ((a3 & 1) == 1) {
            a3++;
        }
        if ((a4 & 1) == 1) {
            a4++;
        }
        float a5 = (((lVar.m46545a() + lVar2.m46545a()) + lVar3.m46545a()) + lVar4.m46545a()) / 4.0f;
        float b = (((lVar.m46541b() + lVar2.m46541b()) + lVar3.m46541b()) + lVar4.m46541b()) / 4.0f;
        C7108l a6 = m46698a(lVar, a5, b);
        C7108l a7 = m46698a(lVar2, a5, b);
        C7108l a8 = m46698a(lVar3, a5, b);
        C7108l a9 = m46698a(lVar4, a5, b);
        int i = a4 << 2;
        int i2 = a3 << 2;
        return new C7108l[]{m46696a(m46696a(a6, a7, i), a9, i2), m46696a(m46696a(a7, a6, i), a8, i2), m46696a(m46696a(a8, a9, i), a7, i2), m46696a(m46696a(a9, a8, i), a6, i2)};
    }

    /* renamed from: a */
    private boolean m46699a(C7108l lVar) {
        return lVar.m46545a() >= 0.0f && lVar.m46545a() < ((float) this.f23292a.m46776f()) && lVar.m46541b() > 0.0f && lVar.m46541b() < ((float) this.f23292a.m46775g());
    }

    /* renamed from: a */
    private static C7061b m46700a(C7061b bVar, C7108l lVar, C7108l lVar2, C7108l lVar3, C7108l lVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return AbstractC7067h.m46748a().mo46747a(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, lVar.m46545a(), lVar.m46541b(), lVar4.m46545a(), lVar4.m46541b(), lVar3.m46545a(), lVar3.m46541b(), lVar2.m46545a(), lVar2.m46541b());
    }

    /* renamed from: a */
    private int m46697a(C7108l lVar, C7108l lVar2) {
        int a = (int) lVar.m46545a();
        int b = (int) lVar.m46541b();
        int a2 = (int) lVar2.m46545a();
        int b2 = (int) lVar2.m46541b();
        int i = 0;
        int i2 = 1;
        boolean z = Math.abs(b2 - b) > Math.abs(a2 - a);
        if (z) {
            b = a;
            a = b;
            b2 = a2;
            a2 = b2;
        }
        int abs = Math.abs(a2 - a);
        int abs2 = Math.abs(b2 - b);
        int i3 = (-abs) / 2;
        int i4 = b < b2 ? 1 : -1;
        if (a >= a2) {
            i2 = -1;
        }
        boolean a3 = this.f23292a.m46793a(z ? b : a, z ? a : b);
        while (a != a2) {
            boolean a4 = this.f23292a.m46793a(z ? b : a, z ? a : b);
            if (a4 != a3) {
                i++;
                a3 = a4;
            }
            i3 += abs2;
            if (i3 > 0) {
                if (b == b2) {
                    break;
                }
                b += i4;
                i3 -= abs;
            }
            a += i2;
        }
        return i;
    }
}
