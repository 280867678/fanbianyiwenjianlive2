package com.google.zxing.datamatrix.decoder;

import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public final class Version {

    /* renamed from: a */
    public static final Version[] f28251a = m15096a();

    /* renamed from: b */
    public final int f28252b;

    /* renamed from: c */
    public final int f28253c;

    /* renamed from: d */
    public final int f28254d;

    /* renamed from: e */
    public final int f28255e;

    /* renamed from: f */
    public final int f28256f;

    /* renamed from: g */
    public final ECBlocks f28257g;

    /* renamed from: h */
    public final int f28258h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ECB {

        /* renamed from: a */
        public final int f28259a;

        /* renamed from: b */
        public final int f28260b;

        /* renamed from: a */
        public int m15095a() {
            return this.f28259a;
        }

        /* renamed from: b */
        public int m15094b() {
            return this.f28260b;
        }

        public ECB(int i, int i2) {
            this.f28259a = i;
            this.f28260b = i2;
        }
    }

    public Version(int i, int i2, int i3, int i4, int i5, ECBlocks eCBlocks) {
        ECB[] a;
        this.f28252b = i;
        this.f28253c = i2;
        this.f28254d = i3;
        this.f28255e = i4;
        this.f28256f = i5;
        this.f28257g = eCBlocks;
        int b = eCBlocks.m15092b();
        int i6 = 0;
        for (ECB ecb : eCBlocks.m15093a()) {
            i6 += ecb.m15095a() * (ecb.m15094b() + b);
        }
        this.f28258h = i6;
    }

    /* renamed from: a */
    public static Version[] m15096a() {
        return new Version[]{new Version(1, 10, 10, 8, 8, new ECBlocks(5, new ECB(1, 3))), new Version(2, 12, 12, 10, 10, new ECBlocks(7, new ECB(1, 5))), new Version(3, 14, 14, 12, 12, new ECBlocks(10, new ECB(1, 8))), new Version(4, 16, 16, 14, 14, new ECBlocks(12, new ECB(1, 12))), new Version(5, 18, 18, 16, 16, new ECBlocks(14, new ECB(1, 18))), new Version(6, 20, 20, 18, 18, new ECBlocks(18, new ECB(1, 22))), new Version(7, 22, 22, 20, 20, new ECBlocks(20, new ECB(1, 30))), new Version(8, 24, 24, 22, 22, new ECBlocks(24, new ECB(1, 36))), new Version(9, 26, 26, 24, 24, new ECBlocks(28, new ECB(1, 44))), new Version(10, 32, 32, 14, 14, new ECBlocks(36, new ECB(1, 62))), new Version(11, 36, 36, 16, 16, new ECBlocks(42, new ECB(1, 86))), new Version(12, 40, 40, 18, 18, new ECBlocks(48, new ECB(1, 114))), new Version(13, 44, 44, 20, 20, new ECBlocks(56, new ECB(1, 144))), new Version(14, 48, 48, 22, 22, new ECBlocks(68, new ECB(1, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4))), new Version(15, 52, 52, 24, 24, new ECBlocks(42, new ECB(2, 102))), new Version(16, 64, 64, 14, 14, new ECBlocks(56, new ECB(2, TbsListener.ErrorCode.NEEDDOWNLOAD_1))), new Version(17, 72, 72, 16, 16, new ECBlocks(36, new ECB(4, 92))), new Version(18, 80, 80, 18, 18, new ECBlocks(48, new ECB(4, 114))), new Version(19, 88, 88, 20, 20, new ECBlocks(56, new ECB(4, 144))), new Version(20, 96, 96, 22, 22, new ECBlocks(68, new ECB(4, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4))), new Version(21, 104, 104, 24, 24, new ECBlocks(56, new ECB(6, 136))), new Version(22, 120, 120, 18, 18, new ECBlocks(68, new ECB(6, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5))), new Version(23, 132, 132, 20, 20, new ECBlocks(62, new ECB(8, TbsListener.ErrorCode.STARTDOWNLOAD_4))), new Version(24, 144, 144, 22, 22, new ECBlocks(62, new ECB(8, 156), new ECB(2, 155))), new Version(25, 8, 18, 6, 16, new ECBlocks(7, new ECB(1, 5))), new Version(26, 8, 32, 6, 14, new ECBlocks(11, new ECB(1, 10))), new Version(27, 12, 26, 10, 24, new ECBlocks(14, new ECB(1, 16))), new Version(28, 12, 36, 10, 16, new ECBlocks(18, new ECB(1, 22))), new Version(29, 16, 36, 14, 16, new ECBlocks(24, new ECB(1, 32))), new Version(30, 16, 48, 14, 22, new ECBlocks(28, new ECB(1, 49)))};
    }

    public String toString() {
        return String.valueOf(this.f28252b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ECBlocks {

        /* renamed from: a */
        public final int f28261a;

        /* renamed from: b */
        public final ECB[] f28262b;

        /* renamed from: a */
        public ECB[] m15093a() {
            return this.f28262b;
        }

        /* renamed from: b */
        public int m15092b() {
            return this.f28261a;
        }

        public ECBlocks(int i, ECB ecb) {
            this.f28261a = i;
            this.f28262b = new ECB[]{ecb};
        }

        public ECBlocks(int i, ECB ecb, ECB ecb2) {
            this.f28261a = i;
            this.f28262b = new ECB[]{ecb, ecb2};
        }
    }
}
