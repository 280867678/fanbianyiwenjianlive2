package com.google.zxing.qrcode.detector;

import com.google.zxing.AbstractC7109m;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class FinderPatternFinder {

    /* renamed from: a */
    protected static final int f23829a = 3;

    /* renamed from: b */
    protected static final int f23830b = 97;

    /* renamed from: c */
    private static final int f23831c = 2;

    /* renamed from: d */
    private static final EstimatedModuleComparator f23832d = new EstimatedModuleComparator();

    /* renamed from: e */
    private final C7061b f23833e;

    /* renamed from: f */
    private final List<C7229d> f23834f;

    /* renamed from: g */
    private boolean f23835g;

    /* renamed from: h */
    private final int[] f23836h;

    /* renamed from: i */
    private final AbstractC7109m f23837i;

    public FinderPatternFinder(C7061b bVar) {
        this(bVar, null);
    }

    public FinderPatternFinder(C7061b bVar, AbstractC7109m mVar) {
        this.f23833e = bVar;
        this.f23834f = new ArrayList();
        this.f23836h = new int[5];
        this.f23837i = mVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final C7061b m46022a() {
        return this.f23833e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final List<C7229d> m46014b() {
        return this.f23834f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final C7230e m46012b(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int g = this.f23833e.m46775g();
        int f = this.f23833e.m46776f();
        int i = (g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        int i3 = i;
        boolean z2 = false;
        while (i2 < g && !z2) {
            m46009c(iArr);
            boolean z3 = z2;
            int i4 = i3;
            int i5 = 0;
            int i6 = 0;
            while (i5 < f) {
                if (this.f23833e.m46793a(i5, i2)) {
                    if ((i6 & 1) == 1) {
                        i6++;
                    }
                    iArr[i6] = iArr[i6] + 1;
                } else if ((i6 & 1) != 0) {
                    iArr[i6] = iArr[i6] + 1;
                } else if (i6 == 4) {
                    if (!m46018a(iArr)) {
                        m46007d(iArr);
                    } else if (m46016a(iArr, i2, i5)) {
                        if (this.f23835g) {
                            z3 = m46006e();
                        } else {
                            int d = m46008d();
                            if (d > iArr[2]) {
                                i2 += (d - iArr[2]) - 2;
                                i5 = f - 1;
                            }
                        }
                        m46009c(iArr);
                        i6 = 0;
                        i4 = 2;
                    } else {
                        m46007d(iArr);
                    }
                    i6 = 3;
                } else {
                    i6++;
                    iArr[i6] = iArr[i6] + 1;
                }
                i5++;
            }
            if (!m46018a(iArr) || !m46016a(iArr, i2, f)) {
                i3 = i4;
            } else {
                int i7 = iArr[0];
                if (this.f23835g) {
                    i3 = i7;
                    z2 = m46006e();
                    i2 += i3;
                } else {
                    i3 = i7;
                }
            }
            z2 = z3;
            i2 += i3;
        }
        C7229d[] f2 = m46005f();
        C7108l.m46542a(f2);
        return new C7230e(f2);
    }

    /* renamed from: a */
    private static float m46017a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m46018a(int[] iArr) {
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

    /* renamed from: b */
    protected static boolean m46011b(int[] iArr) {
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

    /* renamed from: c */
    private int[] m46010c() {
        m46009c(this.f23836h);
        return this.f23836h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m46009c(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final void m46007d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* renamed from: a */
    private boolean m46021a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] c = m46010c();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f23833e.m46793a(i2 - i6, i - i6)) {
            c[2] = c[2] + 1;
            i6++;
        }
        if (c[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f23833e.m46793a(i2 - i6, i - i6)) {
            c[1] = c[1] + 1;
            i6++;
        }
        if (c[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f23833e.m46793a(i2 - i6, i - i6)) {
            c[0] = c[0] + 1;
            i6++;
        }
        if (c[0] == 0) {
            return false;
        }
        int g = this.f23833e.m46775g();
        int f = this.f23833e.m46776f();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= g || (i5 = i2 + i7) >= f || !this.f23833e.m46793a(i5, i8)) {
                break;
            }
            c[2] = c[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= g || (i4 = i2 + i7) >= f || this.f23833e.m46793a(i4, i9)) {
                break;
            }
            c[3] = c[3] + 1;
            i7++;
        }
        if (c[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= g || (i3 = i2 + i7) >= f || !this.f23833e.m46793a(i3, i10)) {
                break;
            }
            c[4] = c[4] + 1;
            i7++;
        }
        if (c[4] == 0) {
            return false;
        }
        return m46011b(c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.m46793a(r12, r3) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (r2[0] > r13) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
        r2[0] = r2[0] + 1;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        if (r2[0] <= r13) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
        if (r11 >= r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
        if (r0.m46793a(r12, r11) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
        r2[2] = r2[2] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
        if (r11 != r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        if (r11 >= r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        if (r0.m46793a(r12, r11) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r2[3] >= r13) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
        if (r11 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
        if (r2[3] < r13) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        if (r11 >= r1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        if (r0.m46793a(r12, r11) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
        if (r2[4] >= r13) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
        r2[4] = r2[4] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
        if (r2[4] < r13) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b9, code lost:
        if ((java.lang.Math.abs(((((r2[0] + r2[1]) + r2[2]) + r2[3]) + r2[4]) - r14) * 5) < (r14 * 2)) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bb, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c0, code lost:
        if (m46018a(r2) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
        return m46017a(r2, r11);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float m46020a(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.m46020a(int, int, int, int):float");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.m46793a(r3, r12) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (r2[0] > r13) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
        r2[0] = r2[0] + 1;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        if (r2[0] <= r13) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
        if (r11 >= r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
        if (r0.m46793a(r11, r12) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
        r2[2] = r2[2] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
        if (r11 != r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        if (r11 >= r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        if (r0.m46793a(r11, r12) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r2[3] >= r13) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
        if (r11 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
        if (r2[3] < r13) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        if (r11 >= r1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        if (r0.m46793a(r11, r12) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
        if (r2[4] >= r13) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
        r2[4] = r2[4] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
        if (r2[4] < r13) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:
        if ((java.lang.Math.abs(((((r2[0] + r2[1]) + r2[2]) + r2[3]) + r2[4]) - r14) * 5) < r14) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00be, code lost:
        if (m46018a(r2) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c4, code lost:
        return m46017a(r2, r11);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float m46013b(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.detector.FinderPatternFinder.m46013b(int, int, int, int):float");
    }

    @Deprecated
    /* renamed from: a */
    protected final boolean m46015a(int[] iArr, int i, int i2, boolean z) {
        return m46016a(iArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m46016a(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a = (int) m46017a(iArr, i2);
        float a2 = m46020a(i, a, iArr[2], i3);
        if (!Float.isNaN(a2)) {
            int i4 = (int) a2;
            float b = m46013b(a, i4, iArr[2], i3);
            if (!Float.isNaN(b) && m46021a(i4, (int) b)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f23834f.size()) {
                        break;
                    }
                    C7229d dVar = this.f23834f.get(i5);
                    if (dVar.m45984a(f, a2, b)) {
                        this.f23834f.set(i5, dVar.m45983b(a2, b, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    C7229d dVar2 = new C7229d(b, a2, f);
                    this.f23834f.add(dVar2);
                    AbstractC7109m mVar = this.f23837i;
                    if (mVar != null) {
                        mVar.mo22313a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private int m46008d() {
        if (this.f23834f.size() <= 1) {
            return 0;
        }
        C7229d dVar = null;
        for (C7229d dVar2 : this.f23834f) {
            if (dVar2.m45981d() >= 2) {
                if (dVar == null) {
                    dVar = dVar2;
                } else {
                    this.f23835g = true;
                    return ((int) (Math.abs(dVar.m46545a() - dVar2.m46545a()) - Math.abs(dVar.m46541b() - dVar2.m46541b()))) / 2;
                }
            }
        }
        return 0;
    }

    /* renamed from: e */
    private boolean m46006e() {
        int size = this.f23834f.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (C7229d dVar : this.f23834f) {
            if (dVar.m45981d() >= 2) {
                i++;
                f2 += dVar.m45982c();
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / size;
        for (C7229d dVar2 : this.f23834f) {
            f += Math.abs(dVar2.m45982c() - f3);
        }
        return f <= f2 * 0.05f;
    }

    /* renamed from: a */
    private static double m46019a(C7229d dVar, C7229d dVar2) {
        double a = dVar.m46545a() - dVar2.m46545a();
        double b = dVar.m46541b() - dVar2.m46541b();
        Double.isNaN(a);
        Double.isNaN(a);
        Double.isNaN(b);
        Double.isNaN(b);
        return (a * a) + (b * b);
    }

    /* renamed from: f */
    private C7229d[] m46005f() throws NotFoundException {
        if (this.f23834f.size() >= 3) {
            this.f23834f.sort(f23832d);
            double[] dArr = new double[3];
            C7229d[] dVarArr = new C7229d[3];
            double d = Double.MAX_VALUE;
            int i = 0;
            while (i < this.f23834f.size() - 2) {
                C7229d dVar = this.f23834f.get(i);
                float c = dVar.m45982c();
                i++;
                double d2 = d;
                int i2 = i;
                while (i2 < this.f23834f.size() - 1) {
                    C7229d dVar2 = this.f23834f.get(i2);
                    double a = m46019a(dVar, dVar2);
                    i2++;
                    double d3 = d2;
                    for (int i3 = i2; i3 < this.f23834f.size(); i3++) {
                        C7229d dVar3 = this.f23834f.get(i3);
                        if (dVar3.m45982c() <= 1.4f * c) {
                            dArr[0] = a;
                            dArr[1] = m46019a(dVar2, dVar3);
                            dArr[2] = m46019a(dVar, dVar3);
                            Arrays.sort(dArr);
                            double abs = Math.abs(dArr[2] - (dArr[1] * 2.0d)) + Math.abs(dArr[2] - (dArr[0] * 2.0d));
                            if (abs < d3) {
                                dVarArr[0] = dVar;
                                dVarArr[1] = dVar2;
                                dVarArr[2] = dVar3;
                                d3 = abs;
                            }
                        }
                    }
                    d2 = d3;
                }
                d = d2;
            }
            if (d != Double.MAX_VALUE) {
                return dVarArr;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class EstimatedModuleComparator implements Serializable, Comparator<C7229d> {
        private EstimatedModuleComparator() {
        }

        public int compare(C7229d dVar, C7229d dVar2) {
            return Float.compare(dVar.m45982c(), dVar2.m45982c());
        }
    }
}
