package com.google.android.exoplayer2.text.j;

import android.util.Log;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;

/* compiled from: CeaUtil.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5357a = "CeaUtil";

    /* renamed from: b  reason: collision with root package name */
    private static final int f5358b = 4;

    /* renamed from: c  reason: collision with root package name */
    private static final int f5359c = 181;

    /* renamed from: d  reason: collision with root package name */
    private static final int f5360d = 49;
    private static final int e = 47;
    private static final int f = b0.d("GA94");
    private static final int g = b0.d("DTG1");
    private static final int h = 3;

    private f() {
    }

    public static void a(long j, q qVar, o[] oVarArr) {
        while (qVar.a() > 1) {
            int a2 = a(qVar);
            int a3 = a(qVar);
            int c2 = qVar.c() + a3;
            if (a3 == -1 || a3 > qVar.a()) {
                Log.w(f5357a, "Skipping remainder of malformed SEI NAL unit.");
                c2 = qVar.d();
            } else if (a2 == 4 && a3 >= 8) {
                int x = qVar.x();
                int D = qVar.D();
                int i = D == 49 ? qVar.i() : 0;
                int x2 = qVar.x();
                if (D == 47) {
                    qVar.f(1);
                }
                boolean z = x == f5359c && (D == 49 || D == 47) && x2 == 3;
                if (D == 49) {
                    z &= i == f || i == g;
                }
                if (z) {
                    qVar.f(1);
                    int x3 = (qVar.x() & 31) * 3;
                    int c3 = qVar.c();
                    for (o oVar : oVarArr) {
                        qVar.e(c3);
                        oVar.a(qVar, x3);
                        oVar.a(j, 1, x3, 0, null);
                    }
                }
            }
            qVar.e(c2);
        }
    }

    private static int a(q qVar) {
        int i = 0;
        while (qVar.a() != 0) {
            int x = qVar.x();
            i += x;
            if (x != 255) {
                return i;
            }
        }
        return -1;
    }
}
