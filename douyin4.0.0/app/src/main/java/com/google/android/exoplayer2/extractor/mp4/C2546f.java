package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* renamed from: com.google.android.exoplayer2.extractor.mp4.f */
/* loaded from: classes.dex */
final class C2546f {

    /* renamed from: a */
    private static final int f16741a = 4096;

    /* renamed from: b */
    private static final int[] f16742b = {C2855ab.m22906h("isom"), C2855ab.m22906h("iso2"), C2855ab.m22906h("iso3"), C2855ab.m22906h("iso4"), C2855ab.m22906h("iso5"), C2855ab.m22906h("iso6"), C2855ab.m22906h("avc1"), C2855ab.m22906h("hvc1"), C2855ab.m22906h("hev1"), C2855ab.m22906h("mp41"), C2855ab.m22906h("mp42"), C2855ab.m22906h("3g2a"), C2855ab.m22906h("3g2b"), C2855ab.m22906h("3gr6"), C2855ab.m22906h("3gs6"), C2855ab.m22906h("3ge6"), C2855ab.m22906h("3gg6"), C2855ab.m22906h("M4V "), C2855ab.m22906h("M4A "), C2855ab.m22906h("f4v "), C2855ab.m22906h("kddi"), C2855ab.m22906h("M4VP"), C2855ab.m22906h("qt  "), C2855ab.m22906h("MSNV")};

    /* renamed from: a */
    public static boolean m25493a(ExtractorInput fVar) throws IOException, InterruptedException {
        return m25492a(fVar, true);
    }

    /* renamed from: b */
    public static boolean m25491b(ExtractorInput fVar) throws IOException, InterruptedException {
        return m25492a(fVar, false);
    }

    /* renamed from: a */
    private static boolean m25492a(ExtractorInput fVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long d = fVar.mo25710d();
        long j = -1;
        if (d == -1 || d > 4096) {
            d = 4096;
        }
        int i = (int) d;
        ParsableByteArray qVar = new ParsableByteArray(64);
        int i2 = 0;
        boolean z3 = false;
        while (i2 < i) {
            qVar.m22784a(8);
            fVar.mo25711c(qVar.f20508a, 0, 8);
            long q = qVar.m22758q();
            int s = qVar.m22756s();
            int i3 = 16;
            if (q == 1) {
                fVar.mo25711c(qVar.f20508a, 8, 8);
                qVar.m22777b(16);
                q = qVar.m22791A();
            } else {
                if (q == 0) {
                    long d2 = fVar.mo25710d();
                    if (d2 != j) {
                        q = 8 + (d2 - fVar.mo25713c());
                        i3 = 8;
                    }
                }
                i3 = 8;
            }
            long j2 = i3;
            if (q < j2) {
                return false;
            }
            i2 += i3;
            if (s != Atom.f16597G) {
                if (s == Atom.f16606P || s == Atom.f16608R) {
                    z2 = true;
                    break;
                } else if ((i2 + q) - j2 >= i) {
                    break;
                } else {
                    int i4 = (int) (q - j2);
                    i2 += i4;
                    if (s == Atom.f16668f) {
                        if (i4 < 8) {
                            return false;
                        }
                        qVar.m22784a(i4);
                        fVar.mo25711c(qVar.f20508a, 0, i4);
                        int i5 = i4 / 4;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            if (i6 == 1) {
                                qVar.m22773d(4);
                            } else if (m25494a(qVar.m22756s())) {
                                z3 = true;
                                break;
                            }
                            i6++;
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i4 != 0) {
                        fVar.mo25712c(i4);
                    }
                    j = -1;
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }

    /* renamed from: a */
    private static boolean m25494a(int i) {
        if ((i >>> 8) == C2855ab.m22906h("3gp")) {
            return true;
        }
        for (int i2 : f16742b) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private C2546f() {
    }
}
