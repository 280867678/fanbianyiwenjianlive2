package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* renamed from: com.google.android.exoplayer2.extractor.mp4.f */
/* loaded from: classes.dex */
final class C2184f {

    /* renamed from: a */
    private static final int f14715a = 4096;

    /* renamed from: b */
    private static final int[] f14716b = {C2493ab.m20321h("isom"), C2493ab.m20321h("iso2"), C2493ab.m20321h("iso3"), C2493ab.m20321h("iso4"), C2493ab.m20321h("iso5"), C2493ab.m20321h("iso6"), C2493ab.m20321h("avc1"), C2493ab.m20321h("hvc1"), C2493ab.m20321h("hev1"), C2493ab.m20321h("mp41"), C2493ab.m20321h("mp42"), C2493ab.m20321h("3g2a"), C2493ab.m20321h("3g2b"), C2493ab.m20321h("3gr6"), C2493ab.m20321h("3gs6"), C2493ab.m20321h("3ge6"), C2493ab.m20321h("3gg6"), C2493ab.m20321h("M4V "), C2493ab.m20321h("M4A "), C2493ab.m20321h("f4v "), C2493ab.m20321h("kddi"), C2493ab.m20321h("M4VP"), C2493ab.m20321h("qt  "), C2493ab.m20321h("MSNV")};

    /* renamed from: a */
    public static boolean m22908a(ExtractorInput fVar) throws IOException, InterruptedException {
        return m22907a(fVar, true);
    }

    /* renamed from: b */
    public static boolean m22906b(ExtractorInput fVar) throws IOException, InterruptedException {
        return m22907a(fVar, false);
    }

    /* renamed from: a */
    private static boolean m22907a(ExtractorInput fVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long d = fVar.mo23125d();
        long j = -1;
        if (d == -1 || d > 4096) {
            d = 4096;
        }
        int i = (int) d;
        ParsableByteArray qVar = new ParsableByteArray(64);
        int i2 = 0;
        boolean z3 = false;
        while (i2 < i) {
            qVar.m20199a(8);
            fVar.mo23126c(qVar.f18482a, 0, 8);
            long q = qVar.m20173q();
            int s = qVar.m20171s();
            int i3 = 16;
            if (q == 1) {
                fVar.mo23126c(qVar.f18482a, 8, 8);
                qVar.m20192b(16);
                q = qVar.m20206A();
            } else {
                if (q == 0) {
                    long d2 = fVar.mo23125d();
                    if (d2 != j) {
                        q = 8 + (d2 - fVar.mo23128c());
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
            if (s != Atom.f14571G) {
                if (s == Atom.f14580P || s == Atom.f14582R) {
                    z2 = true;
                    break;
                } else if ((i2 + q) - j2 >= i) {
                    break;
                } else {
                    int i4 = (int) (q - j2);
                    i2 += i4;
                    if (s == Atom.f14642f) {
                        if (i4 < 8) {
                            return false;
                        }
                        qVar.m20199a(i4);
                        fVar.mo23126c(qVar.f18482a, 0, i4);
                        int i5 = i4 / 4;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            if (i6 == 1) {
                                qVar.m20188d(4);
                            } else if (m22909a(qVar.m20171s())) {
                                z3 = true;
                                break;
                            }
                            i6++;
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i4 != 0) {
                        fVar.mo23127c(i4);
                    }
                    j = -1;
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }

    /* renamed from: a */
    private static boolean m22909a(int i) {
        if ((i >>> 8) == C2493ab.m20321h("3gp")) {
            return true;
        }
        for (int i2 : f14716b) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private C2184f() {
    }
}
