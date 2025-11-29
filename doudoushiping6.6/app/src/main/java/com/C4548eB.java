package com;

import java.util.Collections;
import java.util.List;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* compiled from: ۖۖۖۢۢۖۢۖۖۖۖۖۖۖۢۢۖۖۢۖۖۖۖۢۖۢۢۖۢۢ */
/* renamed from: com.eB */
/* loaded from: classes6.dex */
public final class C4548eB implements AbstractC4375dO {

    /* renamed from: a */
    public final AbstractC11467ru f13248a;

    public C4548eB(AbstractC11467ru ruVar) {
        this.f13248a = ruVar;
    }

    @Override // com.AbstractC4375dO
    /* renamed from: a */
    public C7952jb mo31155a(AbstractC4374dN dNVar) {
        boolean z;
        C7696ip ipVar = (C7696ip) dNVar;
        C5177gH gHVar = ipVar.f25626f;
        String str = null;
        if (gHVar != null) {
            C5176gG gGVar = new C5176gG(gHVar);
            AbstractC7607hr hrVar = gHVar.f15412d;
            if (hrVar != null) {
                long j = ((C7608hs) hrVar).f25368a;
                if (j != -1) {
                    gGVar.m52383a("Content-Length", Long.toString(j));
                    gGVar.f15406c.m57193a(C20552k.f63617g);
                } else {
                    gGVar.m52383a(C20552k.f63617g, C20551j.f63427b);
                    gGVar.f15406c.m57193a("Content-Length");
                }
            }
            if (gHVar.f15411c.m57188a("Host") == null) {
                gGVar.m52383a("Host", C8600oh.m42081a(gHVar.f15409a, false));
            }
            if (gHVar.f15411c.m57188a("Connection") == null) {
                gGVar.m52383a("Connection", C20552k.f63461J);
            }
            if (gHVar.f15411c.m57188a("Accept-Encoding") == null && gHVar.f15411c.m57188a("Range") == null) {
                gGVar.m52383a("Accept-Encoding", "gzip");
                z = true;
            } else {
                z = false;
            }
            if (((C11468rv) this.f13248a) != null) {
                List emptyList = Collections.emptyList();
                if (!emptyList.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int size = emptyList.size();
                    for (int i = 0; i < size; i++) {
                        if (i > 0) {
                            sb.append("; ");
                        }
                        C11378qK qKVar = (C11378qK) emptyList.get(i);
                        sb.append(qKVar.f38940a);
                        sb.append('=');
                        sb.append(qKVar.f38941b);
                    }
                    gGVar.m52383a("Cookie", sb.toString());
                }
                if (gHVar.f15411c.m57188a("User-Agent") == null) {
                    gGVar.m52383a("User-Agent", "okhttp/3.7.0");
                }
                C7952jb a = ipVar.m44065a(gGVar.m52387a(), ipVar.f25622b, ipVar.f25623c, ipVar.f25624d);
                C7609ht.m44340a(this.f13248a, gHVar.f15409a, a.f25988f);
                C7734ja jaVar = new C7734ja(a);
                jaVar.f25672a = gHVar;
                if (z) {
                    String a2 = a.f25988f.m57188a("Content-Encoding");
                    if (a2 != null) {
                        str = a2;
                    }
                    if ("gzip".equalsIgnoreCase(str) && C7609ht.m44337b(a)) {
                        C4380dT dTVar = new C4380dT(a.f25989g.mo43712k());
                        C3965cf a3 = a.f25988f.m57190a();
                        a3.m57193a("Content-Encoding");
                        a3.m57193a("Content-Length");
                        C3966cg cgVar = new C3966cg(a3);
                        jaVar.m44006a(cgVar);
                        jaVar.f25678g = new C7954jd(cgVar, new C7699is(dTVar));
                    }
                }
                return jaVar.m44007a();
            }
            throw null;
        }
        throw null;
    }
}
