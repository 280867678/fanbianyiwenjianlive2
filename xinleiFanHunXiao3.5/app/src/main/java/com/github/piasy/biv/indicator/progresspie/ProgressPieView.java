package com.github.piasy.biv.indicator.progresspie;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import com.github.piasy.biv.C2478R;

/* loaded from: classes7.dex */
public class ProgressPieView extends View {
    private static final int DEFAULT_MAX = 100;
    private static final int DEFAULT_PROGRESS = 0;
    private static final int DEFAULT_START_ANGLE = -90;
    private static final float DEFAULT_STROKE_WIDTH = 3.0f;
    private static final float DEFAULT_TEXT_SIZE = 14.0f;
    private static final int DEFAULT_VIEW_SIZE = 96;
    public static final int FAST_ANIMATION_SPEED = 1;
    public static final int FILL_TYPE_CENTER = 1;
    public static final int FILL_TYPE_RADIAL = 0;
    public static final int MEDIUM_ANIMATION_SPEED = 25;
    public static final int SLOW_ANIMATION_SPEED = 50;
    private static LruCache<String, Typeface> sTypefaceCache = new LruCache<>(8);
    private AnimationHandler mAnimationHandler;
    private int mAnimationSpeed;
    private Paint mBackgroundPaint;
    private boolean mCounterclockwise;
    private DisplayMetrics mDisplayMetrics;
    private Drawable mImage;
    private Rect mImageRect;
    private RectF mInnerRectF;
    private boolean mInverted;
    private OnProgressListener mListener;
    private int mMax;
    private int mProgress;
    private int mProgressFillType;
    private Paint mProgressPaint;
    private boolean mShowImage;
    private boolean mShowStroke;
    private boolean mShowText;
    private int mStartAngle;
    private Paint mStrokePaint;
    private float mStrokeWidth;
    private String mText;
    private Paint mTextPaint;
    private float mTextSize;
    private String mTypeface;
    private int mViewSize;

    /* loaded from: classes7.dex */
    public interface OnProgressListener {
        void onProgressChanged(int i, int i2);

        void onProgressCompleted();
    }

    public ProgressPieView(Context context) {
        this(context, null);
    }

