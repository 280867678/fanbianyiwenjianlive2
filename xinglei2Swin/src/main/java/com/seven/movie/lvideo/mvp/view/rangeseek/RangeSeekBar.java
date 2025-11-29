package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.seven.movie.lvideo.R;

public class RangeSeekBar extends ViewGroup {
    private static final int DEFAULT_LINE_COLOR = -42932;
    private static final int DEFAULT_LINE_SIZE = 1;
    private static final int DEFAULT_MASK_BACKGROUND = -1610612736;
    private static final int DEFAULT_THUMB_WIDTH = 7;
    private static final int DEFAULT_TICK_END = 5;
    private static final int DEFAULT_TICK_INTERVAL = 1;
    private static final int DEFAULT_TICK_START = 0;
    private static final String TAG = "RangeSeekBar";
    public static final int TYPE_LEFT = 1;
    public static final int TYPE_RIGHT = 2;
    private final Paint mBgPaint;
    private boolean mIsDragging;
    private int mLastX;
    private final ThumbView mLeftThumb;
    private final Paint mLinePaint;
    private float mLineSize;
    private int mOriginalX;
    private OnRangeChangeListener mRangeChangeListener;
    private final ThumbView mRightThumb;
    private int mThumbWidth;
    private int mTickCount;
    private int mTickEnd;
    private int mTickInterval;
    private int mTickStart;
    private int mTouchSlop;

    public interface OnRangeChangeListener {
        void onKeyDown(int i);

        void onKeyUp(int i, int i2, int i3);

        void onRangeChange(RangeSeekBar rangeSeekBar, int i, int i2, int i3);
    }

    private boolean isValidTickCount(int i) {
        return i > 1;
    }

