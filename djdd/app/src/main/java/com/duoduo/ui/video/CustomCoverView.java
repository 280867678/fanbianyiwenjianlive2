package com.duoduo.ui.video;

import a.b.a.h0;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class CustomCoverView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    double f4132a;

    public CustomCoverView(Context context) {
        super(context);
    }

    /* renamed from: ًًٌََُِِّّّٜٖٖٟٜٟٜٖٚٓ٘ٗٞٗٔٔٝٚ٘ٝٙ٘ٞٗٗ٘ٙٗٗ  reason: not valid java name and contains not printable characters */
    private static int m3127(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1361266382);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَّّْْٟٜٖٜٜٟٜٟٕٟٜٜٞ٘ٔٗٛ٘ٙٚٛٗٚٗٔٗٗٓٙ  reason: not valid java name and contains not printable characters */
    private static String m3128(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 32733));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29391));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54084));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f4132a <= 1.4d) {
            int defaultSize = ImageView.getDefaultSize(0, i2);
            double d2 = defaultSize;
            double d3 = this.f4132a;
            Double.isNaN(d2);
            setMeasuredDimension(defaultSize, (int) (d2 * d3));
            return;
        }
        int defaultSize2 = ImageView.getDefaultSize(0, i3);
        double d4 = defaultSize2;
        double d5 = this.f4132a;
        Double.isNaN(d4);
        setMeasuredDimension((int) (d4 / d5), defaultSize2);
    }

    public void setAspect(double d2) {
        this.f4132a = d2;
        requestLayout();
    }

    public CustomCoverView(Context context, @h0 AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomCoverView(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
