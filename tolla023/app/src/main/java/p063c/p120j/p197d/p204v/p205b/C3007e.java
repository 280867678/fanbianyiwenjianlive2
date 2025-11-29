package p063c.p120j.p197d.p204v.p205b;

import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import p063c.p120j.p197d.C2961g;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.d.v.b.e */
/* loaded from: classes.dex */
public final class C3007e {

    /* renamed from: a */
    private static final C3007e[] f12613a = m16571a();

    /* renamed from: b */
    private final int f12614b;

    /* renamed from: c */
    private final int f12615c;

    /* renamed from: d */
    private final int f12616d;

    /* renamed from: e */
    private final int f12617e;

    /* renamed from: f */
    private final int f12618f;

    /* renamed from: g */
    private final C3010c f12619g;

    /* renamed from: h */
    private final int f12620h;

    /* renamed from: c.j.d.v.b.e$b */
    /* loaded from: classes.dex */
    public static final class C3009b {

        /* renamed from: a */
        private final int f12621a;

        /* renamed from: b */
        private final int f12622b;

        private C3009b(int i, int i2) {
            this.f12621a = i;
            this.f12622b = i2;
        }

        /* renamed from: a */
        public int m16562a() {
            return this.f12621a;
        }

        /* renamed from: b */
        public int m16561b() {
            return this.f12622b;
        }
    }

    /* renamed from: c.j.d.v.b.e$c */
    /* loaded from: classes.dex */
    public static final class C3010c {

        /* renamed from: a */
        private final int f12623a;

        /* renamed from: b */
        private final C3009b[] f12624b;

        private C3010c(int i, C3009b c3009b) {
            this.f12623a = i;
            this.f12624b = new C3009b[]{c3009b};
        }

        private C3010c(int i, C3009b c3009b, C3009b c3009b2) {
            this.f12623a = i;
            this.f12624b = new C3009b[]{c3009b, c3009b2};
        }

        /* renamed from: a */
        public C3009b[] m16560a() {
            return this.f12624b;
        }

        /* renamed from: b */
        public int m16559b() {
            return this.f12623a;
        }
    }

    private C3007e(int i, int i2, int i3, int i4, int i5, C3010c c3010c) {
        C3009b[] m16560a;
        this.f12614b = i;
        this.f12615c = i2;
        this.f12616d = i3;
        this.f12617e = i4;
        this.f12618f = i5;
        this.f12619g = c3010c;
        int m16559b = c3010c.m16559b();
        int i6 = 0;
        for (C3009b c3009b : c3010c.m16560a()) {
            i6 += c3009b.m16562a() * (c3009b.m16561b() + m16559b);
        }
        this.f12620h = i6;
    }

    /* renamed from: a */
    private static C3007e[] m16571a() {
        return new C3007e[]{new C3007e(1, 10, 10, 8, 8, new C3010c(5, new C3009b(1, 3))), new C3007e(2, 12, 12, 10, 10, new C3010c(7, new C3009b(1, 5))), new C3007e(3, 14, 14, 12, 12, new C3010c(10, new C3009b(1, 8))), new C3007e(4, 16, 16, 14, 14, new C3010c(12, new C3009b(1, 12))), new C3007e(5, 18, 18, 16, 16, new C3010c(14, new C3009b(1, 18))), new C3007e(6, 20, 20, 18, 18, new C3010c(18, new C3009b(1, 22))), new C3007e(7, 22, 22, 20, 20, new C3010c(20, new C3009b(1, 30))), new C3007e(8, 24, 24, 22, 22, new C3010c(24, new C3009b(1, 36))), new C3007e(9, 26, 26, 24, 24, new C3010c(28, new C3009b(1, 44))), new C3007e(10, 32, 32, 14, 14, new C3010c(36, new C3009b(1, 62))), new C3007e(11, 36, 36, 16, 16, new C3010c(42, new C3009b(1, 86))), new C3007e(12, 40, 40, 18, 18, new C3010c(48, new C3009b(1, 114))), new C3007e(13, 44, 44, 20, 20, new C3010c(56, new C3009b(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444))), new C3007e(14, 48, 48, 22, 22, new C3010c(68, new C3009b(1, 174))), new C3007e(15, 52, 52, 24, 24, new C3010c(42, new C3009b(2, 102))), new C3007e(16, 64, 64, 14, 14, new C3010c(56, new C3009b(2, 140))), new C3007e(17, 72, 72, 16, 16, new C3010c(36, new C3009b(4, 92))), new C3007e(18, 80, 80, 18, 18, new C3010c(48, new C3009b(4, 114))), new C3007e(19, 88, 88, 20, 20, new C3010c(56, new C3009b(4, IjkMediaMeta.FF_PROFILE_H264_HIGH_444))), new C3007e(20, 96, 96, 22, 22, new C3010c(68, new C3009b(4, 174))), new C3007e(21, 104, 104, 24, 24, new C3010c(56, new C3009b(6, PatchStatus.CODE_LOAD_LIB_INJECT))), new C3007e(22, 120, 120, 18, 18, new C3010c(68, new C3009b(6, 175))), new C3007e(23, PatchStatus.CODE_LOAD_LIB_CPUABIS, PatchStatus.CODE_LOAD_LIB_CPUABIS, 20, 20, new C3010c(62, new C3009b(8, ISchedulers.SUB_STOP))), new C3007e(24, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 22, 22, new C3010c(62, new C3009b(8, 156), new C3009b(2, 155))), new C3007e(25, 8, 18, 6, 16, new C3010c(7, new C3009b(1, 5))), new C3007e(26, 8, 32, 6, 14, new C3010c(11, new C3009b(1, 10))), new C3007e(27, 12, 26, 10, 24, new C3010c(14, new C3009b(1, 16))), new C3007e(28, 12, 36, 10, 16, new C3010c(18, new C3009b(1, 22))), new C3007e(29, 16, 36, 14, 16, new C3010c(24, new C3009b(1, 32))), new C3007e(30, 16, 48, 14, 22, new C3010c(28, new C3009b(1, 49)))};
    }

    /* renamed from: h */
    public static C3007e m16564h(int i, int i2) {
        C3007e[] c3007eArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (C3007e c3007e : f12613a) {
                if (c3007e.f12615c == i && c3007e.f12616d == i2) {
                    return c3007e;
                }
            }
            throw C2961g.m16765a();
        }
        throw C2961g.m16765a();
    }

    /* renamed from: b */
    public int m16570b() {
        return this.f12618f;
    }

    /* renamed from: c */
    public int m16569c() {
        return this.f12617e;
    }

    /* renamed from: d */
    public C3010c m16568d() {
        return this.f12619g;
    }

    /* renamed from: e */
    public int m16567e() {
        return this.f12616d;
    }

    /* renamed from: f */
    public int m16566f() {
        return this.f12615c;
    }

    /* renamed from: g */
    public int m16565g() {
        return this.f12620h;
    }

    /* renamed from: i */
    public int m16563i() {
        return this.f12614b;
    }

    public String toString() {
        return String.valueOf(this.f12614b);
    }
}
