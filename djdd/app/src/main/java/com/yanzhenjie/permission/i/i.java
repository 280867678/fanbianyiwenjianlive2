package com.yanzhenjie.permission.i;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: DoubleChecker.java */
/* loaded from: classes.dex */
public final class i implements l {

    /* renamed from: a  reason: collision with root package name */
    private static final l f6144a = new s();

    /* renamed from: b  reason: collision with root package name */
    private static final l f6145b = new v();

    /* renamed from: ًًٌََُُُِِّْٕٜٖٖٖٖٜٖٕٜٝ٘ٚٞٞٝٔٔٙٚٗٗ٘ٙٙٙٛٗ  reason: not valid java name and contains not printable characters */
    private static int m5440(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1097438851);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍََََُُِِِِّْٜٜٟٜٖٕٔٓٔٞٚٚٞٓٛٚٛٓٝٗٙٚٔٚ  reason: not valid java name and contains not printable characters */
    private static String m5441(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15432));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17401));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44105));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.l
    public boolean a(Context context, String... strArr) {
        return f6145b.a(context, strArr) && f6144a.a(context, strArr);
    }

    @Override // com.yanzhenjie.permission.i.l
    public boolean a(Context context, List<String> list) {
        return f6145b.a(context, list) && f6144a.a(context, list);
    }
}
