package com.google.zxing.datamatrix.p237a;

import com.google.zxing.FormatException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.datamatrix.a.e */
/* loaded from: classes.dex */
public final class Version {

    /* renamed from: a */
    private static final Version[] f24162a = m12796h();

    /* renamed from: b */
    private final int f24163b;

    /* renamed from: c */
    private final int f24164c;

    /* renamed from: d */
    private final int f24165d;

    /* renamed from: e */
    private final int f24166e;

    /* renamed from: f */
    private final int f24167f;

    /* renamed from: g */
    private final C4278b f24168g;

    /* renamed from: h */
    private final int f24169h;

    private Version(int i, int i2, int i3, int i4, int i5, C4278b bVar) {
        C4277a[] b;
        this.f24163b = i;
        this.f24164c = i2;
        this.f24165d = i3;
        this.f24166e = i4;
        this.f24167f = i5;
        this.f24168g = bVar;
        int a = bVar.m12793a();
        int i6 = 0;
        for (C4277a aVar : bVar.m12792b()) {
            i6 += aVar.m12795a() * (aVar.m12794b() + a);
        }
        this.f24169h = i6;
    }

    /* renamed from: a */
    public int m12804a() {
        return this.f24163b;
    }

    /* renamed from: b */
    public int m12802b() {
        return this.f24164c;
    }

    /* renamed from: c */
    public int m12801c() {
        return this.f24165d;
    }

    /* renamed from: d */
    public int m12800d() {
        return this.f24166e;
    }

    /* renamed from: e */
    public int m12799e() {
        return this.f24167f;
    }

    /* renamed from: f */
    public int m12798f() {
        return this.f24169h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C4278b m12797g() {
        return this.f24168g;
    }

    /* renamed from: a */
    public static Version m12803a(int i, int i2) throws FormatException {
        Version[] eVarArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (Version eVar : f24162a) {
                if (eVar.f24164c == i && eVar.f24165d == i2) {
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
    /* loaded from: classes.dex */
    public static final class C4278b {

        /* renamed from: a */
        private final int f24172a;

        /* renamed from: b */
        private final C4277a[] f24173b;

        private C4278b(int i, C4277a aVar) {
            this.f24172a = i;
            this.f24173b = new C4277a[]{aVar};
        }

        private C4278b(int i, C4277a aVar, C4277a aVar2) {
            this.f24172a = i;
            this.f24173b = new C4277a[]{aVar, aVar2};
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m12793a() {
            return this.f24172a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C4277a[] m12792b() {
            return this.f24173b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* renamed from: com.google.zxing.datamatrix.a.e$a */
    /* loaded from: classes.dex */
    public static final class C4277a {

        /* renamed from: a */
        private final int f24170a;

        /* renamed from: b */
        private final int f24171b;

        private C4277a(int i, int i2) {
            this.f24170a = i;
            this.f24171b = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m12795a() {
            return this.f24170a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public int m12794b() {
            return this.f24171b;
        }
    }

    public String toString() {
        return String.valueOf(this.f24163b);
    }

    /* renamed from: h */
    private static Version[] m12796h() {
        return new Version[]{new Version(1, 10, 10, 8, 8, new C4278b(5, new C4277a(1, 3))), new Version(2, 12, 12, 10, 10, new C4278b(7, new C4277a(1, 5))), new Version(3, 14, 14, 12, 12, new C4278b(10, new C4277a(1, 8))), new Version(4, 16, 16, 14, 14, new C4278b(12, new C4277a(1, 12))), new Version(5, 18, 18, 16, 16, new C4278b(14, new C4277a(1, 18))), new Version(6, 20, 20, 18, 18, new C4278b(18, new C4277a(1, 22))), new Version(7, 22, 22, 20, 20, new C4278b(20, new C4277a(1, 30))), new Version(8, 24, 24, 22, 22, new C4278b(24, new C4277a(1, 36))), new Version(9, 26, 26, 24, 24, new C4278b(28, new C4277a(1, 44))), new Version(10, 32, 32, 14, 14, new C4278b(36, new C4277a(1, 62))), new Version(11, 36, 36, 16, 16, new C4278b(42, new C4277a(1, 86))), new Version(12, 40, 40, 18, 18, new C4278b(48, new C4277a(1, 114))), new Version(13, 44, 44, 20, 20, new C4278b(56, new C4277a(1, IjkMediaMeta.f34438aP))), new Version(14, 48, 48, 22, 22, new C4278b(68, new C4277a(1, 174))), new Version(15, 52, 52, 24, 24, new C4278b(42, new C4277a(2, 102))), new Version(16, 64, 64, 14, 14, new C4278b(56, new C4277a(2, 140))), new Version(17, 72, 72, 16, 16, new C4278b(36, new C4277a(4, 92))), new Version(18, 80, 80, 18, 18, new C4278b(48, new C4277a(4, 114))), new Version(19, 88, 88, 20, 20, new C4278b(56, new C4277a(4, IjkMediaMeta.f34438aP))), new Version(20, 96, 96, 22, 22, new C4278b(68, new C4277a(4, 174))), new Version(21, 104, 104, 24, 24, new C4278b(56, new C4277a(6, 136))), new Version(22, 120, 120, 18, 18, new C4278b(68, new C4277a(6, 175))), new Version(23, 132, 132, 20, 20, new C4278b(62, new C4277a(8, 163))), new Version(24, IjkMediaMeta.f34438aP, IjkMediaMeta.f34438aP, 22, 22, new C4278b(62, new C4277a(8, 156), new C4277a(2, 155))), new Version(25, 8, 18, 6, 16, new C4278b(7, new C4277a(1, 5))), new Version(26, 8, 32, 6, 14, new C4278b(11, new C4277a(1, 10))), new Version(27, 12, 26, 10, 24, new C4278b(14, new C4277a(1, 16))), new Version(28, 12, 36, 10, 16, new C4278b(18, new C4277a(1, 22))), new Version(29, 16, 36, 14, 16, new C4278b(24, new C4277a(1, 32))), new Version(30, 16, 48, 14, 22, new C4278b(28, new C4277a(1, 49)))};
    }
}
