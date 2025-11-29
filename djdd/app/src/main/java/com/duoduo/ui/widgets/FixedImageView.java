package com.duoduo.ui.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* loaded from: classes.dex */
public class FixedImageView extends RoundImageView {
    private int q;
    private double r = 0.0d;

    public FixedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FixedImageView);
        this.q = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: ًًٌٌٌٌٍََُُِّْٟٟٟٕٟٜٜٜٕٕٚٓٞٙٝ٘ٔٛٞٙٚٞٓٓ٘٘  reason: not valid java name and contains not printable characters */
    private static String m3575(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59383));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8575));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40415));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍَُُُُِِِِِّّْْْٕٖٖٟٕٕٟٜٕٜٜٟٜٞٞ٘ٙٚٗٗٔٝٛٔ  reason: not valid java name and contains not printable characters */
    private static int m3576(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1743901613);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.duoduo.ui.widgets.RoundImageView, android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        setMeasuredDimension(ImageView.getDefaultSize(0, i2), ImageView.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        double d2 = this.r;
        if (d2 == 0.0d) {
            int i5 = this.q;
            if (i5 == 0) {
                i4 = (measuredWidth * 9) / 16;
            } else if (i5 == 1) {
                i4 = (measuredWidth * 2) / 3;
            } else if (i5 == 2) {
                i4 = (measuredWidth * 3) / 4;
            } else if (i5 == 3) {
                i4 = measuredWidth;
            } else if (i5 != 4) {
                i4 = (measuredWidth * 9) / 16;
            } else {
                i4 = (measuredWidth * 16) / 10;
            }
        } else {
            double d3 = measuredWidth;
            Double.isNaN(d3);
            i4 = (int) (d3 * d2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
    }

    public void setAspect(double d2) {
        this.r = d2;
        requestLayout();
    }
}
