package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import com.p117c.p118a.p119a.p124e.C3893h;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.h */
/* loaded from: classes4.dex */
final class C6227h {

    /* renamed from: a */
    private static final int f19244a = 4096;

    /* renamed from: b */
    private static final int[] f19245b = {C6812ad.m47729h("isom"), C6812ad.m47729h("iso2"), C6812ad.m47729h("iso3"), C6812ad.m47729h("iso4"), C6812ad.m47729h("iso5"), C6812ad.m47729h("iso6"), C6812ad.m47729h(C3893h.f11477d), C6812ad.m47729h(C3893h.f11480g), C6812ad.m47729h(C3893h.f11481h), C6812ad.m47729h("mp41"), C6812ad.m47729h("mp42"), C6812ad.m47729h("3g2a"), C6812ad.m47729h("3g2b"), C6812ad.m47729h("3gr6"), C6812ad.m47729h("3gs6"), C6812ad.m47729h("3ge6"), C6812ad.m47729h("3gg6"), C6812ad.m47729h("M4V "), C6812ad.m47729h("M4A "), C6812ad.m47729h("f4v "), C6812ad.m47729h("kddi"), C6812ad.m47729h("M4VP"), C6812ad.m47729h("qt  "), C6812ad.m47729h("MSNV")};

    /* renamed from: a */
    public static boolean m50163a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return m50162a(fVar, true);
    }

    /* renamed from: b */
    public static boolean m50161b(AbstractC6140f fVar) throws IOException, InterruptedException {
        return m50162a(fVar, false);
    }

    /* renamed from: a */
    private static boolean m50162a(AbstractC6140f fVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long d = fVar.mo50433d();
        long j = -1;
        if (d == -1 || d > 4096) {
            d = 4096;
        }
        int i = (int) d;
        C6836r rVar = new C6836r(64);
        int i2 = 0;
        boolean z3 = false;
        while (i2 < i) {
            rVar.m47605a(8);
            fVar.mo50434c(rVar.f22633a, 0, 8);
            long q = rVar.m47579q();
            int s = rVar.m47577s();
            int i3 = 16;
            if (q == 1) {
                fVar.mo50434c(rVar.f22633a, 8, 8);
                rVar.m47598b(16);
                q = rVar.m47612A();
            } else {
                if (q == 0) {
                    long d2 = fVar.mo50433d();
                    if (d2 != j) {
                        q = 8 + (d2 - fVar.mo50436c());
                    }
                }
                i3 = 8;
            }
            long j2 = i3;
            if (q < j2) {
                return false;
            }
            i2 += i3;
            if (s != AbstractC6208a.f19009G) {
                if (s == AbstractC6208a.f19018P || s == AbstractC6208a.f19020R) {
                    z2 = true;
                    break;
                } else if ((i2 + q) - j2 >= i) {
                    break;
                } else {
                    int i4 = (int) (q - j2);
                    i2 += i4;
                    if (s == AbstractC6208a.f19080f) {
                        if (i4 < 8) {
                            return false;
                        }
                        rVar.m47605a(i4);
                        fVar.mo50434c(rVar.f22633a, 0, i4);
                        int i5 = i4 / 4;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            if (i6 == 1) {
                                rVar.m47594d(4);
                            } else if (m50164a(rVar.m47577s())) {
                                z3 = true;
                                break;
                            }
                            i6++;
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i4 != 0) {
                        fVar.mo50435c(i4);
                    }
                    j = -1;
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }

    /* renamed from: a */
    private static boolean m50164a(int i) {
        if ((i >>> 8) == C6812ad.m47729h("3gp")) {
            return true;
        }
        for (int i2 : f19245b) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private C6227h() {
    }
}
