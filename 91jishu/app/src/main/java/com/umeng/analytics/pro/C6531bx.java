package com.umeng.analytics.pro;

import com.umeng.analytics.pro.C6520bo;

/* renamed from: com.umeng.analytics.pro.bx */
/* loaded from: classes.dex */
public class C6531bx {

    /* renamed from: a */
    private static int f26413a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static AbstractC6530bw m3723a(byte[] bArr, AbstractC6530bw abstractC6530bw) {
        return bArr[0] > 16 ? new C6520bo.C6521a() : (bArr.length <= 1 || (bArr[1] & 128) == 0) ? abstractC6530bw : new C6520bo.C6521a();
    }

    /* renamed from: a */
    public static void m3726a(int i) {
        f26413a = i;
    }

    /* renamed from: a */
    public static void m3725a(AbstractC6528bu abstractC6528bu, byte b) {
        m3724a(abstractC6528bu, b, f26413a);
    }

    /* renamed from: a */
    public static void m3724a(AbstractC6528bu abstractC6528bu, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    abstractC6528bu.mo3734t();
                    return;
                case 3:
                    abstractC6528bu.mo3733u();
                    return;
                case 4:
                    abstractC6528bu.mo3729y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    abstractC6528bu.mo3732v();
                    return;
                case 8:
                    abstractC6528bu.mo3731w();
                    return;
                case 10:
                    abstractC6528bu.mo3730x();
                    return;
                case 11:
                    abstractC6528bu.mo3770A();
                    return;
                case 12:
                    abstractC6528bu.mo3744j();
                    while (true) {
                        byte b2 = abstractC6528bu.mo3742l().f26390b;
                        if (b2 == 0) {
                            abstractC6528bu.mo3743k();
                            return;
                        } else {
                            m3724a(abstractC6528bu, b2, i - 1);
                            abstractC6528bu.mo3741m();
                        }
                    }
                case 13:
                    C6525br mo3740n = abstractC6528bu.mo3740n();
                    while (i2 < mo3740n.f26396c) {
                        int i3 = i - 1;
                        m3724a(abstractC6528bu, mo3740n.f26394a, i3);
                        m3724a(abstractC6528bu, mo3740n.f26395b, i3);
                        i2++;
                    }
                    abstractC6528bu.mo3739o();
                    return;
                case 14:
                    C6532by mo3736r = abstractC6528bu.mo3736r();
                    while (i2 < mo3736r.f26415b) {
                        m3724a(abstractC6528bu, mo3736r.f26414a, i - 1);
                        i2++;
                    }
                    abstractC6528bu.mo3735s();
                    return;
                case 15:
                    C6524bq mo3738p = abstractC6528bu.mo3738p();
                    while (i2 < mo3738p.f26393b) {
                        m3724a(abstractC6528bu, mo3738p.f26392a, i - 1);
                        i2++;
                    }
                    abstractC6528bu.mo3737q();
                    return;
            }
        } else {
            throw new C6501bb("Maximum skip depth exceeded");
        }
    }
}
