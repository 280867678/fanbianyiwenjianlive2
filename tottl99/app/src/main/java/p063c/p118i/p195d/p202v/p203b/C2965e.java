package p063c.p118i.p195d.p202v.p203b;

import com.arialyy.aria.core.listener.ISchedulers;
import com.taobao.sophix.PatchStatus;
import p063c.p118i.p195d.C2919g;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.d.v.b.e */
/* loaded from: classes.dex */
public final class C2965e {

    /* renamed from: a */
    private static final C2965e[] f12579a = m14157a();

    /* renamed from: b */
    private final int f12580b;

    /* renamed from: c */
    private final int f12581c;

    /* renamed from: d */
    private final int f12582d;

    /* renamed from: e */
    private final int f12583e;

    /* renamed from: f */
    private final int f12584f;

    /* renamed from: g */
    private final C2968c f12585g;

    /* renamed from: h */
    private final int f12586h;

    /* renamed from: c.i.d.v.b.e$b */
    /* loaded from: classes.dex */
    public static final class C2967b {

        /* renamed from: a */
        private final int f12587a;

        /* renamed from: b */
        private final int f12588b;

        private C2967b(int i, int i2) {
            this.f12587a = i;
            this.f12588b = i2;
        }

        /* renamed from: a */
        public int mo10266a() {
            return this.f12587a;
        }

        /* renamed from: b */
        public int mo10267b() {
            return this.f12588b;
        }
    }

    /* renamed from: c.i.d.v.b.e$c */
    /* loaded from: classes.dex */
    public static final class C2968c {

        /* renamed from: a */
        private final int f12589a;

        /* renamed from: b */
        private final C2967b[] f12590b;

        private C2968c(int i, C2967b c2967b) {
            this.f12589a = i;
            this.f12590b = new C2967b[]{c2967b};
        }

        private C2968c(int i, C2967b c2967b, C2967b c2967b2) {
            this.f12589a = i;
            this.f12590b = new C2967b[]{c2967b, c2967b2};
        }

        /* renamed from: a */
        public C2967b[] mo10268a() {
            return this.f12590b;
        }

        /* renamed from: b */
        public int mo10269b() {
            return this.f12589a;
        }
    }

    private C2965e(int i, int i2, int i3, int i4, int i5, C2968c c2968c) {
        C2967b[] mo10268a;
        this.f12580b = i;
        this.f12581c = i2;
        this.f12582d = i3;
        this.f12583e = i4;
        this.f12584f = i5;
        this.f12585g = c2968c;
        int mo10269b = c2968c.mo10269b();
        int i6 = 0;
        for (C2967b c2967b : c2968c.mo10268a()) {
            i6 += c2967b.mo10266a() * (c2967b.mo10267b() + mo10269b);
        }
        this.f12586h = i6;
    }

    /* renamed from: a */
    private static C2965e[] m14157a() {
        return new C2965e[]{new C2965e(1, 10, 10, 8, 8, new C2968c(5, new C2967b(1, 3))), new C2965e(2, 12, 12, 10, 10, new C2968c(7, new C2967b(1, 5))), new C2965e(3, 14, 14, 12, 12, new C2968c(10, new C2967b(1, 8))), new C2965e(4, 16, 16, 14, 14, new C2968c(12, new C2967b(1, 12))), new C2965e(5, 18, 18, 16, 16, new C2968c(14, new C2967b(1, 18))), new C2965e(6, 20, 20, 18, 18, new C2968c(18, new C2967b(1, 22))), new C2965e(7, 22, 22, 20, 20, new C2968c(20, new C2967b(1, 30))), new C2965e(8, 24, 24, 22, 22, new C2968c(24, new C2967b(1, 36))), new C2965e(9, 26, 26, 24, 24, new C2968c(28, new C2967b(1, 44))), new C2965e(10, 32, 32, 14, 14, new C2968c(36, new C2967b(1, 62))), new C2965e(11, 36, 36, 16, 16, new C2968c(42, new C2967b(1, 86))), new C2965e(12, 40, 40, 18, 18, new C2968c(48, new C2967b(1, 114))), new C2965e(13, 44, 44, 20, 20, new C2968c(56, new C2967b(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444))), new C2965e(14, 48, 48, 22, 22, new C2968c(68, new C2967b(1, 174))), new C2965e(15, 52, 52, 24, 24, new C2968c(42, new C2967b(2, 102))), new C2965e(16, 64, 64, 14, 14, new C2968c(56, new C2967b(2, 140))), new C2965e(17, 72, 72, 16, 16, new C2968c(36, new C2967b(4, 92))), new C2965e(18, 80, 80, 18, 18, new C2968c(48, new C2967b(4, 114))), new C2965e(19, 88, 88, 20, 20, new C2968c(56, new C2967b(4, IjkMediaMeta.FF_PROFILE_H264_HIGH_444))), new C2965e(20, 96, 96, 22, 22, new C2968c(68, new C2967b(4, 174))), new C2965e(21, 104, 104, 24, 24, new C2968c(56, new C2967b(6, PatchStatus.CODE_LOAD_LIB_INJECT))), new C2965e(22, 120, 120, 18, 18, new C2968c(68, new C2967b(6, 175))), new C2965e(23, PatchStatus.CODE_LOAD_LIB_CPUABIS, PatchStatus.CODE_LOAD_LIB_CPUABIS, 20, 20, new C2968c(62, new C2967b(8, ISchedulers.SUB_STOP))), new C2965e(24, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, IjkMediaMeta.FF_PROFILE_H264_HIGH_444, 22, 22, new C2968c(62, new C2967b(8, 156), new C2967b(2, 155))), new C2965e(25, 8, 18, 6, 16, new C2968c(7, new C2967b(1, 5))), new C2965e(26, 8, 32, 6, 14, new C2968c(11, new C2967b(1, 10))), new C2965e(27, 12, 26, 10, 24, new C2968c(14, new C2967b(1, 16))), new C2965e(28, 12, 36, 10, 16, new C2968c(18, new C2967b(1, 22))), new C2965e(29, 16, 36, 14, 16, new C2968c(24, new C2967b(1, 32))), new C2965e(30, 16, 48, 14, 22, new C2968c(28, new C2967b(1, 49)))};
    }

    /* renamed from: h */
    public static C2965e m14158h(int i, int i2) {
        C2965e[] c2965eArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (C2965e c2965e : f12579a) {
                if (c2965e.f12581c == i && c2965e.f12582d == i2) {
                    return c2965e;
                }
            }
            throw C2919g.m13951a();
        }
        throw C2919g.m13951a();
    }

    /* renamed from: b */
    public int mo10258b() {
        return this.f12584f;
    }

    /* renamed from: c */
    public int mo10259c() {
        return this.f12583e;
    }

    /* renamed from: d */
    public C2968c mo10260d() {
        return this.f12585g;
    }

    /* renamed from: e */
    public int mo10261e() {
        return this.f12582d;
    }

    /* renamed from: f */
    public int mo10262f() {
        return this.f12581c;
    }

    /* renamed from: g */
    public int mo10263g() {
        return this.f12586h;
    }

    /* renamed from: i */
    public int mo10264i() {
        return this.f12580b;
    }

    public String toString() {
        return String.valueOf(this.f12580b);
    }
}
