package com.google.zxing.oned.rss.expanded;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7057a;
import com.google.zxing.common.p223a.C7058a;
import com.google.zxing.oned.rss.AbstractC7136a;
import com.google.zxing.oned.rss.C7137b;
import com.google.zxing.oned.rss.C7138c;
import com.google.zxing.oned.rss.C7163f;
import com.google.zxing.oned.rss.expanded.decoders.AbstractC7154j;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.oned.rss.expanded.d */
/* loaded from: classes4.dex */
public final class C7144d extends AbstractC7136a {

    /* renamed from: f */
    private static final int f23534f = 0;

    /* renamed from: g */
    private static final int f23535g = 1;

    /* renamed from: h */
    private static final int f23536h = 2;

    /* renamed from: i */
    private static final int f23537i = 3;

    /* renamed from: j */
    private static final int f23538j = 4;

    /* renamed from: k */
    private static final int f23539k = 5;

    /* renamed from: m */
    private static final int f23541m = 11;

    /* renamed from: n */
    private final List<C7142b> f23542n = new ArrayList(11);

    /* renamed from: o */
    private final List<C7143c> f23543o = new ArrayList();

    /* renamed from: p */
    private final int[] f23544p = new int[2];

    /* renamed from: q */
    private boolean f23545q;

    /* renamed from: a */
    private static final int[] f23529a = {7, 5, 4, 3, 1};

    /* renamed from: b */
    private static final int[] f23530b = {4, 20, 52, 104, 204};

    /* renamed from: c */
    private static final int[] f23531c = {0, 348, 1388, 2948, 3988};

