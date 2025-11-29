package com.bytedance.sdk.openadsdk.dislike;

import a.b.a.g0;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.o;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: DislikeDispatcher.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f2920a;

    /* renamed from: b  reason: collision with root package name */
    private final o<com.bytedance.sdk.openadsdk.c.a> f2921b = n.f();

    private a() {
    }

    public static a a() {
        if (f2920a == null) {
            synchronized (a.class) {
                if (f2920a == null) {
                    f2920a = new a();
                }
            }
        }
        return f2920a;
    }

    /* renamed from: ًًًًٍٍٍٍََُِّّّْْْْْٕٟٕٜٟٕٟٟٜ٘ٙٓٝٗٔٝ٘ٚٙٚ  reason: not valid java name and contains not printable characters */
    private static String m1935(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22401));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58376));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63966));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍُُُُِِْْْٜٜٕٕٓ٘ٝٞٞٛٝٙٛٛٔٓٗٗٓٚٓٝ٘ٚٚ  reason: not valid java name and contains not printable characters */
    private static int m1936(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-253461630);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(@g0 k kVar, List<FilterWord> list) {
        this.f2921b.a(kVar, list);
    }
}
