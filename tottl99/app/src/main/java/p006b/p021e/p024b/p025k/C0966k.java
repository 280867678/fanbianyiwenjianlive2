package p006b.p021e.p024b.p025k;

import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.k.k */
/* loaded from: classes.dex */
public class C0966k {

    /* renamed from: a */
    static boolean[] f5306a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m5624a(C0959f c0959f, C0938d c0938d, C0956e c0956e) {
        c0956e.f5198o = -1;
        c0956e.f5200p = -1;
        C0956e.EnumC0958b enumC0958b = c0959f.f5166V[0];
        C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.WRAP_CONTENT;
        if (enumC0958b != enumC0958b2 && c0956e.f5166V[0] == C0956e.EnumC0958b.MATCH_PARENT) {
            int i = c0956e.f5152K.f5127g;
            int mo5615U = c0959f.mo5615U() - c0956e.f5156M.f5127g;
            C0953d c0953d = c0956e.f5152K;
            c0953d.f5129i = c0938d.mo5510q(c0953d);
            C0953d c0953d2 = c0956e.f5156M;
            c0953d2.f5129i = c0938d.mo5510q(c0953d2);
            c0938d.mo5501f(c0956e.f5152K.f5129i, i);
            c0938d.mo5501f(c0956e.f5156M.f5129i, mo5615U);
            c0956e.f5198o = 2;
            c0956e.mo5580C0(i, mo5615U);
        }
        if (c0959f.f5166V[1] == enumC0958b2 || c0956e.f5166V[1] != C0956e.EnumC0958b.MATCH_PARENT) {
            return;
        }
        int i2 = c0956e.f5154L.f5127g;
        int mo5668y = c0959f.mo5668y() - c0956e.f5158N.f5127g;
        C0953d c0953d3 = c0956e.f5154L;
        c0953d3.f5129i = c0938d.mo5510q(c0953d3);
        C0953d c0953d4 = c0956e.f5158N;
        c0953d4.f5129i = c0938d.mo5510q(c0953d4);
        c0938d.mo5501f(c0956e.f5154L.f5129i, i2);
        c0938d.mo5501f(c0956e.f5158N.f5129i, mo5668y);
        if (c0956e.f5185h0 > 0 || c0956e.mo5613T() == 8) {
            C0953d c0953d5 = c0956e.f5159O;
            c0953d5.f5129i = c0938d.mo5510q(c0953d5);
            c0938d.mo5501f(c0956e.f5159O.f5129i, c0956e.f5185h0 + i2);
        }
        c0956e.f5200p = 2;
        c0956e.mo5614T0(i2, mo5668y);
    }

    /* renamed from: b */
    public static final boolean m5625b(int i, int i2) {
        return (i & i2) == i2;
    }
}
