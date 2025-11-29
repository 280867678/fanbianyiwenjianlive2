package com.google.zxing.p253d.p254a;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.p252a.C4629a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.d.a.e */
/* loaded from: classes2.dex */
public final class RSS14Reader extends AbstractRSSReader {

    /* renamed from: a */
    private static final int[] f26055a = {1, 10, 34, 70, 126};

    /* renamed from: b */
    private static final int[] f26056b = {4, 20, 48, 81};

    /* renamed from: c */
    private static final int[] f26057c = {0, 161, 961, 2015, 2715};

    /* renamed from: d */
    private static final int[] f26058d = {0, 336, 1036, 1516};

    /* renamed from: e */
    private static final int[] f26059e = {8, 6, 4, 3, 1};

    /* renamed from: f */
    private static final int[] f26060f = {2, 4, 6, 8};

    /* renamed from: g */
    private static final int[][] f26061g = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: h */
    private final List<C4632d> f26062h = new ArrayList();

    /* renamed from: i */
    private final List<C4632d> f26063i = new ArrayList();

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m15485a(this.f26062h, m15487a(aVar, false, i, map));
        aVar.m15706e();
        m15485a(this.f26063i, m15487a(aVar, true, i, map));
        aVar.m15706e();
        for (C4632d dVar : this.f26062h) {
            if (dVar.m15492d() > 1) {
                for (C4632d dVar2 : this.f26063i) {
                    if (dVar2.m15492d() > 1 && m15483b(dVar, dVar2)) {
                        return m15486a(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static void m15485a(Collection<C4632d> collection, C4632d dVar) {
        if (dVar != null) {
            boolean z = false;
            Iterator<C4632d> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C4632d next = it.next();
                if (next.m15498a() == dVar.m15498a()) {
                    next.m15491e();
                    z = true;
                    break;
                }
            }
            if (!z) {
                collection.add(dVar);
            }
        }
    }

    @Override // com.google.zxing.p253d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
        this.f26062h.clear();
        this.f26063i.clear();
    }

    /* renamed from: a */
    private static Result m15486a(C4632d dVar, C4632d dVar2) {
        String valueOf = String.valueOf((dVar.m15498a() * 4537077) + dVar2.m15498a());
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
        ResultPoint[] c = dVar.m15493c().m15494c();
        ResultPoint[] c2 = dVar2.m15493c().m15494c();
        return new Result(sb.toString(), null, new ResultPoint[]{c[0], c[1], c2[0], c2[1]}, BarcodeFormat.RSS_14);
    }

    /* renamed from: b */
    private static boolean m15483b(C4632d dVar, C4632d dVar2) {
        int b = (dVar.m15497b() + (dVar2.m15497b() * 16)) % 79;
        int a = (dVar.m15493c().m15496a() * 9) + dVar2.m15493c().m15496a();
        if (a > 72) {
            a--;
        }
        if (a > 8) {
            a--;
        }
        return b == a;
    }

    /* renamed from: a */
    private C4632d m15487a(BitArray aVar, boolean z, int i, Map<DecodeHintType, ?> map) {
        int[] a;
        ResultPointCallback mVar;
        try {
            FinderPattern a2 = m15490a(aVar, i, z, m15488a(aVar, z));
            if (map == null) {
                mVar = null;
            } else {
                mVar = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (mVar != null) {
                float f = (a[0] + a[1]) / 2.0f;
                if (z) {
                    f = (aVar.m15722a() - 1) - f;
                }
                mVar.m15248a(new ResultPoint(f, i));
            }
            DataCharacter a3 = m15489a(aVar, a2, true);
            DataCharacter a4 = m15489a(aVar, a2, false);
            return new C4632d((a3.m15498a() * 1597) + a4.m15498a(), a3.m15497b() + (a4.m15497b() * 4), a2);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private DataCharacter m15489a(BitArray aVar, FinderPattern cVar, boolean z) throws NotFoundException {
        int[] c = m15587c();
        for (int i = 0; i < c.length; i++) {
            c[i] = 0;
        }
        if (z) {
            m15444b(aVar, cVar.m15495b()[0], c);
        } else {
            m15447a(aVar, cVar.m15495b()[1] + 1, c);
            int i2 = 0;
            for (int length = c.length - 1; i2 < length; length--) {
                int i3 = c[i2];
                c[i2] = c[length];
                c[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float a = C4629a.m15698a(c) / i4;
        int[] f = m15584f();
        int[] g = m15583g();
        float[] d = m15586d();
        float[] e = m15585e();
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
        m15484a(z, i4);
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
            int i14 = f26059e[i13];
            return new DataCharacter((RSSUtils.m15481a(f, i14, false) * f26055a[i13]) + RSSUtils.m15481a(g, 9 - i14, true) + f26057c[i13], i12);
        } else if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i15 = (10 - i11) / 2;
            int i16 = f26060f[i15];
            return new DataCharacter((RSSUtils.m15481a(g, 9 - i16, false) * f26056b[i15]) + RSSUtils.m15481a(f, i16, true) + f26058d[i15], i12);
        }
    }

    /* renamed from: a */
    private int[] m15488a(BitArray aVar, boolean z) throws NotFoundException {
        int[] b = m15590b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int a = aVar.m15722a();
        int i = 0;
        boolean z2 = false;
        while (i < a) {
            z2 = !aVar.m15721a(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < a) {
            if (aVar.m15721a(i) != z2) {
                b[i3] = b[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (m15589b(b)) {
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
    private FinderPattern m15490a(BitArray aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        int i2;
        int i3;
        boolean a = aVar.m15721a(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && a != aVar.m15721a(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] b = m15590b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = iArr[0] - i5;
        int a2 = m15591a(b, f26061g);
        int i6 = iArr[1];
        if (z) {
            i3 = (aVar.m15722a() - 1) - i5;
            i2 = (aVar.m15722a() - 1) - i6;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new FinderPattern(a2, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    /* renamed from: a */
    private void m15484a(boolean z, int i) throws NotFoundException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int a = C4629a.m15698a(m15584f());
        int a2 = C4629a.m15698a(m15583g());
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
                m15592a(m15584f(), m15586d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z3) {
            m15588b(m15584f(), m15586d());
        }
        if (z5) {
            if (!z2) {
                m15592a(m15583g(), m15586d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            m15588b(m15583g(), m15585e());
        }
    }
}
