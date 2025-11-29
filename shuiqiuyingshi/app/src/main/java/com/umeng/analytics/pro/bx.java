package com.umeng.analytics.pro;

import com.umeng.analytics.pro.bo;

/* compiled from: TProtocolUtil.java */
/* loaded from: classes6.dex */
public class bx {

    /* renamed from: a  reason: collision with root package name */
    private static int f5025a = Integer.MAX_VALUE;

    public static void a(int i) {
        f5025a = i;
    }

    public static void a(bu buVar, byte b2) throws bb {
        a(buVar, b2, f5025a);
    }

    public static void a(bu buVar, byte b2, int i) throws bb {
        if (i <= 0) {
            throw new bb("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b2) {
            case 2:
                buVar.t();
                return;
            case 3:
                buVar.u();
                return;
            case 4:
                buVar.y();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                buVar.v();
                return;
            case 8:
                buVar.w();
                return;
            case 10:
                buVar.x();
                return;
            case 11:
                buVar.A();
                return;
            case 12:
                buVar.j();
                while (true) {
                    bp l = buVar.l();
                    if (l.f5014b != 0) {
                        a(buVar, l.f5014b, i - 1);
                        buVar.m();
                    } else {
                        buVar.k();
                        return;
                    }
                }
            case 13:
                br n = buVar.n();
                while (i2 < n.c) {
                    int i3 = i - 1;
                    a(buVar, n.f5017a, i3);
                    a(buVar, n.f5018b, i3);
                    i2++;
                }
                buVar.o();
                return;
            case 14:
                by r = buVar.r();
                while (i2 < r.f5027b) {
                    a(buVar, r.f5026a, i - 1);
                    i2++;
                }
                buVar.s();
                return;
            case 15:
                bq p = buVar.p();
                while (i2 < p.f5016b) {
                    a(buVar, p.f5015a, i - 1);
                    i2++;
                }
                buVar.q();
                return;
        }
    }

    public static bw a(byte[] bArr, bw bwVar) {
        if (bArr[0] > 16) {
            return new bo.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? bwVar : new bo.a();
    }
}
