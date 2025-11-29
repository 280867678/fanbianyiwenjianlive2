package p067e.p170j.p171a.p172a.p179m0.p184v;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* compiled from: Sniffer.java */
/* renamed from: e.j.a.a.m0.v.k */
/* loaded from: classes.dex */
public final class C4440k {

    /* renamed from: a */
    public static final int[] f14340a = {C4643i0.m6238b("isom"), C4643i0.m6238b("iso2"), C4643i0.m6238b("iso3"), C4643i0.m6238b("iso4"), C4643i0.m6238b("iso5"), C4643i0.m6238b("iso6"), C4643i0.m6238b("avc1"), C4643i0.m6238b("hvc1"), C4643i0.m6238b("hev1"), C4643i0.m6238b("mp41"), C4643i0.m6238b("mp42"), C4643i0.m6238b("3g2a"), C4643i0.m6238b("3g2b"), C4643i0.m6238b("3gr6"), C4643i0.m6238b("3gs6"), C4643i0.m6238b("3ge6"), C4643i0.m6238b("3gg6"), C4643i0.m6238b("M4V "), C4643i0.m6238b("M4A "), C4643i0.m6238b("f4v "), C4643i0.m6238b("kddi"), C4643i0.m6238b("M4VP"), C4643i0.m6238b("qt  "), C4643i0.m6238b("MSNV")};

    /* renamed from: a */
    public static boolean m8059a(ExtractorInput hVar) throws IOException, InterruptedException {
        return m8058a(hVar, true);
    }

    /* renamed from: b */
    public static boolean m8057b(ExtractorInput hVar) throws IOException, InterruptedException {
        return m8058a(hVar, false);
    }

    /* renamed from: a */
    public static boolean m8058a(ExtractorInput hVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        long a = hVar.mo8298a();
        long j = -1;
        if (a == -1 || a > 4096) {
            a = 4096;
        }
        int i = (int) a;
        ParsableByteArray vVar = new ParsableByteArray(64);
        int i2 = 0;
        boolean z3 = false;
        while (i2 < i) {
            vVar.m6119c(8);
            hVar.mo8295a(vVar.f16474a, 0, 8);
            long w = vVar.m6096w();
            int i3 = vVar.m6110i();
            int i4 = 16;
            if (w == 1) {
                hVar.mo8295a(vVar.f16474a, 8, 8);
                vVar.m6117d(16);
                w = vVar.m6093z();
            } else {
                if (w == 0) {
                    long a2 = hVar.mo8298a();
                    if (a2 != j) {
                        w = 8 + (a2 - hVar.getPosition());
                    }
                }
                i4 = 8;
            }
            long j2 = i4;
            if (w < j2) {
                return false;
            }
            i2 += i4;
            if (i3 != Atom.f14096C) {
                if (i3 == Atom.f14114L || i3 == Atom.f14118N) {
                    z2 = true;
                    break;
                } else if ((i2 + w) - j2 >= i) {
                    break;
                } else {
                    int i5 = (int) (w - j2);
                    i2 += i5;
                    if (i3 == Atom.f14140b) {
                        if (i5 < 8) {
                            return false;
                        }
                        vVar.m6119c(i5);
                        hVar.mo8295a(vVar.f16474a, 0, i5);
                        int i6 = i5 / 4;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                break;
                            }
                            if (i7 == 1) {
                                vVar.m6113f(4);
                            } else if (m8060a(vVar.m6110i())) {
                                z3 = true;
                                break;
                            }
                            i7++;
                        }
                        if (!z3) {
                            return false;
                        }
                    } else if (i5 != 0) {
                        hVar.mo8297a(i5);
                    }
                    j = -1;
                }
            }
        }
        z2 = false;
        return z3 && z == z2;
    }

    /* renamed from: a */
    public static boolean m8060a(int i) {
        if ((i >>> 8) == C4643i0.m6238b("3gp")) {
            return true;
        }
        for (int i2 : f14340a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
