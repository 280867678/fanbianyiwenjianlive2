package p063c.p120j.p197d.p217z.p219d;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p063c.p120j.p197d.AbstractC2972r;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.z.d.e */
/* loaded from: classes.dex */
public class C3113e {

    /* renamed from: a */
    private final C2982b f12852a;

    /* renamed from: c */
    private boolean f12854c;

    /* renamed from: e */
    private final AbstractC2972r f12856e;

    /* renamed from: b */
    private final List<C3112d> f12853b = new ArrayList();

    /* renamed from: d */
    private final int[] f12855d = new int[5];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.d.z.d.e$b */
    /* loaded from: classes.dex */
    public static final class C3115b implements Serializable, Comparator<C3112d> {

        /* renamed from: a */
        private final float f12857a;

        private C3115b(float f) {
            this.f12857a = f;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3112d c3112d, C3112d c3112d2) {
            int compare = Integer.compare(c3112d2.m16158h(), c3112d.m16158h());
            return compare == 0 ? Float.compare(Math.abs(c3112d.m16157i() - this.f12857a), Math.abs(c3112d2.m16157i() - this.f12857a)) : compare;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.d.z.d.e$c */
    /* loaded from: classes.dex */
    public static final class C3116c implements Serializable, Comparator<C3112d> {

        /* renamed from: a */
        private final float f12858a;

        private C3116c(float f) {
            this.f12858a = f;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3112d c3112d, C3112d c3112d2) {
            return Float.compare(Math.abs(c3112d2.m16157i() - this.f12858a), Math.abs(c3112d.m16157i() - this.f12858a));
        }
    }

    public C3113e(C2982b c2982b, AbstractC2972r abstractC2972r) {
        this.f12852a = c2982b;
        this.f12856e = abstractC2972r;
    }

    /* renamed from: a */
    private static float m16156a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: c */
    private boolean m16154c(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] m16147j = m16147j();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f12852a.m16682d(i2 - i6, i - i6)) {
            m16147j[2] = m16147j[2] + 1;
            i6++;
        }
        if (m16147j[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f12852a.m16682d(i2 - i6, i - i6)) {
            m16147j[1] = m16147j[1] + 1;
            i6++;
        }
        if (m16147j[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f12852a.m16682d(i2 - i6, i - i6)) {
            m16147j[0] = m16147j[0] + 1;
            i6++;
        }
        if (m16147j[0] == 0) {
            return false;
        }
        int m16679g = this.f12852a.m16679g();
        int m16676j = this.f12852a.m16676j();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= m16679g || (i5 = i2 + i7) >= m16676j || !this.f12852a.m16682d(i5, i8)) {
                break;
            }
            m16147j[2] = m16147j[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= m16679g || (i4 = i2 + i7) >= m16676j || this.f12852a.m16682d(i4, i9)) {
                break;
            }
            m16147j[3] = m16147j[3] + 1;
            i7++;
        }
        if (m16147j[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= m16679g || (i3 = i2 + i7) >= m16676j || !this.f12852a.m16682d(i3, i10)) {
                break;
            }
            m16147j[4] = m16147j[4] + 1;
            i7++;
        }
        if (m16147j[4] != 0) {
            return m16148i(m16147j);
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
        if (r0.m16682d(r3, r12) == false) goto L75;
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
        if (r0.m16682d(r11, r12) == false) goto L38;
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
        if (r0.m16682d(r11, r12) != false) goto L72;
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
        if (r0.m16682d(r11, r12) == false) goto L70;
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
        if (m16149h(r2) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c4, code lost:
        return m16156a(r2, r11);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m16153d(int i, int i2, int i3, int i4) {
        C2982b c2982b = this.f12852a;
        int m16676j = c2982b.m16676j();
        int[] m16147j = m16147j();
        int i5 = i;
        while (i5 >= 0 && c2982b.m16682d(i5, i2)) {
            m16147j[2] = m16147j[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !c2982b.m16682d(i5, i2) && m16147j[1] <= i3) {
            m16147j[1] = m16147j[1] + 1;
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
        if (r0.m16682d(r12, r3) == false) goto L75;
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
        if (r0.m16682d(r12, r11) == false) goto L38;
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
        if (r0.m16682d(r12, r11) != false) goto L72;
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
        if (r0.m16682d(r12, r11) == false) goto L70;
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
        if (m16149h(r2) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c6, code lost:
        return m16156a(r2, r11);
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m16152e(int i, int i2, int i3, int i4) {
        C2982b c2982b = this.f12852a;
        int m16679g = c2982b.m16679g();
        int[] m16147j = m16147j();
        int i5 = i;
        while (i5 >= 0 && c2982b.m16682d(i2, i5)) {
            m16147j[2] = m16147j[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !c2982b.m16682d(i2, i5) && m16147j[1] <= i3) {
            m16147j[1] = m16147j[1] + 1;
            i5--;
        }
        return Float.NaN;
    }

    /* renamed from: g */
    private int m16150g() {
        if (this.f12853b.size() <= 1) {
            return 0;
        }
        C3112d c3112d = null;
        for (C3112d c3112d2 : this.f12853b) {
            if (c3112d2.m16158h() >= 2) {
                if (c3112d != null) {
                    this.f12854c = true;
                    return ((int) (Math.abs(c3112d.m16742c() - c3112d2.m16742c()) - Math.abs(c3112d.m16741d() - c3112d2.m16741d()))) / 2;
                }
                c3112d = c3112d2;
            }
        }
        return 0;
    }

    /* renamed from: h */
    protected static boolean m16149h(int[] iArr) {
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
    protected static boolean m16148i(int[] iArr) {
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
    private int[] m16147j() {
        m16155b(this.f12855d);
        return this.f12855d;
    }

    /* renamed from: l */
    private boolean m16145l() {
        int size = this.f12853b.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (C3112d c3112d : this.f12853b) {
            if (c3112d.m16158h() >= 2) {
                i++;
                f2 += c3112d.m16157i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / size;
        for (C3112d c3112d2 : this.f12853b) {
            f += Math.abs(c3112d2.m16157i() - f3);
        }
        return f <= f2 * 0.05f;
    }

    /* renamed from: m */
    private C3112d[] m16144m() {
        float f;
        int size = this.f12853b.size();
        if (size >= 3) {
            float f2 = 0.0f;
            if (size > 3) {
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (C3112d c3112d : this.f12853b) {
                    float m16157i = c3112d.m16157i();
                    f3 += m16157i;
                    f4 += m16157i * m16157i;
                }
                float f5 = f3 / size;
                float sqrt = (float) Math.sqrt((f4 / f) - (f5 * f5));
                Collections.sort(this.f12853b, new C3116c(f5));
                float max = Math.max(0.2f * f5, sqrt);
                int i = 0;
                while (i < this.f12853b.size() && this.f12853b.size() > 3) {
                    if (Math.abs(this.f12853b.get(i).m16157i() - f5) > max) {
                        this.f12853b.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (this.f12853b.size() > 3) {
                for (C3112d c3112d2 : this.f12853b) {
                    f2 += c3112d2.m16157i();
                }
                Collections.sort(this.f12853b, new C3115b(f2 / this.f12853b.size()));
                List<C3112d> list = this.f12853b;
                list.subList(3, list.size()).clear();
            }
            return new C3112d[]{this.f12853b.get(0), this.f12853b.get(1), this.f12853b.get(2)};
        }
        throw C2964j.m16756a();
    }

    /* renamed from: b */
    protected final void m16155b(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final C3117f m16151f(Map<EnumC2959e, ?> map) {
        boolean z = map != null && map.containsKey(EnumC2959e.TRY_HARDER);
        int m16679g = this.f12852a.m16679g();
        int m16676j = this.f12852a.m16676j();
        int i = (m16679g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean z2 = false;
        while (i2 < m16679g && !z2) {
            m16155b(iArr);
            int i3 = 0;
            int i4 = 0;
            while (i3 < m16676j) {
                if (this.f12852a.m16682d(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (!m16149h(iArr) || !m16146k(iArr, i2, i3)) {
                    m16143n(iArr);
                    i4 = 3;
                } else {
                    if (this.f12854c) {
                        z2 = m16145l();
                    } else {
                        int m16150g = m16150g();
                        if (m16150g > iArr[2]) {
                            i2 += (m16150g - iArr[2]) - 2;
                            i3 = m16676j - 1;
                        }
                    }
                    m16155b(iArr);
                    i = 2;
                    i4 = 0;
                }
                i3++;
            }
            if (m16149h(iArr) && m16146k(iArr, i2, m16676j)) {
                i = iArr[0];
                if (this.f12854c) {
                    z2 = m16145l();
                }
            }
            i2 += i;
        }
        C3112d[] m16144m = m16144m();
        C2971q.m16740e(m16144m);
        return new C3117f(m16144m);
    }

    /* renamed from: k */
    protected final boolean m16146k(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int m16156a = (int) m16156a(iArr, i2);
        float m16152e = m16152e(i, m16156a, iArr[2], i3);
        if (!Float.isNaN(m16152e)) {
            int i4 = (int) m16152e;
            float m16153d = m16153d(m16156a, i4, iArr[2], i3);
            if (!Float.isNaN(m16153d) && m16154c(i4, (int) m16153d)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f12853b.size()) {
                        break;
                    }
                    C3112d c3112d = this.f12853b.get(i5);
                    if (c3112d.m16160f(f, m16152e, m16153d)) {
                        this.f12853b.set(i5, c3112d.m16159g(m16152e, m16153d, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    C3112d c3112d2 = new C3112d(m16153d, m16152e, f);
                    this.f12853b.add(c3112d2);
                    AbstractC2972r abstractC2972r = this.f12856e;
                    if (abstractC2972r != null) {
                        abstractC2972r.m16739a(c3112d2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    protected final void m16143n(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
