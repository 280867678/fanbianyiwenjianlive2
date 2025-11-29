package p067e.p170j.p222b.p229p.p230c;

import com.google.zxing.FormatException;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;

/* renamed from: e.j.b.p.c.d */
/* loaded from: classes.dex */
public final class Version {

    /* renamed from: h */
    public static final Version[] f16741h = m5709h();

    /* renamed from: a */
    public final int f16742a;

    /* renamed from: b */
    public final int f16743b;

    /* renamed from: c */
    public final int f16744c;

    /* renamed from: d */
    public final int f16745d;

    /* renamed from: e */
    public final int f16746e;

    /* renamed from: f */
    public final C4677c f16747f;

    /* renamed from: g */
    public final int f16748g;

    /* compiled from: Version.java */
    /* renamed from: e.j.b.p.c.d$b */
    /* loaded from: classes.dex */
    public static final class C4676b {

        /* renamed from: a */
        public final int f16749a;

        /* renamed from: b */
        public final int f16750b;

        /* renamed from: a */
        public int m5708a() {
            return this.f16749a;
        }

        /* renamed from: b */
        public int m5707b() {
            return this.f16750b;
        }

        public C4676b(int i, int i2) {
            this.f16749a = i;
            this.f16750b = i2;
        }
    }

    public Version(int i, int i2, int i3, int i4, int i5, C4677c cVar) {
        C4676b[] a;
        this.f16742a = i;
        this.f16743b = i2;
        this.f16744c = i3;
        this.f16745d = i4;
        this.f16746e = i5;
        this.f16747f = cVar;
        int b = cVar.m5705b();
        int i6 = 0;
        for (C4676b bVar : cVar.m5706a()) {
            i6 += bVar.m5708a() * (bVar.m5707b() + b);
        }
        this.f16748g = i6;
    }

    /* renamed from: h */
    public static Version[] m5709h() {
        return new Version[]{new Version(1, 10, 10, 8, 8, new C4677c(5, new C4676b(1, 3))), new Version(2, 12, 12, 10, 10, new C4677c(7, new C4676b(1, 5))), new Version(3, 14, 14, 12, 12, new C4677c(10, new C4676b(1, 8))), new Version(4, 16, 16, 14, 14, new C4677c(12, new C4676b(1, 12))), new Version(5, 18, 18, 16, 16, new C4677c(14, new C4676b(1, 18))), new Version(6, 20, 20, 18, 18, new C4677c(18, new C4676b(1, 22))), new Version(7, 22, 22, 20, 20, new C4677c(20, new C4676b(1, 30))), new Version(8, 24, 24, 22, 22, new C4677c(24, new C4676b(1, 36))), new Version(9, 26, 26, 24, 24, new C4677c(28, new C4676b(1, 44))), new Version(10, 32, 32, 14, 14, new C4677c(36, new C4676b(1, 62))), new Version(11, 36, 36, 16, 16, new C4677c(42, new C4676b(1, 86))), new Version(12, 40, 40, 18, 18, new C4677c(48, new C4676b(1, 114))), new Version(13, 44, 44, 20, 20, new C4677c(56, new C4676b(1, 144))), new Version(14, 48, 48, 22, 22, new C4677c(68, new C4676b(1, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4))), new Version(15, 52, 52, 24, 24, new C4677c(42, new C4676b(2, 102))), new Version(16, 64, 64, 14, 14, new C4677c(56, new C4676b(2, TbsListener.ErrorCode.NEEDDOWNLOAD_1))), new Version(17, 72, 72, 16, 16, new C4677c(36, new C4676b(4, 92))), new Version(18, 80, 80, 18, 18, new C4677c(48, new C4676b(4, 114))), new Version(19, 88, 88, 20, 20, new C4677c(56, new C4676b(4, 144))), new Version(20, 96, 96, 22, 22, new C4677c(68, new C4676b(4, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4))), new Version(21, 104, 104, 24, 24, new C4677c(56, new C4676b(6, 136))), new Version(22, 120, 120, 18, 18, new C4677c(68, new C4676b(6, 175))), new Version(23, 132, 132, 20, 20, new C4677c(62, new C4676b(8, 163))), new Version(24, 144, 144, 22, 22, new C4677c(62, new C4676b(8, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED), new C4676b(2, Constants.ERR_PUBLISH_STREAM_NOT_FOUND))), new Version(25, 8, 18, 6, 16, new C4677c(7, new C4676b(1, 5))), new Version(26, 8, 32, 6, 14, new C4677c(11, new C4676b(1, 10))), new Version(27, 12, 26, 10, 24, new C4677c(14, new C4676b(1, 16))), new Version(28, 12, 36, 10, 16, new C4677c(18, new C4676b(1, 22))), new Version(29, 16, 36, 14, 16, new C4677c(24, new C4676b(1, 32))), new Version(30, 16, 48, 14, 22, new C4677c(28, new C4676b(1, 49)))};
    }

    /* renamed from: a */
    public int m5717a() {
        return this.f16746e;
    }

    /* renamed from: b */
    public int m5715b() {
        return this.f16745d;
    }

    /* renamed from: c */
    public C4677c m5714c() {
        return this.f16747f;
    }

    /* renamed from: d */
    public int m5713d() {
        return this.f16744c;
    }

    /* renamed from: e */
    public int m5712e() {
        return this.f16743b;
    }

    /* renamed from: f */
    public int m5711f() {
        return this.f16748g;
    }

    /* renamed from: g */
    public int m5710g() {
        return this.f16742a;
    }

    public String toString() {
        return String.valueOf(this.f16742a);
    }

    /* compiled from: Version.java */
    /* renamed from: e.j.b.p.c.d$c */
    /* loaded from: classes.dex */
    public static final class C4677c {

        /* renamed from: a */
        public final int f16751a;

        /* renamed from: b */
        public final C4676b[] f16752b;

        /* renamed from: a */
        public C4676b[] m5706a() {
            return this.f16752b;
        }

        /* renamed from: b */
        public int m5705b() {
            return this.f16751a;
        }

        public C4677c(int i, C4676b bVar) {
            this.f16751a = i;
            this.f16752b = new C4676b[]{bVar};
        }

        public C4677c(int i, C4676b bVar, C4676b bVar2) {
            this.f16751a = i;
            this.f16752b = new C4676b[]{bVar, bVar2};
        }
    }

    /* renamed from: a */
    public static Version m5716a(int i, int i2) throws FormatException {
        Version[] dVarArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (Version dVar : f16741h) {
                if (dVar.f16743b == i && dVar.f16744c == i2) {
                    return dVar;
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }
}
