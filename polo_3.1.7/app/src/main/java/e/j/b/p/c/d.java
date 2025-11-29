package e.j.b.p.c;

import com.google.zxing.FormatException;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;

/* compiled from: Version.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: h  reason: collision with root package name */
    public static final d[] f11113h = h();

    /* renamed from: a  reason: collision with root package name */
    public final int f11114a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11115b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11116c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11117d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11118e;

    /* renamed from: f  reason: collision with root package name */
    public final c f11119f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11120g;

    /* compiled from: Version.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f11121a;

        /* renamed from: b  reason: collision with root package name */
        public final int f11122b;

        public int a() {
            return this.f11121a;
        }

        public int b() {
            return this.f11122b;
        }

        public b(int i2, int i3) {
            this.f11121a = i2;
            this.f11122b = i3;
        }
    }

    public d(int i2, int i3, int i4, int i5, int i6, c cVar) {
        b[] a2;
        this.f11114a = i2;
        this.f11115b = i3;
        this.f11116c = i4;
        this.f11117d = i5;
        this.f11118e = i6;
        this.f11119f = cVar;
        int b2 = cVar.b();
        int i7 = 0;
        for (b bVar : cVar.a()) {
            i7 += bVar.a() * (bVar.b() + b2);
        }
        this.f11120g = i7;
    }

    public static d[] h() {
        return new d[]{new d(1, 10, 10, 8, 8, new c(5, new b(1, 3))), new d(2, 12, 12, 10, 10, new c(7, new b(1, 5))), new d(3, 14, 14, 12, 12, new c(10, new b(1, 8))), new d(4, 16, 16, 14, 14, new c(12, new b(1, 12))), new d(5, 18, 18, 16, 16, new c(14, new b(1, 18))), new d(6, 20, 20, 18, 18, new c(18, new b(1, 22))), new d(7, 22, 22, 20, 20, new c(20, new b(1, 30))), new d(8, 24, 24, 22, 22, new c(24, new b(1, 36))), new d(9, 26, 26, 24, 24, new c(28, new b(1, 44))), new d(10, 32, 32, 14, 14, new c(36, new b(1, 62))), new d(11, 36, 36, 16, 16, new c(42, new b(1, 86))), new d(12, 40, 40, 18, 18, new c(48, new b(1, 114))), new d(13, 44, 44, 20, 20, new c(56, new b(1, 144))), new d(14, 48, 48, 22, 22, new c(68, new b(1, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4))), new d(15, 52, 52, 24, 24, new c(42, new b(2, 102))), new d(16, 64, 64, 14, 14, new c(56, new b(2, TbsListener.ErrorCode.NEEDDOWNLOAD_1))), new d(17, 72, 72, 16, 16, new c(36, new b(4, 92))), new d(18, 80, 80, 18, 18, new c(48, new b(4, 114))), new d(19, 88, 88, 20, 20, new c(56, new b(4, 144))), new d(20, 96, 96, 22, 22, new c(68, new b(4, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4))), new d(21, 104, 104, 24, 24, new c(56, new b(6, 136))), new d(22, 120, 120, 18, 18, new c(68, new b(6, 175))), new d(23, 132, 132, 20, 20, new c(62, new b(8, 163))), new d(24, 144, 144, 22, 22, new c(62, new b(8, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED), new b(2, Constants.ERR_PUBLISH_STREAM_NOT_FOUND))), new d(25, 8, 18, 6, 16, new c(7, new b(1, 5))), new d(26, 8, 32, 6, 14, new c(11, new b(1, 10))), new d(27, 12, 26, 10, 24, new c(14, new b(1, 16))), new d(28, 12, 36, 10, 16, new c(18, new b(1, 22))), new d(29, 16, 36, 14, 16, new c(24, new b(1, 32))), new d(30, 16, 48, 14, 22, new c(28, new b(1, 49)))};
    }

    public int a() {
        return this.f11118e;
    }

    public int b() {
        return this.f11117d;
    }

    public c c() {
        return this.f11119f;
    }

    public int d() {
        return this.f11116c;
    }

    public int e() {
        return this.f11115b;
    }

    public int f() {
        return this.f11120g;
    }

    public int g() {
        return this.f11114a;
    }

    public String toString() {
        return String.valueOf(this.f11114a);
    }

    /* compiled from: Version.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f11123a;

        /* renamed from: b  reason: collision with root package name */
        public final b[] f11124b;

        public b[] a() {
            return this.f11124b;
        }

        public int b() {
            return this.f11123a;
        }

        public c(int i2, b bVar) {
            this.f11123a = i2;
            this.f11124b = new b[]{bVar};
        }

        public c(int i2, b bVar, b bVar2) {
            this.f11123a = i2;
            this.f11124b = new b[]{bVar, bVar2};
        }
    }

    public static d a(int i2, int i3) throws FormatException {
        d[] dVarArr;
        if ((i2 & 1) == 0 && (i3 & 1) == 0) {
            for (d dVar : f11113h) {
                if (dVar.f11115b == i2 && dVar.f11116c == i3) {
                    return dVar;
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }
}
