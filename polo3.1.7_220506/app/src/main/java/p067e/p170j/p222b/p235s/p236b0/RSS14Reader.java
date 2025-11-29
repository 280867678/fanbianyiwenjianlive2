package p067e.p170j.p222b.p235s.p236b0;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.ResultPointCallback;
import p067e.p170j.p222b.p226o.BitArray;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p235s.OneDReader;

/* renamed from: e.j.b.s.b0.e */
/* loaded from: classes.dex */
public final class RSS14Reader extends AbstractRSSReader {

    /* renamed from: i */
    public static final int[] f16808i = {1, 10, 34, 70, 126};

    /* renamed from: j */
    public static final int[] f16809j = {4, 20, 48, 81};

    /* renamed from: k */
    public static final int[] f16810k = {0, 161, 961, 2015, 2715};

    /* renamed from: l */
    public static final int[] f16811l = {0, PlayStateParams.STATE_COMPLETED, 1036, 1516};

    /* renamed from: m */
    public static final int[] f16812m = {8, 6, 4, 3, 1};

    /* renamed from: n */
    public static final int[] f16813n = {2, 4, 6, 8};

    /* renamed from: o */
    public static final int[][] f16814o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: g */
    public final List<Pair> f16815g = new ArrayList();

    /* renamed from: h */
    public final List<Pair> f16816h = new ArrayList();

