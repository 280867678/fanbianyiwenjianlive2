package com.bytedance.sdk.openadsdk.core.widget;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class ShadowImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private Paint f2717a;

    /* renamed from: b  reason: collision with root package name */
    private RectF f2718b;

    public ShadowImageView(Context context) {
        super(context);
        a();
    }

    private void a() {
        this.f2717a = new Paint();
        this.f2717a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f2717a.setColor(Color.parseColor(m1813("钣࿅붆ￌ钳࿏붌ￌ钳").intern()));
        this.f2717a.setAntiAlias(true);
        this.f2717a.setStrokeWidth(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f2718b = new RectF();
    }

    /* renamed from: ًًٌٍَِِِِِِّْْْْْٖٕٜٟٖٕٖٖٖٜٗٛٝ٘ٓٙٚٞٙٓٓٔٚ  reason: not valid java name and contains not printable characters */
    private static String m1813(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38016));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4092));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48575));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌَُُِِّّّٕٖٜٟٕٕٟٕٟ٘ٝٓ٘ٔٛ٘ٙٝٗٛٚٔٚٚٞٔٗٛ  reason: not valid java name and contains not printable characters */
    private static int m1814(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1655969323;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f2718b;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.f2717a);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f2718b.right != getMeasuredWidth() || this.f2718b.bottom != getMeasuredHeight()) {
            this.f2718b.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public ShadowImageView(Context context, @h0 AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ShadowImageView(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }
}
