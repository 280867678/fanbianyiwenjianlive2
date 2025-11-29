package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class DisableSkinImageView extends ImageView {
    public DisableSkinImageView(Context context) {
        this(context, null);
    }

    /* renamed from: ًُُِِِّّْْٟٜٜٖٟٟٖٜٟٔٔٙٚٚ٘ٓٞٛٔٗٔٓٛ٘ٓٛٔٚ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m3551(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41111));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33052));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10472));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍََّّْٟٟٖٜٟٖٜٜٜٟٜٙٚٝٔٔٞٞٝٛٛٙٗٔٔٓ٘ٛٔ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m3552(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1435000832);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public DisableSkinImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
