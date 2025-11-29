package com.bytedance.sdk.openadsdk.utils;

import a.b.a.g0;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.openadsdk.g.a.b;
import com.bytedance.sdk.openadsdk.g.e;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ImageBytesHelper.java */
/* loaded from: classes.dex */
public class m {

    /* compiled from: ImageBytesHelper.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٌٌٍٍُُُُِِْٖٖٕٜٕٖٜٜٜٝٔٛٛٞٙٚٞٙ٘ٗٝ٘٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m2493(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1797443210);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍََََِِّْْٟٜٖٖٕٕٜٕٟٜٖٞٛٗٓ٘ٓ٘ٛٔٛٞٝٔٝ  reason: not valid java name and contains not printable characters */
        private static String m2494(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32117));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12226));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24579));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();

        void a(@g0 byte[] bArr);
    }

    public static void a(Context context, String str, int i2, final a aVar) {
        e.a(context).f().a(str, new b.AbstractC0072b() { // from class: com.bytedance.sdk.openadsdk.utils.m.1
            /* renamed from: ًًًٍُُُِِّّّّْٖٖٖٛٔٓٛٛٚ٘ٚ٘ٙٙ٘ٓٙٚٓٗٞٔٝٛٛٗ  reason: not valid java name and contains not printable characters */
            private static int m2491(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-1529220437);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍَُُُُِّٟٕٖٖٟٖٟٕٕٕٖٖٖٝٛٔٞٝٛ٘ٔٛ٘ٗ٘ٙ٘ٗٚ  reason: not valid java name and contains not printable characters */
            private static String m2492(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 16802));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 44296));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 3616));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
            public void a() {
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
            public void a(b.c cVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
            public void a(String str2, byte[] bArr) {
                if (bArr == null || bArr.length <= 0 || a.this == null) {
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        aVar2.a();
                        return;
                    }
                    return;
                }
                s.b(m2492("䇫굥แﾘ䇇굊๙ﾋ䇇굻\u0e68ﾚ䇎굸ๅﾍ䆘괨").intern(), m2492("\u175c\udf4f歐鲑칶ﯖ氰굠").intern() + bArr.length);
                a.this.a(bArr);
            }

            @Override // com.bytedance.sdk.openadsdk.g.a.b.AbstractC0072b
            public void b(b.c cVar) {
                a aVar2 = a.this;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        }, i2, i2);
    }

    /* renamed from: ًٌٍٍٍٍٍُُِّْْٟٖٖٖٟٟٖٓٔٗٞٓٛٔٓٙٙٛٞٞٙٝٛٝٗٙ٘  reason: not valid java name and contains not printable characters */
    private static String m2489(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45182));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12543));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27120));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍَََُُّْْٖٟٕٖٕٕٕٓٝٓٗٛ٘ٓٗٛٝٛٓٔٓ٘ٔٙٝ٘ٝٞٓ  reason: not valid java name and contains not printable characters */
    private static int m2490(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-315436762);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static Drawable a(byte[] bArr, int i2) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable unused) {
            return new ColorDrawable(0);
        }
    }
}
