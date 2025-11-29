package com.seven.movie.commonres.loading2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.UiThread;
import com.seven.movie.commonres.R$color;
import java.util.Locale;

public class SmoothProgressDrawable extends Drawable implements Animatable {
    private static final long FRAME_DURATION = 16;
    private static final float OFFSET_PER_FRAME = 0.01f;
    private final Rect fBackgroundRect;
    private Drawable mBackgroundDrawable;
    private Rect mBounds;
    private Callbacks mCallbacks;
    private int[] mColors;
    private int mColorsIndex;
    private float mCurrentOffset;
    private int mCurrentSections;
    private boolean mFinishing;
    private float mFinishingOffset;
    private Interpolator mInterpolator;
    private int[] mLinearGradientColors;
    private float[] mLinearGradientPositions;
    private float mMaxOffset;
    private boolean mMirrorMode;
    private boolean mNewTurn;
    private Paint mPaint;
    private boolean mProgressiveStartActivated;
    private float mProgressiveStartSpeed;
    private float mProgressiveStopSpeed;
    private boolean mReversed;
    private boolean mRunning;
    private int mSectionsCount;
    private int mSeparatorLength;
    private float mSpeed;
    private int mStartSection;
    private float mStrokeWidth;
    private final Runnable mUpdater;
    private boolean mUseGradients;

    public static class Builder {
        private Drawable mBackgroundDrawableWhenHidden;
        private int[] mColors;
        private boolean mGenerateBackgroundUsingColors;
        private boolean mGradients;
        private Interpolator mInterpolator;
        private boolean mMirrorMode;
        private Callbacks mOnProgressiveStopEndedListener;
        private boolean mProgressiveStartActivated;
        private float mProgressiveStartSpeed;
        private float mProgressiveStopSpeed;
        private boolean mReversed;
        private int mSectionsCount;
        private float mSpeed;
        private int mStrokeSeparatorLength;
        private float mStrokeWidth;

        public Builder(Context context) {
            this(context, false);
        }

        public Builder(Context context, boolean z) {
            initValues(context, z);
        }

        public SmoothProgressDrawable build() {
            if (this.mGenerateBackgroundUsingColors) {
                r0.mBackgroundDrawableWhenHidden = SmoothProgressBarUtils.generateDrawableWithColors(r0.mColors, r0.mStrokeWidth);
            }
            return new SmoothProgressDrawable(r0.mInterpolator, r0.mSectionsCount, r0.mStrokeSeparatorLength, r0.mColors, r0.mStrokeWidth, r0.mSpeed, r0.mProgressiveStartSpeed, r0.mProgressiveStopSpeed, r0.mReversed, r0.mMirrorMode, r0.mOnProgressiveStopEndedListener, r0.mProgressiveStartActivated, r0.mBackgroundDrawableWhenHidden, r0.mGradients);
        }

        private void initValues(Context context, boolean z) {
            context = context.getResources();
            this.mInterpolator = new AccelerateInterpolator();
            if (z) {
                this.mSectionsCount = 4;
                this.mSpeed = 1.0f;
                this.mReversed = false;
                this.mProgressiveStartActivated = false;
                this.mColors = new int[]{true};
                this.mStrokeSeparatorLength = 4;
                this.mStrokeWidth = 4.0f;
            } else {
                this.mSectionsCount = 4;
                this.mSpeed = 1.0f;
                this.mReversed = false;
                this.mProgressiveStartActivated = false;
                this.mColors = new int[]{context.getColor(R$color.theme)};
                this.mStrokeSeparatorLength = 4;
                this.mStrokeWidth = 4.0f;
            }
            context = this.mSpeed;
            this.mProgressiveStartSpeed = context;
            this.mProgressiveStopSpeed = context;
            this.mGradients = false;
        }

        public Builder interpolator(Interpolator interpolator) {
            SmoothProgressBarUtils.checkNotNull(interpolator, "Interpolator");
            this.mInterpolator = interpolator;
            return this;
        }

        public Builder sectionsCount(int i) {
            SmoothProgressBarUtils.checkPositive(i, "Sections count");
            this.mSectionsCount = i;
            return this;
        }

