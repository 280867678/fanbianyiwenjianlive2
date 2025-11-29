package com.slzhibo.library.ui.view.widget.progress;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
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
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.ConvertUtils;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView.OnProgressListener;

public class YYLikeSeatProgressView extends View {
    private boolean flag;
    private int gradient1color;
    private int gradient2color;
    private OnProgressListener listener;
    private float mAboveTextSize;
    private RectF mBackgroundBounds;
    private Paint mBackgroundPaint;
    private float mButtonRadius;
    private CharSequence mCurrentText;
    private int mMaxProgress;
    private float mProgress;
    private ValueAnimator mProgressAnimation;
    private LinearGradient mProgressBgGradient;
    private float mProgressPercent;
    private int mTextColor;
    private Paint mTextPaint;
    private int offset;
    private int originBgColor;
    private int unFinishedColor;
    private String userId;

    public YYLikeSeatProgressView(Context context) {
        this(context, null);
    }

    public YYLikeSeatProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YYLikeSeatProgressView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgress = -1082130432;
        this.mAboveTextSize = (float) ConvertUtils.sp2px(1092616192);
        this.offset = 0;
        this.flag = true;
        initAttrs(context, attributeSet);
        init();
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        context = context.obtainStyledAttributes(attributeSet, R.styleable.YYLikeSeatProgressView);
        this.originBgColor = context.getColor(R.styleable.YYLikeSeatProgressView_background_origin_color, -1);
        this.gradient1color = context.getColor(R.styleable.YYLikeSeatProgressView_background_gradient1_color, Color.parseColor("#6699ff"));
        this.gradient2color = context.getColor(R.styleable.YYLikeSeatProgressView_background_gradient2_color, -3355444);
        this.mButtonRadius = context.getFloat(R.styleable.YYLikeSeatProgressView_yy_radius, (float) (getMeasuredHeight() / 2));
        this.mAboveTextSize = context.getDimension(R.styleable.YYLikeSeatProgressView_yy_text_size, (float) ConvertUtils.sp2px(10.0f));
        this.mTextColor = context.getColor(R.styleable.YYLikeSeatProgressView_yy_text_color, -1);
        this.offset = context.getInt(R.styleable.YYLikeSeatProgressView_yy_stork_width, 0);
        this.unFinishedColor = context.getColor(R.styleable.YYLikeSeatProgressView_background_unfinished_color, -7829368);
        context.recycle();
    }

    private void setupAnimations() {
        this.mProgressAnimation = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        this.mProgressAnimation.setInterpolator(new LinearInterpolator());
        this.mProgressAnimation.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                YYLikeSeatProgressView yYLikeSeatProgressView = YYLikeSeatProgressView.this;
                yYLikeSeatProgressView.mProgress = (float) ((int) (((float) yYLikeSeatProgressView.mMaxProgress) * (1.0f - valueAnimator)));
                YYLikeSeatProgressView.this.invalidate();
                if (YYLikeSeatProgressView.this.mProgress == 0.0f && YYLikeSeatProgressView.this.flag != null) {
                    YYLikeSeatProgressView.this.flag = false;
                    if (YYLikeSeatProgressView.this.listener != null) {
                        YYLikeSeatProgressView.this.listener.onFinish();
                    }
                }
            }
        });
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            this.mProgress = (float) this.mMaxProgress;
        }
    }

    public void setListener(OnProgressListener onProgressListener) {
        this.listener = onProgressListener;
    }

    private void init() {
        this.mMaxProgress = 100;
        this.mProgress = (float) this.mMaxProgress;
        this.mBackgroundPaint = new Paint();
        this.mBackgroundPaint.setAntiAlias(true);
        this.mBackgroundPaint.setStyle(Style.FILL);
        this.mTextPaint = new Paint();
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize(this.mAboveTextSize);
        if (VERSION.SDK_INT >= 11) {
            setLayerType(1, this.mTextPaint);
        }
        setupAnimations();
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
        this.mBackgroundBounds = new RectF();
        if (this.mButtonRadius == 0.0f) {
            this.mButtonRadius = (float) (getMeasuredHeight() / 2);
        }
        RectF rectF = this.mBackgroundBounds;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = (float) getMeasuredWidth();
        this.mBackgroundBounds.bottom = (float) getMeasuredHeight();
        this.mBackgroundPaint.setShader(null);
        this.mBackgroundPaint.setColor(this.originBgColor);
        rectF = this.mBackgroundBounds;
        float f = this.mButtonRadius;
        canvas.drawRoundRect(rectF, f, f, this.mBackgroundPaint);
        rectF = this.mBackgroundBounds;
        int i = this.offset;
        rectF.set((float) i, (float) i, (float) (getMeasuredWidth() - this.offset), (float) (getMeasuredHeight() - this.offset));
        this.mProgressPercent = this.mProgress / (((float) this.mMaxProgress) * 1.0f);
        int[] iArr = new int[]{this.gradient1color, this.gradient2color, this.unFinishedColor};
        float measuredWidth = (float) getMeasuredWidth();
        r0 = new float[3];
        float f2 = this.mProgressPercent;
        r0[1] = f2;
        r0[2] = f2;
        this.mProgressBgGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, r0, TileMode.CLAMP);
        this.mBackgroundPaint.setShader(this.mProgressBgGradient);
        rectF = this.mBackgroundBounds;
        float f3 = this.mButtonRadius;
        canvas.drawRoundRect(rectF, f3, f3, this.mBackgroundPaint);
    }

    public void setCurrentText(String str) {
        this.mCurrentText = str;
        invalidate();
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void startAnim(boolean z) {
        OnProgressListener onProgressListener = this.listener;
        if (onProgressListener != null) {
            onProgressListener.onStart(z, this.userId);
        }
        this.flag = true;
        this.mProgressAnimation.start();
    }

    public void onRelease() {
        ValueAnimator valueAnimator = this.mProgressAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
