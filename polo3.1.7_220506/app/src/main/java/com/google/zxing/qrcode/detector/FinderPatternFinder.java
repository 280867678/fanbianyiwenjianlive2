package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.ResultPointCallback;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p244u.p246d.C4694d;
import p067e.p170j.p222b.p244u.p246d.FinderPatternInfo;

/* loaded from: classes.dex */
public class FinderPatternFinder {

    /* renamed from: a */
    public final BitMatrix f3857a;

    /* renamed from: c */
    public boolean f3859c;

    /* renamed from: e */
    public final ResultPointCallback f3861e;

    /* renamed from: b */
    public final List<C4694d> f3858b = new ArrayList();

    /* renamed from: d */
    public final int[] f3860d = new int[5];

    /* loaded from: classes.dex */
    public static final class CenterComparator implements Serializable, Comparator<C4694d> {
        public final float average;

        public CenterComparator(float f) {
            this.average = f;
        }

        public int compare(C4694d dVar, C4694d dVar2) {
            int compare = Integer.compare(dVar2.m5208c(), dVar.m5208c());
            return compare == 0 ? Float.compare(Math.abs(dVar.m5207d() - this.average), Math.abs(dVar2.m5207d() - this.average)) : compare;
        }
    }

    /* loaded from: classes.dex */
    public static final class FurthestFromAverageComparator implements Serializable, Comparator<C4694d> {
        public final float average;

        public FurthestFromAverageComparator(float f) {
            this.average = f;
        }

        public int compare(C4694d dVar, C4694d dVar2) {
            return Float.compare(Math.abs(dVar2.m5207d() - this.average), Math.abs(dVar.m5207d() - this.average));
        }
    }

    public FinderPatternFinder(BitMatrix bVar, ResultPointCallback lVar) {
        this.f3857a = bVar;
        this.f3861e = lVar;
    }

