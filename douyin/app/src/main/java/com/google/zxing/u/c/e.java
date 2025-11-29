package com.google.zxing.u.c;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.l;
import com.google.zxing.m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* compiled from: FinderPatternFinder.java */
/* loaded from: classes2.dex */
public class e {
    private static final int f = 2;
    protected static final int g = 3;
    protected static final int h = 97;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.b f7712a;

    /* renamed from: b  reason: collision with root package name */
    private final List<d> f7713b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7714c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f7715d;
    private final m e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FinderPatternFinder.java */
    /* loaded from: classes2.dex */
    public static final class b implements Serializable, Comparator<d> {
        private final float average;

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            int compare = Integer.compare(dVar2.c(), dVar.c());
            return compare == 0 ? Float.compare(Math.abs(dVar.d() - this.average), Math.abs(dVar2.d() - this.average)) : compare;
        }

        private b(float f) {
            this.average = f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FinderPatternFinder.java */
    /* loaded from: classes2.dex */
    public static final class c implements Serializable, Comparator<d> {
        private final float average;

        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.d() - this.average), Math.abs(dVar.d() - this.average));
        }

        private c(float f) {
            this.average = f;
        }
    }

    public e(com.google.zxing.common.b bVar) {
        this(bVar, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean c(int[] iArr) {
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
        float f2 = i / 7.0f;
        float f3 = f2 / 2.0f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    protected static boolean d(int[] iArr) {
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
        float f2 = i / 7.0f;
        float f3 = f2 / 1.333f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    private boolean e() {
        int size = this.f7713b.size();
        float f2 = 0.0f;
        int i = 0;
        float f3 = 0.0f;
        for (d dVar : this.f7713b) {
            if (dVar.c() >= 2) {
                i++;
                f3 += dVar.d();
            }
        }
        if (i < 3) {
            return false;
        }
        float f4 = f3 / size;
        for (d dVar2 : this.f7713b) {
            f2 += Math.abs(dVar2.d() - f4);
        }
        return f2 <= f3 * 0.05f;
    }

    private d[] f() throws NotFoundException {
        float f2;
        int size = this.f7713b.size();
        if (size >= 3) {
            float f3 = 0.0f;
            if (size > 3) {
                float f4 = 0.0f;
                float f5 = 0.0f;
                for (d dVar : this.f7713b) {
                    float d2 = dVar.d();
                    f4 += d2;
                    f5 += d2 * d2;
                }
                float f6 = f4 / size;
                float sqrt = (float) Math.sqrt((f5 / f2) - (f6 * f6));
                Collections.sort(this.f7713b, new c(f6));
                float max = Math.max(0.2f * f6, sqrt);
                int i = 0;
                while (i < this.f7713b.size() && this.f7713b.size() > 3) {
                    if (Math.abs(this.f7713b.get(i).d() - f6) > max) {
                        this.f7713b.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (this.f7713b.size() > 3) {
                for (d dVar2 : this.f7713b) {
                    f3 += dVar2.d();
                }
                Collections.sort(this.f7713b, new b(f3 / this.f7713b.size()));
                List<d> list = this.f7713b;
                list.subList(3, list.size()).clear();
            }
            return new d[]{this.f7713b.get(0), this.f7713b.get(1), this.f7713b.get(2)};
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final com.google.zxing.common.b a() {
        return this.f7712a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final List<d> b() {
        return this.f7713b;
    }

    public e(com.google.zxing.common.b bVar, m mVar) {
        this.f7712a = bVar;
        this.f7713b = new ArrayList();
        this.f7715d = new int[5];
        this.e = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final f a(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int f2 = this.f7712a.f();
        int i = this.f7712a.i();
        int i2 = (f2 * 3) / 388;
        if (i2 < 3 || z) {
            i2 = 3;
        }
        int[] iArr = new int[5];
        int i3 = i2 - 1;
        int i4 = i2;
        boolean z2 = false;
        while (i3 < f2 && !z2) {
            a(iArr);
            boolean z3 = z2;
            int i5 = 0;
            int i6 = 0;
            while (i5 < i) {
                if (this.f7712a.b(i5, i3)) {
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
                        if (this.f7714c) {
                            z3 = e();
                        } else {
                            int c2 = c();
                            if (c2 > iArr[2]) {
                                i3 += (c2 - iArr[2]) - 2;
                                i5 = i - 1;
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
            if (!c(iArr) || !a(iArr, i3, i)) {
                i4 = i4;
            } else {
                int i7 = iArr[0];
                if (this.f7714c) {
                    i4 = i7;
                    z2 = e();
                    i3 += i4;
                } else {
                    i4 = i7;
                }
            }
            z2 = z3;
            i3 += i4;
        }
        d[] f3 = f();
        l.a(f3);
        return new f(f3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
    private float b(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.u.c.e.b(int, int, int, int):float");
    }

    private int c() {
        if (this.f7713b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f7713b) {
            if (dVar2.c() >= 2) {
                if (dVar == null) {
                    dVar = dVar2;
                } else {
                    this.f7714c = true;
                    return ((int) (Math.abs(dVar.a() - dVar2.a()) - Math.abs(dVar.b() - dVar2.b()))) / 2;
                }
            }
        }
        return 0;
    }

    private int[] d() {
        a(this.f7715d);
        return this.f7715d;
    }

    private static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    private boolean a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] d2 = d();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f7712a.b(i2 - i6, i - i6)) {
            d2[2] = d2[2] + 1;
            i6++;
        }
        if (d2[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f7712a.b(i2 - i6, i - i6)) {
            d2[1] = d2[1] + 1;
            i6++;
        }
        if (d2[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f7712a.b(i2 - i6, i - i6)) {
            d2[0] = d2[0] + 1;
            i6++;
        }
        if (d2[0] == 0) {
            return false;
        }
        int f2 = this.f7712a.f();
        int i7 = this.f7712a.i();
        int i8 = 1;
        while (true) {
            int i9 = i + i8;
            if (i9 >= f2 || (i5 = i2 + i8) >= i7 || !this.f7712a.b(i5, i9)) {
                break;
            }
            d2[2] = d2[2] + 1;
            i8++;
        }
        while (true) {
            int i10 = i + i8;
            if (i10 >= f2 || (i4 = i2 + i8) >= i7 || this.f7712a.b(i4, i10)) {
                break;
            }
            d2[3] = d2[3] + 1;
            i8++;
        }
        if (d2[3] == 0) {
            return false;
        }
        while (true) {
            int i11 = i + i8;
            if (i11 >= f2 || (i3 = i2 + i8) >= i7 || !this.f7712a.b(i3, i11)) {
                break;
            }
            d2[4] = d2[4] + 1;
            i8++;
        }
        if (d2[4] == 0) {
            return false;
        }
        return d(d2);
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
    private float a(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.u.c.e.a(int, int, int, int):float");
    }

    @Deprecated
    protected final boolean a(int[] iArr, int i, int i2, boolean z) {
        return a(iArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean a(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a2 = (int) a(iArr, i2);
        float b2 = b(i, a2, iArr[2], i3);
        if (!Float.isNaN(b2)) {
            int i4 = (int) b2;
            float a3 = a(a2, i4, iArr[2], i3);
            if (!Float.isNaN(a3) && a(i4, (int) a3)) {
                float f2 = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f7713b.size()) {
                        break;
                    }
                    d dVar = this.f7713b.get(i5);
                    if (dVar.a(f2, b2, a3)) {
                        this.f7713b.set(i5, dVar.b(b2, a3, f2));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    d dVar2 = new d(a3, b2, f2);
                    this.f7713b.add(dVar2);
                    m mVar = this.e;
                    if (mVar != null) {
                        mVar.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }
}
