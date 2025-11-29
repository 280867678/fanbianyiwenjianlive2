package com.bytedance.sdk.openadsdk.component.banner;

import android.graphics.Bitmap;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: BannerAdInfo.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f1758a;

    /* renamed from: b  reason: collision with root package name */
    private k f1759b;

    public a(Bitmap bitmap, k kVar) {
        this.f1758a = bitmap;
        this.f1759b = kVar;
    }

    /* renamed from: ًًًًًٌٌٌٍٍٍَُُُِّْْْٕٜٖٜٕٜٜٟٜٕٕٙٙٔٛٝٚٚٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1137(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3344));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 9763));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 60110));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍٍَِِّْْٟٕٕٕٟٖٟٖٜٝٚٞ٘ٛٞٗ٘ٗٛٔٔٙٛ  reason: not valid java name and contains not printable characters */
    private static int m1138(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1414616839);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Bitmap a() {
        return this.f1758a;
    }

    public k b() {
        return this.f1759b;
    }
}
