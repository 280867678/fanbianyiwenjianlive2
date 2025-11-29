package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetrics;
import android.graphics.Rect;
import android.view.View;
import android.view.View.MeasureSpec;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.UIUtil;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

public class ClipPagerTitleView extends View implements IMeasurablePagerTitleView {
    private int mClipColor;
    private float mClipPercent;
    private boolean mLeftToRight;
    private Paint mPaint;
    private String mText;
    private Rect mTextBounds = new Rect();
    private int mTextColor;

    public void onDeselected(int i, int i2) {
    }

    public void onSelected(int i, int i2) {
    }

    public ClipPagerTitleView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        int dip2px = UIUtil.dip2px(context, 16.0d);
        this.mPaint = new Paint(1);
        this.mPaint.setTextSize((float) dip2px);
        context = UIUtil.dip2px(context, 10.0d);
        setPadding(context, 0, context, 0);
    }

    protected void onMeasure(int i, int i2) {
        measureTextBounds();
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    private int measureWidth(int i) {
        int mode = MeasureSpec.getMode(i);
        i = MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return Math.min((this.mTextBounds.width() + getPaddingLeft()) + getPaddingRight(), i);
        }
        if (mode != 0) {
            return i;
        }
        return (this.mTextBounds.width() + getPaddingLeft()) + getPaddingRight();
    }

    private int measureHeight(int i) {
        int mode = MeasureSpec.getMode(i);
        i = MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return Math.min((this.mTextBounds.height() + getPaddingTop()) + getPaddingBottom(), i);
        }
        if (mode != 0) {
            return i;
        }
        return (this.mTextBounds.height() + getPaddingTop()) + getPaddingBottom();
    }

    protected void onDraw(Canvas canvas) {
        int width = (getWidth() - this.mTextBounds.width()) / 2;
        FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        int height = (int) (((((float) getHeight()) - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.mPaint.setColor(this.mTextColor);
        float f = (float) width;
        float f2 = (float) height;
        canvas.drawText(this.mText, f, f2, this.mPaint);
        canvas.save();
        if (this.mLeftToRight) {
            canvas.clipRect(0.0f, 0.0f, ((float) getWidth()) * this.mClipPercent, (float) getHeight());
        } else {
            canvas.clipRect(((float) getWidth()) * (1.0f - this.mClipPercent), 0.0f, (float) getWidth(), (float) getHeight());
        }
        this.mPaint.setColor(this.mClipColor);
        canvas.drawText(this.mText, f, f2, this.mPaint);
        canvas.restore();
    }

    public void onLeave(int i, int i2, float f, boolean z) {
        this.mLeftToRight = z ^ 1;
        this.mClipPercent = 1065353216 - f;
        invalidate();
    }

    public void onEnter(int i, int i2, float f, boolean z) {
        this.mLeftToRight = z;
        this.mClipPercent = f;
        invalidate();
    }

    private void measureTextBounds() {
        Paint paint = this.mPaint;
        String str = this.mText;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.mTextBounds);
    }

    public String getText() {
        return this.mText;
    }

    public void setText(String str) {
        this.mText = str;
        requestLayout();
    }

    public float getTextSize() {
        return this.mPaint.getTextSize();
    }

    public void setTextSize(float f) {
        this.mPaint.setTextSize(f);
        requestLayout();
    }

    public int getTextColor() {
        return this.mTextColor;
    }

    public void setTextColor(int i) {
        this.mTextColor = i;
        invalidate();
    }

    public int getClipColor() {
        return this.mClipColor;
    }

    public void setClipColor(int i) {
        this.mClipColor = i;
        invalidate();
    }

    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.mTextBounds.width() / 2);
    }

    public int getContentTop() {
        FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        return (int) (((float) (getHeight() / 2)) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getContentRight() {
        return (getLeft() + (getWidth() / 2)) + (this.mTextBounds.width() / 2);
    }

    public int getContentBottom() {
        FontMetrics fontMetrics = this.mPaint.getFontMetrics();
        return (int) (((float) (getHeight() / 2)) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }
}
