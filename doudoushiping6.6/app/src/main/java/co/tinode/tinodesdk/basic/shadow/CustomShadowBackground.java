package co.tinode.tinodesdk.basic.shadow;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;

/* loaded from: classes2.dex */
public class CustomShadowBackground extends Drawable {
    @AbstractC0237k
    private int mColor;
    @AbstractC0209ag
    private int[] mGradientColorArray;
    @AbstractC0209ag
    private float[] mGradientPositions;
    @AbstractC0209ag
    private LinearGradient mLinearGradient;
    private int mOffsetX;
    private int mOffsetY;
    @AbstractC0209ag
    private Paint mPaint;
    private int mRadius;
    @AbstractC0209ag
    private RectF mRectF;
    @AbstractC0237k
    private int mShadowColor;
    private int mShadowRadius;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CustomShadowBackground(@AbstractC0237k int i, @AbstractC0209ag int[] iArr, @AbstractC0209ag float[] fArr, @AbstractC0237k int i2, @AbstractC0209ag LinearGradient linearGradient, int i3, int i4, int i5, int i6) {
        this.mColor = i;
        this.mGradientColorArray = iArr;
        this.mGradientPositions = fArr;
        this.mShadowColor = i2;
        this.mLinearGradient = linearGradient;
        this.mRadius = i3;
        this.mShadowRadius = i4;
        this.mOffsetX = i5;
        this.mOffsetY = i6;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@AbstractC0208af Canvas canvas) {
        if (this.mRectF == null) {
            Rect bounds = getBounds();
            this.mRectF = new RectF((bounds.left + this.mShadowRadius) - this.mOffsetX, (bounds.top + this.mShadowRadius) - this.mOffsetY, (bounds.right - this.mShadowRadius) - this.mOffsetX, (bounds.bottom - this.mShadowRadius) - this.mOffsetY);
        }
        if (this.mPaint == null) {
            initPaint();
        }
        RectF rectF = this.mRectF;
        int i = this.mRadius;
        canvas.drawRoundRect(rectF, i, i, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@AbstractC0209ag ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    private void initPaint() {
        this.mPaint = new Paint();
        boolean z = true;
        this.mPaint.setAntiAlias(true);
        this.mPaint.setShadowLayer(this.mShadowRadius, this.mOffsetX, this.mOffsetY, this.mShadowColor);
        int[] iArr = this.mGradientColorArray;
        if (iArr == null || iArr.length <= 1) {
            this.mPaint.setColor(this.mColor);
            return;
        }
        float[] fArr = this.mGradientPositions;
        if (fArr == null || fArr.length <= 0 || fArr.length != iArr.length) {
            z = false;
        }
        Paint paint = this.mPaint;
        LinearGradient linearGradient = this.mLinearGradient;
        if (linearGradient == null) {
            linearGradient = new LinearGradient(this.mRectF.left, 0.0f, this.mRectF.right, 0.0f, this.mGradientColorArray, z ? this.mGradientPositions : null, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
    }
}
