package com.google.android.exoplayer2.text.p174a;

import android.util.Log;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.text.a.f */
/* loaded from: classes.dex */
public final class CeaUtil {

    /* renamed from: a */
    private static final String f17206a = "CeaUtil";

    /* renamed from: b */
    private static final int f17207b = 4;

    /* renamed from: c */
    private static final int f17208c = 181;

    /* renamed from: d */
    private static final int f17209d = 49;

    /* renamed from: e */
    private static final int f17210e = 47;

    /* renamed from: f */
    private static final int f17211f = C2493ab.m20321h("GA94");

    /* renamed from: g */
    private static final int f17212g = C2493ab.m20321h("DTG1");

    /* renamed from: h */
    private static final int f17213h = 3;

    /* renamed from: a */
    public static void m21227a(long j, ParsableByteArray qVar, TrackOutput[] oVarArr) {
        while (qVar.m20193b() > 1) {
            int a = m21226a(qVar);
            int a2 = m21226a(qVar);
            int d = qVar.m20189d() + a2;
            if (a2 == -1 || a2 > qVar.m20193b()) {
                Log.w(f17206a, "Skipping remainder of malformed SEI NAL unit.");
                d = qVar.m20191c();
            } else if (a == 4 && a2 >= 8) {
                int h = qVar.m20182h();
                int i = qVar.m20181i();
                int s = i == 49 ? qVar.m20171s() : 0;
                int h2 = qVar.m20182h();
                if (i == 47) {
                    qVar.m20188d(1);
                }
                boolean z = h == f17208c && (i == 49 || i == 47) && h2 == 3;
                if (i == 49) {
                    z &= s == f17211f || s == f17212g;
                }
                if (z) {
                    qVar.m20188d(1);
                    int h3 = (qVar.m20182h() & 31) * 3;
                    int d2 = qVar.m20189d();
                    for (TrackOutput oVar : oVarArr) {
                        qVar.m20190c(d2);
                        oVar.mo21376a(qVar, h3);
                        oVar.mo21387a(j, 1, h3, 0, null);
                    }
                }
            }
            qVar.m20190c(d);
        }
    }

    /* renamed from: a */
    private static int m21226a(ParsableByteArray qVar) {
        int i = 0;
        while (qVar.m20193b() != 0) {
            int h = qVar.m20182h();
            i += h;
            if (h != 255) {
                return i;
            }
        }
        return -1;
    }

    private CeaUtil() {
    }
}
