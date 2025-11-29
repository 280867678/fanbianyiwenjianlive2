package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class WrapperGridView extends GridView {

    /* renamed from: a  reason: collision with root package name */
    public boolean f4621a;

    public WrapperGridView(Context context) {
        this(context, null);
    }

    /* renamed from: ًًًًًٌٍٍٍَُِّّّّْْٕٖٓٞٙٝٚٓٓٓٓٚٙٚٚٝٓ٘٘ٓٙ٘  reason: not valid java name and contains not printable characters */
    private static String m3685(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 19830));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47966));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 45003));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍََََُُُِِِّْْٕٖٖٟٕٟٕٜٕٕٖٜٕٛٙٝٛٙ٘ٗٔٛٓ  reason: not valid java name and contains not printable characters */
    private static int m3686(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1880524237);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(int i2) {
        int count = getAdapter().getCount();
        if (count > 0) {
            if (count < i2) {
                i2 = count % i2;
            }
            setNumColumns(i2);
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f4621a) {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        } else {
            super.onMeasure(i2, i3);
        }
    }

    public WrapperGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4621a = true;
    }

    public WrapperGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4621a = true;
    }
}
