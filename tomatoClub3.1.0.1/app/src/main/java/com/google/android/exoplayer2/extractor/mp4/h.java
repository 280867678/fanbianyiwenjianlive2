package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.o;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* loaded from: classes.dex */
final class h {
    private static final int[] a = {a0.b("isom"), a0.b("iso2"), a0.b("iso3"), a0.b("iso4"), a0.b("iso5"), a0.b("iso6"), a0.b("avc1"), a0.b("hvc1"), a0.b("hev1"), a0.b("mp41"), a0.b("mp42"), a0.b("3g2a"), a0.b("3g2b"), a0.b("3gr6"), a0.b("3gs6"), a0.b("3ge6"), a0.b("3gg6"), a0.b("M4V "), a0.b("M4A "), a0.b("f4v "), a0.b("kddi"), a0.b("M4VP"), a0.b("qt  "), a0.b("MSNV")};

    public static boolean a(lb lbVar) throws IOException, InterruptedException {
        return a(lbVar, true);
    }

    public static boolean b(lb lbVar) throws IOException, InterruptedException {
        return a(lbVar, false);
    }

    private static boolean a(lb lbVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long b = lbVar.b();
        long j = -1;
        if (b == -1 || b > 4096) {
            b = 4096;
        }
        int i = (int) b;
        o oVar = new o(64);
        int i2 = 0;
        boolean z3 = false;
        while (i2 < i) {
            oVar.c(8);
            lbVar.a(oVar.a, 0, 8);
            long u = oVar.u();
            int g = oVar.g();
            int i3 = 16;
            if (u == 1) {
                lbVar.a(oVar.a, 8, 8);
                oVar.d(16);
                u = oVar.x();
            } else {
                if (u == 0) {
                    long b2 = lbVar.b();
                    if (b2 != j) {
                        u = 8 + (b2 - lbVar.getPosition());
                    }
                }
                i3 = 8;
            }
            long j2 = i3;
            if (u < j2) {
                return false;
            }
            i2 += i3;
            if (g != a.C) {
                if (g == a.L || g == a.N) {
                    z2 = true;
                    break;
                } else if ((i2 + u) - j2 >= i) {
                    break;
                } else {
                    int i4 = (int) (u - j2);
                    i2 += i4;
                    if (g == a.b) {
                        if (i4 < 8) {
                            return false;
                        }
                        oVar.c(i4);
                        lbVar.a(oVar.a, 0, i4);
                        int i5 = i4 / 4;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                break;
                            }
                            if (i6 == 1) {
                                oVar.f(4);
                            } else if (a(oVar.g())) {
                                z3 = true;
                                break;
                            }
                            i6++;
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i4 != 0) {
                        lbVar.a(i4);
                    }
                    j = -1;
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }

    private static boolean a(int i) {
        if ((i >>> 8) == a0.b("3gp")) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
