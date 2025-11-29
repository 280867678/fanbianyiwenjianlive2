package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;

/* renamed from: com.google.zxing.datamatrix.decoder.d */
/* loaded from: classes4.dex */
public final class C7083d {

    /* renamed from: a */
    private static final C7083d[] f23307a = m46656h();

    /* renamed from: b */
    private final int f23308b;

    /* renamed from: c */
    private final int f23309c;

    /* renamed from: d */
    private final int f23310d;

    /* renamed from: e */
    private final int f23311e;

    /* renamed from: f */
    private final int f23312f;

    /* renamed from: g */
    private final C7086b f23313g;

    /* renamed from: h */
    private final int f23314h;

    private C7083d(int i, int i2, int i3, int i4, int i5, C7086b bVar) {
        C7085a[] b;
        this.f23308b = i;
        this.f23309c = i2;
        this.f23310d = i3;
        this.f23311e = i4;
        this.f23312f = i5;
        this.f23313g = bVar;
        int a = bVar.m46653a();
        int i6 = 0;
        for (C7085a aVar : bVar.m46652b()) {
            i6 += aVar.m46655a() * (aVar.m46654b() + a);
        }
        this.f23314h = i6;
    }

    /* renamed from: a */
    public int m46664a() {
        return this.f23308b;
    }

    /* renamed from: b */
    public int m46662b() {
        return this.f23309c;
    }

    /* renamed from: c */
    public int m46661c() {
        return this.f23310d;
    }

    /* renamed from: d */
    public int m46660d() {
        return this.f23311e;
    }

    /* renamed from: e */
    public int m46659e() {
        return this.f23312f;
    }

    /* renamed from: f */
    public int m46658f() {
        return this.f23314h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C7086b m46657g() {
        return this.f23313g;
    }

    /* renamed from: a */
    public static C7083d m46663a(int i, int i2) throws FormatException {
        C7083d[] dVarArr;
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (C7083d dVar : f23307a) {
                if (dVar.f23309c == i && dVar.f23310d == i2) {
                    return dVar;
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.zxing.datamatrix.decoder.d$b */
    /* loaded from: classes4.dex */
    public static final class C7086b {

        /* renamed from: a */
        private final int f23317a;

        /* renamed from: b */
        private final C7085a[] f23318b;

        private C7086b(int i, C7085a aVar) {
            this.f23317a = i;
            this.f23318b = new C7085a[]{aVar};
        }

        private C7086b(int i, C7085a aVar, C7085a aVar2) {
            this.f23317a = i;
            this.f23318b = new C7085a[]{aVar, aVar2};
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m46653a() {
            return this.f23317a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C7085a[] m46652b() {
            return this.f23318b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.zxing.datamatrix.decoder.d$a */
    /* loaded from: classes4.dex */
    public static final class C7085a {

        /* renamed from: a */
        private final int f23315a;

        /* renamed from: b */
        private final int f23316b;

        private C7085a(int i, int i2) {
            this.f23315a = i;
            this.f23316b = i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m46655a() {
            return this.f23315a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public int m46654b() {
            return this.f23316b;
        }
    }

    public String toString() {
        return String.valueOf(this.f23308b);
    }

    /* renamed from: h */
    private static C7083d[] m46656h() {
        return new C7083d[]{new C7083d(1, 10, 10, 8, 8, new C7086b(5, new C7085a(1, 3))), new C7083d(2, 12, 12, 10, 10, new C7086b(7, new C7085a(1, 5))), new C7083d(3, 14, 14, 12, 12, new C7086b(10, new C7085a(1, 8))), new C7083d(4, 16, 16, 14, 14, new C7086b(12, new C7085a(1, 12))), new C7083d(5, 18, 18, 16, 16, new C7086b(14, new C7085a(1, 18))), new C7083d(6, 20, 20, 18, 18, new C7086b(18, new C7085a(1, 22))), new C7083d(7, 22, 22, 20, 20, new C7086b(20, new C7085a(1, 30))), new C7083d(8, 24, 24, 22, 22, new C7086b(24, new C7085a(1, 36))), new C7083d(9, 26, 26, 24, 24, new C7086b(28, new C7085a(1, 44))), new C7083d(10, 32, 32, 14, 14, new C7086b(36, new C7085a(1, 62))), new C7083d(11, 36, 36, 16, 16, new C7086b(42, new C7085a(1, 86))), new C7083d(12, 40, 40, 18, 18, new C7086b(48, new C7085a(1, 114))), new C7083d(13, 44, 44, 20, 20, new C7086b(56, new C7085a(1, 144))), new C7083d(14, 48, 48, 22, 22, new C7086b(68, new C7085a(1, 174))), new C7083d(15, 52, 52, 24, 24, new C7086b(42, new C7085a(2, 102))), new C7083d(16, 64, 64, 14, 14, new C7086b(56, new C7085a(2, 140))), new C7083d(17, 72, 72, 16, 16, new C7086b(36, new C7085a(4, 92))), new C7083d(18, 80, 80, 18, 18, new C7086b(48, new C7085a(4, 114))), new C7083d(19, 88, 88, 20, 20, new C7086b(56, new C7085a(4, 144))), new C7083d(20, 96, 96, 22, 22, new C7086b(68, new C7085a(4, 174))), new C7083d(21, 104, 104, 24, 24, new C7086b(56, new C7085a(6, Opcodes.FLOAT_TO_LONG))), new C7083d(22, 120, 120, 18, 18, new C7086b(68, new C7085a(6, 175))), new C7083d(23, Opcodes.LONG_TO_INT, Opcodes.LONG_TO_INT, 20, 20, new C7086b(62, new C7085a(8, 163))), new C7083d(24, 144, 144, 22, 22, new C7086b(62, new C7085a(8, 156), new C7085a(2, 155))), new C7083d(25, 8, 18, 6, 16, new C7086b(7, new C7085a(1, 5))), new C7083d(26, 8, 32, 6, 14, new C7086b(11, new C7085a(1, 10))), new C7083d(27, 12, 26, 10, 24, new C7086b(14, new C7085a(1, 16))), new C7083d(28, 12, 36, 10, 16, new C7086b(18, new C7085a(1, 22))), new C7083d(29, 16, 36, 14, 16, new C7086b(24, new C7085a(1, 32))), new C7083d(30, 16, 48, 14, 22, new C7086b(28, new C7085a(1, 49)))};
    }
}
