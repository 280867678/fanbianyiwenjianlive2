package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.duoduo.util.j;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class IndicatorLayout extends LinearLayout {
    public IndicatorLayout(Context context) {
        this(context, null);
    }

    private void a() {
        setOrientation(0);
        setGravity(17);
    }

    /* renamed from: ًًٌٌٌٌٍٍَُِِّّّّّْٕٜٜٕٟٖٖٖٓٙٝٗٔٙٙٗٗٓٝٝ٘ٗ  reason: not valid java name and contains not printable characters */
    private static int m3613(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1944295383);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَِّّّْٜٖٜٟٕٕٜ٘ٙٙٝٗٛٛٗٛٛٝٙٞٗٙٙٙٙٚ٘ٗٞٔ  reason: not valid java name and contains not printable characters */
    private static String m3614(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37925));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55163));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42621));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void setCurrent(int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ImageView imageView = (ImageView) getChildAt(i3);
            if (i3 == i2) {
                imageView.setImageResource(m3613(1445014372));
            } else {
                imageView.setImageResource(m3613(1445014374));
            }
        }
    }

    public IndicatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IndicatorLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void a(int i2) {
        int i3 = 0;
        while (i3 < i2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            int a2 = j.a(3.0f, getContext());
            imageView.setPadding(a2, 0, a2, 0);
            imageView.setImageResource(i3 == 0 ? m3613(1445014372) : m3613(1445014374));
            addView(imageView);
            i3++;
        }
    }
}
