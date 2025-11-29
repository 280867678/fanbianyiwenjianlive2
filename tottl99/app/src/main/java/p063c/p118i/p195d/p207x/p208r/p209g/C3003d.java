package p063c.p118i.p195d.p207x.p208r.p209g;

import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p207x.AbstractC2987k;
import p063c.p118i.p195d.p207x.p208r.AbstractC2994a;
import p063c.p118i.p195d.p207x.p208r.C2995b;
import p063c.p118i.p195d.p207x.p208r.C2996c;
import p063c.p118i.p195d.p207x.p208r.C2999f;
import p063c.p118i.p195d.p207x.p208r.p209g.p210e.AbstractC3013j;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.d.x.r.g.d */
/* loaded from: classes.dex */
public final class C3003d extends AbstractC2994a {

    /* renamed from: g */
    private static final int[] f12680g = {7, 5, 4, 3, 1};

    /* renamed from: h */
    private static final int[] f12681h = {4, 20, 52, 104, 204};

    /* renamed from: i */
    private static final int[] f12682i = {0, 348, 1388, 2948, 3988};

    /* renamed from: j */
    private static final int[][] f12683j = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: k */
    private static final int[][] f12684k = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, ISchedulers.IS_SUB_TASK, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, NormalCmdFactory.TASK_RESTART, PatchStatus.CODE_LOAD_LIB_INJECT, 197, 169, 85, 44, PatchStatus.CODE_LOAD_LIB_CPUABIS}, new int[]{NormalCmdFactory.TASK_CANCEL_ALL, PatchStatus.CODE_LOAD_LIB_JSON, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, ISchedulers.SUB_RUNNING}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 10, 30, 90, 59, 177}, new int[]{109, 116, PatchStatus.CODE_LOAD_LIB_NS, 200, 178, 112, 125, ISchedulers.SUB_CANCEL}, new int[]{70, ISchedulers.IS_M3U8_PEER, 208, 202, NormalCmdFactory.TASK_RESUME_ALL, 130, 179, 115}, new int[]{PatchStatus.CODE_LOAD_LIB_LOST, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, ISchedulers.SUB_COMPLETE}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, PatchStatus.CODE_LOAD_LIB_UNDEFINED, NormalCmdFactory.TASK_HIGHEST_PRIORITY, 124}, new int[]{161, 61, NormalCmdFactory.TASK_STOP_ALL, 127, 170, 88, 53, 159}, new int[]{55, ISchedulers.SUB_FAIL, 73, 8, 24, 72, 5, 15}, new int[]{45, PatchStatus.CODE_LOAD_LIB_UNZIP, 194, 160, 58, 174, 100, 89}};

    /* renamed from: l */
    private static final int[][] f12685l = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: m */
    private final List<C3001b> f12686m = new ArrayList(11);

    /* renamed from: n */
    private final List<C3002c> f12687n = new ArrayList();

    /* renamed from: o */
    private final int[] f12688o = new int[2];

    /* renamed from: p */
    private boolean f12689p;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
        continue;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m14315A(Iterable<C3001b> iterable, Iterable<C3002c> iterable2) {
        boolean z;
        boolean z2;
        Iterator<C3002c> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            C3002c next = it.next();
            Iterator<C3001b> it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    continue;
                    break;
                }
                C3001b next2 = it2.next();
                Iterator<C3001b> it3 = next.mo10315a().iterator();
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
    private static boolean m14316B(List<C3001b> list) {
        int[][] iArr;
        boolean z;
        for (int[] iArr2 : f12685l) {
            if (list.size() <= iArr2.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    } else if (list.get(i).mo10308b().mo10302c() != iArr2[i]) {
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
    private C2996c m14317C(C2939a c2939a, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.f12688o[0] - 1;
            while (i5 >= 0 && !c2939a.mo10172g(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.f12688o;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.f12688o;
            int i7 = iArr2[0];
            int mo10176j = c2939a.mo10176j(iArr2[1] + 1);
            i2 = mo10176j;
            i3 = i7;
            i4 = mo10176j - this.f12688o[1];
        }
        int[] mo10290i = mo10290i();
        System.arraycopy(mo10290i, 0, mo10290i, 1, mo10290i.length - 1);
        mo10290i[0] = i4;
        try {
            return new C2996c(AbstractC2994a.m14279p(mo10290i, f12683j), new int[]{i3, i2}, i3, i2, i);
        } catch (C2922j unused) {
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
    private static void m14318D(List<C3001b> list, List<C3002c> list2) {
        boolean z;
        Iterator<C3002c> it = list2.iterator();
        while (it.hasNext()) {
            C3002c next = it.next();
            if (next.mo10315a().size() != list.size()) {
                Iterator<C3001b> it2 = next.mo10315a().iterator();
                while (true) {
                    z = false;
                    boolean z2 = true;
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    C3001b next2 = it2.next();
                    Iterator<C3001b> it3 = list.iterator();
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
    private static void m14319F(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    /* renamed from: G */
    private void m14320G(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.f12687n.size()) {
                break;
            }
            C3002c c3002c = this.f12687n.get(i2);
            if (c3002c.mo10316b() > i) {
                z2 = c3002c.mo10317c(this.f12686m);
                break;
            } else {
                z3 = c3002c.mo10317c(this.f12686m);
                i2++;
            }
        }
        if (z2 || z3 || m14315A(this.f12686m, this.f12687n)) {
            return;
        }
        this.f12687n.add(i2, new C3002c(this.f12686m, i, z));
        m14318D(this.f12686m, this.f12687n);
    }

    /* renamed from: q */
    private void m14321q(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int m14099d = C2951a.m14099d(mo10293l());
        int m14099d2 = C2951a.m14099d(mo10291j());
        boolean z5 = false;
        boolean z6 = true;
        if (m14099d > 13) {
            z = false;
            z2 = true;
        } else {
            z = m14099d < 4;
            z2 = false;
        }
        if (m14099d2 > 13) {
            z3 = false;
            z4 = true;
        } else {
            z3 = m14099d2 < 4;
            z4 = false;
        }
        int i2 = (m14099d + m14099d2) - i;
        boolean z7 = (m14099d & 1) == 1;
        if ((m14099d2 & 1) == 0) {
            z5 = true;
        }
        if (i2 == 1) {
            if (z7) {
                if (z5) {
                    throw C2922j.m13963a();
                }
                z6 = z;
                z2 = true;
            } else if (!z5) {
                throw C2922j.m13963a();
            } else {
                z6 = z;
                z4 = true;
            }
        } else if (i2 == -1) {
            if (z7) {
                if (z5) {
                    throw C2922j.m13963a();
                }
            } else if (!z5) {
                throw C2922j.m13963a();
            } else {
                z6 = z;
                z3 = true;
            }
        } else if (i2 != 0) {
            throw C2922j.m13963a();
        } else {
            if (z7) {
                if (!z5) {
                    throw C2922j.m13963a();
                }
                if (m14099d >= m14099d2) {
                    z6 = z;
                    z3 = true;
                    z2 = true;
                }
                z4 = true;
            } else if (z5) {
                throw C2922j.m13963a();
            } else {
                z6 = z;
            }
        }
        if (z6) {
            if (z2) {
                throw C2922j.m13963a();
            }
            AbstractC2994a.m14277n(mo10293l(), mo10294m());
        }
        if (z2) {
            AbstractC2994a.m14276g(mo10293l(), mo10294m());
        }
        if (z3) {
            if (z4) {
                throw C2922j.m13963a();
            }
            AbstractC2994a.m14277n(mo10291j(), mo10294m());
        }
        if (z4) {
            AbstractC2994a.m14276g(mo10291j(), mo10292k());
        }
    }

    /* renamed from: r */
    private boolean m14322r() {
        C3001b c3001b = this.f12686m.get(0);
        C2995b mo10309c = c3001b.mo10309c();
        C2995b mo10310d = c3001b.mo10310d();
        if (mo10310d == null) {
            return false;
        }
        int mo10295a = mo10310d.mo10295a();
        int i = 2;
        for (int i2 = 1; i2 < this.f12686m.size(); i2++) {
            C3001b c3001b2 = this.f12686m.get(i2);
            mo10295a += c3001b2.mo10309c().mo10295a();
            i++;
            C2995b mo10310d2 = c3001b2.mo10310d();
            if (mo10310d2 != null) {
                mo10295a += mo10310d2.mo10295a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (mo10295a % 211) == mo10309c.mo10296b();
    }

    /* renamed from: s */
    private List<C3001b> m14323s(List<C3002c> list, int i) {
        while (i < this.f12687n.size()) {
            C3002c c3002c = this.f12687n.get(i);
            this.f12686m.clear();
            for (C3002c c3002c2 : list) {
                this.f12686m.addAll(c3002c2.mo10315a());
            }
            this.f12686m.addAll(c3002c.mo10315a());
            if (m14316B(this.f12686m)) {
                if (m14322r()) {
                    return this.f12686m;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(c3002c);
                try {
                    return m14323s(arrayList, i + 1);
                } catch (C2922j unused) {
                    continue;
                }
            }
            i++;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: t */
    private List<C3001b> m14324t(boolean z) {
        List<C3001b> list = null;
        if (this.f12687n.size() > 25) {
            this.f12687n.clear();
            return null;
        }
        this.f12686m.clear();
        if (z) {
            Collections.reverse(this.f12687n);
        }
        try {
            list = m14323s(new ArrayList(), 0);
        } catch (C2922j unused) {
        }
        if (z) {
            Collections.reverse(this.f12687n);
        }
        return list;
    }

    /* renamed from: u */
    static C2927o m14325u(List<C3001b> list) {
        String mo10326d = AbstractC3013j.m14351a(C3000a.m14305a(list)).mo10326d();
        C2929q[] mo10300a = list.get(0).mo10308b().mo10300a();
        C2929q[] mo10300a2 = list.get(list.size() - 1).mo10308b().mo10300a();
        return new C2927o(mo10326d, null, new C2929q[]{mo10300a[0], mo10300a[1], mo10300a2[0], mo10300a2[1]}, EnumC2913a.RSS_EXPANDED);
    }

    /* renamed from: x */
    private void m14326x(C2939a c2939a, List<C3001b> list, int i) {
        int[] mo10290i = mo10290i();
        mo10290i[0] = 0;
        mo10290i[1] = 0;
        mo10290i[2] = 0;
        mo10290i[3] = 0;
        int mo10177k = c2939a.mo10177k();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).mo10308b().mo10301b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.f12689p) {
            z = !z;
        }
        boolean z2 = false;
        while (i < mo10177k) {
            z2 = !c2939a.mo10172g(i);
            if (!z2) {
                break;
            }
            i++;
        }
        boolean z3 = z2;
        int i2 = 0;
        int i3 = i;
        while (i < mo10177k) {
            if (c2939a.mo10172g(i) != z3) {
                mo10290i[i2] = mo10290i[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        m14319F(mo10290i);
                    }
                    if (AbstractC2994a.m14278o(mo10290i)) {
                        int[] iArr = this.f12688o;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        m14319F(mo10290i);
                    }
                    i3 += mo10290i[0] + mo10290i[1];
                    mo10290i[0] = mo10290i[2];
                    mo10290i[1] = mo10290i[3];
                    mo10290i[2] = 0;
                    mo10290i[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                mo10290i[i2] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: y */
    private static int m14327y(C2939a c2939a, int i) {
        return c2939a.mo10172g(i) ? c2939a.mo10175i(c2939a.mo10176j(i)) : c2939a.mo10176j(c2939a.mo10175i(i));
    }

    /* renamed from: z */
    private static boolean m14328z(C2996c c2996c, boolean z, boolean z2) {
        return c2996c.mo10302c() != 0 || !z || !z2;
    }

    /* renamed from: E */
    C3001b mo10321E(C2939a c2939a, List<C3001b> list, int i) {
        C2996c m14317C;
        C2995b c2995b;
        boolean z = list.size() % 2 == 0;
        if (this.f12689p) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            m14326x(c2939a, list, i2);
            m14317C = m14317C(c2939a, i, z);
            if (m14317C == null) {
                i2 = m14327y(c2939a, this.f12688o[0]);
                continue;
            } else {
                z2 = false;
                continue;
            }
        } while (z2);
        C2995b mo10322v = mo10322v(c2939a, m14317C, z, true);
        if (list.isEmpty() || !list.get(list.size() - 1).mo10312f()) {
            try {
                c2995b = mo10322v(c2939a, m14317C, z, false);
            } catch (C2922j unused) {
                c2995b = null;
            }
            return new C3001b(mo10322v, c2995b, m14317C, true);
        }
        throw C2922j.m13963a();
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        this.f12686m.clear();
        this.f12689p = false;
        try {
            return m14325u(mo10323w(i, c2939a));
        } catch (C2922j unused) {
            this.f12686m.clear();
            this.f12689p = true;
            return m14325u(mo10323w(i, c2939a));
        }
    }

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k, p063c.p118i.p195d.AbstractC2925m
    public void reset() {
        this.f12686m.clear();
        this.f12687n.clear();
    }

    /* renamed from: v */
    C2995b mo10322v(C2939a c2939a, C2996c c2996c, boolean z, boolean z2) {
        int[] mo10289h = mo10289h();
        for (int i = 0; i < mo10289h.length; i++) {
            mo10289h[i] = 0;
        }
        int[] mo10301b = c2996c.mo10301b();
        if (z2) {
            AbstractC2987k.m14239f(c2939a, mo10301b[0], mo10289h);
        } else {
            AbstractC2987k.m14238e(c2939a, mo10301b[1], mo10289h);
            int i2 = 0;
            for (int length = mo10289h.length - 1; i2 < length; length--) {
                int i3 = mo10289h[i2];
                mo10289h[i2] = mo10289h[length];
                mo10289h[length] = i3;
                i2++;
            }
        }
        float m14099d = C2951a.m14099d(mo10289h) / 17.0f;
        float f = (c2996c.mo10301b()[1] - c2996c.mo10301b()[0]) / 15.0f;
        if (Math.abs(m14099d - f) / f <= 0.3f) {
            int[] mo10293l = mo10293l();
            int[] mo10291j = mo10291j();
            float[] mo10294m = mo10294m();
            float[] mo10292k = mo10292k();
            for (int i4 = 0; i4 < mo10289h.length; i4++) {
                float f2 = (mo10289h[i4] * 1.0f) / m14099d;
                int i5 = (int) (0.5f + f2);
                if (i5 <= 0) {
                    if (f2 < 0.3f) {
                        throw C2922j.m13963a();
                    }
                    i5 = 1;
                } else if (i5 > 8) {
                    if (f2 > 8.7f) {
                        throw C2922j.m13963a();
                    }
                    i5 = 8;
                }
                int i6 = i4 / 2;
                if ((i4 & 1) == 0) {
                    mo10293l[i6] = i5;
                    mo10294m[i6] = f2 - i5;
                } else {
                    mo10291j[i6] = i5;
                    mo10292k[i6] = f2 - i5;
                }
            }
            m14321q(17);
            int mo10302c = (((c2996c.mo10302c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i7 = 0;
            int i8 = 0;
            for (int length2 = mo10293l.length - 1; length2 >= 0; length2--) {
                if (m14328z(c2996c, z, z2)) {
                    i7 += mo10293l[length2] * f12684k[mo10302c][length2 * 2];
                }
                i8 += mo10293l[length2];
            }
            int i9 = 0;
            for (int length3 = mo10291j.length - 1; length3 >= 0; length3--) {
                if (m14328z(c2996c, z, z2)) {
                    i9 += mo10291j[length3] * f12684k[mo10302c][(length3 * 2) + 1];
                }
            }
            int i10 = i7 + i9;
            if ((i8 & 1) != 0 || i8 > 13 || i8 < 4) {
                throw C2922j.m13963a();
            }
            int i11 = (13 - i8) / 2;
            int i12 = f12680g[i11];
            return new C2995b((C2999f.m14304b(mo10293l, i12, true) * f12681h[i11]) + C2999f.m14304b(mo10291j, 9 - i12, false) + f12682i[i11], i10);
        }
        throw C2922j.m13963a();
    }

    /* renamed from: w */
    List<C3001b> mo10323w(int i, C2939a c2939a) {
        boolean z = false;
        while (!z) {
            try {
                List<C3001b> list = this.f12686m;
                list.add(mo10321E(c2939a, list, i));
            } catch (C2922j e) {
                if (this.f12686m.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (m14322r()) {
            return this.f12686m;
        }
        boolean z2 = !this.f12687n.isEmpty();
        m14320G(i, false);
        if (z2) {
            List<C3001b> m14324t = m14324t(false);
            if (m14324t != null) {
                return m14324t;
            }
            List<C3001b> m14324t2 = m14324t(true);
            if (m14324t2 != null) {
                return m14324t2;
            }
        }
        throw C2922j.m13963a();
    }
}
