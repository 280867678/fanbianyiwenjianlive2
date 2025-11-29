package com.google.zxing.p253d.p254a.p255a;

import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.p252a.C4629a;
import com.google.zxing.p253d.p254a.AbstractRSSReader;
import com.google.zxing.p253d.p254a.DataCharacter;
import com.google.zxing.p253d.p254a.FinderPattern;
import com.google.zxing.p253d.p254a.RSSUtils;
import com.google.zxing.p253d.p254a.p255a.p256a.AbstractExpandedDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.scheduling.C7427n;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.d.a.a.d */
/* loaded from: classes2.dex */
public final class RSSExpandedReader extends AbstractRSSReader {

    /* renamed from: f */
    private static final int f26036f = 0;

    /* renamed from: g */
    private static final int f26037g = 1;

    /* renamed from: h */
    private static final int f26038h = 2;

    /* renamed from: i */
    private static final int f26039i = 3;

    /* renamed from: j */
    private static final int f26040j = 4;

    /* renamed from: k */
    private static final int f26041k = 5;

    /* renamed from: m */
    private static final int f26043m = 11;

    /* renamed from: n */
    private final List<ExpandedPair> f26044n = new ArrayList(11);

    /* renamed from: o */
    private final List<ExpandedRow> f26045o = new ArrayList();

    /* renamed from: p */
    private final int[] f26046p = new int[2];

    /* renamed from: q */
    private boolean f26047q;

    /* renamed from: a */
    private static final int[] f26031a = {7, 5, 4, 3, 1};

    /* renamed from: b */
    private static final int[] f26032b = {4, 20, 52, 104, 204};

    /* renamed from: c */
    private static final int[] f26033c = {0, 348, 1388, 2948, 3988};

