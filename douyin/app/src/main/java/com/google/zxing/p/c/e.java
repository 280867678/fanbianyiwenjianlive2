package com.google.zxing.p.c;

import com.google.zxing.FormatException;
import tv.danmaku.ijk.media.player.i;

/* compiled from: Version.java */
/* loaded from: classes2.dex */
public final class e {
    private static final e[] h = h();

    /* renamed from: a  reason: collision with root package name */
    private final int f7470a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7471b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7472c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7473d;
    private final int e;
    private final c f;
    private final int g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f7474a;

        /* renamed from: b  reason: collision with root package name */
        private final int f7475b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public int a() {
            return this.f7474a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int b() {
            return this.f7475b;
        }

        private b(int i, int i2) {
            this.f7474a = i;
            this.f7475b = i2;
        }
    }

    private e(int i, int i2, int i3, int i4, int i5, c cVar) {
        b[] a2;
        this.f7470a = i;
        this.f7471b = i2;
        this.f7472c = i3;
        this.f7473d = i4;
        this.e = i5;
        this.f = cVar;
        int b2 = cVar.b();
        int i6 = 0;
        for (b bVar : cVar.a()) {
            i6 += bVar.a() * (bVar.b() + b2);
        }
        this.g = i6;
    }

    private static e[] h() {
        return new e[]{new e(1, 10, 10, 8, 8, new c(5, new b(1, 3))), new e(2, 12, 12, 10, 10, new c(7, new b(1, 5))), new e(3, 14, 14, 12, 12, new c(10, new b(1, 8))), new e(4, 16, 16, 14, 14, new c(12, new b(1, 12))), new e(5, 18, 18, 16, 16, new c(14, new b(1, 18))), new e(6, 20, 20, 18, 18, new c(18, new b(1, 22))), new e(7, 22, 22, 20, 20, new c(20, new b(1, 30))), new e(8, 24, 24, 22, 22, new c(24, new b(1, 36))), new e(9, 26, 26, 24, 24, new c(28, new b(1, 44))), new e(10, 32, 32, 14, 14, new c(36, new b(1, 62))), new e(11, 36, 36, 16, 16, new c(42, new b(1, 86))), new e(12, 40, 40, 18, 18, new c(48, new b(1, 114))), new e(13, 44, 44, 20, 20, new c(56, new b(1, i.X0))), new e(14, 48, 48, 22, 22, new c(68, new b(1, 174))), new e(15, 52, 52, 24, 24, new c(42, new b(2, 102))), new e(16, 64, 64, 14, 14, new c(56, new b(2, 140))), new e(17, 72, 72, 16, 16, new c(36, new b(4, 92))), new e(18, 80, 80, 18, 18, new c(48, new b(4, 114))), new e(19, 88, 88, 20, 20, new c(56, new b(4, i.X0))), new e(20, 96, 96, 22, 22, new c(68, new b(4, 174))), new e(21, 104, 104, 24, 24, new c(56, new b(6, 136))), new e(22, 120, 120, 18, 18, new c(68, new b(6, 175))), new e(23, 132, 132, 20, 20, new c(62, new b(8, 163))), new e(24, i.X0, i.X0, 22, 22, new c(62, new b(8, 156), new b(2, 155))), new e(25, 8, 18, 6, 16, new c(7, new b(1, 5))), new e(26, 8, 32, 6, 14, new c(11, new b(1, 10))), new e(27, 12, 26, 10, 24, new c(14, new b(1, 16))), new e(28, 12, 36, 10, 16, new c(18, new b(1, 22))), new e(29, 16, 36, 14, 16, new c(24, new b(1, 32))), new e(30, 16, 48, 14, 22, new c(28, new b(1, 49)))};
    }

    public int a() {
        return this.e;
    }

    public int b() {
        return this.f7473d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.f;
    }

    public int d() {
        return this.f7472c;
    }

    public int e() {
        return this.f7471b;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return this.f7470a;
    }

    public String toString() {
        return String.valueOf(this.f7470a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Version.java */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f7476a;

        /* renamed from: b  reason: collision with root package name */
        private final b[] f7477b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b[] a() {
            return this.f7477b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int b() {
            return this.f7476a;
        }

        private c(int i, b bVar) {
            this.f7476a = i;
            this.f7477b = new b[]{bVar};
        }

        private c(int i, b bVar, b bVar2) {
            this.f7476a = i;
            this.f7477b = new b[]{bVar, bVar2};
        }
    }

    public static e a(int i, int i2) throws FormatException {
        e[] eVarArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (e eVar : h) {
                if (eVar.f7471b == i && eVar.f7472c == i2) {
                    return eVar;
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }
}
