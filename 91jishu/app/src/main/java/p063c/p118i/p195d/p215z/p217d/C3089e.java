package p063c.p118i.p195d.p215z.p217d;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2948r;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.z.d.e */
/* loaded from: classes.dex */
public class C3089e {

    /* renamed from: a */
    private final C2958b f12824a;

    /* renamed from: c */
    private boolean f12826c;

    /* renamed from: e */
    private final AbstractC2948r f12828e;

    /* renamed from: b */
    private final List<C3088d> f12825b = new ArrayList();

    /* renamed from: d */
    private final int[] f12827d = new int[5];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.z.d.e$b */
    /* loaded from: classes.dex */
    public static final class C3091b implements Serializable, Comparator<C3088d> {

        /* renamed from: a */
        private final float f12829a;

        private C3091b(float f) {
            this.f12829a = f;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3088d c3088d, C3088d c3088d2) {
            int compare = Integer.compare(c3088d2.m15151h(), c3088d.m15151h());
            return compare == 0 ? Float.compare(Math.abs(c3088d.m15150i() - this.f12829a), Math.abs(c3088d2.m15150i() - this.f12829a)) : compare;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.z.d.e$c */
    /* loaded from: classes.dex */
    public static final class C3092c implements Serializable, Comparator<C3088d> {

        /* renamed from: a */
        private final float f12830a;

        private C3092c(float f) {
            this.f12830a = f;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3088d c3088d, C3088d c3088d2) {
            return Float.compare(Math.abs(c3088d2.m15150i() - this.f12830a), Math.abs(c3088d.m15150i() - this.f12830a));
        }
    }

    public C3089e(C2958b c2958b, AbstractC2948r abstractC2948r) {
        this.f12824a = c2958b;
        this.f12828e = abstractC2948r;
    }

    /* renamed from: a */
    private static float m15149a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: c */
    private boolean m15147c(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] m15140j = m15140j();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f12824a.m15675d(i2 - i6, i - i6)) {
            m15140j[2] = m15140j[2] + 1;
            i6++;
        }
        if (m15140j[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f12824a.m15675d(i2 - i6, i - i6)) {
            m15140j[1] = m15140j[1] + 1;
            i6++;
        }
        if (m15140j[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f12824a.m15675d(i2 - i6, i - i6)) {
            m15140j[0] = m15140j[0] + 1;
            i6++;
        }
        if (m15140j[0] == 0) {
            return false;
        }
        int m15672g = this.f12824a.m15672g();
        int m15669j = this.f12824a.m15669j();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= m15672g || (i5 = i2 + i7) >= m15669j || !this.f12824a.m15675d(i5, i8)) {
                break;
            }
            m15140j[2] = m15140j[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= m15672g || (i4 = i2 + i7) >= m15669j || this.f12824a.m15675d(i4, i9)) {
                break;
            }
            m15140j[3] = m15140j[3] + 1;
            i7++;
        }
        if (m15140j[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= m15672g || (i3 = i2 + i7) >= m15669j || !this.f12824a.m15675d(i3, i10)) {
                break;
            }
            m15140j[4] = m15140j[4] + 1;
            i7++;
        }
        if (m15140j[4] != 0) {
            return m15141i(m15140j);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (r2[1] <= r13) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
        if (r3 < 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
        if (r0.m15675d(r3, r12) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
        if (r2[0] > r13) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        r2[0] = r2[0] + 1;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
        if (r2[0] <= r13) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0058, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        if (r11 >= r1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
        if (r0.m15675d(r11, r12) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
        r2[2] = r2[2] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0069, code lost:
        if (r11 != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006b, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006d, code lost:
        if (r11 >= r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0073, code lost:
        if (r0.m15675d(r11, r12) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0077, code lost:
        if (r2[3] >= r13) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0081, code lost:
        if (r11 == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0085, code lost:
        if (r2[3] < r13) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0089, code lost:
        if (r11 >= r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008f, code lost:
        if (r0.m15675d(r11, r12) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0093, code lost:
        if (r2[4] >= r13) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0095, code lost:
        r2[4] = r2[4] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
        if (r2[4] < r13) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a1, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b7, code lost:
        if ((java.lang.Math.abs(((((r2[0] + r2[1]) + r2[2]) + r2[3]) + r2[4]) - r14) * 5) < r14) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b9, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00be, code lost:
        if (m15142h(r2) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c4, code lost:
        return m15149a(r2, r11);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m15146d(int i, int i2, int i3, int i4) {
        C2958b c2958b = this.f12824a;
        int m15669j = c2958b.m15669j();
        int[] m15140j = m15140j();
        int i5 = i;
        while (i5 >= 0 && c2958b.m15675d(i5, i2)) {
            m15140j[2] = m15140j[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !c2958b.m15675d(i5, i2) && m15140j[1] <= i3) {
            m15140j[1] = m15140j[1] + 1;
            i5--;
        }
        return Float.NaN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (r2[1] <= r13) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
        if (r3 < 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
        if (r0.m15675d(r12, r3) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
        if (r2[0] > r13) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        r2[0] = r2[0] + 1;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
        if (r2[0] <= r13) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0058, code lost:
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
        if (r11 >= r1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
        if (r0.m15675d(r12, r11) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
        r2[2] = r2[2] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0069, code lost:
        if (r11 != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006b, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006d, code lost:
        if (r11 >= r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0073, code lost:
        if (r0.m15675d(r12, r11) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0077, code lost:
        if (r2[3] >= r13) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0079, code lost:
        r2[3] = r2[3] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0081, code lost:
        if (r11 == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0085, code lost:
        if (r2[3] < r13) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0089, code lost:
        if (r11 >= r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008f, code lost:
        if (r0.m15675d(r12, r11) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0093, code lost:
        if (r2[4] >= r13) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0095, code lost:
        r2[4] = r2[4] + 1;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
        if (r2[4] < r13) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a1, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b9, code lost:
        if ((java.lang.Math.abs(((((r2[0] + r2[1]) + r2[2]) + r2[3]) + r2[4]) - r14) * 5) < (r14 * 2)) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bb, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00c0, code lost:
        if (m15142h(r2) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c6, code lost:
        return m15149a(r2, r11);
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m15145e(int i, int i2, int i3, int i4) {
        C2958b c2958b = this.f12824a;
        int m15672g = c2958b.m15672g();
        int[] m15140j = m15140j();
        int i5 = i;
        while (i5 >= 0 && c2958b.m15675d(i2, i5)) {
            m15140j[2] = m15140j[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !c2958b.m15675d(i2, i5) && m15140j[1] <= i3) {
            m15140j[1] = m15140j[1] + 1;
            i5--;
        }
        return Float.NaN;
    }

    /* renamed from: g */
    private int m15143g() {
        if (this.f12825b.size() <= 1) {
            return 0;
        }
        C3088d c3088d = null;
        for (C3088d c3088d2 : this.f12825b) {
            if (c3088d2.m15151h() >= 2) {
                if (c3088d != null) {
                    this.f12826c = true;
                    return ((int) (Math.abs(c3088d.m15735c() - c3088d2.m15735c()) - Math.abs(c3088d.m15734d() - c3088d2.m15734d()))) / 2;
                }
                c3088d = c3088d2;
            }
        }
        return 0;
    }

    /* renamed from: h */
    protected static boolean m15142h(int[] iArr) {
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

    /* renamed from: i */
    protected static boolean m15141i(int[] iArr) {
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

    /* renamed from: j */
    private int[] m15140j() {
        m15148b(this.f12827d);
        return this.f12827d;
    }

    /* renamed from: l */
    private boolean m15138l() {
        int size = this.f12825b.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (C3088d c3088d : this.f12825b) {
            if (c3088d.m15151h() >= 2) {
                i++;
                f2 += c3088d.m15150i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / size;
        for (C3088d c3088d2 : this.f12825b) {
            f += Math.abs(c3088d2.m15150i() - f3);
        }
        return f <= f2 * 0.05f;
    }

    /* renamed from: m */
    private C3088d[] m15137m() {
        float f;
        int size = this.f12825b.size();
        if (size >= 3) {
            float f2 = 0.0f;
            if (size > 3) {
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (C3088d c3088d : this.f12825b) {
                    float m15150i = c3088d.m15150i();
                    f3 += m15150i;
                    f4 += m15150i * m15150i;
                }
                float f5 = f3 / size;
                float sqrt = (float) Math.sqrt((f4 / f) - (f5 * f5));
                Collections.sort(this.f12825b, new C3092c(f5));
                float max = Math.max(0.2f * f5, sqrt);
                int i = 0;
                while (i < this.f12825b.size() && this.f12825b.size() > 3) {
                    if (Math.abs(this.f12825b.get(i).m15150i() - f5) > max) {
                        this.f12825b.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (this.f12825b.size() > 3) {
                for (C3088d c3088d2 : this.f12825b) {
                    f2 += c3088d2.m15150i();
                }
                Collections.sort(this.f12825b, new C3091b(f2 / this.f12825b.size()));
                List<C3088d> list = this.f12825b;
                list.subList(3, list.size()).clear();
            }
            return new C3088d[]{this.f12825b.get(0), this.f12825b.get(1), this.f12825b.get(2)};
        }
        throw C2940j.m15749a();
    }

    /* renamed from: b */
    protected final void m15148b(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final C3093f m15144f(Map<EnumC2935e, ?> map) {
        boolean z = map != null && map.containsKey(EnumC2935e.TRY_HARDER);
        int m15672g = this.f12824a.m15672g();
        int m15669j = this.f12824a.m15669j();
        int i = (m15672g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean z2 = false;
        while (i2 < m15672g && !z2) {
            m15148b(iArr);
            int i3 = 0;
            int i4 = 0;
            while (i3 < m15669j) {
                if (this.f12824a.m15675d(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (!m15142h(iArr) || !m15139k(iArr, i2, i3)) {
                    m15136n(iArr);
                    i4 = 3;
                } else {
                    if (this.f12826c) {
                        z2 = m15138l();
                    } else {
                        int m15143g = m15143g();
                        if (m15143g > iArr[2]) {
                            i2 += (m15143g - iArr[2]) - 2;
                            i3 = m15669j - 1;
                        }
                    }
                    m15148b(iArr);
                    i = 2;
                    i4 = 0;
                }
                i3++;
            }
            if (m15142h(iArr) && m15139k(iArr, i2, m15669j)) {
                i = iArr[0];
                if (this.f12826c) {
                    z2 = m15138l();
                }
            }
            i2 += i;
        }
        C3088d[] m15137m = m15137m();
        C2947q.m15733e(m15137m);
        return new C3093f(m15137m);
    }

    /* renamed from: k */
    protected final boolean m15139k(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int m15149a = (int) m15149a(iArr, i2);
        float m15145e = m15145e(i, m15149a, iArr[2], i3);
        if (!Float.isNaN(m15145e)) {
            int i4 = (int) m15145e;
            float m15146d = m15146d(m15149a, i4, iArr[2], i3);
            if (!Float.isNaN(m15146d) && m15147c(i4, (int) m15146d)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f12825b.size()) {
                        break;
                    }
                    C3088d c3088d = this.f12825b.get(i5);
                    if (c3088d.m15153f(f, m15145e, m15146d)) {
                        this.f12825b.set(i5, c3088d.m15152g(m15145e, m15146d, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    C3088d c3088d2 = new C3088d(m15146d, m15145e, f);
                    this.f12825b.add(c3088d2);
                    AbstractC2948r abstractC2948r = this.f12828e;
                    if (abstractC2948r != null) {
                        abstractC2948r.m15732a(c3088d2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    protected final void m15136n(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
