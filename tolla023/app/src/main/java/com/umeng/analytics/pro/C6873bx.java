package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6862bo;

/* renamed from: com.umeng.analytics.pro.bx */
/* loaded from: classes2.dex */
public class C6873bx {

    /* renamed from: a */
    private static int f27171a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static AbstractC6872bw m3852a(byte[] bArr, AbstractC6872bw abstractC6872bw) {
        return bArr[0] > 16 ? new C6862bo.C6863a() : (bArr.length <= 1 || (bArr[1] & 128) == 0) ? abstractC6872bw : new C6862bo.C6863a();
    }

    /* renamed from: a */
    public static void m3855a(int i) {
        f27171a = i;
    }

    /* renamed from: a */
    public static void m3854a(AbstractC6870bu abstractC6870bu, byte b) {
        m3853a(abstractC6870bu, b, f27171a);
    }

    /* renamed from: a */
    public static void m3853a(AbstractC6870bu abstractC6870bu, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    abstractC6870bu.mo3863t();
                    return;
                case 3:
                    abstractC6870bu.mo3862u();
                    return;
                case 4:
                    abstractC6870bu.mo3858y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    abstractC6870bu.mo3861v();
                    return;
                case 8:
                    abstractC6870bu.mo3860w();
                    return;
                case 10:
                    abstractC6870bu.mo3859x();
                    return;
                case 11:
                    abstractC6870bu.mo3899A();
                    return;
                case 12:
                    abstractC6870bu.mo3873j();
                    while (true) {
                        byte b2 = abstractC6870bu.mo3871l().f27148b;
                        if (b2 == 0) {
                            abstractC6870bu.mo3872k();
                            return;
                        } else {
                            m3853a(abstractC6870bu, b2, i - 1);
                            abstractC6870bu.mo3870m();
                        }
                    }
                case 13:
                    C6867br mo3869n = abstractC6870bu.mo3869n();
                    while (i2 < mo3869n.f27154c) {
                        int i3 = i - 1;
                        m3853a(abstractC6870bu, mo3869n.f27152a, i3);
                        m3853a(abstractC6870bu, mo3869n.f27153b, i3);
                        i2++;
                    }
                    abstractC6870bu.mo3868o();
                    return;
                case 14:
                    C6874by mo3865r = abstractC6870bu.mo3865r();
                    while (i2 < mo3865r.f27173b) {
                        m3853a(abstractC6870bu, mo3865r.f27172a, i - 1);
                        i2++;
                    }
                    abstractC6870bu.mo3864s();
                    return;
                case 15:
                    C6866bq mo3867p = abstractC6870bu.mo3867p();
                    while (i2 < mo3867p.f27151b) {
                        m3853a(abstractC6870bu, mo3867p.f27150a, i - 1);
                        i2++;
                    }
                    abstractC6870bu.mo3866q();
                    return;
            }
        } else {
            throw new C6843bb("Maximum skip depth exceeded");
        }
    }
}
