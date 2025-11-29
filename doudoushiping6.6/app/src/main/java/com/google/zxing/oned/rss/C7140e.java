package com.google.zxing.oned.rss;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import com.google.zxing.common.p223a.C7058a;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.oned.rss.e */
/* loaded from: classes4.dex */
public final class C7140e extends AbstractC7136a {

    /* renamed from: a */
    private static final int[] f23514a = {1, 10, 34, 70, 126};

    /* renamed from: b */
    private static final int[] f23515b = {4, 20, 48, 81};

    /* renamed from: c */
    private static final int[] f23516c = {0, 161, 961, TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC, 2715};

    /* renamed from: d */
    private static final int[] f23517d = {0, 336, 1036, 1516};

    /* renamed from: e */
    private static final int[] f23518e = {8, 6, 4, 3, 1};

    /* renamed from: f */
    private static final int[] f23519f = {2, 4, 6, 8};

    /* renamed from: g */
    private static final int[][] f23520g = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: h */
    private final List<C7139d> f23521h = new ArrayList();

    /* renamed from: i */
    private final List<C7139d> f23522i = new ArrayList();

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        m46464a(this.f23521h, m46466a(aVar, false, i, map));
        aVar.m46810e();
        m46464a(this.f23522i, m46466a(aVar, true, i, map));
        aVar.m46810e();
        for (C7139d dVar : this.f23521h) {
            if (dVar.m46471d() > 1) {
                for (C7139d dVar2 : this.f23522i) {
                    if (dVar2.m46471d() > 1 && m46462b(dVar, dVar2)) {
                        return m46465a(dVar, dVar2);
                    }
                }
                continue;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static void m46464a(Collection<C7139d> collection, C7139d dVar) {
        if (dVar != null) {
            boolean z = false;
            Iterator<C7139d> it2 = collection.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C7139d next = it2.next();
                if (next.m46477a() == dVar.m46477a()) {
                    next.m46470e();
                    z = true;
                    break;
                }
            }
            if (!z) {
                collection.add(dVar);
            }
        }
    }

    @Override // com.google.zxing.oned.AbstractC7134q, com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
        this.f23521h.clear();
        this.f23522i.clear();
    }

    /* renamed from: a */
    private static C7107k m46465a(C7139d dVar, C7139d dVar2) {
        String valueOf = String.valueOf((dVar.m46477a() * 4537077) + dVar2.m46477a());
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
        C7108l[] c = dVar.m46472c().m46473c();
        C7108l[] c2 = dVar2.m46472c().m46473c();
        return new C7107k(sb.toString(), null, new C7108l[]{c[0], c[1], c2[0], c2[1]}, BarcodeFormat.RSS_14);
    }

    /* renamed from: b */
    private static boolean m46462b(C7139d dVar, C7139d dVar2) {
        int b = (dVar.m46476b() + (dVar2.m46476b() * 16)) % 79;
        int a = (dVar.m46472c().m46475a() * 9) + dVar2.m46472c().m46475a();
        if (a > 72) {
            a--;
        }
        if (a > 8) {
            a--;
        }
        return b == a;
    }

    /* renamed from: a */
    private C7139d m46466a(C7057a aVar, boolean z, int i, Map<DecodeHintType, ?> map) {
        int[] a;
        AbstractC7109m mVar;
        try {
            C7138c a2 = m46469a(aVar, i, z, m46467a(aVar, z));
            if (map == null) {
                mVar = null;
            } else {
                mVar = (AbstractC7109m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            }
            if (mVar != null) {
                float f = (a[0] + a[1]) / 2.0f;
                if (z) {
                    f = (aVar.m46826a() - 1) - f;
                }
                mVar.mo22313a(new C7108l(f, i));
            }
            C7137b a3 = m46468a(aVar, a2, true);
            C7137b a4 = m46468a(aVar, a2, false);
            return new C7139d((a3.m46477a() * 1597) + a4.m46477a(), a3.m46476b() + (a4.m46476b() * 4), a2);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private C7137b m46468a(C7057a aVar, C7138c cVar, boolean z) throws NotFoundException {
        int[] c = m46482c();
        for (int i = 0; i < c.length; i++) {
            c[i] = 0;
        }
        if (z) {
            m46493b(aVar, cVar.m46474b()[0], c);
        } else {
            m46496a(aVar, cVar.m46474b()[1] + 1, c);
            int i2 = 0;
            for (int length = c.length - 1; i2 < length; length--) {
                int i3 = c[i2];
                c[i2] = c[length];
                c[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float a = C7058a.m46802a(c) / i4;
        int[] f = m46479f();
        int[] g = m46478g();
        float[] d = m46481d();
        float[] e = m46480e();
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
        m46463a(z, i4);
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
            int i14 = f23518e[i13];
            return new C7137b((C7163f.m46381a(f, i14, false) * f23514a[i13]) + C7163f.m46381a(g, 9 - i14, true) + f23516c[i13], i12);
        } else if ((i11 & 1) != 0 || i11 > 10 || i11 < 4) {
            throw NotFoundException.getNotFoundInstance();
        } else {
            int i15 = (10 - i11) / 2;
            int i16 = f23519f[i15];
            return new C7137b((C7163f.m46381a(g, 9 - i16, false) * f23515b[i15]) + C7163f.m46381a(f, i16, true) + f23517d[i15], i12);
        }
    }

    /* renamed from: a */
    private int[] m46467a(C7057a aVar, boolean z) throws NotFoundException {
        int[] b = m46485b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int a = aVar.m46826a();
        int i = 0;
        boolean z2 = false;
        while (i < a) {
            z2 = !aVar.m46825a(i);
            if (z == z2) {
                break;
            }
            i++;
        }
        int i2 = i;
        int i3 = 0;
        while (i < a) {
            if (aVar.m46825a(i) != z2) {
                b[i3] = b[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else if (m46484b(b)) {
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
    private C7138c m46469a(C7057a aVar, int i, boolean z, int[] iArr) throws NotFoundException {
        int i2;
        int i3;
        boolean a = aVar.m46825a(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && a != aVar.m46825a(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int[] b = m46485b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = iArr[0] - i5;
        int a2 = m46486a(b, f23520g);
        int i6 = iArr[1];
        if (z) {
            i3 = (aVar.m46826a() - 1) - i5;
            i2 = (aVar.m46826a() - 1) - i6;
        } else {
            i2 = i6;
            i3 = i5;
        }
        return new C7138c(a2, new int[]{i5, iArr[1]}, i3, i2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
        if (r1 < 4) goto L28;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m46463a(boolean r10, int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.C7140e.m46463a(boolean, int):void");
    }
}
