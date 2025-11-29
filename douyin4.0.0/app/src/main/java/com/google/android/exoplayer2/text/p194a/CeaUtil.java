package com.google.android.exoplayer2.text.p194a;

import android.util.Log;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.text.a.f */
/* loaded from: classes.dex */
public final class CeaUtil {

    /* renamed from: a */
    private static final String f19232a = "CeaUtil";

    /* renamed from: b */
    private static final int f19233b = 4;

    /* renamed from: c */
    private static final int f19234c = 181;

    /* renamed from: d */
    private static final int f19235d = 49;

    /* renamed from: e */
    private static final int f19236e = 47;

    /* renamed from: f */
    private static final int f19237f = C2855ab.m22906h("GA94");

    /* renamed from: g */
    private static final int f19238g = C2855ab.m22906h("DTG1");

    /* renamed from: h */
    private static final int f19239h = 3;

    /* renamed from: a */
    public static void m23812a(long j, ParsableByteArray qVar, TrackOutput[] oVarArr) {
        while (qVar.m22778b() > 1) {
            int a = m23811a(qVar);
            int a2 = m23811a(qVar);
            int d = qVar.m22774d() + a2;
            if (a2 == -1 || a2 > qVar.m22778b()) {
                Log.w(f19232a, "Skipping remainder of malformed SEI NAL unit.");
                d = qVar.m22776c();
            } else if (a == 4 && a2 >= 8) {
                int h = qVar.m22767h();
                int i = qVar.m22766i();
                int s = i == 49 ? qVar.m22756s() : 0;
                int h2 = qVar.m22767h();
                if (i == 47) {
                    qVar.m22773d(1);
                }
                boolean z = h == f19234c && (i == 49 || i == 47) && h2 == 3;
                if (i == 49) {
                    z &= s == f19237f || s == f19238g;
                }
                if (z) {
                    qVar.m22773d(1);
                    int h3 = (qVar.m22767h() & 31) * 3;
                    int d2 = qVar.m22774d();
                    for (TrackOutput oVar : oVarArr) {
                        qVar.m22775c(d2);
                        oVar.mo23961a(qVar, h3);
                        oVar.mo23972a(j, 1, h3, 0, null);
                    }
                }
            }
            qVar.m22775c(d);
        }
    }

    /* renamed from: a */
    private static int m23811a(ParsableByteArray qVar) {
        int i = 0;
        while (qVar.m22778b() != 0) {
            int h = qVar.m22767h();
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
