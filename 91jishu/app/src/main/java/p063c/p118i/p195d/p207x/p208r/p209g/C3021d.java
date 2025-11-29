package p063c.p118i.p195d.p207x.p208r.p209g;

import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2957a;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p207x.AbstractC3005k;
import p063c.p118i.p195d.p207x.p208r.AbstractC3012a;
import p063c.p118i.p195d.p207x.p208r.C3013b;
import p063c.p118i.p195d.p207x.p208r.C3014c;
import p063c.p118i.p195d.p207x.p208r.C3017f;
import p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3031j;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.d.x.r.g.d */
/* loaded from: classes.dex */
public final class C3021d extends AbstractC3012a {

    /* renamed from: g */
    private static final int[] f12686g = {7, 5, 4, 3, 1};

    /* renamed from: h */
    private static final int[] f12687h = {4, 20, 52, 104, 204};

    /* renamed from: i */
    private static final int[] f12688i = {0, 348, 1388, 2948, 3988};

    /* renamed from: j */
    private static final int[][] f12689j = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: k */
    private static final int[][] f12690k = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, ISchedulers.IS_SUB_TASK, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, NormalCmdFactory.TASK_RESTART, PatchStatus.CODE_LOAD_LIB_INJECT, 197, 169, 85, 44, PatchStatus.CODE_LOAD_LIB_CPUABIS}, new int[]{NormalCmdFactory.TASK_CANCEL_ALL, PatchStatus.CODE_LOAD_LIB_JSON, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, ISchedulers.SUB_RUNNING}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 10, 30, 90, 59, 177}, new int[]{109, 116, PatchStatus.CODE_LOAD_LIB_NS, 200, 178, 112, 125, ISchedulers.SUB_CANCEL}, new int[]{70, ISchedulers.IS_M3U8_PEER, 208, 202, NormalCmdFactory.TASK_RESUME_ALL, 130, 179, 115}, new int[]{PatchStatus.CODE_LOAD_LIB_LOST, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, ISchedulers.SUB_COMPLETE}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, PatchStatus.CODE_LOAD_LIB_UNDEFINED, NormalCmdFactory.TASK_HIGHEST_PRIORITY, 124}, new int[]{161, 61, NormalCmdFactory.TASK_STOP_ALL, 127, 170, 88, 53, 159}, new int[]{55, ISchedulers.SUB_FAIL, 73, 8, 24, 72, 5, 15}, new int[]{45, PatchStatus.CODE_LOAD_LIB_UNZIP, 194, 160, 58, 174, 100, 89}};

    /* renamed from: l */
    private static final int[][] f12691l = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: m */
    private final List<C3019b> f12692m = new ArrayList(11);

    /* renamed from: n */
    private final List<C3020c> f12693n = new ArrayList();

    /* renamed from: o */
    private final int[] f12694o = new int[2];

    /* renamed from: p */
    private boolean f12695p;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        continue;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m15431A(Iterable<C3019b> iterable, Iterable<C3020c> iterable2) {
        boolean z;
        boolean z2;
        Iterator<C3020c> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            C3020c next = it.next();
            Iterator<C3019b> it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    continue;
                    break;
                }
                C3019b next2 = it2.next();
                Iterator<C3019b> it3 = next.m15434a().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        continue;
                        break;
                    } else if (next2.equals(it3.next())) {
                        z2 = true;
                        continue;
                        break;
                    }
                }
                if (!z2) {
                    break;
                }
            }
        } while (!z);
        return true;
    }

    /* renamed from: B */
    private static boolean m15430B(List<C3019b> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f12691l) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).m15439b().m15455c() != iArr2[i]) {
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

    /* renamed from: C */
    private C3014c m15429C(C2957a c2957a, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f12694o[0] - 1;
            while (i5 >= 0 && !c2957a.m15691g(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f12694o;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.f12694o;
            int i7 = iArr2[0];
            int m15688j = c2957a.m15688j(iArr2[1] + 1);
            i2 = m15688j;
            i3 = i7;
            i4 = m15688j - this.f12694o[1];
        }
        int[] m15467i = m15467i();
        System.arraycopy(m15467i, 0, m15467i, 1, m15467i.length - 1);
        m15467i[0] = i4;
        try {
            return new C3014c(AbstractC3012a.m15460p(m15467i, f12689j), new int[]{i3, i2}, i3, i2, i);
        } catch (C2940j unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
        continue;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m15428D(List<C3019b> list, List<C3020c> list2) {
        boolean z;
        Iterator<C3020c> it = list2.iterator();
        while (it.hasNext()) {
            C3020c next = it.next();
            if (next.m15434a().size() != list.size()) {
                Iterator<C3019b> it2 = next.m15434a().iterator();
                while (true) {
                    z = false;
                    boolean z2 = true;
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    C3019b next2 = it2.next();
                    Iterator<C3019b> it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = false;
                            continue;
                            break;
                        } else if (next2.equals(it3.next())) {
                            break;
                        }
                    }
                    if (!z2) {
                        break;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: F */
    private static void m15426F(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: G */
    private void m15425G(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f12693n.size()) {
                break;
            }
            C3020c c3020c = this.f12693n.get(i2);
            if (c3020c.m15433b() > i) {
                z2 = c3020c.m15432c(this.f12692m);
                break;
            } else {
                z3 = c3020c.m15432c(this.f12692m);
                i2++;
            }
        }
        if (z2 || z3 || m15431A(this.f12692m, this.f12693n)) {
            return;
        }
        this.f12693n.add(i2, new C3020c(this.f12692m, i, z));
        m15428D(this.f12692m, this.f12693n);
    }

    /* renamed from: q */
    private void m15423q(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int m15621d = C2969a.m15621d(m15464l());
        int m15621d2 = C2969a.m15621d(m15466j());
        boolean z5 = false;
        boolean z6 = true;
        if (m15621d > 13) {
            z = false;
            z2 = true;
        } else {
            z = m15621d < 4;
            z2 = false;
        }
        if (m15621d2 > 13) {
            z3 = false;
            z4 = true;
        } else {
            z3 = m15621d2 < 4;
            z4 = false;
        }
        int i2 = (m15621d + m15621d2) - i;
        boolean z7 = (m15621d & 1) == 1;
        if ((m15621d2 & 1) == 0) {
            z5 = true;
        }
        if (i2 == 1) {
            if (z7) {
                if (z5) {
                    throw C2940j.m15749a();
                }
                z6 = z;
                z2 = true;
            } else if (!z5) {
                throw C2940j.m15749a();
            } else {
                z6 = z;
                z4 = true;
            }
        } else if (i2 == -1) {
            if (z7) {
                if (z5) {
                    throw C2940j.m15749a();
                }
            } else if (!z5) {
                throw C2940j.m15749a();
            } else {
                z6 = z;
                z3 = true;
            }
        } else if (i2 != 0) {
            throw C2940j.m15749a();
        } else {
            if (z7) {
                if (!z5) {
                    throw C2940j.m15749a();
                }
                if (m15621d >= m15621d2) {
                    z6 = z;
                    z3 = true;
                    z2 = true;
                }
                z4 = true;
            } else if (z5) {
                throw C2940j.m15749a();
            } else {
                z6 = z;
            }
        }
        if (z6) {
            if (z2) {
                throw C2940j.m15749a();
            }
            AbstractC3012a.m15462n(m15464l(), m15463m());
        }
        if (z2) {
            AbstractC3012a.m15469g(m15464l(), m15463m());
        }
        if (z3) {
            if (z4) {
                throw C2940j.m15749a();
            }
            AbstractC3012a.m15462n(m15466j(), m15463m());
        }
        if (z4) {
            AbstractC3012a.m15469g(m15466j(), m15465k());
        }
    }

    /* renamed from: r */
    private boolean m15422r() {
        C3019b c3019b = this.f12692m.get(0);
        C3013b m15438c = c3019b.m15438c();
        C3013b m15437d = c3019b.m15437d();
        if (m15437d == null) {
            return false;
        }
        int m15459a = m15437d.m15459a();
        int i = 2;
        for (int i2 = 1; i2 < this.f12692m.size(); i2++) {
            C3019b c3019b2 = this.f12692m.get(i2);
            m15459a += c3019b2.m15438c().m15459a();
            i++;
            C3013b m15437d2 = c3019b2.m15437d();
            if (m15437d2 != null) {
                m15459a += m15437d2.m15459a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (m15459a % 211) == m15438c.m15458b();
    }

    /* renamed from: s */
    private List<C3019b> m15421s(List<C3020c> list, int i) {
        while (i < this.f12693n.size()) {
            C3020c c3020c = this.f12693n.get(i);
            this.f12692m.clear();
            for (C3020c c3020c2 : list) {
                this.f12692m.addAll(c3020c2.m15434a());
            }
            this.f12692m.addAll(c3020c.m15434a());
            if (m15430B(this.f12692m)) {
                if (m15422r()) {
                    return this.f12692m;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(c3020c);
                try {
                    return m15421s(arrayList, i + 1);
                } catch (C2940j unused) {
                    continue;
                }
            }
            i++;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: t */
    private List<C3019b> m15420t(boolean z) {
        List<C3019b> list = null;
        if (this.f12693n.size() > 25) {
            this.f12693n.clear();
            return null;
        }
        this.f12692m.clear();
        if (z) {
            Collections.reverse(this.f12693n);
        }
        try {
            list = m15421s(new ArrayList(), 0);
        } catch (C2940j unused) {
        }
        if (z) {
            Collections.reverse(this.f12693n);
        }
        return list;
    }

    /* renamed from: u */
    static C2945o m15419u(List<C3019b> list) {
        String mo15403d = AbstractC3031j.m15406a(C3018a.m15441a(list)).mo15403d();
        C2947q[] m15457a = list.get(0).m15439b().m15457a();
        C2947q[] m15457a2 = list.get(list.size() - 1).m15439b().m15457a();
        return new C2945o(mo15403d, null, new C2947q[]{m15457a[0], m15457a[1], m15457a2[0], m15457a2[1]}, EnumC2931a.RSS_EXPANDED);
    }

    /* renamed from: x */
    private void m15416x(C2957a c2957a, List<C3019b> list, int i) {
        int[] m15467i = m15467i();
        m15467i[0] = 0;
        m15467i[1] = 0;
        m15467i[2] = 0;
        m15467i[3] = 0;
        int m15687k = c2957a.m15687k();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).m15439b().m15456b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f12695p) {
            z = !z;
        }
        boolean z2 = false;
        while (i < m15687k) {
            z2 = !c2957a.m15691g(i);
            if (!z2) {
                break;
            }
            i++;
        }
        boolean z3 = z2;
        int i2 = 0;
        int i3 = i;
        while (i < m15687k) {
            if (c2957a.m15691g(i) != z3) {
                m15467i[i2] = m15467i[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        m15426F(m15467i);
                    }
                    if (AbstractC3012a.m15461o(m15467i)) {
                        int[] iArr = this.f12694o;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m15426F(m15467i);
                    }
                    i3 += m15467i[0] + m15467i[1];
                    m15467i[0] = m15467i[2];
                    m15467i[1] = m15467i[3];
                    m15467i[2] = 0;
                    m15467i[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                m15467i[i2] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw C2940j.m15749a();
    }

    /* renamed from: y */
    private static int m15415y(C2957a c2957a, int i) {
        return c2957a.m15691g(i) ? c2957a.m15689i(c2957a.m15688j(i)) : c2957a.m15688j(c2957a.m15689i(i));
    }

    /* renamed from: z */
    private static boolean m15414z(C3014c c3014c, boolean z, boolean z2) {
        return c3014c.m15455c() != 0 || !z || !z2;
    }

    /* renamed from: E */
    C3019b m15427E(C2957a c2957a, List<C3019b> list, int i) {
        C3014c m15429C;
        C3013b c3013b;
        boolean z = list.size() % 2 == 0;
        if (this.f12695p) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m15416x(c2957a, list, i2);
            m15429C = m15429C(c2957a, i, z);
            if (m15429C == null) {
                i2 = m15415y(c2957a, this.f12694o[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        C3013b m15418v = m15418v(c2957a, m15429C, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).m15435f()) {
            try {
                c3013b = m15418v(c2957a, m15429C, z, false);
            } catch (C2940j unused) {
                c3013b = null;
            }
            return new C3019b(m15418v, c3013b, m15429C, true);
        }
        throw C2940j.m15749a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k
    /* renamed from: b */
    public C2945o mo15424b(int i, C2957a c2957a, Map<EnumC2935e, ?> map) {
        this.f12692m.clear();
        this.f12695p = false;
        try {
            return m15419u(m15417w(i, c2957a));
        } catch (C2940j unused) {
            this.f12692m.clear();
            this.f12695p = true;
            return m15419u(m15417w(i, c2957a));
        }
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC3005k, p063c.p118i.p195d.AbstractC2943m
    public void reset() {
        this.f12692m.clear();
        this.f12693n.clear();
    }

    /* renamed from: v */
    C3013b m15418v(C2957a c2957a, C3014c c3014c, boolean z, boolean z2) {
        int[] m15468h = m15468h();
        for (int i = 0; i < m15468h.length; i++) {
            m15468h[i] = 0;
        }
        int[] m15456b = c3014c.m15456b();
        if (z2) {
            AbstractC3005k.m15494f(c2957a, m15456b[0], m15468h);
        } else {
            AbstractC3005k.m15495e(c2957a, m15456b[1], m15468h);
            int i2 = 0;
            for (int length = m15468h.length - 1; i2 < length; length--) {
                int i3 = m15468h[i2];
                m15468h[i2] = m15468h[length];
                m15468h[length] = i3;
                i2++;
            }
        }
        float m15621d = C2969a.m15621d(m15468h) / 17.0f;
        float f = (c3014c.m15456b()[1] - c3014c.m15456b()[0]) / 15.0f;
        if (Math.abs(m15621d - f) / f <= 0.3f) {
            int[] m15464l = m15464l();
            int[] m15466j = m15466j();
            float[] m15463m = m15463m();
            float[] m15465k = m15465k();
            for (int i4 = 0; i4 < m15468h.length; i4++) {
                float f2 = (m15468h[i4] * 1.0f) / m15621d;
                int i5 = (int) (0.5f + f2);
                if (i5 <= 0) {
                    if (f2 < 0.3f) {
                        throw C2940j.m15749a();
                    }
                    i5 = 1;
                } else if (i5 > 8) {
                    if (f2 > 8.7f) {
                        throw C2940j.m15749a();
                    }
                    i5 = 8;
                }
                int i6 = i4 / 2;
                if ((i4 & 1) == 0) {
                    m15464l[i6] = i5;
                    m15463m[i6] = f2 - i5;
                } else {
                    m15466j[i6] = i5;
                    m15465k[i6] = f2 - i5;
                }
            }
            m15423q(17);
            int m15455c = (((c3014c.m15455c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i7 = 0;
            int i8 = 0;
            for (int length2 = m15464l.length - 1; length2 >= 0; length2--) {
                if (m15414z(c3014c, z, z2)) {
                    i7 += m15464l[length2] * f12690k[m15455c][length2 * 2];
                }
                i8 += m15464l[length2];
            }
            int i9 = 0;
            for (int length3 = m15466j.length - 1; length3 >= 0; length3--) {
                if (m15414z(c3014c, z, z2)) {
                    i9 += m15466j[length3] * f12690k[m15455c][(length3 * 2) + 1];
                }
            }
            int i10 = i7 + i9;
            if ((i8 & 1) != 0 || i8 > 13 || i8 < 4) {
                throw C2940j.m15749a();
            }
            int i11 = (13 - i8) / 2;
            int i12 = f12686g[i11];
            return new C3013b((C3017f.m15442b(m15464l, i12, true) * f12687h[i11]) + C3017f.m15442b(m15466j, 9 - i12, false) + f12688i[i11], i10);
        }
        throw C2940j.m15749a();
    }

    /* renamed from: w */
    List<C3019b> m15417w(int i, C2957a c2957a) {
        boolean z = false;
        while (!z) {
            try {
                List<C3019b> list = this.f12692m;
                list.add(m15427E(c2957a, list, i));
            } catch (C2940j e) {
                if (this.f12692m.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (m15422r()) {
            return this.f12692m;
        }
        boolean z2 = !this.f12693n.isEmpty();
        m15425G(i, false);
        if (z2) {
            List<C3019b> m15420t = m15420t(false);
            if (m15420t != null) {
                return m15420t;
            }
            List<C3019b> m15420t2 = m15420t(true);
            if (m15420t2 != null) {
                return m15420t2;
            }
        }
        throw C2940j.m15749a();
    }
}