    public ProgressPieView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressPieView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMax = 100;
        this.mProgress = 0;
        this.mStartAngle = DEFAULT_START_ANGLE;
        this.mInverted = false;
        this.mCounterclockwise = false;
        this.mShowStroke = true;
        this.mStrokeWidth = 3.0f;
        this.mShowText = true;
        this.mTextSize = 14.0f;
        this.mShowImage = true;
        this.mProgressFillType = 0;
        this.mAnimationSpeed = 25;
        this.mAnimationHandler = new AnimationHandler();
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mDisplayMetrics = context.getResources().getDisplayMetrics();
        float f = this.mStrokeWidth;
        DisplayMetrics displayMetrics = this.mDisplayMetrics;
        this.mStrokeWidth = f * displayMetrics.density;
        this.mTextSize *= displayMetrics.scaledDensity;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2478R.styleable.ProgressPieView);
        Resources resources = getResources();
        this.mMax = obtainStyledAttributes.getInteger(C2478R.styleable.ProgressPieView_ppvMax, this.mMax);
        this.mProgress = obtainStyledAttributes.getInteger(C2478R.styleable.ProgressPieView_ppvProgress, this.mProgress);
        this.mStartAngle = obtainStyledAttributes.getInt(C2478R.styleable.ProgressPieView_ppvStartAngle, this.mStartAngle);
        this.mInverted = obtainStyledAttributes.getBoolean(C2478R.styleable.ProgressPieView_ppvInverted, this.mInverted);
        this.mCounterclockwise = obtainStyledAttributes.getBoolean(C2478R.styleable.ProgressPieView_ppvCounterclockwise, this.mCounterclockwise);
        this.mStrokeWidth = obtainStyledAttributes.getDimension(C2478R.styleable.ProgressPieView_ppvStrokeWidth, this.mStrokeWidth);
        this.mTypeface = obtainStyledAttributes.getString(C2478R.styleable.ProgressPieView_ppvTypeface);
        this.mTextSize = obtainStyledAttributes.getDimension(C2478R.styleable.ProgressPieView_android_textSize, this.mTextSize);
        this.mText = obtainStyledAttributes.getString(C2478R.styleable.ProgressPieView_android_text);
        this.mShowStroke = obtainStyledAttributes.getBoolean(C2478R.styleable.ProgressPieView_ppvShowStroke, this.mShowStroke);
        this.mShowText = obtainStyledAttributes.getBoolean(C2478R.styleable.ProgressPieView_ppvShowText, this.mShowText);
        this.mImage = obtainStyledAttributes.getDrawable(C2478R.styleable.ProgressPieView_ppvImage);
        int color = obtainStyledAttributes.getColor(C2478R.styleable.ProgressPieView_ppvBackgroundColor, resources.getColor(C2478R.C2479color.default_background_color));
        int color2 = obtainStyledAttributes.getColor(C2478R.styleable.ProgressPieView_ppvProgressColor, resources.getColor(C2478R.C2479color.default_progress_color));
        int color3 = obtainStyledAttributes.getColor(C2478R.styleable.ProgressPieView_ppvStrokeColor, resources.getColor(C2478R.C2479color.default_stroke_color));
        int color4 = obtainStyledAttributes.getColor(C2478R.styleable.ProgressPieView_android_textColor, resources.getColor(C2478R.C2479color.default_text_color));
        this.mProgressFillType = obtainStyledAttributes.getInteger(C2478R.styleable.ProgressPieView_ppvProgressFillType, this.mProgressFillType);
        obtainStyledAttributes.recycle();
        this.mBackgroundPaint = new Paint(1);
        this.mBackgroundPaint.setColor(color);
        this.mBackgroundPaint.setStyle(Paint.Style.FILL);
        this.mProgressPaint = new Paint(1);
        this.mProgressPaint.setColor(color2);
        this.mProgressPaint.setStyle(Paint.Style.FILL);
        this.mStrokePaint = new Paint(1);
        this.mStrokePaint.setColor(color3);
        this.mStrokePaint.setStyle(Paint.Style.STROKE);
        this.mStrokePaint.setStrokeWidth(this.mStrokeWidth);
        this.mTextPaint = new Paint(1);
        this.mTextPaint.setColor(color4);
        this.mTextPaint.setTextSize(this.mTextSize);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
        this.mInnerRectF = new RectF();
        this.mImageRect = new Rect();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int resolveSize = View.resolveSize(96, i);
        int resolveSize2 = View.resolveSize(96, i2);
        this.mViewSize = Math.min(resolveSize, resolveSize2);
        setMeasuredDimension(resolveSize, resolveSize2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        AssetManager assets;
        super.onDraw(canvas);
        RectF rectF = this.mInnerRectF;
        int i = this.mViewSize;
        rectF.set(0.0f, 0.0f, i, i);
        this.mInnerRectF.offset((getWidth() - this.mViewSize) / 2, (getHeight() - this.mViewSize) / 2);
        if (this.mShowStroke) {
            float strokeWidth = (int) ((this.mStrokePaint.getStrokeWidth() / 2.0f) + 0.5f);
            this.mInnerRectF.inset(strokeWidth, strokeWidth);
        }
        float centerX = this.mInnerRectF.centerX();
        float centerY = this.mInnerRectF.centerY();
        canvas.drawArc(this.mInnerRectF, 0.0f, 360.0f, true, this.mBackgroundPaint);
        int i2 = this.mProgressFillType;
        if (i2 == 0) {
            float f = (this.mProgress * 360) / this.mMax;
            if (this.mInverted) {
                f -= 360.0f;
            }
            if (this.mCounterclockwise) {
                f = -f;
            }
            canvas.drawArc(this.mInnerRectF, this.mStartAngle, f, true, this.mProgressPaint);
        } else if (i2 == 1) {
            float f2 = (this.mViewSize / 2) * (this.mProgress / this.mMax);
            if (this.mShowStroke) {
                f2 = (f2 + 0.5f) - this.mStrokePaint.getStrokeWidth();
            }
            canvas.drawCircle(centerX, centerY, f2, this.mProgressPaint);
        } else {
            throw new IllegalArgumentException("Invalid Progress Fill = " + this.mProgressFillType);
        }
        if (!TextUtils.isEmpty(this.mText) && this.mShowText) {
            if (!TextUtils.isEmpty(this.mTypeface)) {
                Typeface typeface = sTypefaceCache.get(this.mTypeface);
                if (!(typeface != null || getResources() == null || (assets = getResources().getAssets()) == null)) {
                    typeface = Typeface.createFromAsset(assets, this.mTypeface);
                    sTypefaceCache.put(this.mTypeface, typeface);
                }
                this.mTextPaint.setTypeface(typeface);
            }
            canvas.drawText(this.mText, (int) centerX, (int) (centerY - ((this.mTextPaint.descent() + this.mTextPaint.ascent()) / 2.0f)), this.mTextPaint);
        }
        Drawable drawable = this.mImage;
        if (drawable != null && this.mShowImage) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            this.mImageRect.set(0, 0, intrinsicWidth, intrinsicWidth);
            this.mImageRect.offset((getWidth() - intrinsicWidth) / 2, (getHeight() - intrinsicWidth) / 2);
            this.mImage.setBounds(this.mImageRect);
            this.mImage.draw(canvas);
        }
        if (this.mShowStroke) {
            canvas.drawOval(this.mInnerRectF, this.mStrokePaint);
        }
    }

    public int getMax() {
        return this.mMax;
    }

    public void setMax(int i) {
        if (i <= 0 || i < this.mProgress) {
            throw new IllegalArgumentException(String.format("Max (%d) must be > 0 and >= %d", Integer.valueOf(i), Integer.valueOf(this.mProgress)));
        }
        this.mMax = i;
        invalidate();
    }

    public void setAnimationSpeed(int i) {
        this.mAnimationSpeed = i;
    }

    public int getAnimationSpeed() {
        return this.mAnimationSpeed;
    }

    public void animateProgressFill() {
        this.mAnimationHandler.removeMessages(0);
        this.mAnimationHandler.setAnimateTo(this.mMax);
        this.mAnimationHandler.sendEmptyMessage(0);
        invalidate();
    }

    public void animateProgressFill(int i) {
        this.mAnimationHandler.removeMessages(0);
        if (i > this.mMax || i < 0) {
            throw new IllegalArgumentException(String.format("Animation progress (%d) is greater than the max progress (%d) or lower than 0 ", Integer.valueOf(i), Integer.valueOf(this.mMax)));
        }
        this.mAnimationHandler.setAnimateTo(i);
        this.mAnimationHandler.sendEmptyMessage(0);
        invalidate();
    }

    public void stopAnimating() {
        this.mAnimationHandler.removeMessages(0);
        this.mAnimationHandler.setAnimateTo(this.mProgress);
        invalidate();
    }

    public int getProgress() {
        return this.mProgress;
    }

    public void setProgress(int i) {
        int i2 = this.mMax;
        if (i > i2 || i < 0) {
            throw new IllegalArgumentException(String.format("Progress (%d) must be between %d and %d", Integer.valueOf(i), 0, Integer.valueOf(this.mMax)));
        }
        this.mProgress = i;
        OnProgressListener onProgressListener = this.mListener;
        if (onProgressListener != null) {
            int i3 = this.mProgress;
            if (i3 == i2) {
                onProgressListener.onProgressCompleted();
            } else {
                onProgressListener.onProgressChanged(i3, i2);
            }
        }
        invalidate();
    }

    public int getStartAngle() {
        return this.mStartAngle;
    }

    public void setStartAngle(int i) {
        this.mStartAngle = i;
    }

    public boolean isInverted() {
        return this.mInverted;
    }

    public void setInverted(boolean z) {
        this.mInverted = z;
    }

    public boolean isCounterclockwise() {
        return this.mCounterclockwise;
    }

    public void setCounterclockwise(boolean z) {
        this.mCounterclockwise = z;
    }

    public int getProgressColor() {
        return this.mProgressPaint.getColor();
    }

    public void setProgressColor(int i) {
        this.mProgressPaint.setColor(i);
        invalidate();
    }

    public int getBackgroundColor() {
        return this.mBackgroundPaint.getColor();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.mBackgroundPaint.setColor(i);
        invalidate();
    }

    public int getTextColor() {
        return this.mTextPaint.getColor();
    }

    public void setTextColor(int i) {
        this.mTextPaint.setColor(i);
        invalidate();
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public void setTextSize(int i) {
        this.mTextSize = i * this.mDisplayMetrics.scaledDensity;
        this.mTextPaint.setTextSize(this.mTextSize);
        invalidate();
    }

    public String getText() {
        return this.mText;
    }

    public void setText(String str) {
        this.mText = str;
        invalidate();
    }

    public String getTypeface() {
        return this.mTypeface;
    }

    public void setTypeface(String str) {
        this.mTypeface = str;
        invalidate();
    }

    public boolean isTextShowing() {
        return this.mShowText;
    }

    public void setShowText(boolean z) {
        this.mShowText = z;
        invalidate();
    }

    public int getStrokeColor() {
        return this.mStrokePaint.getColor();
    }

    public void setStrokeColor(int i) {
        this.mStrokePaint.setColor(i);
        invalidate();
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public void setStrokeWidth(int i) {
        this.mStrokeWidth = i * this.mDisplayMetrics.density;
        this.mStrokePaint.setStrokeWidth(this.mStrokeWidth);
        invalidate();
    }

    public boolean isStrokeShowing() {
        return this.mShowStroke;
    }

    public void setShowStroke(boolean z) {
        this.mShowStroke = z;
        invalidate();
    }

    public Drawable getImageDrawable() {
        return this.mImage;
    }

    public void setImageDrawable(Drawable drawable) {
        this.mImage = drawable;
        invalidate();
    }

    public void setImageResource(int i) {
        if (getResources() != null) {
            this.mImage = getResources().getDrawable(i);
            invalidate();
        }
    }

    public boolean isImageShowing() {
        return this.mShowImage;
    }

    public void setShowImage(boolean z) {
        this.mShowImage = z;
        invalidate();
    }

    public int getProgressFillType() {
        return this.mProgressFillType;
    }

    public void setProgressFillType(int i) {
        this.mProgressFillType = i;
    }

    public void setOnProgressListener(OnProgressListener onProgressListener) {
        this.mListener = onProgressListener;
    }

    /* loaded from: classes7.dex */
    private class AnimationHandler extends Handler {
        private int mAnimateTo;

        private AnimationHandler() {
        }

        public void setAnimateTo(int i) {
            this.mAnimateTo = i;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (ProgressPieView.this.mProgress > this.mAnimateTo) {
                ProgressPieView progressPieView = ProgressPieView.this;
                progressPieView.setProgress(progressPieView.mProgress - 1);
                sendEmptyMessageDelayed(0, ProgressPieView.this.mAnimationSpeed);
            } else if (ProgressPieView.this.mProgress < this.mAnimateTo) {
                ProgressPieView progressPieView2 = ProgressPieView.this;
                progressPieView2.setProgress(progressPieView2.mProgress + 1);
                sendEmptyMessageDelayed(0, ProgressPieView.this.mAnimationSpeed);
            } else {
                removeMessages(0);
            }
        }
    }
}
