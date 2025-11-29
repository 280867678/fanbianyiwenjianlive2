package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview.PathsDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class DropBoxHeader extends InternalAbstract implements RefreshHeader {
    protected static int[] drawable1Colors = new int[]{-1249039, -245496};
    protected static String[] drawable1Paths = new String[]{"M3 2h18v20h-18z", "m4,1c-1.105,0 -2,0.895 -2,2v3,11 3,1c0,1.105 0.895,2 2,2h2,12 2c1.105,0 2,-0.895 2,-2v-1,-3 -11,-3c0,-1.105 -0.895,-2 -2,-2h-2,-12 -2zM3.5,3h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,3h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,6h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,6h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,9h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,9h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,12h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,12h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,15h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,15h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,18h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,18h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5z"};
    protected static int[] drawable2Colors = new int[]{-76695, -2773417};
    protected static String[] drawable2Paths = new String[]{"M49,16.5l-14,-14l-27,0l0,53l41,0z", "m16,23.5h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1L16,21.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1z", "m16,15.5h10c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1L16,13.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1z", "M41,29.5L16,29.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1z", "M41,37.5L16,37.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1z", "M41,45.5L16,45.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1z", "M49,16.5l-14,-14l0,14z"};
    protected static int[] drawable3Colors = new int[]{-6760607};
    protected static String[] drawable3Paths = new String[]{"M6.021,2.188L6.021,11.362C5.46,11.327 4.843,11.414 4.229,11.663C2.624,12.312 1.696,13.729 2.155,14.825C2.62,15.924 4.294,16.284 5.898,15.634C7.131,15.134 7.856,14.184 7.965,13.272L7.958,4.387L15.02,3.028L15.02,9.406C14.422,9.343 13.746,9.432 13.076,9.703C11.471,10.353 10.544,11.77 11.004,12.866C11.467,13.964 13.141,14.325 14.746,13.675C15.979,13.174 16.836,12.224 16.947,11.313L16.958,0.002L6.021,2.188L6.021,2.188Z"};
    protected int mAccentColor;
    protected int mBackgroundColor;
    protected BoxBody mBoxBody;
    protected Drawable mDrawable1;
    protected Drawable mDrawable2;
    protected Drawable mDrawable3;
    protected ValueAnimator mDropOutAnimator;
    protected boolean mDropOutOverFlow;
    protected float mDropOutPercent;
    protected int mHeaderHeight;
    protected int mHeight;
    protected RefreshKernel mKernel;
    protected Paint mPaint;
    protected Path mPath;
    protected ValueAnimator mReboundAnimator;
    protected float mReboundPercent;
    protected RefreshState mState;

    protected static class BoxBody {
        int boxBottom;
        int boxCenterBottom;
        int boxCenterTop;
        int boxCenterX;
        int boxCenterY;
        int boxLeft;
        int boxRight;
        int boxSideLength;
        int boxTop;

        protected BoxBody() {
        }

        BoxBody measure(int i, int i2, int i3, int i4) {
            this.boxSideLength = i3;
            this.boxCenterX = i / 2;
            this.boxBottom = i2 - i4;
            this.boxTop = this.boxBottom - (i3 * 2);
            i2 = this.boxCenterX;
            double d = (double) i3;
            double sin = Math.sin(1.0471975511965976d);
            Double.isNaN(d);
            this.boxLeft = i2 - ((int) (d * sin));
            i4 = i3 / 2;
            this.boxCenterTop = this.boxTop + i4;
            i2 = this.boxBottom;
            this.boxCenterBottom = i2 - i4;
            this.boxRight = i - this.boxLeft;
            this.boxCenterY = i2 - i3;
            return this;
        }
    }

    public DropBoxHeader(Context context) {
        this(context, null);
    }

    public DropBoxHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mPath = new Path();
        this.mPaint = new Paint();
        this.mBoxBody = new BoxBody();
        this.mPaint.setAntiAlias(true);
        this.mAccentColor = -9524737;
        this.mBackgroundColor = -14141883;
        setMinimumHeight(SmartUtil.dp2px(150.0f));
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_DropBoxHeader);
        if (context.hasValue(R.styleable.Common_DropBoxHeader_common_dhDrawable1) != null) {
            this.mDrawable1 = context.getDrawable(R.styleable.Common_DropBoxHeader_common_dhDrawable1);
        } else {
            attributeSet = new PathsDrawable();
            attributeSet.parserColors(drawable1Colors);
            if (!attributeSet.parserPaths(drawable1Paths)) {
                attributeSet.declareOriginal(2, 1, 20, 22);
            }
            this.mDrawable1 = attributeSet;
        }
        if (context.hasValue(R.styleable.Common_DropBoxHeader_common_dhDrawable2) != null) {
            this.mDrawable2 = context.getDrawable(R.styleable.Common_DropBoxHeader_common_dhDrawable2);
        } else {
            attributeSet = new PathsDrawable();
            attributeSet.parserColors(drawable2Colors);
            if (!attributeSet.parserPaths(drawable2Paths)) {
                attributeSet.declareOriginal(8, 3, 41, 53);
            }
            this.mDrawable2 = attributeSet;
        }
        if (context.hasValue(R.styleable.Common_DropBoxHeader_common_dhDrawable3) != null) {
            this.mDrawable3 = context.getDrawable(R.styleable.Common_DropBoxHeader_common_dhDrawable3);
        } else {
            attributeSet = new PathsDrawable();
            attributeSet.parserColors(drawable3Colors);
            if (!attributeSet.parserPaths(drawable3Paths)) {
                attributeSet.declareOriginal(2, 0, 15, 16);
            }
            this.mDrawable3 = attributeSet;
        }
        context.recycle();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimeInterpolator accelerateInterpolator = new AccelerateInterpolator();
        this.mReboundAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f, 0.0f});
        this.mReboundAnimator.setInterpolator(accelerateInterpolator);
        this.mReboundAnimator.setDuration(300);
        this.mReboundAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view = DropBoxHeader.this;
                view.mReboundPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                view.invalidate();
            }
        });
        this.mReboundAnimator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                animator = DropBoxHeader.this;
                if (animator.mState == RefreshState.Refreshing) {
                    animator = animator.mDropOutAnimator;
                    if (animator != null) {
                        animator.start();
                        return;
                    }
                    return;
                }
                animator.mDropOutPercent = 0.0f;
            }
        });
        this.mDropOutAnimator = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.mDropOutAnimator.setInterpolator(accelerateInterpolator);
        this.mDropOutAnimator.setDuration(300);
        this.mDropOutAnimator.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DropBoxHeader dropBoxHeader = DropBoxHeader.this;
                float f = dropBoxHeader.mDropOutPercent;
                if (f >= 1.0f) {
                    if (f < 3.0f) {
                        if (f < 2.0f) {
                            dropBoxHeader.mDropOutPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 1065353216;
                        } else if (f < 3.0f) {
                            dropBoxHeader.mDropOutPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 1073741824;
                            valueAnimator = DropBoxHeader.this;
                            if (valueAnimator.mDropOutPercent == 3.0f) {
                                valueAnimator.mDropOutOverFlow = true;
                            }
                        }
                        DropBoxHeader.this.invalidate();
                    }
                }
                DropBoxHeader.this.mDropOutPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                DropBoxHeader.this.invalidate();
            }
        });
        this.mDropOutAnimator.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                animator = DropBoxHeader.this.mReboundAnimator;
                if (animator != null) {
                    animator.start();
                }
            }
        });
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.mReboundAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mReboundAnimator.removeAllListeners();
            this.mReboundAnimator = null;
        }
        valueAnimator = this.mDropOutAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mDropOutAnimator.removeAllListeners();
            this.mDropOutAnimator = null;
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeight;
        int generateSideLength = generateSideLength();
        RefreshKernel refreshKernel = this.mKernel;
        Object obj = (refreshKernel == null || !equals(refreshKernel.getRefreshLayout().getRefreshFooter())) ? null : 1;
        if (obj != null) {
            canvas.save();
            canvas.translate(0.0f, (float) (getHeight() - this.mHeight));
        }
        BoxBody generateBoxBody = generateBoxBody(width, i, generateSideLength);
        this.mPaint.setColor(ColorUtils.setAlphaComponent(this.mAccentColor, 150));
        canvas.drawPath(generateBoxBodyPath(generateBoxBody), this.mPaint);
        this.mPaint.setColor(this.mAccentColor);
        canvas.drawPath(generateBoxCoverPath(generateBoxBody), this.mPaint);
        if (isInEditMode()) {
            this.mDropOutPercent = 2.5f;
        }
        if (this.mDropOutPercent > 0.0f) {
            canvas.clipPath(generateClipPath(generateBoxBody, width));
            float min = Math.min(this.mDropOutPercent, 1.0f);
            Rect bounds = this.mDrawable1.getBounds();
            width /= 2;
            bounds.offsetTo(width - (bounds.width() / 2), ((int) (((float) ((generateBoxBody.boxCenterY - (bounds.height() / 2)) + bounds.height())) * min)) - bounds.height());
            this.mDrawable1.draw(canvas);
            min = Math.min(Math.max(this.mDropOutPercent - 1.0f, 0.0f), 1.0f);
            Rect bounds2 = this.mDrawable2.getBounds();
            bounds2.offsetTo(width - (bounds2.width() / 2), ((int) (((float) ((generateBoxBody.boxCenterY - (bounds2.height() / 2)) + bounds2.height())) * min)) - bounds2.height());
            this.mDrawable2.draw(canvas);
            min = Math.min(Math.max(this.mDropOutPercent - 2.0f, 0.0f), 1.0f);
            Rect bounds3 = this.mDrawable3.getBounds();
            bounds3.offsetTo(width - (bounds3.width() / 2), ((int) (((float) ((generateBoxBody.boxCenterY - (bounds3.height() / 2)) + bounds3.height())) * min)) - bounds3.height());
            this.mDrawable3.draw(canvas);
            if (this.mDropOutOverFlow) {
                bounds.offsetTo(width - (bounds.width() / 2), generateBoxBody.boxCenterY - (bounds.height() / 2));
                this.mDrawable1.draw(canvas);
                bounds2.offsetTo(width - (bounds2.width() / 2), generateBoxBody.boxCenterY - (bounds2.height() / 2));
                this.mDrawable2.draw(canvas);
                bounds3.offsetTo(width - (bounds3.width() / 2), generateBoxBody.boxCenterY - (bounds3.height() / 2));
                this.mDrawable3.draw(canvas);
            }
        }
        if (obj != null) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    protected int generateSideLength() {
        return this.mHeaderHeight / 5;
    }

    @NonNull
    protected Path generateClipPath(BoxBody boxBody, int i) {
        this.mPath.reset();
        this.mPath.lineTo(0.0f, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxLeft, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxCenterX, (float) boxBody.boxCenterY);
        this.mPath.lineTo((float) boxBody.boxRight, (float) boxBody.boxCenterTop);
        i = (float) i;
        this.mPath.lineTo(i, (float) boxBody.boxCenterTop);
        this.mPath.lineTo(i, 0.0f);
        this.mPath.close();
        return this.mPath;
    }

    @NonNull
    protected BoxBody generateBoxBody(int i, int i2, int i3) {
        return this.mBoxBody.measure(i, i2, i3, i3 / 2);
    }

    @NonNull
    protected Path generateBoxCoverPath(BoxBody boxBody) {
        this.mPath.reset();
        int i = ((boxBody.boxCenterX - boxBody.boxLeft) * 4) / 5;
        double d = (double) this.mReboundPercent;
        Double.isNaN(d);
        d *= 1.2566370614359172d;
        float f = (float) i;
        double d2 = 1.0471975511965976d - (d / 2.0d);
        float sin = ((float) Math.sin(d2)) * f;
        float cos = ((float) Math.cos(d2)) * f;
        this.mPath.moveTo((float) boxBody.boxLeft, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxCenterX, (float) boxBody.boxTop);
        this.mPath.lineTo(((float) boxBody.boxCenterX) - sin, ((float) boxBody.boxTop) - cos);
        this.mPath.lineTo(((float) boxBody.boxLeft) - sin, ((float) boxBody.boxCenterTop) - cos);
        this.mPath.close();
        d += 1.0471975511965976d;
        float sin2 = ((float) Math.sin(d)) * f;
        float cos2 = ((float) Math.cos(d)) * f;
        this.mPath.moveTo((float) boxBody.boxLeft, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxCenterX, ((float) (boxBody.boxBottom + boxBody.boxTop)) / 2.0f);
        this.mPath.lineTo(((float) boxBody.boxCenterX) - sin2, (((float) (boxBody.boxBottom + boxBody.boxTop)) / 2.0f) + cos2);
        this.mPath.lineTo(((float) boxBody.boxLeft) - sin2, ((float) boxBody.boxCenterTop) + cos2);
        this.mPath.close();
        sin2 = ((float) Math.sin(d2)) * f;
        float cos3 = ((float) Math.cos(d2)) * f;
        this.mPath.moveTo((float) boxBody.boxRight, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxCenterX, (float) boxBody.boxTop);
        this.mPath.lineTo(((float) boxBody.boxCenterX) + sin2, ((float) boxBody.boxTop) - cos3);
        this.mPath.lineTo(((float) boxBody.boxRight) + sin2, ((float) boxBody.boxCenterTop) - cos3);
        this.mPath.close();
        cos3 = ((float) Math.sin(d)) * f;
        f *= (float) Math.cos(d);
        this.mPath.moveTo((float) boxBody.boxRight, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxCenterX, ((float) (boxBody.boxBottom + boxBody.boxTop)) / 2.0f);
        this.mPath.lineTo(((float) boxBody.boxCenterX) + cos3, (((float) (boxBody.boxBottom + boxBody.boxTop)) / 2.0f) + f);
        this.mPath.lineTo(((float) boxBody.boxRight) + cos3, ((float) boxBody.boxCenterTop) + f);
        this.mPath.close();
        return this.mPath;
    }

    @NonNull
    protected Path generateBoxBodyPath(BoxBody boxBody) {
        this.mPath.reset();
        this.mPath.moveTo((float) boxBody.boxLeft, (float) boxBody.boxCenterBottom);
        this.mPath.lineTo((float) boxBody.boxCenterX, (float) boxBody.boxBottom);
        this.mPath.lineTo((float) boxBody.boxRight, (float) boxBody.boxCenterBottom);
        Path path = this.mPath;
        int i = boxBody.boxRight;
        path.quadTo(((float) i) + ((((float) boxBody.boxSideLength) / 2.0f) * this.mReboundPercent), (float) boxBody.boxCenterY, (float) i, (float) boxBody.boxCenterTop);
        this.mPath.lineTo((float) boxBody.boxCenterX, (float) boxBody.boxTop);
        this.mPath.lineTo((float) boxBody.boxLeft, (float) boxBody.boxCenterTop);
        path = this.mPath;
        i = boxBody.boxLeft;
        path.quadTo(((float) i) - ((((float) boxBody.boxSideLength) / 2.0f) * this.mReboundPercent), (float) boxBody.boxCenterY, (float) i, (float) boxBody.boxCenterBottom);
        this.mPath.close();
        return this.mPath;
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mKernel = refreshKernel;
        this.mHeaderHeight = i;
        refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
        refreshKernel = generateSideLength();
        this.mDrawable1.setBounds(0, 0, refreshKernel, refreshKernel);
        this.mDrawable2.setBounds(0, 0, refreshKernel, refreshKernel);
        this.mDrawable3.setBounds(0, 0, refreshKernel, refreshKernel);
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mHeight = i;
        if (!(z && this.mState == RefreshState.Refreshing)) {
            this.mReboundPercent = (((float) Math.max(0.0f, i - i2)) * true) / ((float) i3);
        }
        invalidate();
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.mState = refreshState2;
        if (refreshState2 == RefreshState.None) {
            this.mDropOutOverFlow = null;
        }
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBackgroundColor = iArr[0];
            RefreshKernel refreshKernel = this.mKernel;
            if (refreshKernel != null) {
                refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
            }
            if (iArr.length > 1) {
                this.mAccentColor = iArr[1];
            }
        }
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        refreshLayout = this.mDropOutAnimator;
        if (refreshLayout != null) {
            refreshLayout.start();
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mDropOutPercent = null;
        return null;
    }
}
