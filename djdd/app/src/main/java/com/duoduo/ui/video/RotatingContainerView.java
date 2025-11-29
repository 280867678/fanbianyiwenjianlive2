package com.duoduo.ui.video;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class RotatingContainerView extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    private Matrix f4151a;

    /* renamed from: b  reason: collision with root package name */
    private float f4152b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4153c;

    /* renamed from: d  reason: collision with root package name */
    private View f4154d;

    /* renamed from: e  reason: collision with root package name */
    private Rect f4155e;

    /* renamed from: f  reason: collision with root package name */
    private Scroller f4156f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4157g;

    public RotatingContainerView(Context context) {
        super(context);
        d();
    }

    private void d() {
        this.f4151a = new Matrix();
        this.f4156f = new Scroller(getContext(), new DecelerateInterpolator());
        this.f4152b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f4155e = new Rect();
    }

    /* renamed from: ٌٌٍٍُُِّّْْْٖٜٜٟٜٖٜٟٜٕٕٖ٘ٚٙٛٔٛٝ٘ٓٙٝٞٞٗٙ٘  reason: not valid java name and contains not printable characters */
    private static String m3141(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22873));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17735));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58453));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍََُِِِِّّْْْٜٖٟٜٖٕٕٜٟٖٜٞٙٗٓ٘ٛٔٓ٘ٓٞٔٝٙ  reason: not valid java name and contains not printable characters */
    private static int m3142(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1144914866;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a() {
        this.f4157g = true;
        float f2 = this.f4152b;
        if (f2 >= 180.0f) {
            this.f4156f.startScroll((int) f2, 0, 360 - ((int) f2), 0, 300);
        } else {
            this.f4156f.startScroll((int) f2, 0, -((int) f2), 0, 300);
        }
        if (this.f4153c) {
            this.f4153c = false;
        } else {
            postInvalidate();
        }
    }

    public void b() {
        if (!this.f4153c) {
            this.f4153c = true;
            postInvalidate();
        }
    }

    public void c() {
        this.f4153c = false;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f4156f.computeScrollOffset()) {
            this.f4152b = this.f4156f.getCurrX();
            if (this.f4156f.isFinished()) {
                this.f4152b = CropImageView.DEFAULT_ASPECT_RATIO;
                this.f4157g = false;
                return;
            }
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f4154d != null) {
            int save = canvas.save();
            this.f4151a.setRotate(this.f4152b, this.f4155e.exactCenterX(), this.f4155e.exactCenterY());
            canvas.concat(this.f4151a);
            drawChild(canvas, this.f4154d, getDrawingTime());
            canvas.restoreToCount(save);
            if (this.f4157g) {
                postInvalidate();
            } else if (this.f4153c) {
                this.f4152b += 1.25f;
                if (this.f4152b >= 360.0f) {
                    this.f4152b = CropImageView.DEFAULT_ASPECT_RATIO;
                }
                postInvalidateDelayed(16L);
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() >= 1) {
            this.f4154d = getChildAt(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View view = this.f4154d;
        if (view != null) {
            Rect rect = this.f4155e;
            view.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        View view = this.f4154d;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            size = this.f4154d.getMeasuredWidth();
            size2 = this.f4154d.getMeasuredHeight();
            this.f4155e.set(0, 0, size, size2);
        }
        setMeasuredDimension(size, size2);
    }

    public RotatingContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d();
    }

    public RotatingContainerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        d();
    }
}
