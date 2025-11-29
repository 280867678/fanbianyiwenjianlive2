package e.j.a.a.m0.v;

import e.j.a.a.m0.h;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f9442a = {i0.b("isom"), i0.b("iso2"), i0.b("iso3"), i0.b("iso4"), i0.b("iso5"), i0.b("iso6"), i0.b("avc1"), i0.b("hvc1"), i0.b("hev1"), i0.b("mp41"), i0.b("mp42"), i0.b("3g2a"), i0.b("3g2b"), i0.b("3gr6"), i0.b("3gs6"), i0.b("3ge6"), i0.b("3gg6"), i0.b("M4V "), i0.b("M4A "), i0.b("f4v "), i0.b("kddi"), i0.b("M4VP"), i0.b("qt  "), i0.b("MSNV")};

    public static boolean a(h hVar) throws IOException, InterruptedException {
        return a(hVar, true);
    }

    public static boolean b(h hVar) throws IOException, InterruptedException {
        return a(hVar, false);
    }

    public static boolean a(h hVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long a2 = hVar.a();
        long j = -1;
        if (a2 == -1 || a2 > 4096) {
            a2 = 4096;
        }
        int i2 = (int) a2;
        v vVar = new v(64);
        int i3 = 0;
        boolean z3 = false;
        while (i3 < i2) {
            vVar.c(8);
            hVar.a(vVar.f10906a, 0, 8);
            long w = vVar.w();
            int i4 = vVar.i();
            int i5 = 16;
            if (w == 1) {
                hVar.a(vVar.f10906a, 8, 8);
                vVar.d(16);
                w = vVar.z();
            } else {
                if (w == 0) {
                    long a3 = hVar.a();
                    if (a3 != j) {
                        w = 8 + (a3 - hVar.getPosition());
                    }
                }
                i5 = 8;
            }
            long j2 = i5;
            if (w < j2) {
                return false;
            }
            i3 += i5;
            if (i4 != c.C) {
                if (i4 == c.L || i4 == c.N) {
                    z2 = true;
                    break;
                } else if ((i3 + w) - j2 >= i2) {
                    break;
                } else {
                    int i6 = (int) (w - j2);
                    i3 += i6;
                    if (i4 == c.f9348b) {
                        if (i6 < 8) {
                            return false;
                        }
                        vVar.c(i6);
                        hVar.a(vVar.f10906a, 0, i6);
                        int i7 = i6 / 4;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= i7) {
                                break;
                            }
                            if (i8 == 1) {
                                vVar.f(4);
                            } else if (a(vVar.i())) {
                                z3 = true;
                                break;
                            }
                            i8++;
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i6 != 0) {
                        hVar.a(i6);
                    }
                    j = -1;
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }

    public static boolean a(int i2) {
        if ((i2 >>> 8) == i0.b("3gp")) {
            return true;
        }
        for (int i3 : f9442a) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }
}
