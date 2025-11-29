package com.google.zxing.p233d.p234a;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.p232a.C4266a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.d.a.e */
/* loaded from: classes.dex */
public final class RSS14Reader extends AbstractRSSReader {

    /* renamed from: a */
    private static final int[] f24029a = {1, 10, 34, 70, 126};

    /* renamed from: b */
    private static final int[] f24030b = {4, 20, 48, 81};

    /* renamed from: c */
    private static final int[] f24031c = {0, 161, 961, 2015, 2715};

    /* renamed from: d */
    private static final int[] f24032d = {0, 336, 1036, 1516};

    /* renamed from: e */
    private static final int[] f24033e = {8, 6, 4, 3, 1};

    /* renamed from: f */
    private static final int[] f24034f = {2, 4, 6, 8};

    /* renamed from: g */
    private static final int[][] f24035g = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: h */
    private final List<C4269d> f24036h = new ArrayList();

    /* renamed from: i */
    private final List<C4269d> f24037i = new ArrayList();

    @Override // com.google.zxing.p233d.OneDReader
    /* renamed from: a */
    public Result mo12844a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m12900a(this.f24036h, m12902a(aVar, false, i, map));
        aVar.m13121e();
        m12900a(this.f24037i, m12902a(aVar, true, i, map));
        aVar.m13121e();
        for (C4269d dVar : this.f24036h) {
            if (dVar.m12907d() > 1) {
                for (C4269d dVar2 : this.f24037i) {
                    if (dVar2.m12907d() > 1 && m12898b(dVar, dVar2)) {
                        return m12901a(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static void m12900a(Collection<C4269d> collection, C4269d dVar) {
        if (dVar != null) {
            boolean z = false;
            Iterator<C4269d> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C4269d next = it.next();
                if (next.m12913a() == dVar.m12913a()) {
                    next.m12906e();
                    z = true;
                    break;
                }
            }
            if (!z) {
                collection.add(dVar);
            }
        }
    }

    @Override // com.google.zxing.p233d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
        this.f24036h.clear();
        this.f24037i.clear();
    }

    /* renamed from: a */
    private static Result m12901a(C4269d dVar, C4269d dVar2) {
        String valueOf = String.valueOf((dVar.m12913a() * 4537077) + dVar2.m12913a());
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
        ResultPoint[] c = dVar.m12908c().m12909c();
        ResultPoint[] c2 = dVar2.m12908c().m12909c();
        return new Result(sb.toString(), null, new ResultPoint[]{c[0], c[1], c2[0], c2[1]}, BarcodeFormat.RSS_14);
    }

    /* renamed from: b */
    private static boolean m12898b(C4269d dVar, C4269d dVar2) {
        int b = (dVar.m12912b() + (dVar2.m12912b() * 16)) % 79;
        int a = (dVar.m12908c().m12911a() * 9) + dVar2.m12908c().m12911a();
        if (a > 72) {
            a--;
        }
        if (a > 8) {
            a--;
        }
        return b == a;
    }

    /* renamed from: a */
    private C4269d m12902a(BitArray aVar, boolean z, int i, Map<DecodeHintType, ?> map) {
        int[] a;
        ResultPointCallback mVar;
        try {
            FinderPattern a2 = m12905a(aVar, i, z, m12903a(aVar, z));
            if (map == null) {
                mVar = null;
            } else {
                mVar = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (mVar != null) {
                float f = (a[0] + a[1]) / 2.0f;
                if (z) {
                    f = (aVar.m13137a() - 1) - f;
                }
                mVar.m12663a(new ResultPoint(f, i));
            }
            DataCharacter a3 = m12904a(aVar, a2, true);
            DataCharacter a4 = m12904a(aVar, a2, false);
            return new C4269d((a3.m12913a() * 1597) + a4.m12913a(), a3.m12912b() + (a4.m12912b() * 4), a2);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private DataCharacter m12904a(BitArray aVar, FinderPattern cVar, boolean z) throws NotFoundException {
        int[] c = m13002c();
        for (int i = 0; i < c.length; i++) {
            c[i] = 0;
        }
        if (z) {
            m12859b(aVar, cVar.m12910b()[0], c);
        } else {
            m12862a(aVar, cVar.m12910b()[1] + 1, c);
            int i2 = 0;
            for (int length = c.length - 1; i2 < length; length--) {
                int i3 = c[i2];
                c[i2] = c[length];
                c[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float a = C4266a.m13113a(c) / i4;
        int[] f = m12999f();
        int[] g = m12998g();
        float[] d = m13001d();
        float[] e = m13000e();
        for (int i5 = 0; i5 < c.length; i5++) {
            float f2 = c[i5] / a;
            int i6 = (int) (0.5f + f2);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                f[i7] = i6;
                d[i7] = f2 - i6;
            } else {
                g[i7] = i6;
                e[i7] = f2 - i6;
            }
        }
        m12899a(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = f.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + f[length2];
            i9 += f[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = g.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + g[length3];
            i11 += g[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (z) {
            if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i13 = (12 - i9) / 2;
            int i14 = f24033e[i13];
            return new DataCharacter((RSSUtils.m12896a(f, i14, false) * f24029a[i13]) + RSSUtils.m12896a(g, 9 - i14, true) + f24031c[i13], i12);
        } else if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i15 = (10 - i11) / 2;
            int i16 = f24034f[i15];
            return new DataCharacter((RSSUtils.m12896a(g, 9 - i16, false) * f24030b[i15]) + RSSUtils.m12896a(f, i16, true) + f24032d[i15], i12);
        }
    }

    /* renamed from: a */
    private int[] m12903a(BitArray aVar, boolean z) throws NotFoundException {
        int[] b = m13005b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int a = aVar.m13137a();
        int i = 0;
        boolean z2 = false;
        while (i < a) {
            z2 = !aVar.m13136a(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < a) {
            if (aVar.m13136a(i) != z2) {
                b[i3] = b[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (m13004b(b)) {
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
    private FinderPattern m12905a(BitArray aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        int i2;
        int i3;
        boolean a = aVar.m13136a(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && a != aVar.m13136a(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] b = m13005b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = iArr[0] - i5;
        int a2 = m13006a(b, f24035g);
        int i6 = iArr[1];
        if (z) {
            i3 = (aVar.m13137a() - 1) - i5;
            i2 = (aVar.m13137a() - 1) - i6;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new FinderPattern(a2, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    /* renamed from: a */
    private void m12899a(boolean z, int i) throws NotFoundException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int a = C4266a.m13113a(m12999f());
        int a2 = C4266a.m13113a(m12998g());
        boolean z8 = false;
        if (z) {
            if (a > 12) {
                z7 = false;
                z6 = true;
            } else if (a < 4) {
                z7 = true;
                z6 = false;
            } else {
                z7 = false;
                z6 = false;
            }
            if (a2 > 12) {
                z4 = z7;
                z3 = z6;
                z5 = false;
                z2 = true;
            } else if (a2 < 4) {
                z4 = z7;
                z3 = z6;
                z5 = true;
                z2 = false;
            } else {
                z4 = z7;
                z3 = z6;
                z5 = false;
                z2 = false;
            }
        } else {
            if (a > 11) {
                z4 = false;
                z3 = true;
            } else if (a < 5) {
                z4 = true;
                z3 = false;
            } else {
                z4 = false;
                z3 = false;
            }
            if (a2 > 10) {
                z5 = false;
                z2 = true;
            } else if (a2 < 4) {
                z5 = true;
                z2 = false;
            } else {
                z5 = false;
                z2 = false;
            }
        }
        int i2 = (a + a2) - i;
        boolean z9 = (a & 1) == z;
        if ((a2 & 1) == 1) {
            z8 = true;
        }
        if (i2 == 1) {
            if (z9) {
                if (!z8) {
                    z3 = true;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z8) {
                z2 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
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
                m13007a(m12999f(), m13001d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z3) {
            m13003b(m12999f(), m13001d());
        }
        if (z5) {
            if (!z2) {
                m13007a(m12998g(), m13001d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            m13003b(m12998g(), m13000e());
        }
    }
}
