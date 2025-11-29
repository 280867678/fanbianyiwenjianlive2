package com.google.zxing.p233d.p234a.p235a;

import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.p232a.C4266a;
import com.google.zxing.p233d.p234a.AbstractRSSReader;
import com.google.zxing.p233d.p234a.DataCharacter;
import com.google.zxing.p233d.p234a.FinderPattern;
import com.google.zxing.p233d.p234a.RSSUtils;
import com.google.zxing.p233d.p234a.p235a.p236a.AbstractExpandedDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.scheduling.C6359n;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.d.a.a.d */
/* loaded from: classes.dex */
public final class RSSExpandedReader extends AbstractRSSReader {

    /* renamed from: f */
    private static final int f24010f = 0;

    /* renamed from: g */
    private static final int f24011g = 1;

    /* renamed from: h */
    private static final int f24012h = 2;

    /* renamed from: i */
    private static final int f24013i = 3;

    /* renamed from: j */
    private static final int f24014j = 4;

    /* renamed from: k */
    private static final int f24015k = 5;

    /* renamed from: m */
    private static final int f24017m = 11;

    /* renamed from: n */
    private final List<ExpandedPair> f24018n = new ArrayList(11);

    /* renamed from: o */
    private final List<ExpandedRow> f24019o = new ArrayList();

    /* renamed from: p */
    private final int[] f24020p = new int[2];

    /* renamed from: q */
    private boolean f24021q;

    /* renamed from: a */
    private static final int[] f24005a = {7, 5, 4, 3, 1};

    /* renamed from: b */
    private static final int[] f24006b = {4, 20, 52, 104, 204};

    /* renamed from: c */
    private static final int[] f24007c = {0, 348, 1388, 2948, 3988};

