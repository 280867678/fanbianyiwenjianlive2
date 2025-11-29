package com.duoduo.util.u0;

import android.graphics.Bitmap;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: FastBlur.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static final int f4996a = Runtime.getRuntime().availableProcessors();

    /* renamed from: b  reason: collision with root package name */
    static final ExecutorService f4997b = Executors.newFixedThreadPool(f4996a);

    /* renamed from: c  reason: collision with root package name */
    private static final short[] f4998c = {512, 512, 456, 512, 328, 456, 335, 512, 405, 328, 271, 456, 388, 335, 292, 512, 454, 405, 364, 328, 298, 271, 496, 456, 420, 388, 360, 335, 312, 292, 273, 512, 482, 454, 428, 405, 383, 364, 345, 328, 312, 298, 284, 271, 259, 496, 475, 456, 437, 420, 404, 388, 374, 360, 347, 335, 323, 312, 302, 292, 282, 273, 265, 512, 497, 482, 468, 454, 441, 428, 417, 405, 394, 383, 373, 364, 354, 345, 337, 328, 320, 312, 305, 298, 291, 284, 278, 271, 265, 259, 507, 496, 485, 475, 465, 456, 446, 437, 428, 420, 412, 404, 396, 388, 381, 374, 367, 360, 354, 347, 341, 335, 329, 323, 318, 312, 307, 302, 297, 292, 287, 282, 278, 273, 269, 265, 261, 512, 505, 497, 489, 482, 475, 468, 461, 454, 447, 441, 435, 428, 422, 417, 411, 405, 399, 394, 389, 383, 378, 373, 368, 364, 359, 354, 350, 345, 341, 337, 332, 328, 324, 320, 316, 312, 309, 305, 301, 298, 294, 291, 287, 284, 281, 278, 274, 271, 268, 265, 262, 259, 257, 507, 501, 496, 491, 485, 480, 475, 470, 465, 460, 456, 451, 446, 442, 437, 433, 428, 424, 420, 416, 412, 408, 404, 400, 396, 392, 388, 385, 381, 377, 374, 370, 367, 363, 360, 357, 354, 350, 347, 344, 341, 338, 335, 332, 329, 326, 323, 320, 318, 315, 312, 310, 307, 304, 302, 299, 297, 294, 292, 289, 287, 285, 282, 280, 278, 275, 273, 271, 269, 267, 265, 263, 261, 259};

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f4999d = {9, 11, 12, 13, 13, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24};

    /* compiled from: FastBlur.java */
    /* renamed from: com.duoduo.util.u0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class CallableC0113a implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f5000a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5001b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5002c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5003d;

        /* renamed from: e  reason: collision with root package name */
        private final int f5004e;

        /* renamed from: f  reason: collision with root package name */
        private final int f5005f;

        /* renamed from: g  reason: collision with root package name */
        private final int f5006g;

        public CallableC0113a(int[] iArr, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f5000a = iArr;
            this.f5001b = i2;
            this.f5002c = i3;
            this.f5003d = i4;
            this.f5004e = i5;
            this.f5005f = i6;
            this.f5006g = i7;
        }

        /* renamed from: ٌٌٍٍٍٍََُِِْْْْٖٖٖٟٙٛٓٓٗٔٚٛٛٓٗٓٚٛٛٗٛٞٝٙٙ  reason: not valid java name and contains not printable characters */
        private static String m4103(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32766));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47209));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32188));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍٍٍٍُُِِِّّّْْٟٖٟٖٟٟٟٝٙٔ٘ٞٓٚ٘ٞٞٓٝٔ  reason: not valid java name and contains not printable characters */
        private static int m4104(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 363349466;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            a.b(this.f5000a, this.f5001b, this.f5002c, this.f5003d, this.f5004e, this.f5005f, this.f5006g);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int[] iArr, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = i2;
        int i9 = i3;
        int i10 = i4;
        int i11 = i8 - 1;
        int i12 = i9 - 1;
        int i13 = (i10 * 2) + 1;
        short s = f4998c[i10];
        byte b2 = f4999d[i10];
        int[] iArr2 = new int[i13];
        if (i7 == 1) {
            int i14 = (i6 * i9) / i5;
            int i15 = ((i6 + 1) * i9) / i5;
            while (i14 < i15) {
                int i16 = i8 * i14;
                int i17 = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                long j7 = 0;
                while (i17 <= i10) {
                    iArr2[i17] = iArr[i16];
                    i17++;
                    j2 += ((iArr[i16] >>> 16) & ISdkLite.REGION_UNSET) * i17;
                    j3 += ((iArr[i16] >>> 8) & ISdkLite.REGION_UNSET) * i17;
                    j4 += (iArr[i16] & ISdkLite.REGION_UNSET) * i17;
                    j5 += (iArr[i16] >>> 16) & ISdkLite.REGION_UNSET;
                    j6 += (iArr[i16] >>> 8) & ISdkLite.REGION_UNSET;
                    j7 += iArr[i16] & ISdkLite.REGION_UNSET;
                }
                int i18 = i16;
                long j8 = 0;
                long j9 = 0;
                long j10 = 0;
                for (int i19 = 1; i19 <= i10; i19++) {
                    if (i19 <= i11) {
                        i18++;
                    }
                    iArr2[i19 + i10] = iArr[i18];
                    int i20 = (i10 + 1) - i19;
                    j2 += ((iArr[i18] >>> 16) & ISdkLite.REGION_UNSET) * i20;
                    j3 += ((iArr[i18] >>> 8) & ISdkLite.REGION_UNSET) * i20;
                    j4 += (iArr[i18] & ISdkLite.REGION_UNSET) * i20;
                    j8 += (iArr[i18] >>> 16) & ISdkLite.REGION_UNSET;
                    j9 += (iArr[i18] >>> 8) & ISdkLite.REGION_UNSET;
                    j10 += iArr[i18] & ISdkLite.REGION_UNSET;
                }
                int i21 = i10 > i11 ? i11 : i10;
                int i22 = i21 + i16;
                int i23 = i21;
                int i24 = i16;
                int i25 = i10;
                int i26 = 0;
                while (i26 < i8) {
                    long j11 = s;
                    iArr[i24] = (int) ((iArr[i24] & (-16777216)) | ((((j2 * j11) >>> b2) & 255) << 16) | ((((j3 * j11) >>> b2) & 255) << 8) | (((j11 * j4) >>> b2) & 255));
                    i24++;
                    long j12 = j2 - j5;
                    long j13 = j3 - j6;
                    long j14 = j4 - j7;
                    int i27 = (i25 + i13) - i10;
                    if (i27 >= i13) {
                        i27 -= i13;
                    }
                    long j15 = j5 - ((iArr2[i27] >>> 16) & ISdkLite.REGION_UNSET);
                    long j16 = j6 - ((iArr2[i27] >>> 8) & ISdkLite.REGION_UNSET);
                    long j17 = j7 - (iArr2[i27] & ISdkLite.REGION_UNSET);
                    if (i23 < i11) {
                        i22++;
                        i23++;
                    }
                    iArr2[i27] = iArr[i22];
                    long j18 = j8 + ((iArr[i22] >>> 16) & ISdkLite.REGION_UNSET);
                    long j19 = j9 + ((iArr[i22] >>> 8) & ISdkLite.REGION_UNSET);
                    long j20 = j10 + (iArr[i22] & ISdkLite.REGION_UNSET);
                    j2 = j12 + j18;
                    j3 = j13 + j19;
                    j4 = j14 + j20;
                    i25++;
                    if (i25 >= i13) {
                        i25 = 0;
                    }
                    j5 = j15 + ((iArr2[i25] >>> 16) & ISdkLite.REGION_UNSET);
                    j6 = j16 + ((iArr2[i25] >>> 8) & ISdkLite.REGION_UNSET);
                    j7 = j17 + (iArr2[i25] & ISdkLite.REGION_UNSET);
                    j8 = j18 - ((iArr2[i25] >>> 16) & ISdkLite.REGION_UNSET);
                    j9 = j19 - ((iArr2[i25] >>> 8) & ISdkLite.REGION_UNSET);
                    j10 = j20 - (iArr2[i25] & ISdkLite.REGION_UNSET);
                    i26++;
                    i8 = i2;
                    i15 = i15;
                }
                i14++;
                i8 = i2;
            }
        } else if (i7 == 2) {
            int i28 = (i6 * i2) / i5;
            int i29 = ((i6 + 1) * i2) / i5;
            while (i28 < i29) {
                int i30 = 0;
                long j21 = 0;
                long j22 = 0;
                long j23 = 0;
                long j24 = 0;
                long j25 = 0;
                long j26 = 0;
                while (i30 <= i10) {
                    iArr2[i30] = iArr[i28];
                    i30++;
                    j21 += ((iArr[i28] >>> 16) & ISdkLite.REGION_UNSET) * i30;
                    j22 += ((iArr[i28] >>> 8) & ISdkLite.REGION_UNSET) * i30;
                    j23 += (iArr[i28] & ISdkLite.REGION_UNSET) * i30;
                    j24 += (iArr[i28] >>> 16) & ISdkLite.REGION_UNSET;
                    j25 += (iArr[i28] >>> 8) & ISdkLite.REGION_UNSET;
                    j26 += iArr[i28] & ISdkLite.REGION_UNSET;
                    i29 = i29;
                }
                int i31 = i28;
                int i32 = 1;
                long j27 = 0;
                long j28 = 0;
                long j29 = 0;
                while (i32 <= i10) {
                    if (i32 <= i12) {
                        i31 += i2;
                    }
                    iArr2[i32 + i10] = iArr[i31];
                    int i33 = (i10 + 1) - i32;
                    j21 += ((iArr[i31] >>> 16) & ISdkLite.REGION_UNSET) * i33;
                    j22 += ((iArr[i31] >>> 8) & ISdkLite.REGION_UNSET) * i33;
                    j23 += (iArr[i31] & ISdkLite.REGION_UNSET) * i33;
                    j27 += (iArr[i31] >>> 16) & ISdkLite.REGION_UNSET;
                    j28 += (iArr[i31] >>> 8) & ISdkLite.REGION_UNSET;
                    j29 += iArr[i31] & ISdkLite.REGION_UNSET;
                    i32++;
                    i13 = i13;
                }
                int i34 = i13;
                int i35 = i10 > i12 ? i12 : i10;
                int i36 = (i35 * i2) + i28;
                int i37 = i10;
                int i38 = i35;
                int i39 = 0;
                int i40 = i28;
                while (i39 < i9) {
                    long j30 = s;
                    iArr[i40] = (int) ((iArr[i40] & (-16777216)) | ((((j21 * j30) >>> b2) & 255) << 16) | ((((j22 * j30) >>> b2) & 255) << 8) | (((j30 * j23) >>> b2) & 255));
                    i40 += i2;
                    long j31 = j21 - j24;
                    long j32 = j22 - j25;
                    long j33 = j23 - j26;
                    int i41 = (i37 + i34) - i4;
                    if (i41 >= i34) {
                        i41 -= i34;
                    }
                    long j34 = j24 - ((iArr2[i41] >>> 16) & ISdkLite.REGION_UNSET);
                    long j35 = j25 - ((iArr2[i41] >>> 8) & ISdkLite.REGION_UNSET);
                    long j36 = j26 - (iArr2[i41] & ISdkLite.REGION_UNSET);
                    if (i38 < i12) {
                        i36 += i2;
                        i38++;
                    }
                    iArr2[i41] = iArr[i36];
                    long j37 = j27 + ((iArr[i36] >>> 16) & ISdkLite.REGION_UNSET);
                    long j38 = j28 + ((iArr[i36] >>> 8) & ISdkLite.REGION_UNSET);
                    long j39 = j29 + (iArr[i36] & ISdkLite.REGION_UNSET);
                    j21 = j31 + j37;
                    j22 = j32 + j38;
                    j23 = j33 + j39;
                    i37++;
                    if (i37 >= i34) {
                        i37 = 0;
                    }
                    j24 = j34 + ((iArr2[i37] >>> 16) & ISdkLite.REGION_UNSET);
                    j25 = j35 + ((iArr2[i37] >>> 8) & ISdkLite.REGION_UNSET);
                    j26 = j36 + (iArr2[i37] & ISdkLite.REGION_UNSET);
                    j27 = j37 - ((iArr2[i37] >>> 16) & ISdkLite.REGION_UNSET);
                    j28 = j38 - ((iArr2[i37] >>> 8) & ISdkLite.REGION_UNSET);
                    j29 = j39 - (iArr2[i37] & ISdkLite.REGION_UNSET);
                    i39++;
                    i34 = i34;
                    i28 = i28;
                    i9 = i3;
                }
                i28++;
                i10 = i4;
                i29 = i29;
                i13 = i34;
                i9 = i3;
            }
        }
    }

    /* renamed from: ًًًًٌََُُُِِِّّٕٟٜٕٕٜٖٗٛٗٗٙٚٗٛٞٗ٘٘ٛ٘ٙٛٛٗ  reason: not valid java name and contains not printable characters */
    private static String m4101(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37015));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64933));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62334));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌَُِِِّّّْْٜٟٕٕٕٕٟٕٟٚٗٙٞٗٓٝٔٗٝٞٓٓٙٝٝ٘ٙٝٙ  reason: not valid java name and contains not printable characters */
    private static int m4102(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-116451449);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static Bitmap a(Bitmap bitmap, float f2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i2 = f4996a;
        ArrayList arrayList = new ArrayList(i2);
        ArrayList arrayList2 = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = (int) f2;
            arrayList.add(new CallableC0113a(iArr, width, height, i4, i2, i3, 1));
            arrayList2.add(new CallableC0113a(iArr, width, height, i4, i2, i3, 2));
        }
        try {
            f4997b.invokeAll(arrayList);
            f4997b.invokeAll(arrayList2);
            return Bitmap.createBitmap(iArr, width, height, Bitmap.Config.RGB_565);
        } catch (InterruptedException unused) {
            return null;
        }
    }
}
