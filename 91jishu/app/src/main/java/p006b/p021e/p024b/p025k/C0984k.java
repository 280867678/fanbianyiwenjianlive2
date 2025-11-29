package p006b.p021e.p024b.p025k;

import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.k.k */
/* loaded from: classes.dex */
public class C0984k {

    /* renamed from: a */
    static boolean[] f5312a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m22132a(C0977f c0977f, C0956d c0956d, C0974e c0974e) {
        c0974e.f5204o = -1;
        c0974e.f5206p = -1;
        C0974e.EnumC0976b enumC0976b = c0977f.f5172V[0];
        C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.WRAP_CONTENT;
        if (enumC0976b != enumC0976b2 && c0974e.f5172V[0] == C0974e.EnumC0976b.MATCH_PARENT) {
            int i = c0974e.f5158K.f5133g;
            int m22295U = c0977f.m22295U() - c0974e.f5162M.f5133g;
            C0971d c0971d = c0974e.f5158K;
            c0971d.f5135i = c0956d.m22421q(c0971d);
            C0971d c0971d2 = c0974e.f5162M;
            c0971d2.f5135i = c0956d.m22421q(c0971d2);
            c0956d.m22432f(c0974e.f5158K.f5135i, i);
            c0956d.m22432f(c0974e.f5162M.f5135i, m22295U);
            c0974e.f5204o = 2;
            c0974e.m22330C0(i, m22295U);
        }
        if (c0977f.f5172V[1] == enumC0976b2 || c0974e.f5172V[1] != C0974e.EnumC0976b.MATCH_PARENT) {
            return;
        }
        int i2 = c0974e.f5160L.f5133g;
        int m22244y = c0977f.m22244y() - c0974e.f5164N.f5133g;
        C0971d c0971d3 = c0974e.f5160L;
        c0971d3.f5135i = c0956d.m22421q(c0971d3);
        C0971d c0971d4 = c0974e.f5164N;
        c0971d4.f5135i = c0956d.m22421q(c0971d4);
        c0956d.m22432f(c0974e.f5160L.f5135i, i2);
        c0956d.m22432f(c0974e.f5164N.f5135i, m22244y);
        if (c0974e.f5191h0 > 0 || c0974e.m22297T() == 8) {
            C0971d c0971d5 = c0974e.f5165O;
            c0971d5.f5135i = c0956d.m22421q(c0971d5);
            c0956d.m22432f(c0974e.f5165O.f5135i, c0974e.f5191h0 + i2);
        }
        c0974e.f5206p = 2;
        c0974e.m22296T0(i2, m22244y);
    }

    /* renamed from: b */
    public static final boolean m22131b(int i, int i2) {
        return (i & i2) == i2;
    }
}
