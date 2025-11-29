package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.FillType;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.util.ArrayList;
import java.util.List;

public class MaterialProgressDrawable extends Drawable implements Animatable {
    private static final int ANIMATION_DURATION = 1332;
    private static final byte ARROW_HEIGHT = (byte) 5;
    private static final byte ARROW_HEIGHT_LARGE = (byte) 6;
    private static final float ARROW_OFFSET_ANGLE = 5.0f;
    private static final byte ARROW_WIDTH = (byte) 10;
    private static final byte ARROW_WIDTH_LARGE = (byte) 12;
    private static final float CENTER_RADIUS = 8.75f;
    private static final float CENTER_RADIUS_LARGE = 12.5f;
    private static final byte CIRCLE_DIAMETER = (byte) 40;
    private static final byte CIRCLE_DIAMETER_LARGE = (byte) 56;
    private static final int[] COLORS = new int[]{-16777216};
    private static final float COLOR_START_DELAY_OFFSET = 0.75f;
    public static final byte DEFAULT = (byte) 1;
    private static final float END_TRIM_START_DELAY_OFFSET = 0.5f;
    private static final float FULL_ROTATION = 1080.0f;
    public static final byte LARGE = (byte) 0;
    private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    static final Interpolator MATERIAL_INTERPOLATOR = new FastOutSlowInInterpolator();
    private static final float MAX_PROGRESS_ARC = 0.8f;
    private static final byte NUM_POINTS = (byte) 5;
    private static final float START_TRIM_DURATION_OFFSET = 0.5f;
    private static final float STROKE_WIDTH = 2.5f;
    private static final float STROKE_WIDTH_LARGE = 3.0f;
    private Animation mAnimation;
    private final List<Animation> mAnimators = new ArrayList();
    boolean mFinishing;
    private float mHeight;
    private View mParent;
    private final Ring mRing = new Ring();
    private float mRotation;
    float mRotationCount;
    private float mWidth;

    private class Ring {
        Path mArrow;
        int mArrowHeight;
        final Paint mArrowPaint = new Paint();
        float mArrowScale;
        int mArrowWidth;
        int mColorIndex;
        int[] mColors;
        int mCurrentColor;
        float mEndTrim = 0.0f;
        final Paint mPaint = new Paint();
        double mRingCenterRadius;
        float mRotation = 0.0f;
        boolean mShowArrow;
        float mStartTrim = 0.0f;
        float mStartingEndTrim;
        float mStartingRotation;
        float mStartingStartTrim;
        float mStrokeInset = MaterialProgressDrawable.STROKE_WIDTH;
        float mStrokeWidth = MaterialProgressDrawable.ARROW_OFFSET_ANGLE;
        final RectF mTempBounds = new RectF();

        Ring() {
            this.mPaint.setStrokeCap(Cap.SQUARE);
            this.mPaint.setAntiAlias(true);
            this.mPaint.setStyle(Style.STROKE);
            this.mArrowPaint.setStyle(Style.FILL);
            this.mArrowPaint.setAntiAlias(true);
        }

        public void draw(Canvas canvas, Rect rect) {
            RectF rectF = this.mTempBounds;
            rectF.set(rect);
            float f = this.mStrokeInset;
            rectF.inset(f, f);
            f = this.mStartTrim;
            float f2 = this.mRotation;
            float f3 = (f + f2) * 360.0f;
            float f4 = ((this.mEndTrim + f2) * 360.0f) - f3;
            if (f4 != 0.0f) {
                this.mPaint.setColor(this.mCurrentColor);
                canvas.drawArc(rectF, f3, f4, false, this.mPaint);
            }
            drawTriangle(canvas, f3, f4, rect);
        }

