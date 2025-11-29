package com.seven.movie.commonres.loading2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.UiThread;
import com.seven.movie.commonres.C4053R;
import java.util.Locale;

/* loaded from: classes10.dex */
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

    /* loaded from: classes10.dex */
    public interface Callbacks {
        void onStart();

        void onStop();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    private SmoothProgressDrawable(Interpolator interpolator, int i, int i2, int[] iArr, float f, float f2, float f3, float f4, boolean z, boolean z2, Callbacks callbacks, boolean z3, Drawable drawable, boolean z4) {
        this.fBackgroundRect = new Rect();
        this.mUpdater = new Runnable() { // from class: com.seven.movie.commonres.loading2.SmoothProgressDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                if (SmoothProgressDrawable.this.isFinishing()) {
                    SmoothProgressDrawable.this.mFinishingOffset += SmoothProgressDrawable.this.mProgressiveStopSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME;
                    SmoothProgressDrawable.this.mCurrentOffset += SmoothProgressDrawable.this.mProgressiveStopSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME;
                    if (SmoothProgressDrawable.this.mFinishingOffset >= 1.0f) {
                        SmoothProgressDrawable.this.stop();
                    }
                } else if (SmoothProgressDrawable.this.isStarting()) {
                    SmoothProgressDrawable.this.mCurrentOffset += SmoothProgressDrawable.this.mProgressiveStartSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME;
                } else {
                    SmoothProgressDrawable.this.mCurrentOffset += SmoothProgressDrawable.this.mSpeed * SmoothProgressDrawable.OFFSET_PER_FRAME;
                }
                if (SmoothProgressDrawable.this.mCurrentOffset >= SmoothProgressDrawable.this.mMaxOffset) {
                    SmoothProgressDrawable.this.mNewTurn = true;
                    SmoothProgressDrawable.this.mCurrentOffset -= SmoothProgressDrawable.this.mMaxOffset;
                }
                if (SmoothProgressDrawable.this.isRunning()) {
                    SmoothProgressDrawable smoothProgressDrawable = SmoothProgressDrawable.this;
                    smoothProgressDrawable.scheduleSelf(smoothProgressDrawable.mUpdater, SystemClock.uptimeMillis() + 16);
                }
                SmoothProgressDrawable.this.invalidateSelf();
            }
        };
        this.mRunning = false;
        this.mInterpolator = interpolator;
        this.mSectionsCount = i;
        this.mStartSection = 0;
        int i3 = this.mSectionsCount;
        this.mCurrentSections = i3;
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
        this.mMaxOffset = 1.0f / i3;
        this.mPaint = new Paint();
        this.mPaint.setStrokeWidth(f);
        this.mPaint.setStyle(Paint.Style.STROKE);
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
            this.mMaxOffset = 1.0f / this.mSectionsCount;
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
            this.mLinearGradientColors = new int[i + 2];
            this.mLinearGradientPositions = new float[i + 2];
            return;
        }
        this.mPaint.setShader(null);
        this.mLinearGradientColors = null;
        this.mLinearGradientPositions = null;
    }

    @Override // android.graphics.drawable.Drawable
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
        int[] iArr;
        int i;
        int i2;
        float f = 1.0f / this.mSectionsCount;
        int i3 = this.mColorsIndex;
        float[] fArr = this.mLinearGradientPositions;
        int i4 = 0;
        fArr[0] = 0.0f;
        fArr[fArr.length - 1] = 1.0f;
        int i5 = i3 - 1;
        if (i5 < 0) {
            i5 += this.mColors.length;
        }
        this.mLinearGradientColors[0] = this.mColors[i5];
        while (i4 < this.mSectionsCount) {
            float interpolation = this.mInterpolator.getInterpolation((i4 * f) + this.mCurrentOffset);
            i4++;
            this.mLinearGradientPositions[i4] = interpolation;
            int[] iArr2 = this.mLinearGradientColors;
            int[] iArr3 = this.mColors;
            iArr2[i4] = iArr3[i3];
            i3 = (i3 + 1) % iArr3.length;
        }
        this.mLinearGradientColors[iArr.length - 1] = this.mColors[i3];
        if (!this.mReversed || !this.mMirrorMode) {
            i = this.mBounds.left;
        } else {
            Rect rect = this.mBounds;
            i = Math.abs(rect.left - rect.right) / 2;
        }
        float f2 = i;
        if (!this.mMirrorMode) {
            i2 = this.mBounds.right;
        } else if (this.mReversed) {
            i2 = this.mBounds.left;
        } else {
            Rect rect2 = this.mBounds;
            i2 = Math.abs(rect2.left - rect2.right) / 2;
        }
        this.mPaint.setShader(new LinearGradient(f2, this.mBounds.centerY() - (this.mStrokeWidth / 2.0f), i2, (this.mStrokeWidth / 2.0f) + this.mBounds.centerY(), this.mLinearGradientColors, this.mLinearGradientPositions, this.mMirrorMode ? Shader.TileMode.MIRROR : Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @UiThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void drawStrokes(Canvas canvas) {
        float f;
        int i;
        float f2;
        int i2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        if (this.mReversed) {
            canvas.translate(this.mBounds.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        int width = this.mBounds.width();
        if (this.mMirrorMode) {
            width /= 2;
        }
        int i3 = this.mSeparatorLength + width + this.mSectionsCount;
        int centerY = this.mBounds.centerY();
        int i4 = this.mSectionsCount;
        float f5 = 1.0f / i4;
        int i5 = this.mColorsIndex;
        int i6 = this.mStartSection;
        int i7 = this.mCurrentSections;
        float width2 = (i6 == i7 && i7 == i4) ? canvas.getWidth() : 0.0f;
        int i8 = i5;
        float f6 = 0.0f;
        float f7 = 0.0f;
        int i9 = 0;
        while (i9 <= this.mCurrentSections) {
            float f8 = (i9 * f5) + this.mCurrentOffset;
            float max = Math.max(f4, f8 - f5);
            float f9 = i3;
            float abs = (int) (Math.abs(this.mInterpolator.getInterpolation(max) - this.mInterpolator.getInterpolation(Math.min(f8, f3))) * f9);
            float min = max + abs < f9 ? Math.min(abs, this.mSeparatorLength) : 0.0f;
            float f10 = f6 + (abs > min ? abs - min : 0.0f);
            if (f10 <= f6 || i9 < this.mStartSection) {
                f2 = f10;
                i = i8;
                f = f6;
                f7 = f7;
                width = width;
                i3 = i3;
                width2 = width2;
                i2 = i9;
            } else {
                float interpolation = this.mInterpolator.getInterpolation(Math.min(this.mFinishingOffset, f3)) * f9;
                float f11 = width;
                float max2 = Math.max(interpolation, Math.min(f11, f6));
                float f12 = centerY;
                f2 = f10;
                i = i8;
                f = f6;
                f7 = f7;
                width = width;
                width2 = width2;
                i3 = i3;
                i2 = i9;
                drawLine(canvas, width, max2, f12, Math.min(f11, f10), f12, i);
                if (i2 == this.mStartSection) {
                    width2 = max2 - this.mSeparatorLength;
                    if (i2 != this.mCurrentSections) {
                        f7 = f + abs;
                    }
                    f6 = f2 + min;
                    i8 = incrementColor(i);
                    i9 = i2 + 1;
                    f3 = 1.0f;
                    f4 = 0.0f;
                }
            }
            if (i2 != this.mCurrentSections) {
            }
            f6 = f2 + min;
            i8 = incrementColor(i);
            i9 = i2 + 1;
            f3 = 1.0f;
            f4 = 0.0f;
        }
        drawBackgroundIfNeeded(canvas, width2, f7);
    }

    @UiThread
    private void drawLine(Canvas canvas, int i, float f, float f2, float f3, float f4, int i2) {
        this.mPaint.setColor(this.mColors[i2]);
        if (!this.mMirrorMode) {
            canvas.drawLine(f, f2, f3, f4, this.mPaint);
        } else if (this.mReversed) {
            float f5 = i;
            canvas.drawLine(f5 + f, f2, f5 + f3, f4, this.mPaint);
            canvas.drawLine(f5 - f, f2, f5 - f3, f4, this.mPaint);
        } else {
            canvas.drawLine(f, f2, f3, f4, this.mPaint);
            float f6 = i * 2;
            canvas.drawLine(f6 - f, f2, f6 - f3, f4, this.mPaint);
        }
    }

    @UiThread
    private void drawBackgroundIfNeeded(Canvas canvas, float f, float f2) {
        if (this.mBackgroundDrawable != null) {
            this.fBackgroundRect.top = (int) ((canvas.getHeight() - this.mStrokeWidth) / 2.0f);
            this.fBackgroundRect.bottom = (int) ((canvas.getHeight() + this.mStrokeWidth) / 2.0f);
            Rect rect = this.fBackgroundRect;
            rect.left = 0;
            rect.right = this.mMirrorMode ? canvas.getWidth() / 2 : canvas.getWidth();
            this.mBackgroundDrawable.setBounds(this.fBackgroundRect);
            if (!isRunning()) {
                if (this.mMirrorMode) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    drawBackground(canvas, 0.0f, this.fBackgroundRect.width());
                    canvas.scale(-1.0f, 1.0f);
                    drawBackground(canvas, 0.0f, this.fBackgroundRect.width());
                    canvas.restore();
                    return;
                }
                drawBackground(canvas, 0.0f, this.fBackgroundRect.width());
            } else if (isFinishing() || isStarting()) {
                if (f > f2) {
                    f2 = f;
                    f = f2;
                }
                if (f > 0.0f) {
                    if (this.mMirrorMode) {
                        canvas.save();
                        canvas.translate(canvas.getWidth() / 2, 0.0f);
                        if (this.mReversed) {
                            drawBackground(canvas, 0.0f, f);
                            canvas.scale(-1.0f, 1.0f);
                            drawBackground(canvas, 0.0f, f);
                        } else {
                            drawBackground(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                            canvas.scale(-1.0f, 1.0f);
                            drawBackground(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                        }
                        canvas.restore();
                    } else {
                        drawBackground(canvas, 0.0f, f);
                    }
                }
                if (f2 > canvas.getWidth()) {
                    return;
                }
                if (this.mMirrorMode) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    if (this.mReversed) {
                        drawBackground(canvas, f2, canvas.getWidth() / 2);
                        canvas.scale(-1.0f, 1.0f);
                        drawBackground(canvas, f2, canvas.getWidth() / 2);
                    } else {
                        drawBackground(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                        canvas.scale(-1.0f, 1.0f);
                        drawBackground(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                    }
                    canvas.restore();
                    return;
                }
                drawBackground(canvas, f2, canvas.getWidth());
            }
        }
    }

    @UiThread
    private void drawBackground(Canvas canvas, float f, float f2) {
        int save = canvas.save();
        canvas.clipRect(f, (int) ((canvas.getHeight() - this.mStrokeWidth) / 2.0f), f2, (int) ((canvas.getHeight() + this.mStrokeWidth) / 2.0f));
        this.mBackgroundDrawable.draw(canvas);
        canvas.restoreToCount(save);
    }

    @UiThread
    private int incrementColor(int i) {
        int i2 = i + 1;
        if (i2 >= this.mColors.length) {
            return 0;
        }
        return i2;
    }

    @UiThread
    private int decrementColor(int i) {
        int i2 = i - 1;
        return i2 < 0 ? this.mColors.length - 1 : i2;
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

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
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

    @Override // android.graphics.drawable.Animatable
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

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        this.mRunning = true;
        super.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Animatable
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
            throw new IllegalArgumentException(String.format(Locale.US, "Index %d not valid", Integer.valueOf(i)));
        }
    }

    /* loaded from: classes10.dex */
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
                this.mBackgroundDrawableWhenHidden = SmoothProgressBarUtils.generateDrawableWithColors(this.mColors, this.mStrokeWidth);
            }
            return new SmoothProgressDrawable(this.mInterpolator, this.mSectionsCount, this.mStrokeSeparatorLength, this.mColors, this.mStrokeWidth, this.mSpeed, this.mProgressiveStartSpeed, this.mProgressiveStopSpeed, this.mReversed, this.mMirrorMode, this.mOnProgressiveStopEndedListener, this.mProgressiveStartActivated, this.mBackgroundDrawableWhenHidden, this.mGradients);
        }

        private void initValues(Context context, boolean z) {
            Resources resources = context.getResources();
            this.mInterpolator = new AccelerateInterpolator();
            if (!z) {
                this.mSectionsCount = 4;
                this.mSpeed = 1.0f;
                this.mReversed = false;
                this.mProgressiveStartActivated = false;
                this.mColors = new int[]{resources.getColor(C4053R.C4056color.theme)};
                this.mStrokeSeparatorLength = 4;
                this.mStrokeWidth = 4.0f;
            } else {
                this.mSectionsCount = 4;
                this.mSpeed = 1.0f;
                this.mReversed = false;
                this.mProgressiveStartActivated = false;
                this.mColors = new int[]{-13388315};
                this.mStrokeSeparatorLength = 4;
                this.mStrokeWidth = 4.0f;
            }
            float f = this.mSpeed;
            this.mProgressiveStartSpeed = f;
            this.mProgressiveStopSpeed = f;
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
            SmoothProgressBarUtils.checkPositiveOrZero(i, "Separator length");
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
}
