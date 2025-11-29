package com.bytedance.sdk.openadsdk.i;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: TrackAdUrlImplEmpty.java */
/* loaded from: classes.dex */
class d implements a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile d f3356a;

    private d() {
    }

    public static d b() {
        if (f3356a == null) {
            synchronized (d.class) {
                if (f3356a == null) {
                    f3356a = new d();
                }
            }
        }
        return f3356a;
    }

    /* renamed from: ًًًًًٌٍٍٍََُّّّّْْْْٜٜٟٕٔٛٓٚٛٚٛٝٛٚٚٚٙٙٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2283(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10786));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23469));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36387));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍٍَََُُُِّّْٟٟٖٖٟٖٚٔٓٝٝٛٚٚٚٓٛٞٓٚٞٝ٘  reason: not valid java name and contains not printable characters */
    private static int m2284(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 48396375;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.a
    public void a(String str, List<String> list, boolean z) {
    }
}
