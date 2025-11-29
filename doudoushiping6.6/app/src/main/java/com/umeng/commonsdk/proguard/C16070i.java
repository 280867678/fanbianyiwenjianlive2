package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.C16026ae;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.umeng.commonsdk.proguard.i */
/* loaded from: classes3.dex */
public class C16070i {

    /* renamed from: a */
    private static int f49977a = Integer.MAX_VALUE;

    /* renamed from: a */
    public static void m24217a(int i) {
        f49977a = i;
    }

    /* renamed from: a */
    public static void m24216a(AbstractC16062g gVar, byte b) throws C16079r {
        m24215a(gVar, b, f49977a);
    }

    /* renamed from: a */
    public static void m24215a(AbstractC16062g gVar, byte b, int i) throws C16079r {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    gVar.mo24301t();
                    return;
                case 3:
                    gVar.mo24300u();
                    return;
                case 4:
                    gVar.mo24296y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    gVar.mo24299v();
                    return;
                case 8:
                    gVar.mo24298w();
                    return;
                case 10:
                    gVar.mo24297x();
                    return;
                case 11:
                    gVar.mo24338A();
                    return;
                case 12:
                    gVar.mo24311j();
                    while (true) {
                        C16056b l = gVar.mo24309l();
                        if (l.f49915b == 0) {
                            gVar.mo24310k();
                            return;
                        } else {
                            m24215a(gVar, l.f49915b, i - 1);
                            gVar.mo24308m();
                        }
                    }
                case 13:
                    C16059d n = gVar.mo24307n();
                    while (i2 < n.f49924c) {
                        int i3 = i - 1;
                        m24215a(gVar, n.f49922a, i3);
                        m24215a(gVar, n.f49923b, i3);
                        i2++;
                    }
                    gVar.mo24306o();
                    return;
                case 14:
                    C16071j r = gVar.mo24303r();
                    while (i2 < r.f49979b) {
                        m24215a(gVar, r.f49978a, i - 1);
                        i2++;
                    }
                    gVar.mo24302s();
                    return;
                case 15:
                    C16058c p = gVar.mo24305p();
                    while (i2 < p.f49921b) {
                        m24215a(gVar, p.f49920a, i - 1);
                        i2++;
                    }
                    gVar.mo24304q();
                    return;
            }
        } else {
            throw new C16079r("Maximum skip depth exceeded");
        }
    }

    /* renamed from: a */
    public static AbstractC16039am m24214a(byte[] bArr, AbstractC16039am amVar) {
        if (bArr[0] > 16) {
            return new C16026ae.C16027a();
        }
        return (bArr.length <= 1 || (bArr[1] & C19592n.f60139a) == 0) ? amVar : new C16026ae.C16027a();
    }
}