    /* renamed from: d */
    private static final int[][] f23532d = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: e */
    private static final int[][] f23533e = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{Opcodes.OR_LONG_2ADDR, Opcodes.MUL_LONG, 49, 147, 19, 57, 171, 91}, new int[]{62, Opcodes.USHR_INT_2ADDR, Opcodes.FLOAT_TO_LONG, Opcodes.USHR_LONG_2ADDR, 169, 85, 44, Opcodes.LONG_TO_INT}, new int[]{Opcodes.SHR_INT_2ADDR, Opcodes.LONG_TO_FLOAT, Opcodes.SUB_LONG_2ADDR, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, Opcodes.DIV_LONG, 52, 156}, new int[]{46, 138, 203, Opcodes.ADD_LONG_2ADDR, Opcodes.DOUBLE_TO_LONG, 206, Opcodes.SHR_LONG_2ADDR, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, Opcodes.FLOAT_TO_DOUBLE, 200, Opcodes.MUL_INT_2ADDR, 112, 125, 164}, new int[]{70, 210, 208, 202, Opcodes.SHL_INT_2ADDR, 130, Opcodes.DIV_INT_2ADDR, 115}, new int[]{134, Opcodes.REM_LONG_2ADDR, 151, 31, 93, 68, 204, Opcodes.DIV_LONG_2ADDR}, new int[]{148, 22, 66, Opcodes.ADD_FLOAT_2ADDR, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, Opcodes.INT_TO_DOUBLE, Opcodes.OR_INT_2ADDR, 124}, new int[]{161, 61, Opcodes.XOR_INT_2ADDR, 127, 170, 88, 53, Opcodes.REM_LONG}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, Opcodes.XOR_LONG_2ADDR, 160, 58, 174, 100, 89}};

    /* renamed from: l */
    private static final int[][] f23540l = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    @Override // com.google.zxing.oned.AbstractC7134q
    /* renamed from: a */
    public C7107k mo46369a(int i, C7057a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f23542n.clear();
        this.f23545q = false;
        try {
            return m46443a(m46452a(i, aVar));
        } catch (NotFoundException unused) {
            this.f23542n.clear();
            this.f23545q = true;
            return m46443a(m46452a(i, aVar));
        }
    }

    @Override // com.google.zxing.oned.AbstractC7134q, com.google.zxing.AbstractC7106j
    /* renamed from: a */
    public void mo46150a() {
        this.f23542n.clear();
        this.f23543o.clear();
    }

    /* renamed from: a */
    List<C7142b> m46452a(int i, C7057a aVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                this.f23542n.add(m46447a(aVar, this.f23542n, i));
            } catch (NotFoundException e) {
                if (!this.f23542n.isEmpty()) {
                    z = true;
                } else {
                    throw e;
                }
            }
        }
        if (m46436i()) {
            return this.f23542n;
        }
        boolean z2 = !this.f23543o.isEmpty();
        m46451a(i, false);
        if (z2) {
            List<C7142b> a = m46441a(false);
            if (a != null) {
                return a;
            }
            List<C7142b> a2 = m46441a(true);
            if (a2 != null) {
                return a2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private List<C7142b> m46441a(boolean z) {
        List<C7142b> list = null;
        if (this.f23543o.size() > 25) {
            this.f23543o.clear();
            return null;
        }
        this.f23542n.clear();
        if (z) {
            Collections.reverse(this.f23543o);
        }
        try {
            list = m46442a(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.f23543o);
        }
        return list;
    }

    /* renamed from: a */
    private List<C7142b> m46442a(List<C7143c> list, int i) throws NotFoundException {
        while (i < this.f23543o.size()) {
            C7143c cVar = this.f23543o.get(i);
            this.f23542n.clear();
            for (C7143c cVar2 : list) {
                this.f23542n.addAll(cVar2.m46456a());
            }
            this.f23542n.addAll(cVar.m46456a());
            if (m46439b(this.f23542n)) {
                if (m46436i()) {
                    return this.f23542n;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return m46442a(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private static boolean m46439b(List<C7142b> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f23540l) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).m46458c().m46475a() != iArr2[i]) {
                        z = false;
                        break;
                    } else {
                        i++;
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m46451a(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f23543o.size()) {
                break;
            }
            C7143c cVar = this.f23543o.get(i2);
            if (cVar.m46454b() > i) {
                z2 = cVar.m46455a(this.f23542n);
                break;
            } else {
                z3 = cVar.m46455a(this.f23542n);
                i2++;
            }
        }
        if (!z2 && !z3 && !m46445a((Iterable<C7142b>) this.f23542n, (Iterable<C7143c>) this.f23543o)) {
            this.f23543o.add(i2, new C7143c(this.f23542n, i, z));
            m46444a((Collection<C7142b>) this.f23542n, (Collection<C7143c>) this.f23543o);
        }
    }

    /* renamed from: a */
    private static void m46444a(Collection<C7142b> collection, Collection<C7143c> collection2) {
        Iterator<C7143c> it2 = collection2.iterator();
        while (it2.hasNext()) {
            C7143c next = it2.next();
            if (next.m46456a().size() != collection.size()) {
                boolean z = true;
                Iterator<C7142b> it3 = next.m46456a().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (!collection.contains(it3.next())) {
                            z = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (z) {
                    it2.remove();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m46445a(java.lang.Iterable<com.google.zxing.oned.rss.expanded.C7142b> r7, java.lang.Iterable<com.google.zxing.oned.rss.expanded.C7143c> r8) {
        /*
            java.util.Iterator r8 = r8.iterator()
        L4:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L46
            java.lang.Object r0 = r8.next()
            com.google.zxing.oned.rss.expanded.c r0 = (com.google.zxing.oned.rss.expanded.C7143c) r0
            java.util.Iterator r2 = r7.iterator()
        L15:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L42
            java.lang.Object r3 = r2.next()
            com.google.zxing.oned.rss.expanded.b r3 = (com.google.zxing.oned.rss.expanded.C7142b) r3
            java.util.List r5 = r0.m46456a()
            java.util.Iterator r5 = r5.iterator()
        L2a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3e
            java.lang.Object r6 = r5.next()
            com.google.zxing.oned.rss.expanded.b r6 = (com.google.zxing.oned.rss.expanded.C7142b) r6
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L2a
            r3 = 1
            goto L3f
        L3e:
            r3 = 0
        L3f:
            if (r3 != 0) goto L15
            goto L43
        L42:
            r1 = 1
        L43:
            if (r1 == 0) goto L4
            return r4
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.C7144d.m46445a(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    /* renamed from: h */
    List<C7143c> m46437h() {
        return this.f23543o;
    }

    /* renamed from: a */
    static C7107k m46443a(List<C7142b> list) throws NotFoundException, FormatException {
        String a = AbstractC7154j.m46419a(C7141a.m46461a(list)).mo46416a();
        C7108l[] c = list.get(0).m46458c().m46473c();
        C7108l[] c2 = list.get(list.size() - 1).m46458c().m46473c();
        return new C7107k(a, null, new C7108l[]{c[0], c[1], c2[0], c2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    /* renamed from: i */
    private boolean m46436i() {
        C7142b bVar = this.f23542n.get(0);
        C7137b a = bVar.m46460a();
        C7137b b = bVar.m46459b();
        if (b == null) {
            return false;
        }
        int b2 = b.m46476b();
        int i = 2;
        for (int i2 = 1; i2 < this.f23542n.size(); i2++) {
            C7142b bVar2 = this.f23542n.get(i2);
            b2 += bVar2.m46460a().m46476b();
            i++;
            C7137b b3 = bVar2.m46459b();
            if (b3 != null) {
                b2 += b3.m46476b();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (b2 % 211) == a.m46477a();
    }

    /* renamed from: a */
    private static int m46450a(C7057a aVar, int i) {
        if (aVar.m46825a(i)) {
            return aVar.m46811d(aVar.m46809e(i));
        }
        return aVar.m46809e(aVar.m46811d(i));
    }

    /* renamed from: a */
    C7142b m46447a(C7057a aVar, List<C7142b> list, int i) throws NotFoundException {
        C7138c a;
        C7137b bVar;
        boolean z = list.size() % 2 == 0;
        if (this.f23545q) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m46440b(aVar, list, i2);
            a = m46449a(aVar, i, z);
            if (a == null) {
                i2 = m46450a(aVar, this.f23544p[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        C7137b a2 = m46448a(aVar, a, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).m46457d()) {
            try {
                bVar = m46448a(aVar, a, z, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new C7142b(a2, bVar, a);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private void m46440b(C7057a aVar, List<C7142b> list, int i) throws NotFoundException {
        int[] b = m46485b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int a = aVar.m46826a();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).m46458c().m46474b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f23545q) {
            z = !z;
        }
        boolean z2 = false;
        while (i < a) {
            z2 = !aVar.m46825a(i);
            if (!z2) {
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
                if (i3 == 3) {
                    if (z) {
                        m46438c(b);
                    }
                    if (m46484b(b)) {
                        int[] iArr = this.f23544p;
                        iArr[0] = i2;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m46438c(b);
                    }
                    i2 += b[0] + b[1];
                    b[0] = b[2];
                    b[1] = b[3];
                    b[2] = 0;
                    b[3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                b[i3] = 1;
                z2 = !z2;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: c */
    private static void m46438c(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: a */
    private C7138c m46449a(C7057a aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f23544p[0] - 1;
            while (i5 >= 0 && !aVar.m46825a(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f23544p;
            i2 = iArr[0] - i6;
            i3 = iArr[1];
            i4 = i6;
        } else {
            int[] iArr2 = this.f23544p;
            i4 = iArr2[0];
            int e = aVar.m46809e(iArr2[1] + 1);
            i2 = e - this.f23544p[1];
            i3 = e;
        }
        int[] b = m46485b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = i2;
        try {
            return new C7138c(m46486a(b, f23532d), new int[]{i4, i3}, i4, i3, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    C7137b m46448a(C7057a aVar, C7138c cVar, boolean z, boolean z2) throws NotFoundException {
        int[] c = m46482c();
        for (int i = 0; i < c.length; i++) {
            c[i] = 0;
        }
        if (z2) {
            m46493b(aVar, cVar.m46474b()[0], c);
        } else {
            m46496a(aVar, cVar.m46474b()[1], c);
            int i2 = 0;
            for (int length = c.length - 1; i2 < length; length--) {
                int i3 = c[i2];
                c[i2] = c[length];
                c[length] = i3;
                i2++;
            }
        }
        float a = C7058a.m46802a(c) / 17.0f;
        float f = (cVar.m46474b()[1] - cVar.m46474b()[0]) / 15.0f;
        if (Math.abs(a - f) / f <= 0.3f) {
            int[] f2 = m46479f();
            int[] g = m46478g();
            float[] d = m46481d();
            float[] e = m46480e();
            for (int i4 = 0; i4 < c.length; i4++) {
                float f3 = (c[i4] * 1.0f) / a;
                int i5 = (int) (0.5f + f3);
                int i6 = 8;
                if (i5 <= 0) {
                    if (f3 >= 0.3f) {
                        i6 = 1;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else if (i5 <= 8) {
                    i6 = i5;
                } else if (f3 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int i7 = i4 / 2;
                if ((i4 & 1) == 0) {
                    f2[i7] = i6;
                    d[i7] = f3 - i6;
                } else {
                    g[i7] = i6;
                    e[i7] = f3 - i6;
                }
            }
            m46453a(17);
            int a2 = (((cVar.m46475a() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i8 = 0;
            int i9 = 0;
            for (int length2 = f2.length - 1; length2 >= 0; length2--) {
                if (m46446a(cVar, z, z2)) {
                    i8 += f2[length2] * f23533e[a2][length2 * 2];
                }
                i9 += f2[length2];
            }
            int i10 = 0;
            for (int length3 = g.length - 1; length3 >= 0; length3--) {
                if (m46446a(cVar, z, z2)) {
                    i10 += g[length3] * f23533e[a2][(length3 * 2) + 1];
                }
            }
            int i11 = i8 + i10;
            if ((i9 & 1) != 0 || i9 > 13 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i12 = (13 - i9) / 2;
            int i13 = f23529a[i12];
            return new C7137b((C7163f.m46381a(f2, i13, true) * f23530b[i12]) + C7163f.m46381a(g, 9 - i13, false) + f23531c[i12], i11);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static boolean m46446a(C7138c cVar, boolean z, boolean z2) {
        return cVar.m46475a() != 0 || !z || !z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m46453a(int r11) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.rss.expanded.C7144d.m46453a(int):void");
    }
}
