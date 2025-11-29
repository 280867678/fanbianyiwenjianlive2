package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.FontMetrics;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.ConstantUtils;

public class PKBarView extends View {
    private final Drawable mBlueDrawable = getResources().getDrawable(R.drawable.fq_pk_bar_blue);
    private Bitmap mCursorBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_pk_progress_bar_cursor);
    private Rect mCursorRect = new Rect();
    private final FontMetrics mFontMetrics;
    private int mMinWidth = ConvertUtils.dp2px(8.0f);
    private final Drawable mRedDrawable = getResources().getDrawable(R.drawable.fq_pk_bar_red);
    private int mTextMargin = ConvertUtils.dp2px(6.0f);
    private float mTextOffset;
    private Paint mTextPaint = new Paint();
    private long myNum = 0;
    private long otherNum = 0;
    private float progress = 0.5f;
    private StringBuilder stringBuilder;

    public PKBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTextPaint.setColor(-1);
        this.mTextPaint.setTextSize((float) ConvertUtils.dp2px(14.0f));
        this.mTextPaint.setAntiAlias(true);
        this.mFontMetrics = this.mTextPaint.getFontMetrics();
        context = this.mFontMetrics;
        this.mTextOffset = (context.bottom - context.top) / 1073741824;
        this.stringBuilder = new StringBuilder();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int width = (getWidth() - paddingStart) - getPaddingEnd();
        int i = (int) (((float) width) * this.progress);
        int i2 = this.mMinWidth;
        if (i < i2) {
            i = i2;
        } else if (i > width - i2) {
            i = width - i2;
        }
        i += paddingStart;
        this.mCursorRect.set(i - (this.mCursorBitmap.getWidth() / 2), paddingTop, (this.mCursorBitmap.getWidth() / 2) + i, this.mCursorBitmap.getHeight() + paddingTop);
        paddingTop += this.mCursorRect.height() / 4;
        width = (this.mCursorBitmap.getHeight() / 2) + paddingTop;
        this.mRedDrawable.setBounds(paddingStart, paddingTop, i, width);
        this.mRedDrawable.draw(canvas);
        this.mBlueDrawable.setBounds(i, paddingTop, getWidth() - getPaddingEnd(), width);
        this.mBlueDrawable.draw(canvas);
        canvas.drawBitmap(this.mCursorBitmap, null, this.mCursorRect, null);
        float f = (((float) ((paddingTop + width) / 2)) + this.mTextOffset) - this.mFontMetrics.bottom;
        StringBuilder stringBuilder = this.stringBuilder;
        stringBuilder.delete(0, stringBuilder.length());
        stringBuilder = this.stringBuilder;
        stringBuilder.append(getContext().getString(R.string.fq_pk_our_side));
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder.append(str);
        stringBuilder.append(this.myNum);
        canvas.drawText(stringBuilder.toString(), (float) (paddingStart + this.mTextMargin), f, this.mTextPaint);
        StringBuilder stringBuilder2 = this.stringBuilder;
        stringBuilder2.delete(0, stringBuilder2.length());
        stringBuilder2 = this.stringBuilder;
        stringBuilder2.append(this.otherNum);
        stringBuilder2.append(str);
        stringBuilder2.append(getContext().getString(R.string.fq_pk_other_side));
        canvas.drawText(stringBuilder2.toString(), (((float) (getWidth() - getPaddingEnd())) - this.mTextPaint.measureText(this.stringBuilder.toString())) - ((float) this.mTextMargin), f, this.mTextPaint);
    }

    public void updatePress(long j, long j2) {
        this.myNum = j;
        this.otherNum = j2;
        if (j == 0 && j2 == 0) {
            this.progress = 1056964608;
        } else if (j == 0) {
            this.progress = 0;
        } else if (j2 == 0) {
            this.progress = 1.0f;
        } else {
            this.progress = (((float) j) * 1.0f) / ((float) (j + j2));
        }
        invalidate();
    }
}