        private void drawTriangle(Canvas canvas, float f, float f2, Rect rect) {
            if (this.mShowArrow) {
                Path path = this.mArrow;
                if (path == null) {
                    this.mArrow = new Path();
                    this.mArrow.setFillType(FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = ((float) (((int) this.mStrokeInset) / 2)) * this.mArrowScale;
                double cos = this.mRingCenterRadius * Math.cos(0.0d);
                double exactCenterX = (double) rect.exactCenterX();
                Double.isNaN(exactCenterX);
                float f4 = (float) (cos + exactCenterX);
                exactCenterX = this.mRingCenterRadius * Math.sin(0.0d);
                double exactCenterY = (double) rect.exactCenterY();
                Double.isNaN(exactCenterY);
                float f5 = (float) (exactCenterX + exactCenterY);
                this.mArrow.moveTo(0.0f, 0.0f);
                this.mArrow.lineTo(((float) this.mArrowWidth) * this.mArrowScale, 0.0f);
                Path path2 = this.mArrow;
                float f6 = (float) this.mArrowWidth;
                float f7 = this.mArrowScale;
                path2.lineTo((f6 * f7) / 2.0f, ((float) this.mArrowHeight) * f7);
                this.mArrow.offset(f4 - f3, f5);
                this.mArrow.close();
                this.mArrowPaint.setColor(this.mCurrentColor);
                canvas.rotate((f + f2) - MaterialProgressDrawable.ARROW_OFFSET_ANGLE, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.mArrow, this.mArrowPaint);
            }
        }

        public void setColorIndex(int i) {
            this.mColorIndex = i;
            this.mCurrentColor = this.mColors[this.mColorIndex];
        }

        public int getNextColor() {
            return this.mColors[getNextColorIndex()];
        }

        private int getNextColorIndex() {
            return (this.mColorIndex + 1) % this.mColors.length;
        }

        public void goToNextColor() {
            setColorIndex(getNextColorIndex());
        }

        public int getStartingColor() {
            return this.mColors[this.mColorIndex];
        }

        public void setInsets(int i, int i2) {
            i = (float) Math.min(i, i2);
            double d = this.mRingCenterRadius;
            if (d > 0.0d) {
                if (i >= 0) {
                    i = (double) (i / 1073741824);
                    Double.isNaN(i);
                    i -= d;
                    this.mStrokeInset = (float) i;
                }
            }
            i = Math.ceil((double) (this.mStrokeWidth / 1073741824));
            this.mStrokeInset = (float) i;
        }

        public void storeOriginals() {
            this.mStartingStartTrim = this.mStartTrim;
            this.mStartingEndTrim = this.mEndTrim;
            this.mStartingRotation = this.mRotation;
        }

        public void resetOriginals() {
            this.mStartingStartTrim = 0.0f;
            this.mStartingEndTrim = 0.0f;
            this.mStartingRotation = 0.0f;
            this.mStartTrim = 0.0f;
            this.mEndTrim = 0.0f;
            this.mRotation = 0.0f;
        }
    }

    private int evaluateColorChange(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        i &= 255;
        return ((((i3 + ((int) (((float) (((i2 >> 24) & 255) - i3)) * f))) << 24) | ((i4 + ((int) (((float) (((i2 >> 16) & 255) - i4)) * f))) << 16)) | ((i5 + ((int) (((float) (((i2 >> 8) & 255) - i5)) * f))) << 8)) | (i + ((int) (f * ((float) ((i2 & 255) - i)))));
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i) {
    }

    public MaterialProgressDrawable(View view) {
        this.mParent = view;
        setColorSchemeColors(COLORS);
        updateSizes(1);
        setupAnimators();
    }

    private void setSizeParameters(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.mWidth = ((float) i) * f5;
        this.mHeight = ((float) i2) * f5;
        this.mRing.setColorIndex(0);
        f2 *= f5;
        this.mRing.mPaint.setStrokeWidth(f2);
        i = this.mRing;
        i.mStrokeWidth = f2;
        i.mRingCenterRadius = (double) (f * f5);
        i.mArrowWidth = (int) (f3 * f5);
        i.mArrowHeight = (int) (f4 * f5);
        i.setInsets((int) this.mWidth, (int) this.mHeight);
        invalidateSelf();
    }

    public void updateSizes(int i) {
        if (i == 0) {
            setSizeParameters(56, 56, CENTER_RADIUS_LARGE, 3.0f, 12.0f, 6.0f);
        } else {
            setSizeParameters(40, 40, CENTER_RADIUS, STROKE_WIDTH, 10.0f, ARROW_OFFSET_ANGLE);
        }
    }

    public void showArrow(boolean z) {
        Ring ring = this.mRing;
        if (ring.mShowArrow != z) {
            ring.mShowArrow = z;
            invalidateSelf();
        }
    }

    public void setArrowScale(float f) {
        Ring ring = this.mRing;
        if (ring.mArrowScale != f) {
            ring.mArrowScale = f;
            invalidateSelf();
        }
    }

    public void setStartEndTrim(float f, float f2) {
        Ring ring = this.mRing;
        ring.mStartTrim = f;
        ring.mEndTrim = f2;
        invalidateSelf();
    }

    public void setProgressRotation(float f) {
        this.mRing.mRotation = f;
        invalidateSelf();
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        Ring ring = this.mRing;
        ring.mColors = iArr;
        ring.setColorIndex(null);
    }

    public int getIntrinsicHeight() {
        return (int) this.mHeight;
    }

    public int getIntrinsicWidth() {
        return (int) this.mWidth;
    }

    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int save = canvas.save();
        canvas.rotate(this.mRotation, bounds.exactCenterX(), bounds.exactCenterY());
        this.mRing.draw(canvas, bounds);
        canvas.restoreToCount(save);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.mRing.mPaint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    void setRotation(float f) {
        this.mRotation = f;
        invalidateSelf();
    }

    public boolean isRunning() {
        List list = this.mAnimators;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animation animation = (Animation) list.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    public void start() {
        this.mAnimation.reset();
        this.mRing.storeOriginals();
        Ring ring = this.mRing;
        if (ring.mEndTrim != ring.mStartTrim) {
            this.mFinishing = true;
            this.mAnimation.setDuration(666);
            this.mParent.startAnimation(this.mAnimation);
            return;
        }
        ring.setColorIndex(0);
        this.mRing.resetOriginals();
        this.mAnimation.setDuration(1332);
        this.mParent.startAnimation(this.mAnimation);
    }

    public void stop() {
        this.mParent.clearAnimation();
        this.mRing.setColorIndex(0);
        this.mRing.resetOriginals();
        showArrow(false);
        setRotation(0.0f);
    }

    float getMinProgressArc(Ring ring) {
        double d = (double) ring.mStrokeWidth;
        double d2 = ring.mRingCenterRadius * 6.283185307179586d;
        Double.isNaN(d);
        return (float) Math.toRadians(d / d2);
    }

    void updateRingColor(float f, Ring ring) {
        if (f > 0.75f) {
            ring.mCurrentColor = evaluateColorChange((f - 0.75f) / 0.25f, ring.getStartingColor(), ring.getNextColor());
        }
    }

    void applyFinishTranslation(float f, Ring ring) {
        updateRingColor(f, ring);
        float floor = (float) (Math.floor((double) (ring.mStartingRotation / MAX_PROGRESS_ARC)) + 1.0d);
        float minProgressArc = getMinProgressArc(ring);
        float f2 = ring.mStartingStartTrim;
        float f3 = ring.mStartingEndTrim;
        setStartEndTrim(f2 + (((f3 - minProgressArc) - f2) * f), f3);
        ring = ring.mStartingRotation;
        setProgressRotation(ring + ((floor - ring) * f));
    }

    private void setupAnimators() {
        final Ring ring = this.mRing;
        Animation anonymousClass1 = new Animation() {
            public void applyTransformation(float f, Transformation transformation) {
                transformation = MaterialProgressDrawable.this;
                if (transformation.mFinishing) {
                    transformation.applyFinishTranslation(f, ring);
                    return;
                }
                transformation = transformation.getMinProgressArc(ring);
                Ring ring = ring;
                float f2 = ring.mStartingEndTrim;
                float f3 = ring.mStartingStartTrim;
                float f4 = ring.mStartingRotation;
                MaterialProgressDrawable.this.updateRingColor(f, ring);
                if (f <= 0.5f) {
                    float f5 = f / 0.5f;
                    ring.mStartTrim = f3 + ((MaterialProgressDrawable.MAX_PROGRESS_ARC - transformation) * MaterialProgressDrawable.MATERIAL_INTERPOLATOR.getInterpolation(f5));
                }
                if (f > 0.5f) {
                    float f6 = MaterialProgressDrawable.MAX_PROGRESS_ARC - transformation;
                    transformation = (f - 1056964608) / 1056964608;
                    ring.mEndTrim = f2 + (f6 * MaterialProgressDrawable.MATERIAL_INTERPOLATOR.getInterpolation(transformation));
                }
                MaterialProgressDrawable.this.setProgressRotation(f4 + (0.25f * f));
                f *= 216.0f;
                MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
                materialProgressDrawable.setRotation(f + ((materialProgressDrawable.mRotationCount / MaterialProgressDrawable.ARROW_OFFSET_ANGLE) * MaterialProgressDrawable.FULL_ROTATION));
            }
        };
        anonymousClass1.setRepeatCount(-1);
        anonymousClass1.setRepeatMode(1);
        anonymousClass1.setInterpolator(LINEAR_INTERPOLATOR);
        anonymousClass1.setAnimationListener(new AnimationListener() {
            public void onAnimationEnd(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                MaterialProgressDrawable.this.mRotationCount = 0.0f;
            }

            public void onAnimationRepeat(Animation animation) {
                ring.storeOriginals();
                ring.goToNextColor();
                Ring ring = ring;
                ring.mStartTrim = ring.mEndTrim;
                MaterialProgressDrawable materialProgressDrawable = MaterialProgressDrawable.this;
                if (materialProgressDrawable.mFinishing) {
                    materialProgressDrawable.mFinishing = false;
                    animation.setDuration(1332);
                    MaterialProgressDrawable.this.showArrow(false);
                    return;
                }
                materialProgressDrawable.mRotationCount = (materialProgressDrawable.mRotationCount + 1.0f) % MaterialProgressDrawable.ARROW_OFFSET_ANGLE;
            }
        });
        this.mAnimation = anonymousClass1;
    }
}