    /* renamed from: c */
    public static boolean m18797c(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 2.0f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    /* renamed from: d */
    public static boolean m18795d(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 1.333f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    /* renamed from: a */
    public final FinderPatternInfo m18805a(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int d = this.f3857a.m5812d();
        int f = this.f3857a.m5810f();
        int i = (d * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        int i3 = i;
        boolean z2 = false;
        while (i2 < d && !z2) {
            m18804a(iArr);
            boolean z3 = z2;
            int i4 = 0;
            int i5 = 0;
            while (i4 < f) {
                if (this.f3857a.m5816b(i4, i2)) {
                    if ((i5 & 1) == 1) {
                        i5++;
                    }
                    iArr[i5] = iArr[i5] + 1;
                } else if ((i5 & 1) != 0) {
                    iArr[i5] = iArr[i5] + 1;
                } else if (i5 == 4) {
                    if (!m18797c(iArr)) {
                        m18799b(iArr);
                    } else if (m18802a(iArr, i2, i4)) {
                        if (this.f3859c) {
                            z3 = m18798c();
                        } else {
                            int a = m18808a();
                            if (a > iArr[2]) {
                                i2 += (a - iArr[2]) - 2;
                                i4 = f - 1;
                            }
                        }
                        m18804a(iArr);
                        i5 = 0;
                        i3 = 2;
                    } else {
                        m18799b(iArr);
                    }
                    i5 = 3;
                } else {
                    i5++;
                    iArr[i5] = iArr[i5] + 1;
                }
                i4++;
            }
            if (!m18797c(iArr) || !m18802a(iArr, i2, f)) {
                i3 = i3;
            } else {
                int i6 = iArr[0];
                if (this.f3859c) {
                    i3 = i6;
                    z2 = m18798c();
                    i2 += i3;
                } else {
                    i3 = i6;
                }
            }
            z2 = z3;
            i2 += i3;
        }
        C4694d[] d2 = m18796d();
        ResultPoint.m5905a(d2);
        return new FinderPatternInfo(d2);
    }

    /* renamed from: b */
    public final int[] m18801b() {
        m18804a(this.f3860d);
        return this.f3860d;
    }

    /* renamed from: b */
    public final void m18799b(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.m5816b(r12, r3) == false) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (r2[0] > r13) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
        r2[0] = r2[0] + 1;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        if (r2[0] <= r13) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
        if (r11 >= r1) goto L_0x0069;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
        if (r0.m5816b(r12, r11) == false) goto L_0x0069;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
        r2[2] = r2[2] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
        if (r11 != r1) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        if (r11 >= r1) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        if (r0.m5816b(r12, r11) != false) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r2[3] >= r13) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
        if (r11 == r1) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
        if (r2[3] < r13) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        if (r11 >= r1) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        if (r0.m5816b(r12, r11) == false) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
        if (r2[4] >= r13) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
        r2[4] = r2[4] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
        if (r2[4] < r13) goto L_0x00a2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b9, code lost:
        if ((java.lang.Math.abs(((((r2[0] + r2[1]) + r2[2]) + r2[3]) + r2[4]) - r14) * 5) < (r14 * 2)) goto L_0x00bc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bb, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c0, code lost:
        if (m18797c(r2) == false) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
        return m18803a(r2, r11);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m18800b(int i, int i2, int i3, int i4) {
        BitMatrix bVar = this.f3857a;
        int d = bVar.m5812d();
        int[] b = m18801b();
        int i5 = i;
        while (i5 >= 0 && bVar.m5816b(i2, i5)) {
            b[2] = b[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !bVar.m5816b(i2, i5) && b[1] <= i3) {
            b[1] = b[1] + 1;
            i5--;
        }
        return Float.NaN;
    }

    /* renamed from: c */
    public final boolean m18798c() {
        int size = this.f3858b.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (C4694d dVar : this.f3858b) {
            if (dVar.m5208c() >= 2) {
                i++;
                f2 += dVar.m5207d();
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / size;
        for (C4694d dVar2 : this.f3858b) {
            f += Math.abs(dVar2.m5207d() - f3);
        }
        return f <= f2 * 0.05f;
    }

    /* renamed from: d */
    public final C4694d[] m18796d() throws NotFoundException {
        float f;
        int size = this.f3858b.size();
        if (size >= 3) {
            float f2 = 0.0f;
            if (size > 3) {
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (C4694d dVar : this.f3858b) {
                    float d = dVar.m5207d();
                    f3 += d;
                    f4 += d * d;
                }
                float f5 = f3 / size;
                float sqrt = (float) Math.sqrt((f4 / f) - (f5 * f5));
                Collections.sort(this.f3858b, new FurthestFromAverageComparator(f5));
                float max = Math.max(0.2f * f5, sqrt);
                int i = 0;
                while (i < this.f3858b.size() && this.f3858b.size() > 3) {
                    if (Math.abs(this.f3858b.get(i).m5207d() - f5) > max) {
                        this.f3858b.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (this.f3858b.size() > 3) {
                for (C4694d dVar2 : this.f3858b) {
                    f2 += dVar2.m5207d();
                }
                Collections.sort(this.f3858b, new CenterComparator(f2 / this.f3858b.size()));
                List<C4694d> list = this.f3858b;
                list.subList(3, list.size()).clear();
            }
            return new C4694d[]{this.f3858b.get(0), this.f3858b.get(1), this.f3858b.get(2)};
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static float m18803a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: a */
    public final void m18804a(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    /* renamed from: a */
    public final boolean m18807a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] b = m18801b();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f3857a.m5816b(i2 - i6, i - i6)) {
            b[2] = b[2] + 1;
            i6++;
        }
        if (b[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f3857a.m5816b(i2 - i6, i - i6)) {
            b[1] = b[1] + 1;
            i6++;
        }
        if (b[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f3857a.m5816b(i2 - i6, i - i6)) {
            b[0] = b[0] + 1;
            i6++;
        }
        if (b[0] == 0) {
            return false;
        }
        int d = this.f3857a.m5812d();
        int f = this.f3857a.m5810f();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= d || (i5 = i2 + i7) >= f || !this.f3857a.m5816b(i5, i8)) {
                break;
            }
            b[2] = b[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= d || (i4 = i2 + i7) >= f || this.f3857a.m5816b(i4, i9)) {
                break;
            }
            b[3] = b[3] + 1;
            i7++;
        }
        if (b[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= d || (i3 = i2 + i7) >= f || !this.f3857a.m5816b(i3, i10)) {
                break;
            }
            b[4] = b[4] + 1;
            i7++;
        }
        if (b[4] == 0) {
            return false;
        }
        return m18795d(b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.m5816b(r3, r12) == false) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (r2[0] > r13) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
        r2[0] = r2[0] + 1;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        if (r2[0] <= r13) goto L_0x0058;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
        if (r11 >= r1) goto L_0x0069;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
        if (r0.m5816b(r11, r12) == false) goto L_0x0069;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
        r2[2] = r2[2] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
        if (r11 != r1) goto L_0x006c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        if (r11 >= r1) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        if (r0.m5816b(r11, r12) != false) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r2[3] >= r13) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
        if (r11 == r1) goto L_0x00c5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
        if (r2[3] < r13) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        if (r11 >= r1) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        if (r0.m5816b(r11, r12) == false) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
        if (r2[4] >= r13) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
        r2[4] = r2[4] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
        if (r2[4] < r13) goto L_0x00a2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:
        if ((java.lang.Math.abs(((((r2[0] + r2[1]) + r2[2]) + r2[3]) + r2[4]) - r14) * 5) < r14) goto L_0x00ba;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00be, code lost:
        if (m18797c(r2) == false) goto L_0x00c5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c4, code lost:
        return m18803a(r2, r11);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float m18806a(int i, int i2, int i3, int i4) {
        BitMatrix bVar = this.f3857a;
        int f = bVar.m5810f();
        int[] b = m18801b();
        int i5 = i;
        while (i5 >= 0 && bVar.m5816b(i5, i2)) {
            b[2] = b[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !bVar.m5816b(i5, i2) && b[1] <= i3) {
            b[1] = b[1] + 1;
            i5--;
        }
        return Float.NaN;
    }

    /* renamed from: a */
    public final boolean m18802a(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a = (int) m18803a(iArr, i2);
        float b = m18800b(i, a, iArr[2], i3);
        if (!Float.isNaN(b)) {
            int i4 = (int) b;
            float a2 = m18806a(a, i4, iArr[2], i3);
            if (!Float.isNaN(a2) && m18807a(i4, (int) a2)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f3858b.size()) {
                        break;
                    }
                    C4694d dVar = this.f3858b.get(i5);
                    if (dVar.m5210a(f, b, a2)) {
                        this.f3858b.set(i5, dVar.m5209b(b, a2, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    C4694d dVar2 = new C4694d(a2, b, f);
                    this.f3858b.add(dVar2);
                    ResultPointCallback lVar = this.f3861e;
                    if (lVar != null) {
                        lVar.m5903a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final int m18808a() {
        if (this.f3858b.size() <= 1) {
            return 0;
        }
        C4694d dVar = null;
        for (C4694d dVar2 : this.f3858b) {
            if (dVar2.m5208c() >= 2) {
                if (dVar == null) {
                    dVar = dVar2;
                } else {
                    this.f3859c = true;
                    return ((int) (Math.abs(dVar.m5908a() - dVar2.m5908a()) - Math.abs(dVar.m5904b() - dVar2.m5904b()))) / 2;
                }
            }
        }
        return 0;
    }
}
