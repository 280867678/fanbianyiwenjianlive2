package com.google.android.exoplayer2.text.p209a;

import android.util.Log;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.text.a.f */
/* loaded from: classes4.dex */
public final class C6609f {

    /* renamed from: a */
    private static final String f21324a = "CeaUtil";

    /* renamed from: b */
    private static final int f21325b = 4;

    /* renamed from: c */
    private static final int f21326c = 181;

    /* renamed from: d */
    private static final int f21327d = 49;

    /* renamed from: e */
    private static final int f21328e = 47;

    /* renamed from: f */
    private static final int f21329f = C6812ad.m47729h("GA94");

    /* renamed from: g */
    private static final int f21330g = C6812ad.m47729h("DTG1");

    /* renamed from: h */
    private static final int f21331h = 3;

    /* renamed from: a */
    public static void m48661a(long j, C6836r rVar, AbstractC6234o[] oVarArr) {
        while (rVar.m47599b() > 1) {
            int a = m48660a(rVar);
            int a2 = m48660a(rVar);
            int d = rVar.m47595d() + a2;
            if (a2 == -1 || a2 > rVar.m47599b()) {
                Log.w(f21324a, "Skipping remainder of malformed SEI NAL unit.");
                d = rVar.m47597c();
            } else if (a == 4 && a2 >= 8) {
                int h = rVar.m47588h();
                int i = rVar.m47587i();
                int s = i == 49 ? rVar.m47577s() : 0;
                int h2 = rVar.m47588h();
                if (i == 47) {
                    rVar.m47594d(1);
                }
                boolean z = h == 181 && (i == 49 || i == 47) && h2 == 3;
                if (i == 49) {
                    z &= s == f21329f || s == f21330g;
                }
                if (z) {
                    rVar.m47594d(1);
                    int h3 = (rVar.m47588h() & 31) * 3;
                    int d2 = rVar.m47595d();
                    for (AbstractC6234o oVar : oVarArr) {
                        rVar.m47596c(d2);
                        oVar.mo48801a(rVar, h3);
                        oVar.mo48812a(j, 1, h3, 0, null);
                    }
                }
            }
            rVar.m47596c(d);
        }
    }

    /* renamed from: a */
    private static int m48660a(C6836r rVar) {
        int i = 0;
        while (rVar.m47599b() != 0) {
            int h = rVar.m47588h();
            i += h;
            if (h != 255) {
                return i;
            }
        }
        return -1;
    }

    private C6609f() {
    }
}