    /* renamed from: b */
    public static Result m5586b(Pair dVar, Pair dVar2) {
        String valueOf = String.valueOf((dVar.m5600b() * 4537077) + dVar2.m5600b());
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(valueOf);
        int i = 0;
        for (int i2 = 0; i2 < 13; i2++) {
            int charAt = sb.charAt(i2) - '0';
            if ((i2 & 1) == 0) {
                charAt *= 3;
            }
            i += charAt;
        }
        int i3 = 10 - (i % 10);
        if (i3 == 10) {
            i3 = 0;
        }
        sb.append(i3);
        ResultPoint[] a = dVar.m5595d().m5599a();
        ResultPoint[] a2 = dVar2.m5595d().m5599a();
        return new Result(sb.toString(), null, new ResultPoint[]{a[0], a[1], a2[0], a2[1]}, BarcodeFormat.RSS_14);
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m5588a(this.f16815g, m5590a(aVar, false, i, map));
        aVar.m5826e();
        m5588a(this.f16816h, m5590a(aVar, true, i, map));
        aVar.m5826e();
        for (Pair dVar : this.f16815g) {
            if (dVar.m5596c() > 1) {
                for (Pair dVar2 : this.f16816h) {
                    if (dVar2.m5596c() > 1 && m5589a(dVar, dVar2)) {
                        return m5586b(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader, p067e.p170j.p222b.Reader
    public void reset() {
        this.f16815g.clear();
        this.f16816h.clear();
    }

    /* renamed from: a */
    public static void m5588a(Collection<Pair> collection, Pair dVar) {
        if (dVar != null) {
            boolean z = false;
            Iterator<Pair> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair next = it.next();
                if (next.m5600b() == dVar.m5600b()) {
                    next.m5594e();
                    z = true;
                    break;
                }
            }
            if (!z) {
                collection.add(dVar);
            }
        }
    }

    /* renamed from: a */
    public static boolean m5589a(Pair dVar, Pair dVar2) {
        int a = (dVar.m5601a() + (dVar2.m5601a() * 16)) % 79;
        int c = (dVar.m5595d().m5597c() * 9) + dVar2.m5595d().m5597c();
        if (c > 72) {
            c--;
        }
        if (c > 8) {
            c--;
        }
        return a == c;
    }

    /* renamed from: a */
    public final Pair m5590a(BitArray aVar, boolean z, int i, Map<DecodeHintType, ?> map) {
        int[] a;
        ResultPointCallback lVar;
        try {
            FinderPattern a2 = m5593a(aVar, i, z, m5591a(aVar, z));
            if (map == null) {
                lVar = null;
            } else {
                lVar = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (lVar != null) {
                float f = (a[0] + a[1]) / 2.0f;
                if (z) {
                    f = (aVar.m5830c() - 1) - f;
                }
                lVar.m5903a(new ResultPoint(f, i));
            }
            DataCharacter a3 = m5592a(aVar, a2, true);
            DataCharacter a4 = m5592a(aVar, a2, false);
            return new Pair((a3.m5600b() * 1597) + a4.m5600b(), a3.m5601a() + (a4.m5601a() * 4), a2);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final DataCharacter m5592a(BitArray aVar, FinderPattern cVar, boolean z) throws NotFoundException {
        int[] a = m5611a();
        for (int i = 0; i < a.length; i++) {
            a[i] = 0;
        }
        if (z) {
            OneDReader.m5482b(aVar, cVar.m5598b()[0], a);
        } else {
            OneDReader.m5485a(aVar, cVar.m5598b()[1] + 1, a);
            int i2 = 0;
            for (int length = a.length - 1; i2 < length; length--) {
                int i3 = a[i2];
                a[i2] = a[length];
                a[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float a2 = MathUtils.m5767a(a) / i4;
        int[] e = m5603e();
        int[] c = m5605c();
        float[] f = m5602f();
        float[] d = m5604d();
        for (int i5 = 0; i5 < a.length; i5++) {
            float f2 = a[i5] / a2;
            int i6 = (int) (0.5f + f2);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                e[i7] = i6;
                f[i7] = f2 - i6;
            } else {
                c[i7] = i6;
                d[i7] = f2 - i6;
            }
        }
        m5587a(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = e.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + e[length2];
            i9 += e[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = c.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + c[length3];
            i11 += c[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (z) {
            if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i13 = (12 - i9) / 2;
            int i14 = f16812m[i13];
            return new DataCharacter((RSSUtils.m5584a(e, i14, false) * f16808i[i13]) + RSSUtils.m5584a(c, 9 - i14, true) + f16810k[i13], i12);
        } else if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i15 = (10 - i11) / 2;
            int i16 = f16813n[i15];
            return new DataCharacter((RSSUtils.m5584a(c, 9 - i16, false) * f16809j[i15]) + RSSUtils.m5584a(e, i16, true) + f16811l[i15], i12);
        }
    }

    /* renamed from: a */
    public final int[] m5591a(BitArray aVar, boolean z) throws NotFoundException {
        int[] b = m5607b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int c = aVar.m5830c();
        int i = 0;
        boolean z2 = false;
        while (i < c) {
            z2 = !aVar.m5833b(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < c) {
            if (aVar.m5833b(i) != z2) {
                b[i3] = b[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (AbstractRSSReader.m5610a(b)) {
                    return new int[]{i2, i};
                } else {
                    i2 += b[0] + b[1];
                    b[0] = b[2];
                    b[1] = b[3];
                    b[2] = 0;
                    b[3] = 0;
                    i3--;
                }
                b[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final FinderPattern m5593a(BitArray aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        int i2;
        int i3;
        boolean b = aVar.m5833b(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && b != aVar.m5833b(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] b2 = m5607b();
        System.arraycopy(b2, 0, b2, 1, b2.length - 1);
        b2[0] = iArr[0] - i5;
        int a = AbstractRSSReader.m5608a(b2, f16814o);
        int i6 = iArr[1];
        if (z) {
            i3 = (aVar.m5830c() - 1) - i5;
            i2 = (aVar.m5830c() - 1) - i6;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new FinderPattern(a, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        if (r1 < 4) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
        if (r1 < 4) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
        r7 = false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5587a(boolean z, int i) throws NotFoundException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int a = MathUtils.m5767a(m5603e());
        int a2 = MathUtils.m5767a(m5605c());
        boolean z8 = false;
        if (z) {
            if (a > 12) {
                z7 = false;
                z6 = true;
            } else {
                z7 = a < 4;
                z6 = false;
            }
            if (a2 > 12) {
                z4 = z7;
                z3 = z6;
                z5 = false;
                z2 = true;
            } else {
                z4 = z7;
                z3 = z6;
            }
        } else {
            if (a > 11) {
                z4 = false;
                z3 = true;
            } else {
                z4 = a < 5;
                z3 = false;
            }
            if (a2 <= 10) {
            }
            z5 = false;
            z2 = true;
        }
        int i2 = (a + a2) - i;
        boolean z9 = (a & 1) == z;
        if ((a2 & 1) == 1) {
            z8 = true;
        }
        if (i2 == 1) {
            if (z9) {
                if (z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z3 = true;
            } else {
                if (!z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z2 = true;
            }
        } else if (i2 == -1) {
            if (z9) {
                if (!z8) {
                    z4 = true;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z8) {
                z5 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (i2 != 0) {
            throw NotFoundException.getNotFoundInstance();
        } else if (z9) {
            if (!z8) {
                throw NotFoundException.getNotFoundInstance();
            } else if (a < a2) {
                z4 = true;
                z2 = true;
            } else {
                z5 = true;
                z3 = true;
            }
        } else if (z8) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z4) {
            if (!z3) {
                AbstractRSSReader.m5606b(m5603e(), m5602f());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z3) {
            AbstractRSSReader.m5609a(m5603e(), m5602f());
        }
        if (z5) {
            if (!z2) {
                AbstractRSSReader.m5606b(m5605c(), m5602f());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            AbstractRSSReader.m5609a(m5605c(), m5604d());
        }
    }
}
