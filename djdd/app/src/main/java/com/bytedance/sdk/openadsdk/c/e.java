package com.bytedance.sdk.openadsdk.c;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: AdEventRepertory.java */
/* loaded from: classes.dex */
public interface e<T> {
    /* renamed from: ًًًٌٌٌٍََُُُِِّّْٕٜٜٟٟٖٟٕٓٗٞٚٔٓٝٛ٘ٙٗٝ٘ٝٝ  reason: not valid java name and contains not printable characters */
    private static int m1099(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 452103144;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌَََِِّّّّّْٖٖٕٖٕٕٟٞٗٓٝٓٛٓٔٛٞٙٚٝٛٝٗٗٚٝ  reason: not valid java name and contains not printable characters */
    private static String m1100(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64529));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28484));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    List<T> a();

    void a(int i2);

    void a(int i2, long j2);

    void a(T t);

    void a(List<T> list);

    void a(List<T> list, int i2, long j2);

    void a(boolean z);

    boolean b();

    int c();
}
