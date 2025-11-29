package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6493bo;

/* renamed from: com.umeng.analytics.pro.bx */
/* loaded from: classes.dex */
public class C6504bx {

    /* renamed from: a */
    private static int f24252a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static AbstractC6503bw m28512a(byte[] bArr, AbstractC6503bw abstractC6503bw) {
        return bArr[0] > 16 ? new C6493bo.C6494a() : (bArr.length <= 1 || (bArr[1] & 128) == 0) ? abstractC6503bw : new C6493bo.C6494a();
    }

    /* renamed from: a */
    public static void m28513a(int i) {
        f24252a = i;
    }

    /* renamed from: a */
    public static void m28514a(AbstractC6501bu abstractC6501bu, byte b) {
        m28515a(abstractC6501bu, b, f24252a);
    }

    /* renamed from: a */
    public static void m28515a(AbstractC6501bu abstractC6501bu, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    abstractC6501bu.mo23716t();
                    return;
                case 3:
                    abstractC6501bu.mo23717u();
                    return;
                case 4:
                    abstractC6501bu.mo23721y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    abstractC6501bu.mo23718v();
                    return;
                case 8:
                    abstractC6501bu.mo23719w();
                    return;
                case 10:
                    abstractC6501bu.mo23720x();
                    return;
                case 11:
                    abstractC6501bu.mo23679A();
                    return;
                case 12:
                    abstractC6501bu.mo23706j();
                    while (true) {
                        byte b2 = abstractC6501bu.mo23708l().f24229b;
                        if (b2 == 0) {
                            abstractC6501bu.mo23707k();
                            return;
                        } else {
                            m28515a(abstractC6501bu, b2, i - 1);
                            abstractC6501bu.mo23709m();
                        }
                    }
                case 13:
                    C6498br mo23710n = abstractC6501bu.mo23710n();
                    while (i2 < mo23710n.f24235c) {
                        int i3 = i - 1;
                        m28515a(abstractC6501bu, mo23710n.f24233a, i3);
                        m28515a(abstractC6501bu, mo23710n.f24234b, i3);
                        i2++;
                    }
                    abstractC6501bu.mo23711o();
                    return;
                case 14:
                    C6505by mo23714r = abstractC6501bu.mo23714r();
                    while (i2 < mo23714r.f24254b) {
                        m28515a(abstractC6501bu, mo23714r.f24253a, i - 1);
                        i2++;
                    }
                    abstractC6501bu.mo23715s();
                    return;
                case 15:
                    C6497bq mo23712p = abstractC6501bu.mo23712p();
                    while (i2 < mo23712p.f24232b) {
                        m28515a(abstractC6501bu, mo23712p.f24231a, i - 1);
                        i2++;
                    }
                    abstractC6501bu.mo23713q();
                    return;
            }
        } else {
            throw new C6474bb("Maximum skip depth exceeded");
        }
    }
}
