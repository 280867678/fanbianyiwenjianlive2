package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import e.j.b.k;
import e.j.b.l;
import e.j.b.o.b;
import e.j.b.u.d.d;
import e.j.b.u.d.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class FinderPatternFinder {

    /* renamed from: a  reason: collision with root package name */
    public final b f2736a;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2738c;

    /* renamed from: e  reason: collision with root package name */
    public final l f2740e;

    /* renamed from: b  reason: collision with root package name */
    public final List<d> f2737b = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final int[] f2739d = new int[5];

    /* loaded from: classes.dex */
    public static final class CenterComparator implements Serializable, Comparator<d> {
        public final float average;

        public CenterComparator(float f2) {
            this.average = f2;
        }

        public int compare(d dVar, d dVar2) {
            int compare = Integer.compare(dVar2.c(), dVar.c());
            return compare == 0 ? Float.compare(Math.abs(dVar.d() - this.average), Math.abs(dVar2.d() - this.average)) : compare;
        }
    }

    /* loaded from: classes.dex */
    public static final class FurthestFromAverageComparator implements Serializable, Comparator<d> {
        public final float average;

        public FurthestFromAverageComparator(float f2) {
            this.average = f2;
        }

        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.d() - this.average), Math.abs(dVar.d() - this.average));
        }
    }

    public FinderPatternFinder(b bVar, l lVar) {
        this.f2736a = bVar;
        this.f2740e = lVar;
    }

    public static boolean c(int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 5; i3++) {
            int i4 = iArr[i3];
            if (i4 == 0) {
                return false;
            }
            i2 += i4;
        }
        if (i2 < 7) {
            return false;
        }
        float f2 = i2 / 7.0f;
        float f3 = f2 / 2.0f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public static boolean d(int[] iArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < 5; i3++) {
            int i4 = iArr[i3];
            if (i4 == 0) {
                return false;
            }
            i2 += i4;
        }
        if (i2 < 7) {
            return false;
        }
        float f2 = i2 / 7.0f;
        float f3 = f2 / 1.333f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public final e a(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int d2 = this.f2736a.d();
        int f2 = this.f2736a.f();
        int i2 = (d2 * 3) / 388;
        if (i2 < 3 || z) {
            i2 = 3;
        }
        int[] iArr = new int[5];
        int i3 = i2 - 1;
        int i4 = i2;
        boolean z2 = false;
        while (i3 < d2 && !z2) {
            a(iArr);
            boolean z3 = z2;
            int i5 = 0;
            int i6 = 0;
            while (i5 < f2) {
                if (this.f2736a.b(i5, i3)) {
                    if ((i6 & 1) == 1) {
                        i6++;
                    }
                    iArr[i6] = iArr[i6] + 1;
                } else if ((i6 & 1) != 0) {
                    iArr[i6] = iArr[i6] + 1;
                } else if (i6 == 4) {
                    if (!c(iArr)) {
                        b(iArr);
                    } else if (a(iArr, i3, i5)) {
                        if (this.f2738c) {
                            z3 = c();
                        } else {
                            int a2 = a();
                            if (a2 > iArr[2]) {
                                i3 += (a2 - iArr[2]) - 2;
                                i5 = f2 - 1;
                            }
                        }
                        a(iArr);
                        i6 = 0;
                        i4 = 2;
                    } else {
                        b(iArr);
                    }
                    i6 = 3;
                } else {
                    i6++;
                    iArr[i6] = iArr[i6] + 1;
                }
                i5++;
            }
            if (!c(iArr) || !a(iArr, i3, f2)) {
                i4 = i4;
            } else {
                int i7 = iArr[0];
                if (this.f2738c) {
                    i4 = i7;
                    z2 = c();
                    i3 += i4;
                } else {
                    i4 = i7;
                }
            }
            z2 = z3;
            i3 += i4;
        }
        d[] d3 = d();
        k.a(d3);
        return new e(d3);
    }

    public final int[] b() {
        a(this.f2739d);
        return this.f2739d;
    }

    public final void b(int[] iArr) {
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
        if (r0.b(r12, r3) == false) goto L_0x0053;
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
        if (r0.b(r12, r11) == false) goto L_0x0069;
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
        if (r0.b(r12, r11) != false) goto L_0x0081;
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
        if (r0.b(r12, r11) == false) goto L_0x009d;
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
        if (c(r2) == false) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
        return a(r2, r11);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float b(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.b(int, int, int, int):float");
    }

    public final boolean c() {
        int size = this.f2737b.size();
        float f2 = 0.0f;
        int i2 = 0;
        float f3 = 0.0f;
        for (d dVar : this.f2737b) {
            if (dVar.c() >= 2) {
                i2++;
                f3 += dVar.d();
            }
        }
        if (i2 < 3) {
            return false;
        }
        float f4 = f3 / size;
        for (d dVar2 : this.f2737b) {
            f2 += Math.abs(dVar2.d() - f4);
        }
        return f2 <= f3 * 0.05f;
    }

    public final d[] d() throws NotFoundException {
        float f2;
        int size = this.f2737b.size();
        if (size >= 3) {
            float f3 = 0.0f;
            if (size > 3) {
                float f4 = 0.0f;
                float f5 = 0.0f;
                for (d dVar : this.f2737b) {
                    float d2 = dVar.d();
                    f4 += d2;
                    f5 += d2 * d2;
                }
                float f6 = f4 / size;
                float sqrt = (float) Math.sqrt((f5 / f2) - (f6 * f6));
                Collections.sort(this.f2737b, new FurthestFromAverageComparator(f6));
                float max = Math.max(0.2f * f6, sqrt);
                int i2 = 0;
                while (i2 < this.f2737b.size() && this.f2737b.size() > 3) {
                    if (Math.abs(this.f2737b.get(i2).d() - f6) > max) {
                        this.f2737b.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            if (this.f2737b.size() > 3) {
                for (d dVar2 : this.f2737b) {
                    f3 += dVar2.d();
                }
                Collections.sort(this.f2737b, new CenterComparator(f3 / this.f2737b.size()));
                List<d> list = this.f2737b;
                list.subList(3, list.size()).clear();
            }
            return new d[]{this.f2737b.get(0), this.f2737b.get(1), this.f2737b.get(2)};
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static float a(int[] iArr, int i2) {
        return ((i2 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public final void a(int[] iArr) {
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = 0;
        }
    }

    public final boolean a(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[] b2 = b();
        int i7 = 0;
        while (i2 >= i7 && i3 >= i7 && this.f2736a.b(i3 - i7, i2 - i7)) {
            b2[2] = b2[2] + 1;
            i7++;
        }
        if (b2[2] == 0) {
            return false;
        }
        while (i2 >= i7 && i3 >= i7 && !this.f2736a.b(i3 - i7, i2 - i7)) {
            b2[1] = b2[1] + 1;
            i7++;
        }
        if (b2[1] == 0) {
            return false;
        }
        while (i2 >= i7 && i3 >= i7 && this.f2736a.b(i3 - i7, i2 - i7)) {
            b2[0] = b2[0] + 1;
            i7++;
        }
        if (b2[0] == 0) {
            return false;
        }
        int d2 = this.f2736a.d();
        int f2 = this.f2736a.f();
        int i8 = 1;
        while (true) {
            int i9 = i2 + i8;
            if (i9 >= d2 || (i6 = i3 + i8) >= f2 || !this.f2736a.b(i6, i9)) {
                break;
            }
            b2[2] = b2[2] + 1;
            i8++;
        }
        while (true) {
            int i10 = i2 + i8;
            if (i10 >= d2 || (i5 = i3 + i8) >= f2 || this.f2736a.b(i5, i10)) {
                break;
            }
            b2[3] = b2[3] + 1;
            i8++;
        }
        if (b2[3] == 0) {
            return false;
        }
        while (true) {
            int i11 = i2 + i8;
            if (i11 >= d2 || (i4 = i3 + i8) >= f2 || !this.f2736a.b(i4, i11)) {
                break;
            }
            b2[4] = b2[4] + 1;
            i8++;
        }
        if (b2[4] == 0) {
            return false;
        }
        return d(b2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.b(r3, r12) == false) goto L_0x0053;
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
        if (r0.b(r11, r12) == false) goto L_0x0069;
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
        if (r0.b(r11, r12) != false) goto L_0x0081;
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
        if (r0.b(r11, r12) == false) goto L_0x009d;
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
        if (c(r2) == false) goto L_0x00c5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c4, code lost:
        return a(r2, r11);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float a(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.a(int, int, int, int):float");
    }

    public final boolean a(int[] iArr, int i2, int i3) {
        boolean z = false;
        int i4 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a2 = (int) a(iArr, i3);
        float b2 = b(i2, a2, iArr[2], i4);
        if (!Float.isNaN(b2)) {
            int i5 = (int) b2;
            float a3 = a(a2, i5, iArr[2], i4);
            if (!Float.isNaN(a3) && a(i5, (int) a3)) {
                float f2 = i4 / 7.0f;
                int i6 = 0;
                while (true) {
                    if (i6 >= this.f2737b.size()) {
                        break;
                    }
                    d dVar = this.f2737b.get(i6);
                    if (dVar.a(f2, b2, a3)) {
                        this.f2737b.set(i6, dVar.b(b2, a3, f2));
                        z = true;
                        break;
                    }
                    i6++;
                }
                if (!z) {
                    d dVar2 = new d(a3, b2, f2);
                    this.f2737b.add(dVar2);
                    l lVar = this.f2740e;
                    if (lVar != null) {
                        lVar.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int a() {
        if (this.f2737b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f2737b) {
            if (dVar2.c() >= 2) {
                if (dVar == null) {
                    dVar = dVar2;
                } else {
                    this.f2738c = true;
                    return ((int) (Math.abs(dVar.a() - dVar2.a()) - Math.abs(dVar.b() - dVar2.b()))) / 2;
                }
            }
        }
        return 0;
    }
}
