package p063c.p118i.p195d.p215z.p217d;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.AbstractC2930r;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.z.d.e */
/* loaded from: classes.dex */
public class C3071e {

    /* renamed from: a */
    private final C2940b f12818a;

    /* renamed from: c */
    private boolean f12820c;

    /* renamed from: e */
    private final AbstractC2930r f12822e;

    /* renamed from: b */
    private final List<C3070d> f12819b = new ArrayList();

    /* renamed from: d */
    private final int[] f12821d = new int[5];

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.z.d.e$b */
    /* loaded from: classes.dex */
    public static final class C3073b implements Serializable, Comparator<C3070d> {

        /* renamed from: a */
        private final float f12823a;

        private C3073b(float f) {
            this.f12823a = f;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3070d c3070d, C3070d c3070d2) {
            int compare = Integer.compare(c3070d2.mo10480h(), c3070d.mo10480h());
            return compare == 0 ? Float.compare(Math.abs(c3070d.mo10481i() - this.f12823a), Math.abs(c3070d2.mo10481i() - this.f12823a)) : compare;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.z.d.e$c */
    /* loaded from: classes.dex */
    public static final class C3074c implements Serializable, Comparator<C3070d> {

        /* renamed from: a */
        private final float f12824a;

        private C3074c(float f) {
            this.f12824a = f;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3070d c3070d, C3070d c3070d2) {
            return Float.compare(Math.abs(c3070d2.mo10481i() - this.f12824a), Math.abs(c3070d.mo10481i() - this.f12824a));
        }
    }

    public C3071e(C2940b c2940b, AbstractC2930r abstractC2930r) {
        this.f12818a = c2940b;
        this.f12822e = abstractC2930r;
    }

    /* renamed from: a */
    private static float m14610a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* renamed from: c */
    private boolean m14611c(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] m14617j = m14617j();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.f12818a.mo10189d(i2 - i6, i - i6)) {
            m14617j[2] = m14617j[2] + 1;
            i6++;
        }
        if (m14617j[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.f12818a.mo10189d(i2 - i6, i - i6)) {
            m14617j[1] = m14617j[1] + 1;
            i6++;
        }
        if (m14617j[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.f12818a.mo10189d(i2 - i6, i - i6)) {
            m14617j[0] = m14617j[0] + 1;
            i6++;
        }
        if (m14617j[0] == 0) {
            return false;
        }
        int mo10193g = this.f12818a.mo10193g();
        int mo10197j = this.f12818a.mo10197j();
        int i7 = 1;
        while (true) {
            int i8 = i + i7;
            if (i8 >= mo10193g || (i5 = i2 + i7) >= mo10197j || !this.f12818a.mo10189d(i5, i8)) {
                break;
            }
            m14617j[2] = m14617j[2] + 1;
            i7++;
        }
        while (true) {
            int i9 = i + i7;
            if (i9 >= mo10193g || (i4 = i2 + i7) >= mo10197j || this.f12818a.mo10189d(i4, i9)) {
                break;
            }
            m14617j[3] = m14617j[3] + 1;
            i7++;
        }
        if (m14617j[3] == 0) {
            return false;
        }
        while (true) {
            int i10 = i + i7;
            if (i10 >= mo10193g || (i3 = i2 + i7) >= mo10197j || !this.f12818a.mo10189d(i3, i10)) {
                break;
            }
            m14617j[4] = m14617j[4] + 1;
            i7++;
        }
        if (m14617j[4] != 0) {
            return m14616i(m14617j);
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
        if (r0.mo10189d(r3, r12) == false) goto L75;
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
        if (r0.mo10189d(r11, r12) == false) goto L38;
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
        if (r0.mo10189d(r11, r12) != false) goto L72;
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
        if (r0.mo10189d(r11, r12) == false) goto L70;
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
        if (m14615h(r2) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c4, code lost:
        return m14610a(r2, r11);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m14612d(int i, int i2, int i3, int i4) {
        C2940b c2940b = this.f12818a;
        int mo10197j = c2940b.mo10197j();
        int[] m14617j = m14617j();
        int i5 = i;
        while (i5 >= 0 && c2940b.mo10189d(i5, i2)) {
            m14617j[2] = m14617j[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !c2940b.mo10189d(i5, i2) && m14617j[1] <= i3) {
            m14617j[1] = m14617j[1] + 1;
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
        if (r0.mo10189d(r12, r3) == false) goto L75;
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
        if (r0.mo10189d(r12, r11) == false) goto L38;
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
        if (r0.mo10189d(r12, r11) != false) goto L72;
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
        if (r0.mo10189d(r12, r11) == false) goto L70;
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
        if (m14615h(r2) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00c6, code lost:
        return m14610a(r2, r11);
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m14613e(int i, int i2, int i3, int i4) {
        C2940b c2940b = this.f12818a;
        int mo10193g = c2940b.mo10193g();
        int[] m14617j = m14617j();
        int i5 = i;
        while (i5 >= 0 && c2940b.mo10189d(i2, i5)) {
            m14617j[2] = m14617j[2] + 1;
            i5--;
        }
        if (i5 < 0) {
            return Float.NaN;
        }
        while (i5 >= 0 && !c2940b.mo10189d(i2, i5) && m14617j[1] <= i3) {
            m14617j[1] = m14617j[1] + 1;
            i5--;
        }
        return Float.NaN;
    }

    /* renamed from: g */
    private int m14614g() {
        if (this.f12819b.size() <= 1) {
            return 0;
        }
        C3070d c3070d = null;
        for (C3070d c3070d2 : this.f12819b) {
            if (c3070d2.mo10480h() >= 2) {
                if (c3070d != null) {
                    this.f12820c = true;
                    return ((int) (Math.abs(c3070d.mo10150c() - c3070d2.mo10150c()) - Math.abs(c3070d.mo10151d() - c3070d2.mo10151d()))) / 2;
                }
                c3070d = c3070d2;
            }
        }
        return 0;
    }

    /* renamed from: h */
    protected static boolean m14615h(int[] iArr) {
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
    protected static boolean m14616i(int[] iArr) {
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
    private int[] m14617j() {
        mo10482b(this.f12821d);
        return this.f12821d;
    }

    /* renamed from: l */
    private boolean m14618l() {
        int size = this.f12819b.size();
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        for (C3070d c3070d : this.f12819b) {
            if (c3070d.mo10480h() >= 2) {
                i++;
                f2 += c3070d.mo10481i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f3 = f2 / size;
        for (C3070d c3070d2 : this.f12819b) {
            f += Math.abs(c3070d2.mo10481i() - f3);
        }
        return f <= f2 * 0.05f;
    }

    /* renamed from: m */
    private C3070d[] m14619m() {
        float f;
        int size = this.f12819b.size();
        if (size >= 3) {
            float f2 = 0.0f;
            if (size > 3) {
                float f3 = 0.0f;
                float f4 = 0.0f;
                for (C3070d c3070d : this.f12819b) {
                    float mo10481i = c3070d.mo10481i();
                    f3 += mo10481i;
                    f4 += mo10481i * mo10481i;
                }
                float f5 = f3 / size;
                float sqrt = (float) Math.sqrt((f4 / f) - (f5 * f5));
                Collections.sort(this.f12819b, new C3074c(f5));
                float max = Math.max(0.2f * f5, sqrt);
                int i = 0;
                while (i < this.f12819b.size() && this.f12819b.size() > 3) {
                    if (Math.abs(this.f12819b.get(i).mo10481i() - f5) > max) {
                        this.f12819b.remove(i);
                        i--;
                    }
                    i++;
                }
            }
            if (this.f12819b.size() > 3) {
                for (C3070d c3070d2 : this.f12819b) {
                    f2 += c3070d2.mo10481i();
                }
                Collections.sort(this.f12819b, new C3073b(f2 / this.f12819b.size()));
                List<C3070d> list = this.f12819b;
                list.subList(3, list.size()).clear();
            }
            return new C3070d[]{this.f12819b.get(0), this.f12819b.get(1), this.f12819b.get(2)};
        }
        throw C2922j.m13963a();
    }

    /* renamed from: b */
    protected final void mo10482b(int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final C3075f mo10483f(Map<EnumC2917e, ?> map) {
        boolean z = map != null && map.containsKey(EnumC2917e.TRY_HARDER);
        int mo10193g = this.f12818a.mo10193g();
        int mo10197j = this.f12818a.mo10197j();
        int i = (mo10193g * 3) / 388;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean z2 = false;
        while (i2 < mo10193g && !z2) {
            mo10482b(iArr);
            int i3 = 0;
            int i4 = 0;
            while (i3 < mo10197j) {
                if (this.f12818a.mo10189d(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (!m14615h(iArr) || !mo10484k(iArr, i2, i3)) {
                    mo10485n(iArr);
                    i4 = 3;
                } else {
                    if (this.f12820c) {
                        z2 = m14618l();
                    } else {
                        int m14614g = m14614g();
                        if (m14614g > iArr[2]) {
                            i2 += (m14614g - iArr[2]) - 2;
                            i3 = mo10197j - 1;
                        }
                    }
                    mo10482b(iArr);
                    i = 2;
                    i4 = 0;
                }
                i3++;
            }
            if (m14615h(iArr) && mo10484k(iArr, i2, mo10197j)) {
                i = iArr[0];
                if (this.f12820c) {
                    z2 = m14618l();
                }
            }
            i2 += i;
        }
        C3070d[] m14619m = m14619m();
        C2929q.m13980e(m14619m);
        return new C3075f(m14619m);
    }

    /* renamed from: k */
    protected final boolean mo10484k(int[] iArr, int i, int i2) {
        boolean z = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int m14610a = (int) m14610a(iArr, i2);
        float m14613e = m14613e(i, m14610a, iArr[2], i3);
        if (!Float.isNaN(m14613e)) {
            int i4 = (int) m14613e;
            float m14612d = m14612d(m14610a, i4, iArr[2], i3);
            if (!Float.isNaN(m14612d) && m14611c(i4, (int) m14612d)) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f12819b.size()) {
                        break;
                    }
                    C3070d c3070d = this.f12819b.get(i5);
                    if (c3070d.mo10478f(f, m14613e, m14612d)) {
                        this.f12819b.set(i5, c3070d.mo10479g(m14613e, m14612d, f));
                        z = true;
                        break;
                    }
                    i5++;
                }
                if (!z) {
                    C3070d c3070d2 = new C3070d(m14612d, m14613e, f);
                    this.f12819b.add(c3070d2);
                    AbstractC2930r abstractC2930r = this.f12822e;
                    if (abstractC2930r != null) {
                        abstractC2930r.mo10155a(c3070d2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    protected final void mo10485n(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
