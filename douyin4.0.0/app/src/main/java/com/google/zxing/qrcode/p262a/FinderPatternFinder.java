package com.google.zxing.qrcode.p262a;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.qrcode.a.e */
/* loaded from: classes2.dex */
public class FinderPatternFinder {

    /* renamed from: a */
    protected static final int f26460a = 3;

    /* renamed from: b */
    protected static final int f26461b = 97;

    /* renamed from: c */
    private static final int f26462c = 2;

    /* renamed from: d */
    private final BitMatrix f26463d;

    /* renamed from: e */
    private final List<C4656d> f26464e;

    /* renamed from: f */
    private boolean f26465f;

    /* renamed from: g */
    private final int[] f26466g;

    /* renamed from: h */
    private final ResultPointCallback f26467h;

    public FinderPatternFinder(BitMatrix bVar) {
        this(bVar, null);
    }

    public FinderPatternFinder(BitMatrix bVar, ResultPointCallback mVar) {
        this.f26463d = bVar;
        this.f26464e = new ArrayList();
        this.f26466g = new int[5];
        this.f26467h = mVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final BitMatrix m15013a() {
        return this.f26463d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final List<C4656d> m15006b() {
        return this.f26464e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final FinderPatternInfo m15004b(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int g = this.f26463d.m15671g();
        int f = this.f26463d.m15672f();
        int i = (g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        int i3 = i;
        boolean z2 = false;
        while (i2 < g && !z2) {
            m15001c(iArr);
            boolean z3 = z2;
            int i4 = 0;
            int i5 = 0;
            while (i4 < f) {
                if (this.f26463d.m15689a(i4, i2)) {
                    if ((i5 & 1) == 1) {
                        i5++;
                    }
                    iArr[i5] = iArr[i5] + 1;
                } else if ((i5 & 1) != 0) {
                    iArr[i5] = iArr[i5] + 1;
                } else if (i5 != 4) {
                    i5++;
                    iArr[i5] = iArr[i5] + 1;
                } else if (!m15010a(iArr)) {
                    m14999d(iArr);
                    i5 = 3;
                } else if (m15008a(iArr, i2, i4)) {
                    if (this.f26465f) {
                        z3 = m14998e();
                    } else {
                        int d = m15000d();
                        if (d > iArr[2]) {
                            i2 += (d - iArr[2]) - 2;
                            i4 = f - 1;
                        }
                    }
                    m15001c(iArr);
                    i5 = 0;
                    i3 = 2;
                } else {
                    m14999d(iArr);
                    i5 = 3;
                }
                i4++;
            }
            if (!m15010a(iArr) || !m15008a(iArr, i2, f)) {
                i3 = i3;
                z2 = z3;
            } else {
                int i6 = iArr[0];
                if (this.f26465f) {
                    i3 = i6;
                    z2 = m14998e();
                } else {
                    i3 = i6;
                    z2 = z3;
                }
            }
            i2 += i3;
        }
        C4656d[] f2 = m14997f();
        ResultPoint.m15250a(f2);
        return new FinderPatternInfo(f2);
    }

    /* renamed from: a */
    private static float m15009a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static boolean m15010a(int[] iArr) {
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
    protected static boolean m15003b(int[] iArr) {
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
    private int[] m15002c() {
        m15001c(this.f26466g);
        return this.f26466g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m15001c(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final void m14999d(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* renamed from: a */
    private boolean m15012a(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] c = m15002c();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f26463d.m15689a(i2 - i6, i - i6)) {
            c[2] = c[2] + 1;
            i6++;
        }
        if (c[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f26463d.m15689a(i2 - i6, i - i6)) {
            c[1] = c[1] + 1;
            i6++;
        }
        if (c[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f26463d.m15689a(i2 - i6, i - i6)) {
            c[0] = c[0] + 1;
            i6++;
        }
        if (c[0] == 0) {
            return false;
        }
        int g = this.f26463d.m15671g();
        int f = this.f26463d.m15672f();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= g || (i5 = i2 + i7) >= f || !this.f26463d.m15689a(i5, i8)) {
                break;
            }
            c[2] = c[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= g || (i4 = i2 + i7) >= f || this.f26463d.m15689a(i4, i9)) {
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
            if (i10 >= g || (i3 = i2 + i7) >= f || !this.f26463d.m15689a(i3, i10)) {
                break;
            }
            c[4] = c[4] + 1;
            i7++;
        }
        if (c[4] == 0) {
            return false;
        }
        return m15003b(c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.m15689a(r12, r3) == false) goto L_0x0053;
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
        if (r0.m15689a(r12, r11) == false) goto L_0x0069;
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
        if (r0.m15689a(r12, r11) != false) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r2[3] >= r13) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
        if (r11 == r1) goto L_0x00c8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
        if (r2[3] < r13) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        if (r11 >= r1) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        if (r0.m15689a(r12, r11) == false) goto L_0x009d;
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
        if (m15010a(r2) == false) goto L_0x00c7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
        return m15009a(r2, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c7, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c8, code lost:
        return Float.NaN;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float m15011a(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.p262a.FinderPatternFinder.m15011a(int, int, int, int):float");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2[1] <= r13) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        if (r3 < 0) goto L_0x0053;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r0.m15689a(r3, r12) == false) goto L_0x0053;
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
        if (r0.m15689a(r11, r12) == false) goto L_0x0069;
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
        if (r0.m15689a(r11, r12) != false) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r2[3] >= r13) goto L_0x0081;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0081, code lost:
        if (r11 == r1) goto L_0x00c6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
        if (r2[3] < r13) goto L_0x0088;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
        if (r11 >= r1) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008f, code lost:
        if (r0.m15689a(r11, r12) == false) goto L_0x009d;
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
        if (m15010a(r2) == false) goto L_0x00c5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c4, code lost:
        return m15009a(r2, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c5, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
        return Float.NaN;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private float m15005b(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.p262a.FinderPatternFinder.m15005b(int, int, int, int):float");
    }

    @Deprecated
    /* renamed from: a */
    protected final boolean m15007a(int[] iArr, int i, int i2, boolean z) {
        return m15008a(iArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final boolean m15008a(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a = (int) m15009a(iArr, i2);
        float a2 = m15011a(i, a, iArr[2], i3);
        if (!Float.isNaN(a2)) {
            int i4 = (int) a2;
            float b = m15005b(a, i4, iArr[2], i3);
            if (!Float.isNaN(b) && m15012a(i4, (int) b)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f26464e.size()) {
                        break;
                    }
                    C4656d dVar = this.f26464e.get(i5);
                    if (dVar.m15017a(f, a2, b)) {
                        this.f26464e.set(i5, dVar.m15016b(a2, b, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    C4656d dVar2 = new C4656d(b, a2, f);
                    this.f26464e.add(dVar2);
                    ResultPointCallback mVar = this.f26467h;
                    if (mVar != null) {
                        mVar.m15248a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private int m15000d() {
        if (this.f26464e.size() <= 1) {
            return 0;
        }
        C4656d dVar = null;
        for (C4656d dVar2 : this.f26464e) {
            if (dVar2.m15014d() >= 2) {
                if (dVar == null) {
                    dVar = dVar2;
                } else {
                    this.f26465f = true;
                    return ((int) (Math.abs(dVar.m15253a() - dVar2.m15253a()) - Math.abs(dVar.m15249b() - dVar2.m15249b()))) / 2;
                }
            }
        }
        return 0;
    }

    /* renamed from: e */
    private boolean m14998e() {
        int size = this.f26464e.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (C4656d dVar : this.f26464e) {
            if (dVar.m15014d() >= 2) {
                i++;
                f2 += dVar.m15015c();
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / size;
        for (C4656d dVar2 : this.f26464e) {
            f += Math.abs(dVar2.m15015c() - f3);
        }
        return f <= f2 * 0.05f;
    }

    /* renamed from: f */
    private C4656d[] m14997f() throws NotFoundException {
        float f;
        int size = this.f26464e.size();
        if (size >= 3) {
            float f2 = 0.0f;
            if (size > 3) {
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (C4656d dVar : this.f26464e) {
                    float c = dVar.m15015c();
                    f3 += c;
                    f4 += c * c;
                }
                float f5 = f3 / size;
                float sqrt = (float) Math.sqrt((f4 / f) - (f5 * f5));
                Collections.sort(this.f26464e, new C4659b(f5));
                float max = Math.max(0.2f * f5, sqrt);
                int i = 0;
                while (i < this.f26464e.size() && this.f26464e.size() > 3) {
                    if (Math.abs(this.f26464e.get(i).m15015c() - f5) > max) {
                        this.f26464e.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (this.f26464e.size() > 3) {
                for (C4656d dVar2 : this.f26464e) {
                    f2 += dVar2.m15015c();
                }
                Collections.sort(this.f26464e, new C4658a(f2 / this.f26464e.size()));
                List<C4656d> list = this.f26464e;
                list.subList(3, list.size()).clear();
            }
            return new C4656d[]{this.f26464e.get(0), this.f26464e.get(1), this.f26464e.get(2)};
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FinderPatternFinder.java */
    /* renamed from: com.google.zxing.qrcode.a.e$b */
    /* loaded from: classes2.dex */
    public static final class C4659b implements Serializable, Comparator<C4656d> {
        private final float average;

        private C4659b(float f) {
            this.average = f;
        }

        /* renamed from: a */
        public int compare(C4656d dVar, C4656d dVar2) {
            return Float.compare(Math.abs(dVar2.m15015c() - this.average), Math.abs(dVar.m15015c() - this.average));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FinderPatternFinder.java */
    /* renamed from: com.google.zxing.qrcode.a.e$a */
    /* loaded from: classes2.dex */
    public static final class C4658a implements Serializable, Comparator<C4656d> {
        private final float average;

        private C4658a(float f) {
            this.average = f;
        }

        /* renamed from: a */
        public int compare(C4656d dVar, C4656d dVar2) {
            int compare = Integer.compare(dVar2.m15014d(), dVar.m15014d());
            return compare == 0 ? Float.compare(Math.abs(dVar.m15015c() - this.average), Math.abs(dVar2.m15015c() - this.average)) : compare;
        }
    }
}
