package com.duoduo.ui.widgets;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ScrollHelper.java */
/* loaded from: classes.dex */
public class p {
    public static void a(RecyclerView recyclerView, ViewPagerLayoutManager viewPagerLayoutManager, int i2) {
        int m = viewPagerLayoutManager.m(i2);
        if (viewPagerLayoutManager.R() == 1) {
            recyclerView.j(0, m);
        } else {
            recyclerView.scrollBy(m, 0);
        }
    }

    /* renamed from: ًًًًًٍٍََََُُِْْٟٜٜٖٟٖٟٕٓٗٗ٘ٛٗ٘ٝٗٓٗٙٓٝٚٝ  reason: not valid java name and contains not printable characters */
    private static int m3849(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1705163189);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍٍَُُُِِّّْٖٟٕٜٟٜٖٟٕٕٚٚٝٞٗٝٔٗٙٞٞٔٝٗ  reason: not valid java name and contains not printable characters */
    private static String m3850(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55871));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18531));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11148));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(RecyclerView recyclerView, View view) {
        ViewPagerLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof ViewPagerLayoutManager) {
            ViewPagerLayoutManager viewPagerLayoutManager = layoutManager;
            a(recyclerView, viewPagerLayoutManager, viewPagerLayoutManager.w(view));
        }
    }
}