    /* renamed from: d */
    private static final int[][] f26034d = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: e */
    private static final int[][] f26035e = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{PsExtractor.f17125e, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, TsExtractor.f16805m, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, TsExtractor.f16804l, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, IjkMediaMeta.f37956aP, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, TsExtractor.f16806n, 179, 115}, new int[]{TsExtractor.f16812t, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, PsExtractor.f17126f, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, C7427n.f36217c, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, TsExtractor.f16807o, 194, 160, 58, 174, 100, 89}};

    /* renamed from: l */
    private static final int[][] f26042l = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    @Override // com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f26044n.clear();
        this.f26047q = false;
        try {
            return m15507a(m15515a(i, aVar));
        } catch (NotFoundException unused) {
            this.f26044n.clear();
            this.f26047q = true;
            return m15507a(m15515a(i, aVar));
        }
    }

    @Override // com.google.zxing.p253d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public void mo15043a() {
        this.f26044n.clear();
        this.f26045o.clear();
    }

    /* renamed from: a */
    List<ExpandedPair> m15515a(int i, BitArray aVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                this.f26044n.add(m15510a(aVar, this.f26044n, i));
            } catch (NotFoundException e) {
                if (!this.f26044n.isEmpty()) {
                    z = true;
                } else {
                    throw e;
                }
            }
        }
        if (m15499i()) {
            return this.f26044n;
        }
        boolean z2 = !this.f26045o.isEmpty();
        m15514a(i, false);
        if (z2) {
            List<ExpandedPair> a = m15504a(false);
            if (a != null) {
                return a;
            }
            List<ExpandedPair> a2 = m15504a(true);
            if (a2 != null) {
                return a2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private List<ExpandedPair> m15504a(boolean z) {
        List<ExpandedPair> list = null;
        if (this.f26045o.size() > 25) {
            this.f26045o.clear();
            return null;
        }
        this.f26044n.clear();
        if (z) {
            Collections.reverse(this.f26045o);
        }
        try {
            list = m15506a(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.f26045o);
        }
        return list;
    }

    /* renamed from: a */
    private List<ExpandedPair> m15506a(List<ExpandedRow> list, int i) throws NotFoundException {
        while (i < this.f26045o.size()) {
            ExpandedRow cVar = this.f26045o.get(i);
            this.f26044n.clear();
            for (ExpandedRow cVar2 : list) {
                this.f26044n.addAll(cVar2.m15520a());
            }
            this.f26044n.addAll(cVar.m15520a());
            if (m15502b(this.f26044n)) {
                if (m15499i()) {
                    return this.f26044n;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return m15506a(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private static boolean m15502b(List<ExpandedPair> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f26042l) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).m15522d().m15496a() != iArr2[i]) {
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
    private void m15514a(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f26045o.size()) {
                break;
            }
            ExpandedRow cVar = this.f26045o.get(i2);
            if (cVar.m15518b() > i) {
                z2 = cVar.m15519a(this.f26044n);
                break;
            } else {
                z3 = cVar.m15519a(this.f26044n);
                i2++;
            }
        }
        if (!z2 && !z3 && !m15508a((Iterable<ExpandedPair>) this.f26044n, (Iterable<ExpandedRow>) this.f26045o)) {
            this.f26045o.add(i2, new ExpandedRow(this.f26044n, i, z));
            m15505a(this.f26044n, this.f26045o);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m15505a(java.util.List<com.google.zxing.p253d.p254a.p255a.ExpandedPair> r6, java.util.List<com.google.zxing.p253d.p254a.p255a.ExpandedRow> r7) {
        /*
            java.util.Iterator r7 = r7.iterator()
        L_0x0004:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0056
            java.lang.Object r0 = r7.next()
            com.google.zxing.d.a.a.c r0 = (com.google.zxing.p253d.p254a.p255a.ExpandedRow) r0
            java.util.List r1 = r0.m15520a()
            int r1 = r1.size()
            int r2 = r6.size()
            if (r1 == r2) goto L_0x0004
            java.util.List r0 = r0.m15520a()
            java.util.Iterator r0 = r0.iterator()
        L_0x0026:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x004f
            java.lang.Object r1 = r0.next()
            com.google.zxing.d.a.a.b r1 = (com.google.zxing.p253d.p254a.p255a.ExpandedPair) r1
            java.util.Iterator r4 = r6.iterator()
        L_0x0038:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r4.next()
            com.google.zxing.d.a.a.b r5 = (com.google.zxing.p253d.p254a.p255a.ExpandedPair) r5
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0038
            goto L_0x004c
        L_0x004b:
            r3 = 0
        L_0x004c:
            if (r3 != 0) goto L_0x0026
            goto L_0x0050
        L_0x004f:
            r2 = 1
        L_0x0050:
            if (r2 == 0) goto L_0x0004
            r7.remove()
            goto L_0x0004
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p253d.p254a.p255a.RSSExpandedReader.m15505a(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m15508a(java.lang.Iterable<com.google.zxing.p253d.p254a.p255a.ExpandedPair> r7, java.lang.Iterable<com.google.zxing.p253d.p254a.p255a.ExpandedRow> r8) {
        /*
            java.util.Iterator r8 = r8.iterator()
        L_0x0004:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x0046
            java.lang.Object r0 = r8.next()
            com.google.zxing.d.a.a.c r0 = (com.google.zxing.p253d.p254a.p255a.ExpandedRow) r0
            java.util.Iterator r2 = r7.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r2.next()
            com.google.zxing.d.a.a.b r3 = (com.google.zxing.p253d.p254a.p255a.ExpandedPair) r3
            java.util.List r5 = r0.m15520a()
            java.util.Iterator r5 = r5.iterator()
        L_0x002a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x003e
            java.lang.Object r6 = r5.next()
            com.google.zxing.d.a.a.b r6 = (com.google.zxing.p253d.p254a.p255a.ExpandedPair) r6
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L_0x002a
            r3 = 1
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            if (r3 != 0) goto L_0x0015
            goto L_0x0043
        L_0x0042:
            r1 = 1
        L_0x0043:
            if (r1 == 0) goto L_0x0004
            return r4
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p253d.p254a.p255a.RSSExpandedReader.m15508a(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    /* renamed from: h */
    List<ExpandedRow> m15500h() {
        return this.f26045o;
    }

    /* renamed from: a */
    static Result m15507a(List<ExpandedPair> list) throws NotFoundException, FormatException {
        String a = AbstractExpandedDecoder.m15574a(BitArrayBuilder.m15582a(list)).mo15571a();
        ResultPoint[] c = list.get(0).m15522d().m15494c();
        ResultPoint[] c2 = list.get(list.size() - 1).m15522d().m15494c();
        return new Result(a, null, new ResultPoint[]{c[0], c[1], c2[0], c2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    /* renamed from: i */
    private boolean m15499i() {
        ExpandedPair bVar = this.f26044n.get(0);
        DataCharacter b = bVar.m15524b();
        DataCharacter c = bVar.m15523c();
        if (c == null) {
            return false;
        }
        int b2 = c.m15497b();
        int i = 2;
        for (int i2 = 1; i2 < this.f26044n.size(); i2++) {
            ExpandedPair bVar2 = this.f26044n.get(i2);
            b2 += bVar2.m15524b().m15497b();
            i++;
            DataCharacter c2 = bVar2.m15523c();
            if (c2 != null) {
                b2 += c2.m15497b();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (b2 % 211) == b.m15498a();
    }

    /* renamed from: a */
    private static int m15513a(BitArray aVar, int i) {
        if (aVar.m15721a(i)) {
            return aVar.m15707d(aVar.m15705e(i));
        }
        return aVar.m15705e(aVar.m15707d(i));
    }

    /* renamed from: a */
    ExpandedPair m15510a(BitArray aVar, List<ExpandedPair> list, int i) throws NotFoundException {
        FinderPattern a;
        DataCharacter bVar;
        boolean z = list.size() % 2 == 0;
        if (this.f26047q) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m15503b(aVar, list, i2);
            a = m15512a(aVar, i, z);
            if (a == null) {
                i2 = m15513a(aVar, this.f26046p[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        DataCharacter a2 = m15511a(aVar, a, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).m15521e()) {
            try {
                bVar = m15511a(aVar, a, z, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new ExpandedPair(a2, bVar, a, true);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private void m15503b(BitArray aVar, List<ExpandedPair> list, int i) throws NotFoundException {
        int[] b = m15590b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int a = aVar.m15722a();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).m15522d().m15495b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f26047q) {
            z = !z;
        }
        boolean z2 = false;
        while (i < a) {
            z2 = !aVar.m15721a(i);
            if (!z2) {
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
                if (i3 == 3) {
                    if (z) {
                        m15501c(b);
                    }
                    if (m15589b(b)) {
                        int[] iArr = this.f26046p;
                        iArr[0] = i2;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m15501c(b);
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
    private static void m15501c(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: a */
    private FinderPattern m15512a(BitArray aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f26046p[0] - 1;
            while (i5 >= 0 && !aVar.m15721a(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f26046p;
            i2 = iArr[0] - i6;
            i3 = iArr[1];
            i4 = i6;
        } else {
            int[] iArr2 = this.f26046p;
            i4 = iArr2[0];
            int e = aVar.m15705e(iArr2[1] + 1);
            i2 = e - this.f26046p[1];
            i3 = e;
        }
        int[] b = m15590b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = i2;
        try {
            return new FinderPattern(m15591a(b, f26034d), new int[]{i4, i3}, i4, i3, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    DataCharacter m15511a(BitArray aVar, FinderPattern cVar, boolean z, boolean z2) throws NotFoundException {
        int[] c = m15587c();
        for (int i = 0; i < c.length; i++) {
            c[i] = 0;
        }
        if (z2) {
            m15444b(aVar, cVar.m15495b()[0], c);
        } else {
            m15447a(aVar, cVar.m15495b()[1], c);
            int i2 = 0;
            for (int length = c.length - 1; i2 < length; length--) {
                int i3 = c[i2];
                c[i2] = c[length];
                c[length] = i3;
                i2++;
            }
        }
        float a = C4629a.m15698a(c) / 17.0f;
        float f = (cVar.m15495b()[1] - cVar.m15495b()[0]) / 15.0f;
        if (Math.abs(a - f) / f <= 0.3f) {
            int[] f2 = m15584f();
            int[] g = m15583g();
            float[] d = m15586d();
            float[] e = m15585e();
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
            m15516a(17);
            int a2 = (((cVar.m15496a() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i8 = 0;
            int i9 = 0;
            for (int length2 = f2.length - 1; length2 >= 0; length2--) {
                if (m15509a(cVar, z, z2)) {
                    i8 += f2[length2] * f26035e[a2][length2 * 2];
                }
                i9 += f2[length2];
            }
            int i10 = 0;
            for (int length3 = g.length - 1; length3 >= 0; length3--) {
                if (m15509a(cVar, z, z2)) {
                    i10 += g[length3] * f26035e[a2][(length3 * 2) + 1];
                }
            }
            int i11 = i8 + i10;
            if ((i9 & 1) != 0 || i9 > 13 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i12 = (13 - i9) / 2;
            int i13 = f26031a[i12];
            return new DataCharacter((RSSUtils.m15481a(f2, i13, true) * f26032b[i12]) + RSSUtils.m15481a(g, 9 - i13, false) + f26033c[i12], i11);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static boolean m15509a(FinderPattern cVar, boolean z, boolean z2) {
        return cVar.m15496a() != 0 || !z || !z2;
    }

    /* renamed from: a */
    private void m15516a(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int a = C4629a.m15698a(m15584f());
        int a2 = C4629a.m15698a(m15583g());
        boolean z5 = false;
        if (a > 13) {
            z2 = true;
            z = false;
        } else if (a < 4) {
            z2 = false;
            z = true;
        } else {
            z2 = false;
            z = false;
        }
        if (a2 > 13) {
            z4 = false;
            z3 = true;
        } else if (a2 < 4) {
            z4 = true;
            z3 = false;
        } else {
            z4 = false;
            z3 = false;
        }
        int i2 = (a + a2) - i;
        boolean z6 = (a & 1) == 1;
        if ((a2 & 1) == 0) {
            z5 = true;
        }
        if (i2 == 1) {
            if (z6) {
                if (!z5) {
                    z2 = true;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z5) {
                z3 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (i2 == -1) {
            if (z6) {
                if (!z5) {
                    z = true;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z5) {
                z4 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (i2 != 0) {
            throw NotFoundException.getNotFoundInstance();
        } else if (z6) {
            if (!z5) {
                throw NotFoundException.getNotFoundInstance();
            } else if (a < a2) {
                z3 = true;
                z = true;
            } else {
                z4 = true;
                z2 = true;
            }
        } else if (z5) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z) {
            if (!z2) {
                m15592a(m15584f(), m15586d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            m15588b(m15584f(), m15586d());
        }
        if (z4) {
            if (!z3) {
                m15592a(m15583g(), m15586d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z3) {
            m15588b(m15583g(), m15585e());
        }
    }
}
