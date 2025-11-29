package com.duoduo.ui.widgets;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class CommunityViewPager extends ViewPager {
    private ViewPager z0;

    public CommunityViewPager(Context context) {
        super(context);
    }

    /* renamed from: ًًٌٍٍٍَُِّّّْٜٟٖٖٟٕٟٓٓٔٔٝٛٞٝٙٛٗٝٙٙٚٔٔٙٙ٘  reason: not valid java name and contains not printable characters */
    private static String m3545(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45847));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39332));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44927));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍََََُُِِِْٟٟٜٕٖٕٖٖٕٗٛٔ٘ٚٝٗٞٚٛٗٝٚ٘ٚٝٚ  reason: not valid java name and contains not printable characters */
    private static int m3546(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1242164557);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected boolean a(View view, boolean z, int i2, int i3, int i4) {
        if (view != this && (view instanceof ViewPager)) {
            ViewPager viewPager = this.z0;
            if (viewPager != null && i2 > 0 && viewPager.getCurrentItem() == 0) {
                return false;
            }
            ViewPager viewPager2 = this.z0;
            if (viewPager2 != null && i2 < 0 && viewPager2.getCurrentItem() == this.z0.getAdapter().getCount() - 1) {
                return false;
            }
        }
        return CommunityViewPager.super.a(view, z, i2, i3, i4);
    }

    public CommunityViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