        public Builder separatorLength(int i) {
            SmoothProgressBarUtils.checkPositiveOrZero((float) i, "Separator length");
            this.mStrokeSeparatorLength = i;
            return this;
        }

        public Builder color(int i) {
            this.mColors = new int[]{i};
            return this;
        }

        public Builder colors(int[] iArr) {
            SmoothProgressBarUtils.checkColors(iArr);
            this.mColors = iArr;
            return this;
        }

        public Builder strokeWidth(float f) {
            SmoothProgressBarUtils.checkPositiveOrZero(f, "Width");
            this.mStrokeWidth = f;
            return this;
        }

        public Builder speed(float f) {
            SmoothProgressBarUtils.checkSpeed(f);
            this.mSpeed = f;
            return this;
        }

        public Builder progressiveStartSpeed(float f) {
            SmoothProgressBarUtils.checkSpeed(f);
            this.mProgressiveStartSpeed = f;
            return this;
        }

        public Builder progressiveStopSpeed(float f) {
            SmoothProgressBarUtils.checkSpeed(f);
            this.mProgressiveStopSpeed = f;
            return this;
        }

        public Builder reversed(boolean z) {
            this.mReversed = z;
            return this;
        }

        public Builder mirrorMode(boolean z) {
            this.mMirrorMode = z;
            return this;
        }

        public Builder progressiveStart(boolean z) {
            this.mProgressiveStartActivated = z;
            return this;
        }

        public Builder callbacks(Callbacks callbacks) {
            this.mOnProgressiveStopEndedListener = callbacks;
            return this;
        }

        public Builder backgroundDrawable(Drawable drawable) {
            this.mBackgroundDrawableWhenHidden = drawable;
            return this;
        }

        public Builder generateBackgroundUsingColors() {
            this.mGenerateBackgroundUsingColors = true;
            return this;
        }

        public Builder gradients() {
            return gradients(true);
        }

        public Builder gradients(boolean z) {
            this.mGradients = z;
            return this;
        }
    }

    public interface Callbacks {
        void onStart();

        void onStop();
    }

    public int getOpacity() {
        return -2;
    }

    private SmoothProgressDrawable(Interpolator interpolator, int i, int i2, int[] iArr, float f, float f2, float f3, float f4, boolean z, boolean z2, Callbacks callbacks, boolean z3, Drawable drawable, boolean z4) {
        this.fBackgroundRect = new Rect();
        this.mUpdater = new Runnable() {
            public void run() {
                SmoothProgressDrawable smoothProgressDrawable;
                if (SmoothProgressDrawable.this.isFinishing()) {
                    smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.mFinishingOffset = smoothProgressDrawable.mFinishingOffset + (SmoothProgressDrawable.this.mProgressiveStopSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME);
                    smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.mCurrentOffset = smoothProgressDrawable.mCurrentOffset + (SmoothProgressDrawable.this.mProgressiveStopSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME);
                    if (SmoothProgressDrawable.this.mFinishingOffset >= 1.0f) {
                        SmoothProgressDrawable.this.stop();
                    }
                } else if (SmoothProgressDrawable.this.isStarting()) {
                    smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.mCurrentOffset = smoothProgressDrawable.mCurrentOffset + (SmoothProgressDrawable.this.mProgressiveStartSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME);
                } else {
                    smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.mCurrentOffset = smoothProgressDrawable.mCurrentOffset + (SmoothProgressDrawable.this.mSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME);
                }
                if (SmoothProgressDrawable.this.mCurrentOffset >= SmoothProgressDrawable.this.mMaxOffset) {
                    SmoothProgressDrawable.this.mNewTurn = true;
                    smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.mCurrentOffset = smoothProgressDrawable.mCurrentOffset - SmoothProgressDrawable.this.mMaxOffset;
                }
                if (SmoothProgressDrawable.this.isRunning()) {
                    smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.scheduleSelf(smoothProgressDrawable.mUpdater, SystemClock.uptimeMillis() + 16);
                }
                SmoothProgressDrawable.this.invalidateSelf();
            }
        };
        this.mRunning = false;
        this.mInterpolator = interpolator;
        this.mSectionsCount = i;
        this.mStartSection = 0;
        interpolator = this.mSectionsCount;
        this.mCurrentSections = interpolator;
        this.mSeparatorLength = i2;
        this.mSpeed = f2;
        this.mProgressiveStartSpeed = f3;
        this.mProgressiveStopSpeed = f4;
        this.mReversed = z;
        this.mColors = iArr;
        this.mColorsIndex = 0;
        this.mMirrorMode = z2;
        this.mFinishing = false;
        this.mBackgroundDrawable = drawable;
        this.mStrokeWidth = f;
        this.mMaxOffset = 1065353216 / ((float) interpolator);
        this.mPaint = new Paint();
        this.mPaint.setStrokeWidth(f);
        this.mPaint.setStyle(Style.STROKE);
        this.mPaint.setDither(false);
        this.mPaint.setAntiAlias(false);
        this.mProgressiveStartActivated = z3;
        this.mCallbacks = callbacks;
        this.mUseGradients = z4;
        refreshLinearGradientOptions();
    }

