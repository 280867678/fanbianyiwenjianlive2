package p063c.p120j.p197d.p209x.p210r.p211g;

import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p209x.AbstractC3029k;
import p063c.p120j.p197d.p209x.p210r.AbstractC3036a;
import p063c.p120j.p197d.p209x.p210r.C3037b;
import p063c.p120j.p197d.p209x.p210r.C3038c;
import p063c.p120j.p197d.p209x.p210r.C3041f;
import p063c.p120j.p197d.p209x.p210r.p211g.p212e.AbstractC3055j;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.d.x.r.g.d */
/* loaded from: classes.dex */
public final class C3045d extends AbstractC3036a {

    /* renamed from: g */
    private static final int[] f12714g = {7, 5, 4, 3, 1};

    /* renamed from: h */
    private static final int[] f12715h = {4, 20, 52, 104, 204};

    /* renamed from: i */
    private static final int[] f12716i = {0, 348, 1388, 2948, 3988};

    /* renamed from: j */
    private static final int[][] f12717j = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: k */
    private static final int[][] f12718k = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, ISchedulers.IS_SUB_TASK, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, NormalCmdFactory.TASK_RESTART, PatchStatus.CODE_LOAD_LIB_INJECT, 197, 169, 85, 44, PatchStatus.CODE_LOAD_LIB_CPUABIS}, new int[]{NormalCmdFactory.TASK_CANCEL_ALL, PatchStatus.CODE_LOAD_LIB_JSON, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, ISchedulers.SUB_RUNNING}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 10, 30, 90, 59, 177}, new int[]{109, 116, PatchStatus.CODE_LOAD_LIB_NS, 200, 178, 112, 125, ISchedulers.SUB_CANCEL}, new int[]{70, ISchedulers.IS_M3U8_PEER, 208, 202, NormalCmdFactory.TASK_RESUME_ALL, 130, 179, 115}, new int[]{PatchStatus.CODE_LOAD_LIB_LOST, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, ISchedulers.SUB_COMPLETE}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, PatchStatus.CODE_LOAD_LIB_UNDEFINED, NormalCmdFactory.TASK_HIGHEST_PRIORITY, 124}, new int[]{161, 61, NormalCmdFactory.TASK_STOP_ALL, 127, 170, 88, 53, 159}, new int[]{55, ISchedulers.SUB_FAIL, 73, 8, 24, 72, 5, 15}, new int[]{45, PatchStatus.CODE_LOAD_LIB_UNZIP, 194, 160, 58, 174, 100, 89}};

    /* renamed from: l */
    private static final int[][] f12719l = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: m */
    private final List<C3043b> f12720m = new ArrayList(11);

    /* renamed from: n */
    private final List<C3044c> f12721n = new ArrayList();

    /* renamed from: o */
    private final int[] f12722o = new int[2];

    /* renamed from: p */
    private boolean f12723p;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        continue;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m16438A(Iterable<C3043b> iterable, Iterable<C3044c> iterable2) {
        boolean z;
        boolean z2;
        Iterator<C3044c> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            C3044c next = it.next();
            Iterator<C3043b> it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    continue;
                    break;
                }
                C3043b next2 = it2.next();
                Iterator<C3043b> it3 = next.m16441a().iterator();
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
    private static boolean m16437B(List<C3043b> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f12719l) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).m16446b().m16462c() != iArr2[i]) {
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
    private C3038c m16436C(C2981a c2981a, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f12722o[0] - 1;
            while (i5 >= 0 && !c2981a.m16698g(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f12722o;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.f12722o;
            int i7 = iArr2[0];
            int m16695j = c2981a.m16695j(iArr2[1] + 1);
            i2 = m16695j;
            i3 = i7;
            i4 = m16695j - this.f12722o[1];
        }
        int[] m16474i = m16474i();
        System.arraycopy(m16474i, 0, m16474i, 1, m16474i.length - 1);
        m16474i[0] = i4;
        try {
            return new C3038c(AbstractC3036a.m16467p(m16474i, f12717j), new int[]{i3, i2}, i3, i2, i);
        } catch (C2964j unused) {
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
    private static void m16435D(List<C3043b> list, List<C3044c> list2) {
        boolean z;
        Iterator<C3044c> it = list2.iterator();
        while (it.hasNext()) {
            C3044c next = it.next();
            if (next.m16441a().size() != list.size()) {
                Iterator<C3043b> it2 = next.m16441a().iterator();
                while (true) {
                    z = false;
                    boolean z2 = true;
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    C3043b next2 = it2.next();
                    Iterator<C3043b> it3 = list.iterator();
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
    private static void m16433F(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: G */
    private void m16432G(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f12721n.size()) {
                break;
            }
            C3044c c3044c = this.f12721n.get(i2);
            if (c3044c.m16440b() > i) {
                z2 = c3044c.m16439c(this.f12720m);
                break;
            } else {
                z3 = c3044c.m16439c(this.f12720m);
                i2++;
            }
        }
        if (z2 || z3 || m16438A(this.f12720m, this.f12721n)) {
            return;
        }
        this.f12721n.add(i2, new C3044c(this.f12720m, i, z));
        m16435D(this.f12720m, this.f12721n);
    }

    /* renamed from: q */
    private void m16430q(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int m16628d = C2993a.m16628d(m16471l());
        int m16628d2 = C2993a.m16628d(m16473j());
        boolean z5 = false;
        boolean z6 = true;
        if (m16628d > 13) {
            z = false;
            z2 = true;
        } else {
            z = m16628d < 4;
            z2 = false;
        }
        if (m16628d2 > 13) {
            z3 = false;
            z4 = true;
        } else {
            z3 = m16628d2 < 4;
            z4 = false;
        }
        int i2 = (m16628d + m16628d2) - i;
        boolean z7 = (m16628d & 1) == 1;
        if ((m16628d2 & 1) == 0) {
            z5 = true;
        }
        if (i2 == 1) {
            if (z7) {
                if (z5) {
                    throw C2964j.m16756a();
                }
                z6 = z;
                z2 = true;
            } else if (!z5) {
                throw C2964j.m16756a();
            } else {
                z6 = z;
                z4 = true;
            }
        } else if (i2 == -1) {
            if (z7) {
                if (z5) {
                    throw C2964j.m16756a();
                }
            } else if (!z5) {
                throw C2964j.m16756a();
            } else {
                z6 = z;
                z3 = true;
            }
        } else if (i2 != 0) {
            throw C2964j.m16756a();
        } else {
            if (z7) {
                if (!z5) {
                    throw C2964j.m16756a();
                }
                if (m16628d >= m16628d2) {
                    z6 = z;
                    z3 = true;
                    z2 = true;
                }
                z4 = true;
            } else if (z5) {
                throw C2964j.m16756a();
            } else {
                z6 = z;
            }
        }
        if (z6) {
            if (z2) {
                throw C2964j.m16756a();
            }
            AbstractC3036a.m16469n(m16471l(), m16470m());
        }
        if (z2) {
            AbstractC3036a.m16476g(m16471l(), m16470m());
        }
        if (z3) {
            if (z4) {
                throw C2964j.m16756a();
            }
            AbstractC3036a.m16469n(m16473j(), m16470m());
        }
        if (z4) {
            AbstractC3036a.m16476g(m16473j(), m16472k());
        }
    }

    /* renamed from: r */
    private boolean m16429r() {
        C3043b c3043b = this.f12720m.get(0);
        C3037b m16445c = c3043b.m16445c();
        C3037b m16444d = c3043b.m16444d();
        if (m16444d == null) {
            return false;
        }
        int m16466a = m16444d.m16466a();
        int i = 2;
        for (int i2 = 1; i2 < this.f12720m.size(); i2++) {
            C3043b c3043b2 = this.f12720m.get(i2);
            m16466a += c3043b2.m16445c().m16466a();
            i++;
            C3037b m16444d2 = c3043b2.m16444d();
            if (m16444d2 != null) {
                m16466a += m16444d2.m16466a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (m16466a % 211) == m16445c.m16465b();
    }

    /* renamed from: s */
    private List<C3043b> m16428s(List<C3044c> list, int i) {
        while (i < this.f12721n.size()) {
            C3044c c3044c = this.f12721n.get(i);
            this.f12720m.clear();
            for (C3044c c3044c2 : list) {
                this.f12720m.addAll(c3044c2.m16441a());
            }
            this.f12720m.addAll(c3044c.m16441a());
            if (m16437B(this.f12720m)) {
                if (m16429r()) {
                    return this.f12720m;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(c3044c);
                try {
                    return m16428s(arrayList, i + 1);
                } catch (C2964j unused) {
                    continue;
                }
            }
            i++;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: t */
    private List<C3043b> m16427t(boolean z) {
        List<C3043b> list = null;
        if (this.f12721n.size() > 25) {
            this.f12721n.clear();
            return null;
        }
        this.f12720m.clear();
        if (z) {
            Collections.reverse(this.f12721n);
        }
        try {
            list = m16428s(new ArrayList(), 0);
        } catch (C2964j unused) {
        }
        if (z) {
            Collections.reverse(this.f12721n);
        }
        return list;
    }

    /* renamed from: u */
    static C2969o m16426u(List<C3043b> list) {
        String mo16410d = AbstractC3055j.m16413a(C3042a.m16448a(list)).mo16410d();
        C2971q[] m16464a = list.get(0).m16446b().m16464a();
        C2971q[] m16464a2 = list.get(list.size() - 1).m16446b().m16464a();
        return new C2969o(mo16410d, null, new C2971q[]{m16464a[0], m16464a[1], m16464a2[0], m16464a2[1]}, EnumC2955a.RSS_EXPANDED);
    }

    /* renamed from: x */
    private void m16423x(C2981a c2981a, List<C3043b> list, int i) {
        int[] m16474i = m16474i();
        m16474i[0] = 0;
        m16474i[1] = 0;
        m16474i[2] = 0;
        m16474i[3] = 0;
        int m16694k = c2981a.m16694k();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).m16446b().m16463b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f12723p) {
            z = !z;
        }
        boolean z2 = false;
        while (i < m16694k) {
            z2 = !c2981a.m16698g(i);
            if (!z2) {
                break;
            }
            i++;
        }
        boolean z3 = z2;
        int i2 = 0;
        int i3 = i;
        while (i < m16694k) {
            if (c2981a.m16698g(i) != z3) {
                m16474i[i2] = m16474i[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        m16433F(m16474i);
                    }
                    if (AbstractC3036a.m16468o(m16474i)) {
                        int[] iArr = this.f12722o;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m16433F(m16474i);
                    }
                    i3 += m16474i[0] + m16474i[1];
                    m16474i[0] = m16474i[2];
                    m16474i[1] = m16474i[3];
                    m16474i[2] = 0;
                    m16474i[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                m16474i[i2] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: y */
    private static int m16422y(C2981a c2981a, int i) {
        return c2981a.m16698g(i) ? c2981a.m16696i(c2981a.m16695j(i)) : c2981a.m16695j(c2981a.m16696i(i));
    }

    /* renamed from: z */
    private static boolean m16421z(C3038c c3038c, boolean z, boolean z2) {
        return c3038c.m16462c() != 0 || !z || !z2;
    }

    /* renamed from: E */
    C3043b m16434E(C2981a c2981a, List<C3043b> list, int i) {
        C3038c m16436C;
        C3037b c3037b;
        boolean z = list.size() % 2 == 0;
        if (this.f12723p) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m16423x(c2981a, list, i2);
            m16436C = m16436C(c2981a, i, z);
            if (m16436C == null) {
                i2 = m16422y(c2981a, this.f12722o[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        C3037b m16425v = m16425v(c2981a, m16436C, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).m16442f()) {
            try {
                c3037b = m16425v(c2981a, m16436C, z, false);
            } catch (C2964j unused) {
                c3037b = null;
            }
            return new C3043b(m16425v, c3037b, m16436C, true);
        }
        throw C2964j.m16756a();
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        this.f12720m.clear();
        this.f12723p = false;
        try {
            return m16426u(m16424w(i, c2981a));
        } catch (C2964j unused) {
            this.f12720m.clear();
            this.f12723p = true;
            return m16426u(m16424w(i, c2981a));
        }
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k, p063c.p120j.p197d.AbstractC2967m
    public void reset() {
        this.f12720m.clear();
        this.f12721n.clear();
    }

    /* renamed from: v */
    C3037b m16425v(C2981a c2981a, C3038c c3038c, boolean z, boolean z2) {
        int[] m16475h = m16475h();
        for (int i = 0; i < m16475h.length; i++) {
            m16475h[i] = 0;
        }
        int[] m16463b = c3038c.m16463b();
        if (z2) {
            AbstractC3029k.m16501f(c2981a, m16463b[0], m16475h);
        } else {
            AbstractC3029k.m16502e(c2981a, m16463b[1], m16475h);
            int i2 = 0;
            for (int length = m16475h.length - 1; i2 < length; length--) {
                int i3 = m16475h[i2];
                m16475h[i2] = m16475h[length];
                m16475h[length] = i3;
                i2++;
            }
        }
        float m16628d = C2993a.m16628d(m16475h) / 17.0f;
        float f = (c3038c.m16463b()[1] - c3038c.m16463b()[0]) / 15.0f;
        if (Math.abs(m16628d - f) / f <= 0.3f) {
            int[] m16471l = m16471l();
            int[] m16473j = m16473j();
            float[] m16470m = m16470m();
            float[] m16472k = m16472k();
            for (int i4 = 0; i4 < m16475h.length; i4++) {
                float f2 = (m16475h[i4] * 1.0f) / m16628d;
                int i5 = (int) (0.5f + f2);
                if (i5 <= 0) {
                    if (f2 < 0.3f) {
                        throw C2964j.m16756a();
                    }
                    i5 = 1;
                } else if (i5 > 8) {
                    if (f2 > 8.7f) {
                        throw C2964j.m16756a();
                    }
                    i5 = 8;
                }
                int i6 = i4 / 2;
                if ((i4 & 1) == 0) {
                    m16471l[i6] = i5;
                    m16470m[i6] = f2 - i5;
                } else {
                    m16473j[i6] = i5;
                    m16472k[i6] = f2 - i5;
                }
            }
            m16430q(17);
            int m16462c = (((c3038c.m16462c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i7 = 0;
            int i8 = 0;
            for (int length2 = m16471l.length - 1; length2 >= 0; length2--) {
                if (m16421z(c3038c, z, z2)) {
                    i7 += m16471l[length2] * f12718k[m16462c][length2 * 2];
                }
                i8 += m16471l[length2];
            }
            int i9 = 0;
            for (int length3 = m16473j.length - 1; length3 >= 0; length3--) {
                if (m16421z(c3038c, z, z2)) {
                    i9 += m16473j[length3] * f12718k[m16462c][(length3 * 2) + 1];
                }
            }
            int i10 = i7 + i9;
            if ((i8 & 1) != 0 || i8 > 13 || i8 < 4) {
                throw C2964j.m16756a();
            }
            int i11 = (13 - i8) / 2;
            int i12 = f12714g[i11];
            return new C3037b((C3041f.m16449b(m16471l, i12, true) * f12715h[i11]) + C3041f.m16449b(m16473j, 9 - i12, false) + f12716i[i11], i10);
        }
        throw C2964j.m16756a();
    }

    /* renamed from: w */
    List<C3043b> m16424w(int i, C2981a c2981a) {
        boolean z = false;
        while (!z) {
            try {
                List<C3043b> list = this.f12720m;
                list.add(m16434E(c2981a, list, i));
            } catch (C2964j e) {
                if (this.f12720m.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (m16429r()) {
            return this.f12720m;
        }
        boolean z2 = !this.f12721n.isEmpty();
        m16432G(i, false);
        if (z2) {
            List<C3043b> m16427t = m16427t(false);
            if (m16427t != null) {
                return m16427t;
            }
            List<C3043b> m16427t2 = m16427t(true);
            if (m16427t2 != null) {
                return m16427t2;
            }
        }
        throw C2964j.m16756a();
    }
}
