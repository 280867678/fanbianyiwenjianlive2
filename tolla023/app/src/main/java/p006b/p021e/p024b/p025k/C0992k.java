package p006b.p021e.p024b.p025k;

import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.k.k */
/* loaded from: classes.dex */
public class C0992k {

    /* renamed from: a */
    static boolean[] f5297a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m23177a(C0985f c0985f, C0964d c0964d, C0982e c0982e) {
        c0982e.f5189o = -1;
        c0982e.f5191p = -1;
        C0982e.EnumC0984b enumC0984b = c0985f.f5157V[0];
        C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.WRAP_CONTENT;
        if (enumC0984b != enumC0984b2 && c0982e.f5157V[0] == C0982e.EnumC0984b.MATCH_PARENT) {
            int i = c0982e.f5143K.f5118g;
            int m23340U = c0985f.m23340U() - c0982e.f5147M.f5118g;
            C0979d c0979d = c0982e.f5143K;
            c0979d.f5120i = c0964d.m23466q(c0979d);
            C0979d c0979d2 = c0982e.f5147M;
            c0979d2.f5120i = c0964d.m23466q(c0979d2);
            c0964d.m23477f(c0982e.f5143K.f5120i, i);
            c0964d.m23477f(c0982e.f5147M.f5120i, m23340U);
            c0982e.f5189o = 2;
            c0982e.m23375C0(i, m23340U);
        }
        if (c0985f.f5157V[1] == enumC0984b2 || c0982e.f5157V[1] != C0982e.EnumC0984b.MATCH_PARENT) {
            return;
        }
        int i2 = c0982e.f5145L.f5118g;
        int m23289y = c0985f.m23289y() - c0982e.f5149N.f5118g;
        C0979d c0979d3 = c0982e.f5145L;
        c0979d3.f5120i = c0964d.m23466q(c0979d3);
        C0979d c0979d4 = c0982e.f5149N;
        c0979d4.f5120i = c0964d.m23466q(c0979d4);
        c0964d.m23477f(c0982e.f5145L.f5120i, i2);
        c0964d.m23477f(c0982e.f5149N.f5120i, m23289y);
        if (c0982e.f5176h0 > 0 || c0982e.m23342T() == 8) {
            C0979d c0979d5 = c0982e.f5150O;
            c0979d5.f5120i = c0964d.m23466q(c0979d5);
            c0964d.m23477f(c0982e.f5150O.f5120i, c0982e.f5176h0 + i2);
        }
        c0982e.f5191p = 2;
        c0982e.m23341T0(i2, m23289y);
    }

    /* renamed from: b */
    public static final boolean m23176b(int i, int i2) {
        return (i & i2) == i2;
    }
}
