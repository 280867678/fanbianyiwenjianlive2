package org.eclipse.jetty.p561io;

import com.airbnb.lottie.p053d.C2520f;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.umeng.socialize.net.dplus.C16398a;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.io.h */
/* loaded from: classes.dex */
public class C20597h {

    /* renamed from: a */
    static final byte f63980a = 32;

    /* renamed from: b */
    static final byte f63981b = 45;

    /* renamed from: c */
    static final byte[] f63982c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* renamed from: d */
    private static final int[] f63983d = {C2520f.f4790a, 100000000, 10000000, 1000000, C6115a.f18327b, 10000, 1000, 100, 10, 1};

    /* renamed from: e */
    private static final int[] f63984e = {C16398a.f51297ad, 16777216, 1048576, 65536, 4096, 256, 16, 1};

    /* renamed from: f */
    private static final long[] f63985f = {1000000000000000000L, 100000000000000000L, 10000000000000000L, 1000000000000000L, 100000000000000L, 10000000000000L, 1000000000000L, 100000000000L, 10000000000L, C6011c.f17780h, 100000000, 10000000, 1000000, 100000, 10000, 1000, 100, 10, 1};

    /* renamed from: a */
    public static int m5417a(AbstractC20592e eVar) {
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        for (int j = eVar.mo5444j(); j < eVar.mo5437s(); j++) {
            byte i2 = eVar.mo5353i(j);
            if (i2 > 32) {
                if (i2 < 48 || i2 > 57) {
                    if (i2 != 45 || z) {
                        break;
                    }
                    z2 = true;
                } else {
                    i = (i * 10) + (i2 - 48);
                    z = true;
                }
            } else if (z) {
                break;
            }
        }
        if (z) {
            return z2 ? -i : i;
        }
        throw new NumberFormatException(eVar.toString());
    }

    /* renamed from: b */
    public static long m5413b(AbstractC20592e eVar) {
        boolean z = false;
        long j = 0;
        boolean z2 = false;
        for (int j2 = eVar.mo5444j(); j2 < eVar.mo5437s(); j2++) {
            byte i = eVar.mo5353i(j2);
            if (i > 32) {
                if (i < 48 || i > 57) {
                    if (i != 45 || z) {
                        break;
                    }
                    z2 = true;
                } else {
                    j = (j * 10) + (i - 48);
                    z = true;
                }
            } else if (z) {
                break;
            }
        }
        if (z) {
            return z2 ? -j : j;
        }
        throw new NumberFormatException(eVar.toString());
    }

    /* renamed from: a */
    public static void m5416a(AbstractC20592e eVar, int i) {
        if (i < 0) {
            eVar.mo5462a(f63981b);
            if (i == Integer.MIN_VALUE) {
                eVar.mo5462a((byte) 56);
                eVar.mo5462a((byte) 48);
                eVar.mo5462a((byte) 48);
                eVar.mo5462a((byte) 48);
                eVar.mo5462a((byte) 48);
                eVar.mo5462a((byte) 48);
                eVar.mo5462a((byte) 48);
                eVar.mo5462a((byte) 48);
                return;
            }
            i = -i;
        }
        if (i < 16) {
            eVar.mo5462a(f63982c[i]);
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            int[] iArr = f63984e;
            if (i2 < iArr.length) {
                if (i >= iArr[i2]) {
                    int i3 = i / iArr[i2];
                    eVar.mo5462a(f63982c[i3]);
                    i -= i3 * f63984e[i2];
                    z = true;
                } else if (z) {
                    eVar.mo5462a((byte) 48);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m5412b(AbstractC20592e eVar, int i) {
        if (i == 0) {
            int j = eVar.mo5444j() - 1;
            eVar.mo5363a(j, (byte) 48);
            eVar.mo5450d(j);
            return;
        }
        boolean z = false;
        if (i < 0) {
            z = true;
            i = -i;
        }
        int j2 = eVar.mo5444j();
        while (i > 0) {
            int i2 = i & 15;
            i >>= 4;
            j2--;
            eVar.mo5363a(j2, f63982c[i2]);
        }
        if (z) {
            j2--;
            eVar.mo5363a(j2, f63981b);
        }
        eVar.mo5450d(j2);
    }

    /* renamed from: c */
    public static void m5410c(AbstractC20592e eVar, int i) {
        if (i < 0) {
            eVar.mo5462a(f63981b);
            if (i == Integer.MIN_VALUE) {
                eVar.mo5462a((byte) 50);
                i = 147483648;
            } else {
                i = -i;
            }
        }
        if (i < 10) {
            eVar.mo5462a(f63982c[i]);
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            int[] iArr = f63983d;
            if (i2 < iArr.length) {
                if (i >= iArr[i2]) {
                    int i3 = i / iArr[i2];
                    eVar.mo5462a(f63982c[i3]);
                    i -= i3 * f63983d[i2];
                    z = true;
                } else if (z) {
                    eVar.mo5462a((byte) 48);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m5415a(AbstractC20592e eVar, long j) {
        if (j < 0) {
            eVar.mo5462a(f63981b);
            if (j == Long.MIN_VALUE) {
                eVar.mo5462a((byte) 57);
                j = 223372036854775808L;
            } else {
                j = -j;
            }
        }
        if (j < 10) {
            eVar.mo5462a(f63982c[(int) j]);
            return;
        }
        int i = 0;
        boolean z = false;
        while (true) {
            long[] jArr = f63985f;
            if (i < jArr.length) {
                if (j >= jArr[i]) {
                    long j2 = j / jArr[i];
                    eVar.mo5462a(f63982c[(int) j2]);
                    j -= j2 * f63985f[i];
                    z = true;
                } else if (z) {
                    eVar.mo5462a((byte) 48);
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static AbstractC20592e m5418a(long j) {
        C20599j jVar = new C20599j(32);
        m5415a(jVar, j);
        return jVar;
    }

    /* renamed from: c */
    public static void m5411c(AbstractC20592e eVar) {
        eVar.mo5462a((byte) 13);
        eVar.mo5462a((byte) 10);
    }

    /* renamed from: a */
    public static boolean m5414a(AbstractC20592e eVar, AbstractC20592e eVar2) {
        if (eVar.mo5441o() > eVar2.mo5441o()) {
            return false;
        }
        int j = eVar2.mo5444j();
        for (int j2 = eVar.mo5444j(); j2 < eVar.mo5437s(); j2++) {
            j++;
            if (eVar.mo5353i(j2) != eVar2.mo5353i(j)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static String m5409d(AbstractC20592e eVar) {
        if (eVar instanceof C20594f.C20595a) {
            return eVar.toString();
        }
        return eVar.mo5460a(C20975u.f65400i);
    }
}
