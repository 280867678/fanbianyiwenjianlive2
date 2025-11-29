package com.google.zxing.datamatrix.p257a;

import com.google.zxing.FormatException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.datamatrix.a.e */
/* loaded from: classes2.dex */
public final class Version {

    /* renamed from: a */
    private static final Version[] f26188a = m15381h();

    /* renamed from: b */
    private final int f26189b;

    /* renamed from: c */
    private final int f26190c;

    /* renamed from: d */
    private final int f26191d;

    /* renamed from: e */
    private final int f26192e;

    /* renamed from: f */
    private final int f26193f;

    /* renamed from: g */
    private final C4641b f26194g;

    /* renamed from: h */
    private final int f26195h;

    private Version(int i, int i2, int i3, int i4, int i5, C4641b bVar) {
        C4640a[] b;
        this.f26189b = i;
        this.f26190c = i2;
        this.f26191d = i3;
        this.f26192e = i4;
        this.f26193f = i5;
        this.f26194g = bVar;
        int a = bVar.m15378a();
        int i6 = 0;
        for (C4640a aVar : bVar.m15377b()) {
            i6 += aVar.m15380a() * (aVar.m15379b() + a);
        }
        this.f26195h = i6;
    }

    /* renamed from: a */
    public int m15389a() {
        return this.f26189b;
    }

    /* renamed from: b */
    public int m15387b() {
        return this.f26190c;
    }

    /* renamed from: c */
    public int m15386c() {
        return this.f26191d;
    }

    /* renamed from: d */
    public int m15385d() {
        return this.f26192e;
    }

    /* renamed from: e */
    public int m15384e() {
        return this.f26193f;
    }

    /* renamed from: f */
    public int m15383f() {
        return this.f26195h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C4641b m15382g() {
        return this.f26194g;
    }

    /* renamed from: a */
    public static Version m15388a(int i, int i2) throws FormatException {
        Version[] eVarArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (Version eVar : f26188a) {
                if (eVar.f26190c == i && eVar.f26191d == i2) {
                    return eVar;
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* renamed from: com.google.zxing.datamatrix.a.e$b */
    /* loaded from: classes2.dex */
    public static final class C4641b {

        /* renamed from: a */
        private final int f26198a;

        /* renamed from: b */
        private final C4640a[] f26199b;

        private C4641b(int i, C4640a aVar) {
            this.f26198a = i;
            this.f26199b = new C4640a[]{aVar};
        }

        private C4641b(int i, C4640a aVar, C4640a aVar2) {
            this.f26198a = i;
            this.f26199b = new C4640a[]{aVar, aVar2};
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m15378a() {
            return this.f26198a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C4640a[] m15377b() {
            return this.f26199b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* renamed from: com.google.zxing.datamatrix.a.e$a */
    /* loaded from: classes2.dex */
    public static final class C4640a {

        /* renamed from: a */
        private final int f26196a;

        /* renamed from: b */
        private final int f26197b;

        private C4640a(int i, int i2) {
            this.f26196a = i;
            this.f26197b = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m15380a() {
            return this.f26196a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public int m15379b() {
            return this.f26197b;
        }
    }

    public String toString() {
        return String.valueOf(this.f26189b);
    }

    /* renamed from: h */
    private static Version[] m15381h() {
        return new Version[]{new Version(1, 10, 10, 8, 8, new C4641b(5, new C4640a(1, 3))), new Version(2, 12, 12, 10, 10, new C4641b(7, new C4640a(1, 5))), new Version(3, 14, 14, 12, 12, new C4641b(10, new C4640a(1, 8))), new Version(4, 16, 16, 14, 14, new C4641b(12, new C4640a(1, 12))), new Version(5, 18, 18, 16, 16, new C4641b(14, new C4640a(1, 18))), new Version(6, 20, 20, 18, 18, new C4641b(18, new C4640a(1, 22))), new Version(7, 22, 22, 20, 20, new C4641b(20, new C4640a(1, 30))), new Version(8, 24, 24, 22, 22, new C4641b(24, new C4640a(1, 36))), new Version(9, 26, 26, 24, 24, new C4641b(28, new C4640a(1, 44))), new Version(10, 32, 32, 14, 14, new C4641b(36, new C4640a(1, 62))), new Version(11, 36, 36, 16, 16, new C4641b(42, new C4640a(1, 86))), new Version(12, 40, 40, 18, 18, new C4641b(48, new C4640a(1, 114))), new Version(13, 44, 44, 20, 20, new C4641b(56, new C4640a(1, IjkMediaMeta.f37956aP))), new Version(14, 48, 48, 22, 22, new C4641b(68, new C4640a(1, 174))), new Version(15, 52, 52, 24, 24, new C4641b(42, new C4640a(2, 102))), new Version(16, 64, 64, 14, 14, new C4641b(56, new C4640a(2, 140))), new Version(17, 72, 72, 16, 16, new C4641b(36, new C4640a(4, 92))), new Version(18, 80, 80, 18, 18, new C4641b(48, new C4640a(4, 114))), new Version(19, 88, 88, 20, 20, new C4641b(56, new C4640a(4, IjkMediaMeta.f37956aP))), new Version(20, 96, 96, 22, 22, new C4641b(68, new C4640a(4, 174))), new Version(21, 104, 104, 24, 24, new C4641b(56, new C4640a(6, 136))), new Version(22, 120, 120, 18, 18, new C4641b(68, new C4640a(6, 175))), new Version(23, 132, 132, 20, 20, new C4641b(62, new C4640a(8, 163))), new Version(24, IjkMediaMeta.f37956aP, IjkMediaMeta.f37956aP, 22, 22, new C4641b(62, new C4640a(8, 156), new C4640a(2, 155))), new Version(25, 8, 18, 6, 16, new C4641b(7, new C4640a(1, 5))), new Version(26, 8, 32, 6, 14, new C4641b(11, new C4640a(1, 10))), new Version(27, 12, 26, 10, 24, new C4641b(14, new C4640a(1, 16))), new Version(28, 12, 36, 10, 16, new C4641b(18, new C4640a(1, 22))), new Version(29, 16, 36, 14, 16, new C4641b(24, new C4640a(1, 32))), new Version(30, 16, 48, 14, 22, new C4641b(28, new C4640a(1, 49)))};
    }
}