    public RangeSeekBar(Context context) {
        this(context, null);
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTickStart = 0;
        this.mTickEnd = 5;
        this.mTickInterval = 1;
        this.mTickCount = (this.mTickEnd - this.mTickStart) / this.mTickInterval;
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.RangeSeekBar);
        this.mThumbWidth = attributeSet.getDimensionPixelOffset(R.styleable.RangeSeekBar_thumbWidth, 7);
        this.mLineSize = (float) attributeSet.getDimensionPixelOffset(R.styleable.RangeSeekBar_lineHeight, 1);
        this.mBgPaint = new Paint();
        this.mBgPaint.setColor(attributeSet.getColor(R.styleable.RangeSeekBar_maskColor, DEFAULT_MASK_BACKGROUND));
        this.mLinePaint = new Paint();
        this.mLinePaint.setColor(attributeSet.getColor(R.styleable.RangeSeekBar_lineColor, DEFAULT_LINE_COLOR));
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        Drawable drawable = attributeSet.getDrawable(R.styleable.RangeSeekBar_leftThumbDrawable);
        Drawable drawable2 = attributeSet.getDrawable(R.styleable.RangeSeekBar_rightThumbDrawable);
        if (drawable == null) {
            drawable = new ColorDrawable(DEFAULT_LINE_COLOR);
        }
        this.mLeftThumb = new ThumbView(context, drawable, this.mThumbWidth);
        if (drawable2 == null) {
            drawable2 = new ColorDrawable(DEFAULT_LINE_COLOR);
        }
        this.mRightThumb = new ThumbView(context, drawable2, this.mThumbWidth);
        setTickCount(attributeSet.getInteger(R.styleable.RangeSeekBar_tickCount, 5));
        setRangeIndex(attributeSet.getInteger(R.styleable.RangeSeekBar_leftThumbIndex, 0), attributeSet.getInteger(R.styleable.RangeSeekBar_rightThumbIndex, this.mTickCount));
        attributeSet.recycle();
        addView(this.mLeftThumb);
        addView(this.mRightThumb);
        setWillNotDraw(false);
    }

    private void setTickCount(int i) {
        int i2 = (i - this.mTickStart) / this.mTickInterval;
        if (isValidTickCount(i2)) {
            this.mTickEnd = i;
            this.mTickCount = i2;
            this.mRightThumb.setTickIndex(this.mTickCount);
            return;
        }
        throw new IllegalArgumentException("tickCount less than 2; invalid tickCount.");
    }

    private void setRangeIndex(int i, int i2) {
        if (indexOutOfRange(i, i2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Thumb index left ");
            stringBuilder.append(i);
            stringBuilder.append(", or right ");
            stringBuilder.append(i2);
            stringBuilder.append(" is out of bounds. Check that it is greater than the minimum (");
            stringBuilder.append(this.mTickStart);
            stringBuilder.append(") and less than the maximum value (");
            stringBuilder.append(this.mTickEnd);
            stringBuilder.append(")");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        if (this.mLeftThumb.getRangeIndex() != i) {
            this.mLeftThumb.setTickIndex(i);
        }
        if (this.mRightThumb.getRangeIndex() != i2) {
            this.mRightThumb.setTickIndex(i2);
        }
    }

    private boolean indexOutOfRange(int i, int i2) {
        if (i >= 0) {
            int i3 = this.mTickCount;
            if (i <= i3 && i2 >= 0) {
                if (i2 <= i3) {
                    return false;
                }
            }
        }
        return true;
    }

    private float getRangeLength() {
        int measuredWidth = getMeasuredWidth();
        int i = this.mThumbWidth;
        return measuredWidth < i ? 0.0f : (float) (measuredWidth - i);
    }

    public void setThumbWidth(int i) {
        this.mThumbWidth = i;
        this.mLeftThumb.setThumbWidth(i);
        this.mRightThumb.setThumbWidth(i);
    }

    public void setLeftThumbDrawable(Drawable drawable) {
        this.mLeftThumb.setThumbDrawable(drawable);
    }

    public void setRightThumbDrawable(Drawable drawable) {
        this.mRightThumb.setThumbDrawable(drawable);
    }

    public void setLineColor(int i) {
        this.mLinePaint.setColor(i);
    }

    public void setLineSize(float f) {
        this.mLineSize = f;
    }

    public void setMaskColor(int i) {
        this.mBgPaint.setColor(i);
    }

    protected void onMeasure(int i, int i2) {
        i = MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(i), 1073741824);
        super.onMeasure(i, i2);
        this.mLeftThumb.measure(i, i2);
        this.mRightThumb.measure(i, i2);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = this.mLeftThumb.getMeasuredWidth();
        i = this.mLeftThumb.getMeasuredHeight();
        this.mLeftThumb.layout(0, 0, z, i);
        this.mRightThumb.layout(0, 0, z, i);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        i = this.mLeftThumb;
        moveThumbByIndex(i, i.getRangeIndex());
        i = this.mRightThumb;
        moveThumbByIndex(i, i.getRangeIndex());
    }

    protected void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredWidth2 = this.mLeftThumb.getMeasuredWidth();
        float x = this.mLeftThumb.getX();
        float x2 = this.mRightThumb.getX();
        float f = this.mLineSize;
        float f2 = (float) measuredHeight;
        float f3 = f2 - f;
        Canvas canvas2 = canvas;
        float f4 = ((float) measuredWidth2) + x;
        float f5 = x2;
        canvas2.drawRect(f4, 0.0f, f5, f, this.mLinePaint);
        canvas2.drawRect(f4, f3, f5, f2, this.mLinePaint);
        measuredWidth2 = this.mThumbWidth;
        if (x > ((float) measuredWidth2)) {
            canvas.drawRect(0.0f, 0.0f, x + ((float) measuredWidth2), f2, r0.mBgPaint);
        }
        if (x2 < ((float) (measuredWidth - r0.mThumbWidth))) {
            canvas.drawRect(x2, 0.0f, (float) measuredWidth, f2, r0.mBgPaint);
        }
    }

    public void resetRangePos() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.mLeftThumb.getX(), 0.0f});
        ofFloat.setDuration(200);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{this.mRightThumb.getX(), (float) getMeasuredWidth()});
        ofFloat2.setDuration(200);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() - RangeSeekBar.this.mLeftThumb.getX());
                if (valueAnimator != null) {
                    RangeSeekBar.this.moveLeftThumbByPixel(valueAnimator);
                }
            }
        });
        ofFloat2.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() - RangeSeekBar.this.mRightThumb.getX());
                if (valueAnimator != null) {
                    RangeSeekBar.this.moveRightThumbByPixel(valueAnimator);
                }
            }
        });
        ofFloat.start();
        ofFloat2.start();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    motionEvent = (int) motionEvent.getX();
                    if (!this.mIsDragging && Math.abs(motionEvent - this.mOriginalX) > this.mTouchSlop) {
                        this.mIsDragging = true;
                    }
                    if (this.mIsDragging) {
                        action = motionEvent - this.mLastX;
                        if (this.mLeftThumb.isPressed()) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            moveLeftThumbByPixel(action);
                            invalidate();
                        } else if (this.mRightThumb.isPressed()) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            moveRightThumbByPixel(action);
                            invalidate();
                        }
                        z = true;
                    }
                    this.mLastX = motionEvent;
                    z2 = z;
                    return z2;
                } else if (action != 3) {
                }
            }
            this.mIsDragging = false;
            this.mLastX = 0;
            this.mOriginalX = 0;
            getParent().requestDisallowInterceptTouchEvent(false);
            if (this.mLeftThumb.isPressed() != null) {
                releaseLeftThumb();
                invalidate();
                motionEvent = this.mRangeChangeListener;
                if (motionEvent != null) {
                    motionEvent.onKeyUp(1, this.mLeftThumb.getRangeIndex(), this.mRightThumb.getRangeIndex());
                }
            } else if (this.mRightThumb.isPressed() != null) {
                releaseRightThumb();
                invalidate();
                motionEvent = this.mRangeChangeListener;
                if (motionEvent != null) {
                    motionEvent.onKeyUp(2, this.mLeftThumb.getRangeIndex(), this.mRightThumb.getRangeIndex());
                }
            }
            return z2;
        }
        action = (int) motionEvent.getX();
        motionEvent = (int) motionEvent.getY();
        this.mOriginalX = action;
        this.mLastX = action;
        this.mIsDragging = false;
        if (!this.mLeftThumb.isPressed() && this.mLeftThumb.isInTarget(action, motionEvent)) {
            this.mLeftThumb.setPressed(true);
            motionEvent = this.mRangeChangeListener;
            if (motionEvent != null) {
                motionEvent.onKeyDown(1);
            }
            return z2;
        } else if (!(this.mRightThumb.isPressed() || this.mRightThumb.isInTarget(action, motionEvent) == null)) {
            this.mRightThumb.setPressed(true);
            motionEvent = this.mRangeChangeListener;
            if (motionEvent != null) {
                motionEvent.onKeyDown(2);
            }
            return z2;
        }
        z2 = false;
        return z2;
    }

    private boolean moveThumbByIndex(ThumbView thumbView, int i) {
        thumbView.setX(((float) i) * getIntervalLength());
        if (thumbView.getRangeIndex() == i) {
            return null;
        }
        thumbView.setTickIndex(i);
        return true;
    }

    private void moveLeftThumbByPixel(int i) {
        float x = this.mLeftThumb.getX() + ((float) i);
        i = getIntervalLength();
        int i2 = this.mTickStart;
        int i3 = this.mTickInterval;
        float f = ((float) (i2 / i3)) * i;
        float f2 = ((float) (this.mTickEnd / i3)) * i;
        if (x > f && x < f2 && x < this.mRightThumb.getX() - ((float) this.mThumbWidth)) {
            this.mLeftThumb.setX(x);
            i = getNearestIndex(x);
            if (this.mLeftThumb.getRangeIndex() != i) {
                this.mLeftThumb.setTickIndex(i);
                notifyRangeChange(1);
            }
        }
    }

    private void moveRightThumbByPixel(int i) {
        float x = this.mRightThumb.getX() + ((float) i);
        i = getIntervalLength();
        int i2 = this.mTickStart;
        int i3 = this.mTickInterval;
        float f = ((float) (i2 / i3)) * i;
        float f2 = ((float) (this.mTickEnd / i3)) * i;
        if (x > f && x < f2 && x > this.mLeftThumb.getX() + ((float) this.mThumbWidth)) {
            this.mRightThumb.setX(x);
            i = getNearestIndex(x);
            if (this.mRightThumb.getRangeIndex() != i) {
                this.mRightThumb.setTickIndex(i);
                notifyRangeChange(2);
            }
        }
    }

    private void releaseLeftThumb() {
        int nearestIndex = getNearestIndex(this.mLeftThumb.getX());
        int rangeIndex = this.mRightThumb.getRangeIndex();
        if (nearestIndex >= rangeIndex) {
            nearestIndex = rangeIndex - 1;
        }
        if (moveThumbByIndex(this.mLeftThumb, nearestIndex)) {
            notifyRangeChange(1);
        }
        this.mLeftThumb.setPressed(false);
    }

    private void releaseRightThumb() {
        int nearestIndex = getNearestIndex(this.mRightThumb.getX());
        int rangeIndex = this.mLeftThumb.getRangeIndex();
        if (nearestIndex <= rangeIndex) {
            nearestIndex = rangeIndex + 1;
        }
        if (moveThumbByIndex(this.mRightThumb, nearestIndex)) {
            notifyRangeChange(2);
        }
        this.mRightThumb.setPressed(false);
    }

    private void notifyRangeChange(int i) {
        OnRangeChangeListener onRangeChangeListener = this.mRangeChangeListener;
        if (onRangeChangeListener != null) {
            onRangeChangeListener.onRangeChange(this, i, this.mLeftThumb.getRangeIndex(), this.mRightThumb.getRangeIndex());
        }
    }

    private int getNearestIndex(float f) {
        return Math.round(f / getIntervalLength());
    }

    private float getIntervalLength() {
        return getRangeLength() / ((float) this.mTickCount);
    }

    public int getLeftIndex() {
        return this.mLeftThumb.getRangeIndex();
    }

    public int getRightIndex() {
        return this.mRightThumb.getRangeIndex();
    }

    public void setOnRangeChangeListener(OnRangeChangeListener onRangeChangeListener) {
        this.mRangeChangeListener = onRangeChangeListener;
    }
}
