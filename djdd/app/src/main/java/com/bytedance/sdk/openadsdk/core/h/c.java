package com.bytedance.sdk.openadsdk.core.h;

import com.bytedance.sdk.openadsdk.utils.k;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.util.List;

/* compiled from: TotalCountLruDiskDir.java */
/* loaded from: classes.dex */
public class c extends com.bytedance.sdk.openadsdk.b.c {
    public c(int i2, int i3) {
        super(i2, i3);
    }

    /* renamed from: ًًًًٌٍٍََََُُِِّّٟٖٜٕٖٟٜٛٚٝٔٙ٘ٓٝٔٚٙٓٓٚٙٝ  reason: not valid java name and contains not printable characters */
    private static int m1391(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 129131495;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍُّْٜٜٕٕٖٜٟٖٙٓٗٗٞٝ٘ٙٚٚ٘ٔٝٝٚٙٙٛٞٙٛٝٙٗ  reason: not valid java name and contains not printable characters */
    private static String m1392(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34586));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60325));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55203));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.b.c, com.bytedance.sdk.openadsdk.b.b
    protected void a(List<File> list) {
        int size = list.size();
        if (!a(0L, size)) {
            for (File file : list) {
                k.c(file);
                size--;
                if (a(file, 0L, size)) {
                    return;
                }
            }
        }
    }
}
