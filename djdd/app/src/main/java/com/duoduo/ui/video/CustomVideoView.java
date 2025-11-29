package com.duoduo.ui.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class CustomVideoView extends SurfaceView {

    /* renamed from: a  reason: collision with root package name */
    double f4133a;

    /* renamed from: b  reason: collision with root package name */
    int f4134b;

    /* renamed from: c  reason: collision with root package name */
    int f4135c;

    public CustomVideoView(Context context) {
        super(context);
    }

    private void a(int i2, int i3) {
        int defaultSize = SurfaceView.getDefaultSize(this.f4134b, i2);
        int defaultSize2 = SurfaceView.getDefaultSize(this.f4135c, i3);
        if (this.f4134b > 0 && this.f4135c > 0) {
            int mode = View.MeasureSpec.getMode(i2);
            defaultSize = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            int size = View.MeasureSpec.getSize(i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i4 = this.f4134b;
                int i5 = i4 * size;
                int i6 = this.f4135c;
                if (i5 < defaultSize * i6) {
                    defaultSize = (i4 * size) / i6;
                    defaultSize2 = size;
                } else {
                    if (i4 * size > defaultSize * i6) {
                        defaultSize2 = (i6 * defaultSize) / i4;
                    }
                    defaultSize2 = size;
                }
            } else if (mode == 1073741824) {
                int i7 = (this.f4135c * defaultSize) / this.f4134b;
                if (mode2 != Integer.MIN_VALUE || i7 <= size) {
                    defaultSize2 = i7;
                }
                defaultSize2 = size;
            } else if (mode2 == 1073741824) {
                int i8 = (this.f4134b * size) / this.f4135c;
                if (mode != Integer.MIN_VALUE || i8 <= defaultSize) {
                    defaultSize = i8;
                }
                defaultSize2 = size;
            } else {
                int i9 = this.f4134b;
                int i10 = this.f4135c;
                if (mode2 != Integer.MIN_VALUE || i10 <= size) {
                    defaultSize2 = i10;
                } else {
                    i9 = (i9 * size) / i10;
                    defaultSize2 = size;
                }
                if (mode != Integer.MIN_VALUE || i9 <= defaultSize) {
                    defaultSize = i9;
                } else {
                    defaultSize2 = (this.f4135c * defaultSize) / this.f4134b;
                }
            }
            setMeasuredDimension(defaultSize, defaultSize2);
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    /* renamed from: ًًًٌٍٍََُُُُُِّّْٕٜٜٜٟٖٙٓٗٙٗٙٛٝٞٙٗٞٓ٘ٚٛٙ  reason: not valid java name and contains not printable characters */
    private static int m3129(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1379498094);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍُّّْْٕٖٕٕٜٕٜٜ٘ٔٓٓٗٞٙٝٛٚٝٗ٘ٔٛ٘ٛٙٔٗٓ  reason: not valid java name and contains not printable characters */
    private static String m3130(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63469));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8934));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36116));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i2, int i3) {
        if (this.f4133a <= 1.4d) {
            a(i2, i3);
            return;
        }
        int defaultSize = SurfaceView.getDefaultSize(0, i3);
        double d2 = defaultSize;
        double d3 = this.f4133a;
        Double.isNaN(d2);
        setMeasuredDimension((int) (d2 / d3), defaultSize);
    }

    public void setAspect(double d2) {
        this.f4133a = d2;
        if (d2 > 1.4d) {
            requestLayout();
        }
    }

    public void setWidthAndHeight(int i2, int i3) {
        this.f4134b = i2;
        this.f4135c = i3;
        double d2 = i3;
        Double.isNaN(d2);
        double d3 = i2;
        Double.isNaN(d3);
        if ((d2 * 1.0d) / d3 <= 1.4d) {
            requestLayout();
        }
    }

    public CustomVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomVideoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
