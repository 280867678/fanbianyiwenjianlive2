package p063c.p118i.p195d.p202v.p203b;

import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import p063c.p118i.p195d.C2937g;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.d.v.b.e */
/* loaded from: classes.dex */
public final class C2983e {

    /* renamed from: a */
    private static final C2983e[] f12585a = m15564a();

    /* renamed from: b */
    private final int f12586b;

    /* renamed from: c */
    private final int f12587c;

    /* renamed from: d */
    private final int f12588d;

    /* renamed from: e */
    private final int f12589e;

    /* renamed from: f */
    private final int f12590f;

    /* renamed from: g */
    private final C2986c f12591g;

    /* renamed from: h */
    private final int f12592h;

    /* renamed from: c.i.d.v.b.e$b */
    /* loaded from: classes.dex */
    public static final class C2985b {

        /* renamed from: a */
        private final int f12593a;

        /* renamed from: b */
        private final int f12594b;

        private C2985b(int i, int i2) {
            this.f12593a = i;
            this.f12594b = i2;
        }

        /* renamed from: a */
        public int m15555a() {
            return this.f12593a;
        }

        /* renamed from: b */
        public int m15554b() {
            return this.f12594b;
        }
    }

    /* renamed from: c.i.d.v.b.e$c */
    /* loaded from: classes.dex */
    public static final class C2986c {

        /* renamed from: a */
        private final int f12595a;

        /* renamed from: b */
        private final C2985b[] f12596b;

        private C2986c(int i, C2985b c2985b) {
            this.f12595a = i;
            this.f12596b = new C2985b[]{c2985b};
        }

        private C2986c(int i, C2985b c2985b, C2985b c2985b2) {
            this.f12595a = i;
            this.f12596b = new C2985b[]{c2985b, c2985b2};
        }

        /* renamed from: a */
        public C2985b[] m15553a() {
            return this.f12596b;
        }

        /* renamed from: b */
        public int m15552b() {
            return this.f12595a;
        }
    }

    private C2983e(int i, int i2, int i3, int i4, int i5, C2986c c2986c) {
        C2985b[] m15553a;
        this.f12586b = i;
        this.f12587c = i2;
        this.f12588d = i3;
        this.f12589e = i4;
        this.f12590f = i5;
        this.f12591g = c2986c;
        int m15552b = c2986c.m15552b();
        int i6 = 0;
        for (C2985b c2985b : c2986c.m15553a()) {
            i6 += c2985b.m15555a() * (c2985b.m15554b() + m15552b);
        }
        this.f12592h = i6;
    }

    /* renamed from: a */
    private static C2983e[] m15564a() {
        return new C2983e[]{new C2983e(1, 10, 10, 8, 8, new C2986c(5, new C2985b(1, 3))), new C2983e(2, 12, 12, 10, 10, new C2986c(7, new C2985b(1, 5))), new C2983e(3, 14, 14, 12, 12, new C2986c(10, new C2985b(1, 8))), new C2983e(4, 16, 16, 14, 14, new C2986c(12, new C2985b(1, 12))), new C2983e(5, 18, 18, 16, 16, new C2986c(14, new C2985b(1, 18))), new C2983e(6, 20, 20, 18, 18, new C2986c(18, new C2985b(1, 22))), new C2983e(7, 22, 22, 20, 20, new C2986c(20, new C2985b(1, 30))), new C2983e(8, 24, 24, 22, 22, new C2986c(24, new C2985b(1, 36))), new C2983e(9, 26, 26, 24, 24, new C2986c(28, new C2985b(1, 44))), new C2983e(10, 32, 32, 14, 14, new C2986c(36, new C2985b(1, 62))), new C2983e(11, 36, 36, 16, 16, new C2986c(42, new C2985b(1, 86))), new C2983e(12, 40, 40, 18, 18, new C2986c(48, new C2985b(1, 114))), new C2983e(13, 44, 44, 20, 20, new C2986c(56, new C2985b(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444))), new C2983e(14, 48, 48, 22, 22, new C2986c(68, new C2985b(1, 174))), new C2983e(15, 52, 52, 24, 24, new C2986c(42, new C2985b(2, 102))), new C2983e(16, 64, 64, 14, 14, new C2986c(56, new C2985b(2, 140))), new C2983e(17, 72, 72, 16, 16, new C2986c(36, new C2985b(4, 92))), new C2983e(18, 80, 80, 18, 18, new C2986c(48, new C2985b(4, 114))), new C2983e(19, 88, 88, 20, 20, new C2986c(56, new C2985b(4, IjkMediaMeta.FF_PROFILE_H264_HIGH_444))), new C2983e(20, 96, 96, 22, 22, new C2986c(68, new C2985b(4, 174))), new C2983e(21, 104, 104, 24, 24, new C2986c(56, new C2985b(6, PatchStatus.CODE_LOAD_LIB_INJECT))), new C2983e(22, 120, 120, 18, 18, new C2986c(68, new C2985b(6, 175))), new C2983e(23, PatchStatus.CODE_LOAD_LIB_CPUABIS, PatchStatus.CODE_LOAD_LIB_CPUABIS, 20, 20, new C2986c(62, new C2985b(8, ISchedulers.SUB_STOP))), new C2983e(24, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 22, 22, new C2986c(62, new C2985b(8, 156), new C2985b(2, 155))), new C2983e(25, 8, 18, 6, 16, new C2986c(7, new C2985b(1, 5))), new C2983e(26, 8, 32, 6, 14, new C2986c(11, new C2985b(1, 10))), new C2983e(27, 12, 26, 10, 24, new C2986c(14, new C2985b(1, 16))), new C2983e(28, 12, 36, 10, 16, new C2986c(18, new C2985b(1, 22))), new C2983e(29, 16, 36, 14, 16, new C2986c(24, new C2985b(1, 32))), new C2983e(30, 16, 48, 14, 22, new C2986c(28, new C2985b(1, 49)))};
    }

    /* renamed from: h */
    public static C2983e m15557h(int i, int i2) {
        C2983e[] c2983eArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (C2983e c2983e : f12585a) {
                if (c2983e.f12587c == i && c2983e.f12588d == i2) {
                    return c2983e;
                }
            }
            throw C2937g.m15758a();
        }
        throw C2937g.m15758a();
    }

    /* renamed from: b */
    public int m15563b() {
        return this.f12590f;
    }

    /* renamed from: c */
    public int m15562c() {
        return this.f12589e;
    }

    /* renamed from: d */
    public C2986c m15561d() {
        return this.f12591g;
    }

    /* renamed from: e */
    public int m15560e() {
        return this.f12588d;
    }

    /* renamed from: f */
    public int m15559f() {
        return this.f12587c;
    }

    /* renamed from: g */
    public int m15558g() {
        return this.f12592h;
    }

    /* renamed from: i */
    public int m15556i() {
        return this.f12586b;
    }

    public String toString() {
        return String.valueOf(this.f12586b);
    }
}
