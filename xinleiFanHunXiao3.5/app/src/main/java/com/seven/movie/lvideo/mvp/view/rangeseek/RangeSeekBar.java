package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.seven.movie.lvideo.C4717R;

/* loaded from: classes14.dex */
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

    /* loaded from: classes14.dex */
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4717R.styleable.RangeSeekBar);
        this.mThumbWidth = obtainStyledAttributes.getDimensionPixelOffset(C4717R.styleable.RangeSeekBar_thumbWidth, 7);
        this.mLineSize = obtainStyledAttributes.getDimensionPixelOffset(C4717R.styleable.RangeSeekBar_lineHeight, 1);
        this.mBgPaint = new Paint();
        this.mBgPaint.setColor(obtainStyledAttributes.getColor(C4717R.styleable.RangeSeekBar_maskColor, DEFAULT_MASK_BACKGROUND));
        this.mLinePaint = new Paint();
        this.mLinePaint.setColor(obtainStyledAttributes.getColor(C4717R.styleable.RangeSeekBar_lineColor, DEFAULT_LINE_COLOR));
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        Drawable drawable = obtainStyledAttributes.getDrawable(C4717R.styleable.RangeSeekBar_leftThumbDrawable);
        Drawable drawable2 = obtainStyledAttributes.getDrawable(C4717R.styleable.RangeSeekBar_rightThumbDrawable);
        this.mLeftThumb = new ThumbView(context, drawable == null ? new ColorDrawable(DEFAULT_LINE_COLOR) : drawable, this.mThumbWidth);
        this.mRightThumb = new ThumbView(context, drawable2 == null ? new ColorDrawable(DEFAULT_LINE_COLOR) : drawable2, this.mThumbWidth);
        setTickCount(obtainStyledAttributes.getInteger(C4717R.styleable.RangeSeekBar_tickCount, 5));
        setRangeIndex(obtainStyledAttributes.getInteger(C4717R.styleable.RangeSeekBar_leftThumbIndex, 0), obtainStyledAttributes.getInteger(C4717R.styleable.RangeSeekBar_rightThumbIndex, this.mTickCount));
        obtainStyledAttributes.recycle();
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
        if (!indexOutOfRange(i, i2)) {
            if (this.mLeftThumb.getRangeIndex() != i) {
                this.mLeftThumb.setTickIndex(i);
            }
            if (this.mRightThumb.getRangeIndex() != i2) {
                this.mRightThumb.setTickIndex(i2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Thumb index left " + i + ", or right " + i2 + " is out of bounds. Check that it is greater than the minimum (" + this.mTickStart + ") and less than the maximum value (" + this.mTickEnd + ")");
    }

    private boolean indexOutOfRange(int i, int i2) {
        int i3;
        return i < 0 || i > (i3 = this.mTickCount) || i2 < 0 || i2 > i3;
    }

    private float getRangeLength() {
        int measuredWidth = getMeasuredWidth();
        int i = this.mThumbWidth;
        if (measuredWidth < i) {
            return 0.0f;
        }
        return measuredWidth - i;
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

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        super.onMeasure(makeMeasureSpec, i2);
        this.mLeftThumb.measure(makeMeasureSpec, i2);
        this.mRightThumb.measure(makeMeasureSpec, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.mLeftThumb.getMeasuredWidth();
        int measuredHeight = this.mLeftThumb.getMeasuredHeight();
        this.mLeftThumb.layout(0, 0, measuredWidth, measuredHeight);
        this.mRightThumb.layout(0, 0, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        ThumbView thumbView = this.mLeftThumb;
        moveThumbByIndex(thumbView, thumbView.getRangeIndex());
        ThumbView thumbView2 = this.mRightThumb;
        moveThumbByIndex(thumbView2, thumbView2.getRangeIndex());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredWidth2 = this.mLeftThumb.getMeasuredWidth();
        float x = this.mLeftThumb.getX();
        float x2 = this.mRightThumb.getX();
        float f = this.mLineSize;
        float f2 = measuredHeight;
        float f3 = measuredWidth2 + x;
        canvas.drawRect(f3, 0.0f, x2, f, this.mLinePaint);
        canvas.drawRect(f3, f2 - f, x2, f2, this.mLinePaint);
        int i = this.mThumbWidth;
        if (x > i) {
            canvas.drawRect(0.0f, 0.0f, x + i, f2, this.mBgPaint);
        }
        if (x2 < measuredWidth - this.mThumbWidth) {
            canvas.drawRect(x2, 0.0f, measuredWidth, f2, this.mBgPaint);
        }
    }

    public void resetRangePos() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.mLeftThumb.getX(), 0.0f);
        ofFloat.setDuration(200L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.mRightThumb.getX(), getMeasuredWidth());
        ofFloat2.setDuration(200L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() - RangeSeekBar.this.mLeftThumb.getX());
                if (floatValue != 0) {
                    RangeSeekBar.this.moveLeftThumbByPixel(floatValue);
                }
            }
        });
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.lvideo.mvp.view.rangeseek.RangeSeekBar.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() - RangeSeekBar.this.mRightThumb.getX());
                if (floatValue != 0) {
                    RangeSeekBar.this.moveRightThumbByPixel(floatValue);
                }
            }
        });
        ofFloat.start();
        ofFloat2.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        if (r0 != 3) goto L_0x0105;
     */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int x = (int) motionEvent.getX();
                    if (!this.mIsDragging && Math.abs(x - this.mOriginalX) > this.mTouchSlop) {
                        this.mIsDragging = true;
                    }
                    if (this.mIsDragging) {
                        int i = x - this.mLastX;
                        if (this.mLeftThumb.isPressed()) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            moveLeftThumbByPixel(i);
                            invalidate();
                        } else if (this.mRightThumb.isPressed()) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            moveRightThumbByPixel(i);
                            invalidate();
                        }
                        z = true;
                    }
                    this.mLastX = x;
                    return z;
                }
            }
            this.mIsDragging = false;
            this.mLastX = 0;
            this.mOriginalX = 0;
            getParent().requestDisallowInterceptTouchEvent(false);
            if (this.mLeftThumb.isPressed()) {
                releaseLeftThumb();
                invalidate();
                OnRangeChangeListener onRangeChangeListener = this.mRangeChangeListener;
                if (onRangeChangeListener == null) {
                    return true;
                }
                onRangeChangeListener.onKeyUp(1, this.mLeftThumb.getRangeIndex(), this.mRightThumb.getRangeIndex());
                return true;
            } else if (this.mRightThumb.isPressed()) {
                releaseRightThumb();
                invalidate();
                OnRangeChangeListener onRangeChangeListener2 = this.mRangeChangeListener;
                if (onRangeChangeListener2 == null) {
                    return true;
                }
                onRangeChangeListener2.onKeyUp(2, this.mLeftThumb.getRangeIndex(), this.mRightThumb.getRangeIndex());
                return true;
            }
        } else {
            int x2 = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.mOriginalX = x2;
            this.mLastX = x2;
            this.mIsDragging = false;
            if (!this.mLeftThumb.isPressed() && this.mLeftThumb.isInTarget(x2, y)) {
                this.mLeftThumb.setPressed(true);
                OnRangeChangeListener onRangeChangeListener3 = this.mRangeChangeListener;
                if (onRangeChangeListener3 == null) {
                    return true;
                }
                onRangeChangeListener3.onKeyDown(1);
                return true;
            } else if (!this.mRightThumb.isPressed() && this.mRightThumb.isInTarget(x2, y)) {
                this.mRightThumb.setPressed(true);
                OnRangeChangeListener onRangeChangeListener4 = this.mRangeChangeListener;
                if (onRangeChangeListener4 == null) {
                    return true;
                }
                onRangeChangeListener4.onKeyDown(2);
                return true;
            }
        }
        return false;
    }

    private boolean moveThumbByIndex(ThumbView thumbView, int i) {
        thumbView.setX(i * getIntervalLength());
        if (thumbView.getRangeIndex() == i) {
            return false;
        }
        thumbView.setTickIndex(i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveLeftThumbByPixel(int i) {
        float x = this.mLeftThumb.getX() + i;
        float intervalLength = getIntervalLength();
        int i2 = this.mTickStart;
        int i3 = this.mTickInterval;
        float f = (this.mTickEnd / i3) * intervalLength;
        if (x > (i2 / i3) * intervalLength && x < f && x < this.mRightThumb.getX() - this.mThumbWidth) {
            this.mLeftThumb.setX(x);
            int nearestIndex = getNearestIndex(x);
            if (this.mLeftThumb.getRangeIndex() != nearestIndex) {
                this.mLeftThumb.setTickIndex(nearestIndex);
                notifyRangeChange(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveRightThumbByPixel(int i) {
        float x = this.mRightThumb.getX() + i;
        float intervalLength = getIntervalLength();
        int i2 = this.mTickStart;
        int i3 = this.mTickInterval;
        float f = (this.mTickEnd / i3) * intervalLength;
        if (x > (i2 / i3) * intervalLength && x < f && x > this.mLeftThumb.getX() + this.mThumbWidth) {
            this.mRightThumb.setX(x);
            int nearestIndex = getNearestIndex(x);
            if (this.mRightThumb.getRangeIndex() != nearestIndex) {
                this.mRightThumb.setTickIndex(nearestIndex);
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
        return getRangeLength() / this.mTickCount;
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
