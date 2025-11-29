package com.bytedance.sdk.openadsdk.core.widget;

import a.b.a.h0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class ShadowTextView extends TextView {

    /* renamed from: a  reason: collision with root package name */
    private Paint f2719a;

    /* renamed from: b  reason: collision with root package name */
    private RectF f2720b;

    /* renamed from: c  reason: collision with root package name */
    private int f2721c;

    public ShadowTextView(Context context) {
        this(context, null);
    }

    private void a() {
        setTextColor(-1);
        this.f2719a = new Paint();
        this.f2719a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f2719a.setColor(Color.parseColor(m1815("竓\uf391㽻ￌ竃\uf39b㽱ￌ竃").intern()));
        this.f2719a.setAntiAlias(true);
        this.f2719a.setStrokeWidth(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f2720b = new RectF();
    }

    /* renamed from: ًًًٌٌَُُُُِّّّٕٜٖٟٟٜٟٕٕٟٙٓٞٝٙٝٙ٘ٛٚٓٞٗٞٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1815(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31472));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62376));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16194));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍٍٍٍٍُُُُِِْٟٜٟٛٛ٘ٔٚٞٗٞٗٚٞٛٓٝٚٞ٘ٛٚٝٛٓ  reason: not valid java name and contains not printable characters */
    private static int m1816(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 717535433;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f2720b;
        float f2 = rectF.bottom;
        canvas.drawRoundRect(rectF, f2 / 2.0f, f2 / 2.0f, this.f2719a);
        canvas.translate((this.f2720b.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), CropImageView.DEFAULT_ASPECT_RATIO);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.f2720b.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            return;
        }
        this.f2721c = (int) getPaint().measureText(m1815("竀\uf398").intern());
        int i4 = this.f2721c;
        if (measuredWidth < i4) {
            measuredWidth = i4;
        }
        int i5 = measuredWidth + ((measuredHeight / 2) * 2);
        setMeasuredDimension(i5, measuredHeight);
        this.f2720b.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, i5, measuredHeight);
    }

    public ShadowTextView(Context context, @h0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowTextView(Context context, @h0 AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2721c = 0;
        a();
    }
}
