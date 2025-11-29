package com.bytedance.sdk.openadsdk.g.a;

import a.b.a.h0;
import a.b.a.t;
import a.b.a.w0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.d.b;
import d.c.b.a.e.c;
import d.c.b.a.e.h;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import d.c.b.a.f.f;

/* compiled from: GifRequest.java */
/* loaded from: classes.dex */
public class c extends d.c.b.a.e.c<byte[]> {

    /* renamed from: i  reason: collision with root package name */
    private static final Object f3113i = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Object f3114c = new Object();
    @h0
    @t("mLock")

    /* renamed from: d  reason: collision with root package name */
    private a f3115d;

    /* renamed from: e  reason: collision with root package name */
    private final Bitmap.Config f3116e;

    /* renamed from: f  reason: collision with root package name */
    private final int f3117f;

    /* renamed from: g  reason: collision with root package name */
    private final int f3118g;

    /* renamed from: h  reason: collision with root package name */
    private final ImageView.ScaleType f3119h;

    /* compiled from: GifRequest.java */
    /* loaded from: classes.dex */
    public interface a extends p.a<byte[]> {
        /* renamed from: ًًًًًٌٍََََُُِِّّْٕٟٟٕٟٖٖٕٖ٘ٓٓٝٞٚٚٙٔٚٝٙٞ  reason: not valid java name and contains not printable characters */
        private static String m2107(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58508));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20923));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55850));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًًٌٌٍَُُُُُِّّّْْْٜٟٖٖٟٗٝٚٚٓٚٚٓٗٛٛٙٝ  reason: not valid java name and contains not printable characters */
        private static int m2108(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1703549905;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(String str, byte[] bArr);
    }

    public c(String str, a aVar, int i2, int i3, ImageView.ScaleType scaleType, Bitmap.Config config) {
        super(0, str, aVar);
        setRetryPolicy(new h(1000, 2, 2.0f));
        this.f3115d = aVar;
        this.f3116e = config;
        this.f3117f = i2;
        this.f3118g = i3;
        this.f3119h = scaleType;
        setShouldCache(false);
    }

    private p<byte[]> b(m mVar) {
        Bitmap bitmap;
        final byte[] bArr = mVar.f7446b;
        String a2 = com.bytedance.sdk.openadsdk.g.a.a.a().a(getUrl(), this.f3117f, this.f3118g, this.f3119h);
        if (bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70) {
            try {
                com.bytedance.sdk.openadsdk.g.a.a.a().a(a2, bArr);
                if (this.f3115d != null) {
                    this.f7374b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.c.1
                        /* renamed from: ٌٌٍٍَُِِِّّّّٟٟٕٖٖٟٕٞٗٛٛٔٞٝٝٗٚٙٙٙٔٙٞٞٗٛٙ  reason: not valid java name and contains not printable characters */
                        private static int m2103(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ (-1921818609);
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        /* renamed from: ًًٌٌٌٌٌٌٍٍََُُِّْْْْٖٖٟٕٜٕ٘٘ٓٙٞٙٚٚٗٗ٘ٝ٘ٔ  reason: not valid java name and contains not printable characters */
                        private static String m2104(String str) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 22714));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 61293));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 21365));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (c.this.f3115d != null) {
                                c.this.f3115d.a(c.this.getUrl(), bArr);
                            }
                        }
                    });
                }
                return p.a(bArr, b.a(mVar));
            } catch (Exception unused) {
            }
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f3117f == 0 && this.f3118g == 0) {
            options.inPreferredConfig = this.f3116e;
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            int a3 = a(this.f3117f, this.f3118g, i2, i3, this.f3119h);
            int a4 = a(this.f3118g, this.f3117f, i3, i2, this.f3119h);
            options.inJustDecodeBounds = false;
            options.inSampleSize = a(i2, i3, a3, a4);
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmap != null && (bitmap.getWidth() > a3 || bitmap.getHeight() > a4)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, a3, a4, true);
                bitmap.recycle();
                bitmap = createScaledBitmap;
            }
        }
        if (bitmap == null) {
            return p.a(new f(mVar));
        }
        final byte[] b2 = com.bytedance.sdk.openadsdk.utils.f.b(bitmap);
        com.bytedance.sdk.openadsdk.g.a.a.a().a(a2, b2);
        if (this.f3115d != null) {
            this.f7374b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.c.2
                /* renamed from: ًًٍٍَُُُِْْْْْْٜٕٜٜٖٕٖٜٚٔٙٗٔ٘ٞٙٚٚٙٔٔٚٛ٘ٝ  reason: not valid java name and contains not printable characters */
                private static String m2105(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i4 = 0; i4 < charArray.length; i4++) {
                        switch (i4 % 4) {
                            case 0:
                                sb.append((char) (charArray[i4] ^ 9693));
                                break;
                            case 1:
                                sb.append((char) (charArray[i4] ^ 58281));
                                break;
                            case 2:
                                sb.append((char) (charArray[i4] ^ 11543));
                                break;
                            default:
                                sb.append((char) (charArray[i4] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٌٌٍٍَُُُُُُِِّّّّٖٟٖٕٟ٘ٔٙٝٓٗٗ٘ٞ٘ٝٗ٘ٓ٘  reason: not valid java name and contains not printable characters */
                private static int m2106(int i4) {
                    int[] iArr = new int[4];
                    iArr[3] = (i4 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i4 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i4 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i4 & ISdkLite.REGION_UNSET;
                    for (int i5 = 0; i5 < iArr.length; i5++) {
                        iArr[i5] = iArr[i5] ^ (-1729177806);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f3115d != null) {
                        c.this.f3115d.a(c.this.getUrl(), b2);
                    }
                }
            });
        }
        return p.a(b2, b.a(mVar));
    }

    /* renamed from: ًًًٍٍٍَََُُُُِِِّْْْٖٖٜٖٖٚ٘ٛٓٙٝٙٗٓٚٔٚٚٙٛ  reason: not valid java name and contains not printable characters */
    private static String m2101(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 11078));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19620));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23734));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍُِّٜٕٟٕٕٕٟٖٟٕٝٛٚٝٚٗٙٔٛٛ٘ٚٙٝٔٓٗٗ٘٘  reason: not valid java name and contains not printable characters */
    private static int m2102(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1683055417);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.c.b.a.e.c
    public void cancel() {
        super.cancel();
        synchronized (this.f3114c) {
            this.f3115d = null;
        }
    }

    @Override // d.c.b.a.e.c
    public c.EnumC0190c getPriority() {
        return c.EnumC0190c.LOW;
    }

    private static int a(int i2, int i3, int i4, int i5, ImageView.ScaleType scaleType) {
        if (i2 == 0 && i3 == 0) {
            return i4;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i2 == 0 ? i4 : i2;
        }
        if (i2 == 0) {
            double d2 = i3;
            double d3 = i5;
            Double.isNaN(d2);
            Double.isNaN(d3);
            double d4 = i4;
            Double.isNaN(d4);
            return (int) (d4 * (d2 / d3));
        } else if (i3 == 0) {
            return i2;
        } else {
            double d5 = i5;
            double d6 = i4;
            Double.isNaN(d5);
            Double.isNaN(d6);
            double d7 = d5 / d6;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                double d8 = i2;
                Double.isNaN(d8);
                double d9 = i3;
                if (d8 * d7 >= d9) {
                    return i2;
                }
                Double.isNaN(d9);
                return (int) (d9 / d7);
            }
            double d10 = i2;
            Double.isNaN(d10);
            double d11 = i3;
            if (d10 * d7 <= d11) {
                return i2;
            }
            Double.isNaN(d11);
            return (int) (d11 / d7);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public p<byte[]> a(m mVar) {
        p<byte[]> b2;
        synchronized (f3113i) {
            try {
                try {
                    b2 = b(mVar);
                } catch (OutOfMemoryError e2) {
                    s.c(m2101("⬁䳍峐ﾭ⬣䳕峃ﾚ⬵䳐").intern(), m2101("⬅䳅峃ﾘ⬮䳐岖ﾰ⬉䳩岖ﾙ⬩䳖岖ﾝ⬿䳐峓\uffdf⬯䳉峗ﾘ⬣").intern(), e2);
                    return p.a(new f(e2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public void a(p<byte[]> pVar) {
        a aVar;
        synchronized (this.f3114c) {
            aVar = this.f3115d;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }

    @w0
    static int a(int i2, int i3, int i4, int i5) {
        double d2 = i2;
        double d3 = i4;
        Double.isNaN(d2);
        Double.isNaN(d3);
        double d4 = i3;
        double d5 = i5;
        Double.isNaN(d4);
        Double.isNaN(d5);
        double min = Math.min(d2 / d3, d4 / d5);
        float f2 = 1.0f;
        while (true) {
            float f3 = 2.0f * f2;
            if (f3 > min) {
                return (int) f2;
            }
            f2 = f3;
        }
    }
}