    @UiThread
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator != null) {
            this.mInterpolator = interpolator;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Interpolator cannot be null");
    }

    @UiThread
    public void setColors(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("Colors cannot be null or empty");
        }
        this.mColorsIndex = 0;
        this.mColors = iArr;
        refreshLinearGradientOptions();
        invalidateSelf();
    }

    @UiThread
    public void setColor(int i) {
        setColors(new int[]{i});
    }

    @UiThread
    public void setSpeed(float f) {
        if (f >= 0.0f) {
            this.mSpeed = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Speed must be >= 0");
    }

    @UiThread
    public void setProgressiveStartSpeed(float f) {
        if (f >= 0.0f) {
            this.mProgressiveStartSpeed = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStart must be >= 0");
    }

    @UiThread
    public void setProgressiveStopSpeed(float f) {
        if (f >= 0.0f) {
            this.mProgressiveStopSpeed = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStop must be >= 0");
    }

    @UiThread
    public void setSectionsCount(int i) {
        if (i > 0) {
            this.mSectionsCount = i;
            this.mMaxOffset = 1065353216 / ((float) this.mSectionsCount);
            this.mCurrentOffset %= this.mMaxOffset;
            refreshLinearGradientOptions();
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SectionsCount must be > 0");
    }

    @UiThread
    public void setSeparatorLength(int i) {
        if (i >= 0) {
            this.mSeparatorLength = i;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SeparatorLength must be >= 0");
    }

    @UiThread
    public void setStrokeWidth(float f) {
        if (f >= 0.0f) {
            this.mPaint.setStrokeWidth(f);
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("The strokeWidth must be >= 0");
    }

    @UiThread
    public void setReversed(boolean z) {
        if (this.mReversed != z) {
            this.mReversed = z;
            invalidateSelf();
        }
    }

    @UiThread
    public void setMirrorMode(boolean z) {
        if (this.mMirrorMode != z) {
            this.mMirrorMode = z;
            invalidateSelf();
        }
    }

    @UiThread
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.mBackgroundDrawable != drawable) {
            this.mBackgroundDrawable = drawable;
            invalidateSelf();
        }
    }

    public Drawable getBackgroundDrawable() {
        return this.mBackgroundDrawable;
    }

    public int[] getColors() {
        return this.mColors;
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    @UiThread
    public void setProgressiveStartActivated(boolean z) {
        this.mProgressiveStartActivated = z;
    }

    @UiThread
    public void setUseGradients(boolean z) {
        if (this.mUseGradients != z) {
            this.mUseGradients = z;
            refreshLinearGradientOptions();
            invalidateSelf();
        }
    }

    private void refreshLinearGradientOptions() {
        if (this.mUseGradients) {
            int i = this.mSectionsCount;
            this.mLinearGradientColors = new int[(i + 2)];
            this.mLinearGradientPositions = new float[(i + 2)];
            return;
        }
        this.mPaint.setShader(null);
        this.mLinearGradientColors = null;
        this.mLinearGradientPositions = null;
    }

    public void draw(Canvas canvas) {
        this.mBounds = getBounds();
        canvas.clipRect(this.mBounds);
        if (this.mNewTurn) {
            this.mColorsIndex = decrementColor(this.mColorsIndex);
            this.mNewTurn = false;
            if (isFinishing()) {
                this.mStartSection++;
                if (this.mStartSection > this.mSectionsCount) {
                    stop();
                    return;
                }
            }
            int i = this.mCurrentSections;
            if (i < this.mSectionsCount) {
                this.mCurrentSections = i + 1;
            }
        }
        if (this.mUseGradients) {
            prepareGradient();
        }
        drawStrokes(canvas);
    }

    @UiThread
    private void prepareGradient() {
        int abs;
        float f = 1.0f / ((float) this.mSectionsCount);
        int i = this.mColorsIndex;
        float[] fArr = this.mLinearGradientPositions;
        int i2 = 0;
        fArr[0] = 0.0f;
        fArr[fArr.length - 1] = 1.0f;
        int i3 = i - 1;
        if (i3 < 0) {
            i3 += this.mColors.length;
        }
        this.mLinearGradientColors[0] = this.mColors[i3];
        while (i2 < this.mSectionsCount) {
            float interpolation = this.mInterpolator.getInterpolation((((float) i2) * f) + this.mCurrentOffset);
            i2++;
            this.mLinearGradientPositions[i2] = interpolation;
            int[] iArr = this.mLinearGradientColors;
            int[] iArr2 = this.mColors;
            iArr[i2] = iArr2[i];
            i = (i + 1) % iArr2.length;
        }
        int[] iArr3 = this.mLinearGradientColors;
        iArr3[iArr3.length - 1] = this.mColors[i];
        if (this.mReversed && this.mMirrorMode) {
            Rect rect = this.mBounds;
            abs = Math.abs(rect.left - rect.right) / 2;
        } else {
            abs = this.mBounds.left;
        }
        float f2 = (float) abs;
        if (!this.mMirrorMode) {
            abs = this.mBounds.right;
        } else if (this.mReversed) {
            abs = this.mBounds.left;
        } else {
            rect = this.mBounds;
            abs = Math.abs(rect.left - rect.right) / 2;
        }
        float f3 = (float) abs;
        this.mPaint.setShader(new LinearGradient(f2, ((float) this.mBounds.centerY()) - (this.mStrokeWidth / 2.0f), f3, (this.mStrokeWidth / 2.0f) + ((float) this.mBounds.centerY()), this.mLinearGradientColors, this.mLinearGradientPositions, this.mMirrorMode ? TileMode.MIRROR : TileMode.CLAMP));
    }

    @UiThread
    private void drawStrokes(Canvas canvas) {
        Canvas canvas2 = canvas;
        float f = 1.0f;
        float f2 = 0.0f;
        if (this.mReversed) {
            canvas2.translate((float) r8.mBounds.width(), 0.0f);
            canvas2.scale(-1.0f, 1.0f);
        }
        int width = r8.mBounds.width();
        if (r8.mMirrorMode) {
            width /= 2;
        }
        int i = width;
        int i2 = (r8.mSeparatorLength + i) + r8.mSectionsCount;
        int centerY = r8.mBounds.centerY();
        width = r8.mSectionsCount;
        float f3 = 1.0f / ((float) width);
        int i3 = r8.mColorsIndex;
        int i4 = r8.mStartSection;
        int i5 = r8.mCurrentSections;
        float width2 = (i4 == i5 && i5 == width) ? (float) canvas.getWidth() : 0.0f;
        float f4 = width2;
        i5 = i3;
        float f5 = 0.0f;
        float f6 = 0.0f;
        int i6 = 0;
        while (i6 <= r8.mCurrentSections) {
            float f7;
            int i7;
            float f8;
            int i8;
            int i9;
            float f9;
            width2 = (((float) i6) * f3) + r8.mCurrentOffset;
            float max = Math.max(f2, width2 - f3);
            float f10 = (float) i2;
            f2 = (float) ((int) (Math.abs(r8.mInterpolator.getInterpolation(max) - r8.mInterpolator.getInterpolation(Math.min(width2, f))) * f10));
            float min = max + f2 < f10 ? Math.min(f2, (float) r8.mSeparatorLength) : 0.0f;
            max = f5 + (f2 > min ? f2 - min : 0.0f);
            if (max <= f5 || i6 < r8.mStartSection) {
                f7 = max;
                i7 = i5;
                f8 = f5;
                f = f6;
                i8 = i;
                i9 = i2;
                f9 = f4;
                i2 = i6;
            } else {
                i9 = i5;
                width2 = r8.mInterpolator.getInterpolation(Math.min(r8.mFinishingOffset, f)) * f10;
                f10 = (float) i;
                float max2 = Math.max(width2, Math.min(f10, f5));
                f7 = max;
                i7 = i9;
                float f11 = (float) centerY;
                f8 = f5;
                f = f6;
                i8 = i;
                f9 = f4;
                f4 = f11;
                i9 = i2;
                i2 = i6;
                drawLine(canvas, i, max2, f11, Math.min(f10, max), f4, i7);
                if (i2 == r8.mStartSection) {
                    f4 = max2 - ((float) r8.mSeparatorLength);
                    f6 = i2 != r8.mCurrentSections ? f8 + f2 : f;
                    f5 = f7 + min;
                    i5 = incrementColor(i7);
                    i6 = i2 + 1;
                    i2 = i9;
                    i = i8;
                    f = 1.0f;
                    f2 = 0.0f;
                }
            }
            f4 = f9;
            if (i2 != r8.mCurrentSections) {
            }
            f5 = f7 + min;
            i5 = incrementColor(i7);
            i6 = i2 + 1;
            i2 = i9;
            i = i8;
            f = 1.0f;
            f2 = 0.0f;
        }
        drawBackgroundIfNeeded(canvas2, f4, f6);
    }

    @UiThread
    private void drawLine(Canvas canvas, int i, float f, float f2, float f3, float f4, int i2) {
        int i3 = i;
        this.mPaint.setColor(this.mColors[i2]);
        if (!this.mMirrorMode) {
            canvas.drawLine(f, f2, f3, f4, r0.mPaint);
        } else if (r0.mReversed) {
            r1 = (float) i3;
            canvas.drawLine(r1 + f, f2, r1 + f3, f4, r0.mPaint);
            canvas.drawLine(r1 - f, f2, r1 - f3, f4, r0.mPaint);
        } else {
            Canvas canvas2 = canvas;
            float f5 = f2;
            float f6 = f4;
            canvas2.drawLine(f, f5, f3, f6, r0.mPaint);
            r1 = (float) (i3 * 2);
            canvas2.drawLine(r1 - f, f5, r1 - f3, f6, r0.mPaint);
        }
    }

    @UiThread
    private void drawBackgroundIfNeeded(Canvas canvas, float f, float f2) {
        if (this.mBackgroundDrawable != null) {
            this.fBackgroundRect.top = (int) ((((float) canvas.getHeight()) - this.mStrokeWidth) / 2.0f);
            this.fBackgroundRect.bottom = (int) ((((float) canvas.getHeight()) + this.mStrokeWidth) / 2.0f);
            Rect rect = this.fBackgroundRect;
            rect.left = 0;
            rect.right = this.mMirrorMode ? canvas.getWidth() / 2 : canvas.getWidth();
            this.mBackgroundDrawable.setBounds(this.fBackgroundRect);
            if (!isRunning()) {
                if (this.mMirrorMode != null) {
                    canvas.save();
                    canvas.translate((float) (canvas.getWidth() / 2), 0.0f);
                    drawBackground(canvas, 0.0f, (float) this.fBackgroundRect.width());
                    canvas.scale(-1.0f, 1.0f);
                    drawBackground(canvas, 0.0f, (float) this.fBackgroundRect.width());
                    canvas.restore();
                } else {
                    drawBackground(canvas, 0.0f, (float) this.fBackgroundRect.width());
                }
            } else if (isFinishing() || isStarting()) {
                if (f > f2) {
                    float f3 = f2;
                    f2 = f;
                    f = f3;
                }
                if (f > 0.0f) {
                    if (this.mMirrorMode) {
                        canvas.save();
                        canvas.translate((float) (canvas.getWidth() / 2), 0.0f);
                        if (this.mReversed) {
                            drawBackground(canvas, 0.0f, f);
                            canvas.scale(-1.0f, 1.0f);
                            drawBackground(canvas, 0.0f, f);
                        } else {
                            drawBackground(canvas, ((float) (canvas.getWidth() / 2)) - f, (float) (canvas.getWidth() / 2));
                            canvas.scale(-1.0f, 1.0f);
                            drawBackground(canvas, ((float) (canvas.getWidth() / 2)) - f, (float) (canvas.getWidth() / 2));
                        }
                        canvas.restore();
                    } else {
                        drawBackground(canvas, 0.0f, f);
                    }
                }
                if (f2 <= ((float) canvas.getWidth())) {
                    if (this.mMirrorMode != null) {
                        canvas.save();
                        canvas.translate((float) (canvas.getWidth() / 2), 0.0f);
                        if (this.mReversed != null) {
                            drawBackground(canvas, f2, (float) (canvas.getWidth() / 2));
                            canvas.scale(-1.0f, 1.0f);
                            drawBackground(canvas, f2, (float) (canvas.getWidth() / 2));
                        } else {
                            drawBackground(canvas, 0.0f, ((float) (canvas.getWidth() / 2)) - f2);
                            canvas.scale(-1.0f, 1.0f);
                            drawBackground(canvas, 0.0f, ((float) (canvas.getWidth() / 2)) - f2);
                        }
                        canvas.restore();
                    } else {
                        drawBackground(canvas, f2, (float) canvas.getWidth());
                    }
                }
            }
        }
    }

    @UiThread
    private void drawBackground(Canvas canvas, float f, float f2) {
        int save = canvas.save();
        canvas.clipRect(f, (float) ((int) ((((float) canvas.getHeight()) - this.mStrokeWidth) / 2.0f)), f2, (float) ((int) ((((float) canvas.getHeight()) + this.mStrokeWidth) / 2.0f)));
        this.mBackgroundDrawable.draw(canvas);
        canvas.restoreToCount(save);
    }

    @UiThread
    private int incrementColor(int i) {
        i++;
        return i >= this.mColors.length ? 0 : i;
    }

    @UiThread
    private int decrementColor(int i) {
        i--;
        return i < 0 ? this.mColors.length - 1 : i;
    }

    @UiThread
    public void progressiveStart() {
        progressiveStart(0);
    }

    @UiThread
    public void progressiveStart(int i) {
        resetProgressiveStart(i);
        start();
    }

    @UiThread
    private void resetProgressiveStart(int i) {
        checkColorIndex(i);
        this.mCurrentOffset = 0.0f;
        this.mFinishing = false;
        this.mFinishingOffset = 0.0f;
        this.mStartSection = 0;
        this.mCurrentSections = 0;
        this.mColorsIndex = i;
    }

    @UiThread
    public void progressiveStop() {
        this.mFinishing = true;
        this.mStartSection = 0;
    }

    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public void start() {
        if (this.mProgressiveStartActivated) {
            resetProgressiveStart(0);
        }
        if (!isRunning()) {
            Callbacks callbacks = this.mCallbacks;
            if (callbacks != null) {
                callbacks.onStart();
            }
            scheduleSelf(this.mUpdater, SystemClock.uptimeMillis() + 16);
            invalidateSelf();
        }
    }

    public void stop() {
        if (isRunning()) {
            Callbacks callbacks = this.mCallbacks;
            if (callbacks != null) {
                callbacks.onStop();
            }
            this.mRunning = false;
            unscheduleSelf(this.mUpdater);
        }
    }

    public void scheduleSelf(Runnable runnable, long j) {
        this.mRunning = true;
        super.scheduleSelf(runnable, j);
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public boolean isStarting() {
        return this.mCurrentSections < this.mSectionsCount;
    }

    public boolean isFinishing() {
        return this.mFinishing;
    }

    public void setCallbacks(Callbacks callbacks) {
        this.mCallbacks = callbacks;
    }

    private void checkColorIndex(int i) {
        if (i < 0 || i >= this.mColors.length) {
            throw new IllegalArgumentException(String.format(Locale.US, "Index %d not valid", new Object[]{Integer.valueOf(i)}));
        }
    }
}
