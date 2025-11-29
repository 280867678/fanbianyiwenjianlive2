package p067e.p170j.p171a.p172a.p205s0.p206l;

import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.l.g */
/* loaded from: classes.dex */
public final class CeaUtil {

    /* renamed from: a */
    public static final int f15850a = C4643i0.m6238b("GA94");

    /* renamed from: a */
    public static void m6871a(long j, ParsableByteArray vVar, TrackOutput[] qVarArr) {
        while (true) {
            boolean z = true;
            if (vVar.m6129a() > 1) {
                int a = m6870a(vVar);
                int a2 = m6870a(vVar);
                int c = vVar.m6120c() + a2;
                if (a2 == -1 || a2 > vVar.m6129a()) {
                    C4646o.m6182d("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    c = vVar.m6118d();
                } else if (a == 4 && a2 >= 8) {
                    int u = vVar.m6098u();
                    int A = vVar.m6132A();
                    int i = A == 49 ? vVar.m6110i() : 0;
                    int u2 = vVar.m6098u();
                    if (A == 47) {
                        vVar.m6113f(1);
                    }
                    boolean z2 = u == 181 && (A == 49 || A == 47) && u2 == 3;
                    if (A == 49) {
                        if (i != f15850a) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        m6869b(j, vVar, qVarArr);
                    }
                }
                vVar.m6115e(c);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m6869b(long j, ParsableByteArray vVar, TrackOutput[] qVarArr) {
        int u = vVar.m6098u();
        if ((u & 64) != 0) {
            vVar.m6113f(1);
            int i = (u & 31) * 3;
            int c = vVar.m6120c();
            for (TrackOutput qVar : qVarArr) {
                vVar.m6115e(c);
                qVar.mo7421a(vVar, i);
                qVar.mo7426a(j, 1, i, 0, null);
            }
        }
    }

    /* renamed from: a */
    public static int m6870a(ParsableByteArray vVar) {
        int i = 0;
        while (vVar.m6129a() != 0) {
            int u = vVar.m6098u();
            i += u;
            if (u != 255) {
                return i;
            }
        }
        return -1;
    }
}
