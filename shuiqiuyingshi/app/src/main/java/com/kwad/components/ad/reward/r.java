package com.kwad.components.ad.reward;

/* loaded from: classes6.dex */
public final class r {
    public static void a(int i, int i2, l lVar, com.kwad.components.ad.reward.model.c cVar) {
        if (i == 0) {
            com.kwad.sdk.core.report.a.g(cVar.d(), 1);
        } else if (i == 1) {
            boolean j = lVar.C.j();
            if (i2 == 0) {
                if (!j) {
                    return;
                }
                com.kwad.sdk.core.report.a.g(cVar.d(), 1);
            } else if (j) {
                com.kwad.sdk.core.report.a.g(cVar.d(), 5);
            } else {
                com.kwad.sdk.core.report.a.g(cVar.d(), 4);
            }
        } else if (i != 2) {
        } else {
            boolean l = lVar.B.l();
            if (i2 == 0) {
                if (!l) {
                    return;
                }
                com.kwad.sdk.core.report.a.g(cVar.d(), 1);
            } else if (l) {
                com.kwad.sdk.core.report.a.g(cVar.d(), 3);
            } else {
                com.kwad.sdk.core.report.a.g(cVar.d(), 2);
            }
        }
    }
}
