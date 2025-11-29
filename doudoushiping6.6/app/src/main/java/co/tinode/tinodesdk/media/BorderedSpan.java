package co.tinode.tinodesdk.media;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import android.text.style.ReplacementSpan;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public class BorderedSpan extends ReplacementSpan {
    private static final int MIN_BUTTON_WIDTH = 160;
    private static final float RADIUS_CORNER = 4.0f;
    private static final String TAG = "BorderedSpan";
    private int mHeight;
    private int mTextColor;
    private int mWidth;
    private int mWidthActual;
    private final Paint mPaintBorder = new Paint();
    private final Paint mPaintBackground = new Paint();

    public BorderedSpan(Context context, float f) {
        this.mPaintBorder.setStyle(Paint.Style.STROKE);
        this.mPaintBorder.setAntiAlias(true);
        this.mPaintBorder.setColor(Color.rgb(204, 204, 221));
        this.mPaintBackground.setStyle(Paint.Style.FILL);
        this.mPaintBackground.setAntiAlias(true);
        this.mPaintBackground.setColor(Color.rgb((int) TbsListener.ErrorCode.TPATCH_FAIL, (int) TbsListener.ErrorCode.TPATCH_FAIL, 255));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{16842907});
        this.mTextColor = obtainStyledAttributes.getColor(0, 8112578);
        obtainStyledAttributes.recycle();
        this.mHeight = (int) f;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@AbstractC0208af Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.mWidthActual = (int) paint.measureText(charSequence, i, i2);
        int length = charSequence.length();
        this.mWidth = (this.mWidthActual * (length + 4)) / length;
        int i3 = this.mWidth;
        if (i3 < 160) {
            i3 = 160;
        }
        this.mWidth = i3;
        return this.mWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@AbstractC0208af Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @AbstractC0208af Paint paint) {
        paint.getTextBounds(charSequence.toString(), i, i2, new Rect());
        float f2 = i3;
        canvas.drawRoundRect(new RectF(f, f2, this.mWidth + f, i3 + this.mHeight), RADIUS_CORNER, RADIUS_CORNER, this.mPaintBackground);
        canvas.drawRoundRect(new RectF(f, f2, this.mWidth + f, i5), RADIUS_CORNER, RADIUS_CORNER, this.mPaintBorder);
        paint.setUnderlineText(true);
        paint.setColor(this.mTextColor);
        canvas.drawText(charSequence, i, i2, f + ((this.mWidth - this.mWidthActual) * 0.5f), i4 + ((int) (((i5 - i3) - (paint.descent() - paint.ascent())) * 0.5f)), paint);
    }
}