    /* renamed from: d */
    private static final int[][] f24008d = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: e */
    private static final int[][] f24009e = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{PsExtractor.f15099e, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, TsExtractor.f14779m, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, TsExtractor.f14778l, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, IjkMediaMeta.f34438aP, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, TsExtractor.f14780n, 179, 115}, new int[]{TsExtractor.f14786t, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, PsExtractor.f15100f, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, C6359n.f32699c, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, TsExtractor.f14781o, 194, 160, 58, 174, 100, 89}};

    /* renamed from: l */
    private static final int[][] f24016l = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    @Override // com.google.zxing.p233d.OneDReader
    /* renamed from: a */
    public Result mo12844a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f24018n.clear();
        this.f24021q = false;
        try {
            return m12922a(m12930a(i, aVar));
        } catch (NotFoundException unused) {
            this.f24018n.clear();
            this.f24021q = true;
            return m12922a(m12930a(i, aVar));
        }
    }

    @Override // com.google.zxing.p233d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public void mo12458a() {
        this.f24018n.clear();
        this.f24019o.clear();
    }

    /* renamed from: a */
    List<ExpandedPair> m12930a(int i, BitArray aVar) throws NotFoundException {
        boolean z = false;
        while (!z) {
            try {
                this.f24018n.add(m12925a(aVar, this.f24018n, i));
            } catch (NotFoundException e) {
                if (!this.f24018n.isEmpty()) {
                    z = true;
                } else {
                    throw e;
                }
            }
        }
        if (m12914i()) {
            return this.f24018n;
        }
        boolean z2 = !this.f24019o.isEmpty();
        m12929a(i, false);
        if (z2) {
            List<ExpandedPair> a = m12919a(false);
            if (a != null) {
                return a;
            }
            List<ExpandedPair> a2 = m12919a(true);
            if (a2 != null) {
                return a2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private List<ExpandedPair> m12919a(boolean z) {
        List<ExpandedPair> list = null;
        if (this.f24019o.size() > 25) {
            this.f24019o.clear();
            return null;
        }
        this.f24018n.clear();
        if (z) {
            Collections.reverse(this.f24019o);
        }
        try {
            list = m12921a(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.f24019o);
        }
        return list;
    }

    /* renamed from: a */
    private List<ExpandedPair> m12921a(List<ExpandedRow> list, int i) throws NotFoundException {
        while (i < this.f24019o.size()) {
            ExpandedRow cVar = this.f24019o.get(i);
            this.f24018n.clear();
            for (ExpandedRow cVar2 : list) {
                this.f24018n.addAll(cVar2.m12935a());
            }
            this.f24018n.addAll(cVar.m12935a());
            if (m12917b(this.f24018n)) {
                if (m12914i()) {
                    return this.f24018n;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return m12921a(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private static boolean m12917b(List<ExpandedPair> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f24016l) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).m12937d().m12911a() != iArr2[i]) {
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
    private void m12929a(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f24019o.size()) {
                break;
            }
            ExpandedRow cVar = this.f24019o.get(i2);
            if (cVar.m12933b() > i) {
                z2 = cVar.m12934a(this.f24018n);
                break;
            } else {
                z3 = cVar.m12934a(this.f24018n);
                i2++;
            }
        }
        if (!z2 && !z3 && !m12923a((Iterable<ExpandedPair>) this.f24018n, (Iterable<ExpandedRow>) this.f24019o)) {
            this.f24019o.add(i2, new ExpandedRow(this.f24018n, i, z));
            m12920a(this.f24018n, this.f24019o);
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
    private static void m12920a(java.util.List<com.google.zxing.p233d.p234a.p235a.ExpandedPair> r6, java.util.List<com.google.zxing.p233d.p234a.p235a.ExpandedRow> r7) {
        /*
            java.util.Iterator r7 = r7.iterator()
        L_0x0004:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0056
            java.lang.Object r0 = r7.next()
            com.google.zxing.d.a.a.c r0 = (com.google.zxing.p233d.p234a.p235a.ExpandedRow) r0
            java.util.List r1 = r0.m12935a()
            int r1 = r1.size()
            int r2 = r6.size()
            if (r1 == r2) goto L_0x0004
            java.util.List r0 = r0.m12935a()
            java.util.Iterator r0 = r0.iterator()
        L_0x0026:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x004f
            java.lang.Object r1 = r0.next()
            com.google.zxing.d.a.a.b r1 = (com.google.zxing.p233d.p234a.p235a.ExpandedPair) r1
            java.util.Iterator r4 = r6.iterator()
        L_0x0038:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x004b
            java.lang.Object r5 = r4.next()
            com.google.zxing.d.a.a.b r5 = (com.google.zxing.p233d.p234a.p235a.ExpandedPair) r5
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p233d.p234a.p235a.RSSExpandedReader.m12920a(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m12923a(java.lang.Iterable<com.google.zxing.p233d.p234a.p235a.ExpandedPair> r7, java.lang.Iterable<com.google.zxing.p233d.p234a.p235a.ExpandedRow> r8) {
        /*
            java.util.Iterator r8 = r8.iterator()
        L_0x0004:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x0046
            java.lang.Object r0 = r8.next()
            com.google.zxing.d.a.a.c r0 = (com.google.zxing.p233d.p234a.p235a.ExpandedRow) r0
            java.util.Iterator r2 = r7.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            r4 = 1
            if (r3 == 0) goto L_0x0042
            java.lang.Object r3 = r2.next()
            com.google.zxing.d.a.a.b r3 = (com.google.zxing.p233d.p234a.p235a.ExpandedPair) r3
            java.util.List r5 = r0.m12935a()
            java.util.Iterator r5 = r5.iterator()
        L_0x002a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x003e
            java.lang.Object r6 = r5.next()
            com.google.zxing.d.a.a.b r6 = (com.google.zxing.p233d.p234a.p235a.ExpandedPair) r6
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.p233d.p234a.p235a.RSSExpandedReader.m12923a(java.lang.Iterable, java.lang.Iterable):boolean");
    }

    /* renamed from: h */
    List<ExpandedRow> m12915h() {
        return this.f24019o;
    }

    /* renamed from: a */
    static Result m12922a(List<ExpandedPair> list) throws NotFoundException, FormatException {
        String a = AbstractExpandedDecoder.m12989a(BitArrayBuilder.m12997a(list)).mo12986a();
        ResultPoint[] c = list.get(0).m12937d().m12909c();
        ResultPoint[] c2 = list.get(list.size() - 1).m12937d().m12909c();
        return new Result(a, null, new ResultPoint[]{c[0], c[1], c2[0], c2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    /* renamed from: i */
    private boolean m12914i() {
        ExpandedPair bVar = this.f24018n.get(0);
        DataCharacter b = bVar.m12939b();
        DataCharacter c = bVar.m12938c();
        if (c == null) {
            return false;
        }
        int b2 = c.m12912b();
        int i = 2;
        for (int i2 = 1; i2 < this.f24018n.size(); i2++) {
            ExpandedPair bVar2 = this.f24018n.get(i2);
            b2 += bVar2.m12939b().m12912b();
            i++;
            DataCharacter c2 = bVar2.m12938c();
            if (c2 != null) {
                b2 += c2.m12912b();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (b2 % 211) == b.m12913a();
    }

    /* renamed from: a */
    private static int m12928a(BitArray aVar, int i) {
        if (aVar.m13136a(i)) {
            return aVar.m13122d(aVar.m13120e(i));
        }
        return aVar.m13120e(aVar.m13122d(i));
    }

    /* renamed from: a */
    ExpandedPair m12925a(BitArray aVar, List<ExpandedPair> list, int i) throws NotFoundException {
        FinderPattern a;
        DataCharacter bVar;
        boolean z = list.size() % 2 == 0;
        if (this.f24021q) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m12918b(aVar, list, i2);
            a = m12927a(aVar, i, z);
            if (a == null) {
                i2 = m12928a(aVar, this.f24020p[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        DataCharacter a2 = m12926a(aVar, a, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).m12936e()) {
            try {
                bVar = m12926a(aVar, a, z, false);
            } catch (NotFoundException unused) {
                bVar = null;
            }
            return new ExpandedPair(a2, bVar, a, true);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private void m12918b(BitArray aVar, List<ExpandedPair> list, int i) throws NotFoundException {
        int[] b = m13005b();
        b[0] = 0;
        b[1] = 0;
        b[2] = 0;
        b[3] = 0;
        int a = aVar.m13137a();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).m12937d().m12910b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f24021q) {
            z = !z;
        }
        boolean z2 = false;
        while (i < a) {
            z2 = !aVar.m13136a(i);
            if (!z2) {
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
                if (i3 == 3) {
                    if (z) {
                        m12916c(b);
                    }
                    if (m13004b(b)) {
                        int[] iArr = this.f24020p;
                        iArr[0] = i2;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m12916c(b);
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
    private static void m12916c(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: a */
    private FinderPattern m12927a(BitArray aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f24020p[0] - 1;
            while (i5 >= 0 && !aVar.m13136a(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f24020p;
            i2 = iArr[0] - i6;
            i3 = iArr[1];
            i4 = i6;
        } else {
            int[] iArr2 = this.f24020p;
            i4 = iArr2[0];
            int e = aVar.m13120e(iArr2[1] + 1);
            i2 = e - this.f24020p[1];
            i3 = e;
        }
        int[] b = m13005b();
        System.arraycopy(b, 0, b, 1, b.length - 1);
        b[0] = i2;
        try {
            return new FinderPattern(m13006a(b, f24008d), new int[]{i4, i3}, i4, i3, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    DataCharacter m12926a(BitArray aVar, FinderPattern cVar, boolean z, boolean z2) throws NotFoundException {
        int[] c = m13002c();
        for (int i = 0; i < c.length; i++) {
            c[i] = 0;
        }
        if (z2) {
            m12859b(aVar, cVar.m12910b()[0], c);
        } else {
            m12862a(aVar, cVar.m12910b()[1], c);
            int i2 = 0;
            for (int length = c.length - 1; i2 < length; length--) {
                int i3 = c[i2];
                c[i2] = c[length];
                c[length] = i3;
                i2++;
            }
        }
        float a = C4266a.m13113a(c) / 17.0f;
        float f = (cVar.m12910b()[1] - cVar.m12910b()[0]) / 15.0f;
        if (Math.abs(a - f) / f <= 0.3f) {
            int[] f2 = m12999f();
            int[] g = m12998g();
            float[] d = m13001d();
            float[] e = m13000e();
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
            m12931a(17);
            int a2 = (((cVar.m12911a() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i8 = 0;
            int i9 = 0;
            for (int length2 = f2.length - 1; length2 >= 0; length2--) {
                if (m12924a(cVar, z, z2)) {
                    i8 += f2[length2] * f24009e[a2][length2 * 2];
                }
                i9 += f2[length2];
            }
            int i10 = 0;
            for (int length3 = g.length - 1; length3 >= 0; length3--) {
                if (m12924a(cVar, z, z2)) {
                    i10 += g[length3] * f24009e[a2][(length3 * 2) + 1];
                }
            }
            int i11 = i8 + i10;
            if ((i9 & 1) != 0 || i9 > 13 || i9 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i12 = (13 - i9) / 2;
            int i13 = f24005a[i12];
            return new DataCharacter((RSSUtils.m12896a(f2, i13, true) * f24006b[i12]) + RSSUtils.m12896a(g, 9 - i13, false) + f24007c[i12], i11);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static boolean m12924a(FinderPattern cVar, boolean z, boolean z2) {
        return cVar.m12911a() != 0 || !z || !z2;
    }

    /* renamed from: a */
    private void m12931a(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int a = C4266a.m13113a(m12999f());
        int a2 = C4266a.m13113a(m12998g());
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
                m13007a(m12999f(), m13001d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            m13003b(m12999f(), m13001d());
        }
        if (z4) {
            if (!z3) {
                m13007a(m12998g(), m13001d());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z3) {
            m13003b(m12998g(), m13000e());
        }
    }
}
