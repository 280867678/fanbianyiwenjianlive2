package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class WrapperListView extends ListView {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4622a;

    public WrapperListView(Context context) {
        this(context, null);
    }

    /* renamed from: ًٍٍٍٍَُِِِِِِّّّّّْْْٟٟٕٕٟٜ٘ٔٛٚٓ٘ٝٔ٘ٛٓٙٙ  reason: not valid java name and contains not printable characters */
    private static int m3687(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1131129918;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍَََُُُِِِّّٖٜٖٜٕٟٟٜٛٗٔٔٝٙٔٗ٘٘ٚٗٞٛ٘  reason: not valid java name and contains not printable characters */
    private static String m3688(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 8013));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11135));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34299));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f4622a) {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        } else {
            super.onMeasure(i2, i3);
        }
    }

    public WrapperListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4622a = false;
    }

    public WrapperListView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4622a = false;
    }
}
