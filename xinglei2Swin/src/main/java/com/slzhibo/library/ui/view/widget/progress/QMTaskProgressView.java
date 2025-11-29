package com.slzhibo.library.ui.view.widget.progress;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;

public class QMTaskProgressView extends View {
    private boolean enableGradient;
    private float mAboveTextSize;
    private RectF mBackgroundBounds;
    private int[] mBackgroundColor;
    private Paint mBackgroundPaint;
    private int mBackgroundSecondColor;
    private float mButtonRadius;
    private CharSequence mCurrentText;
    private int mMaxProgress;
    private int mMinProgress;
    private float mProgress;
    private LinearGradient mProgressBgGradient;
    private float mProgressPercent;
    private int mTextColor;
    private Paint mTextPaint;
    private int offset;
    private int originBgColor;

    public QMTaskProgressView(Context context) {
        this(context, null);
    }

    public QMTaskProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QMTaskProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgress = -1082130432;
        this.mAboveTextSize = (float) ConvertUtils.sp2px(1090519040);
        this.offset = ConvertUtils.dp2px(1065353216);
        initAttrs(context, attributeSet);
        init();
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, R.styleable.QMTaskProgressView);
        this.originBgColor = context.getColor(R.styleable.QMTaskProgressView_qm_background_origin_color, -1);
        String str = "#6699ff";
        attributeSet = context.getColor(R.styleable.QMTaskProgressView_qm_background_color, Color.parseColor(str));
        int color = context.getColor(R.styleable.QMTaskProgressView_qm_background_gradient_color, Color.parseColor(str));
        initGradientColor(attributeSet, attributeSet);
        this.mBackgroundSecondColor = context.getColor(R.styleable.QMTaskProgressView_qm_background_second_color, -3355444);
        this.mButtonRadius = context.getFloat(R.styleable.QMTaskProgressView_qm_radius, (float) ConvertUtils.dp2px(6.0f));
        this.mAboveTextSize = context.getFloat(R.styleable.QMTaskProgressView_qm_text_size, (float) ConvertUtils.sp2px(8.0f));
        this.mTextColor = context.getColor(R.styleable.QMTaskProgressView_qm_text_color, -1);
        this.enableGradient = context.getBoolean(R.styleable.QMTaskProgressView_qm_enable_gradient, false);
        if (this.enableGradient) {
            initGradientColor(attributeSet, color);
        }
        context.recycle();
    }

    private int[] initGradientColor(int i, int i2) {
        this.mBackgroundColor = new int[2];
        int[] iArr = this.mBackgroundColor;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    private void init() {
        this.mMaxProgress = 100;
        this.mMinProgress = 0;
        this.mProgress = 0.0f;
        this.mBackgroundPaint = new Paint();
        this.mBackgroundPaint.setAntiAlias(true);
        this.mBackgroundPaint.setStyle(Style.FILL);
        this.mTextPaint = new Paint();
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize(this.mAboveTextSize);
        if (VERSION.SDK_INT >= 11) {
            setLayerType(1, this.mTextPaint);
        }
        invalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawBackground(canvas);
        drawTextAbove(canvas);
    }

    private void drawTextAbove(Canvas canvas) {
        float height = ((float) (canvas.getHeight() / 2)) - ((this.mTextPaint.descent() / 2.0f) + (this.mTextPaint.ascent() / 2.0f));
        if (this.mCurrentText == null) {
            this.mCurrentText = "";
        }
        float measureText = this.mTextPaint.measureText(this.mCurrentText.toString());
        this.mTextPaint.setColor(this.mTextColor);
        this.mTextPaint.setTextSize(this.mAboveTextSize);
        canvas.drawText(this.mCurrentText.toString(), (((float) getMeasuredWidth()) - measureText) / 2.0f, height, this.mTextPaint);
    }

    private void drawBackground(Canvas canvas) {
        float f;
        Canvas canvas2 = canvas;
        this.mBackgroundBounds = new RectF();
        if (this.mButtonRadius == 0.0f) {
            r0.mButtonRadius = (float) (getMeasuredHeight() / 2);
        }
        RectF rectF = r0.mBackgroundBounds;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = (float) getMeasuredWidth();
        r0.mBackgroundBounds.bottom = (float) getMeasuredHeight();
        r0.mBackgroundPaint.setShader(null);
        r0.mBackgroundPaint.setColor(r0.originBgColor);
        rectF = r0.mBackgroundBounds;
        float f2 = r0.mButtonRadius;
        canvas2.drawRoundRect(rectF, f2, f2, r0.mBackgroundPaint);
        rectF = r0.mBackgroundBounds;
        int i = r0.offset;
        rectF.set((float) i, (float) i, (float) (getMeasuredWidth() - r0.offset), (float) (getMeasuredHeight() - r0.offset));
        int[] iArr;
        float measuredWidth;
        float[] fArr;
        if (r0.enableGradient) {
            r0.mProgressPercent = r0.mProgress / (((float) r0.mMaxProgress) + 0.0f);
            iArr = new int[3];
            int[] iArr2 = r0.mBackgroundColor;
            iArr[0] = iArr2[0];
            iArr[1] = iArr2[1];
            iArr[2] = r0.mBackgroundSecondColor;
            measuredWidth = (float) getMeasuredWidth();
            fArr = new float[3];
            float f3 = r0.mProgressPercent;
            fArr[1] = f3;
            fArr[2] = f3 + 0.001f;
            LinearGradient linearGradient = r8;
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, fArr, TileMode.CLAMP);
            r0.mProgressBgGradient = linearGradient;
            r0.mBackgroundPaint.setShader(r0.mProgressBgGradient);
        } else {
            r0.mProgressPercent = r0.mProgress / (((float) r0.mMaxProgress) + 0.0f);
            measuredWidth = (float) getMeasuredWidth();
            iArr = new int[]{r0.mBackgroundColor[0], r0.mBackgroundSecondColor};
            fArr = new float[2];
            f = r0.mProgressPercent;
            fArr[0] = f;
            fArr[1] = f + 0.001f;
            r0.mProgressBgGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, fArr, TileMode.CLAMP);
            r0.mBackgroundPaint.setColor(r0.mBackgroundColor[0]);
            r0.mBackgroundPaint.setShader(r0.mProgressBgGradient);
        }
        rectF = r0.mBackgroundBounds;
        f = r0.mButtonRadius;
        canvas2.drawRoundRect(rectF, f, f, r0.mBackgroundPaint);
    }

    public void setMaxProgress(int i) {
        this.mMaxProgress = i;
    }

    public void setProgressValue(int i) {
        int i2 = this.mMinProgress;
        if (i < i2) {
            i = i2;
        }
        this.mProgress = (float) i;
        this.mCurrentText = getResources().getString(R.string.fq_qm_task_progress_text, new Object[]{Integer.valueOf(i), Integer.valueOf(this.mMaxProgress)});
        invalidate();
    }
}
