package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Transformation;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class WaveSwipeHeader extends InternalAbstract implements RefreshHeader {
    protected static final float MAX_PROGRESS_ROTATION_RATE = 0.8f;
    protected ProgressAnimationImageView mCircleView;
    protected float mLastFirstBounds;
    protected MaterialProgressDrawable mProgress;
    protected RefreshState mState;
    protected WaveView mWaveView;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaveSwipeHeader$4 */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.None;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.ReleaseToRefresh;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.Refreshing;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownCanceled;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaveSwipeHeader.4.<clinit>():void");
        }
    }

    protected class ProgressAnimationImageView extends ImageView {
        protected AnimationListener mListener;

        public void setAnimationListener(AnimationListener animationListener) {
            this.mListener = animationListener;
        }

        public void onAnimationStart() {
            super.onAnimationStart();
            AnimationListener animationListener = this.mListener;
            if (animationListener != null) {
                animationListener.onAnimationStart(getAnimation());
            }
        }

        public void onAnimationEnd() {
            super.onAnimationEnd();
            AnimationListener animationListener = this.mListener;
            if (animationListener != null) {
                animationListener.onAnimationEnd(getAnimation());
            }
        }

        public ProgressAnimationImageView(Context context) {
            super(context);
            WaveSwipeHeader.this.mProgress = new MaterialProgressDrawable(WaveSwipeHeader.this);
            if (WaveSwipeHeader.isOver600dp() != null) {
                WaveSwipeHeader.this.mProgress.updateSizes(0);
            }
            super.setImageDrawable(WaveSwipeHeader.this.mProgress);
        }
    }

    protected enum VERTICAL_DRAG_THRESHOLD {
        FIRST(0.1f),
        SECOND(FIRST.val + 0.16f),
        THIRD(FIRST.val + 0.5f);
        
        final float val;

        private VERTICAL_DRAG_THRESHOLD(float f) {
            this.val = f;
        }
    }

    public WaveSwipeHeader(Context context) {
        this(context, null);
    }

    public WaveSwipeHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mSpinnerStyle = SpinnerStyle.MatchLayout;
        View waveView = new WaveView(context);
        this.mWaveView = waveView;
        addView(waveView);
        waveView = new ProgressAnimationImageView(context);
        this.mCircleView = waveView;
        addView(waveView);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.Common_WaveSwipeHeader);
        attributeSet = context.getColor(R.styleable.Common_WaveSwipeHeader_common_wshPrimaryColor, 0);
        int color = context.getColor(R.styleable.Common_WaveSwipeHeader_common_wshAccentColor, 0);
        if (attributeSet != null) {
            this.mWaveView.setWaveColor(attributeSet);
        }
        if (color != 0) {
            this.mProgress.setColorSchemeColors(new int[]{color});
        } else {
            this.mProgress.setColorSchemeColors(new int[]{-1});
        }
        if (context.hasValue(R.styleable.Common_WaveSwipeHeader_common_wshShadowRadius) != null) {
            this.mWaveView.setShadow(context.getDimensionPixelOffset(R.styleable.Common_WaveSwipeHeader_common_wshShadowRadius, 0), context.getColor(R.styleable.Common_WaveSwipeHeader_common_wshShadowColor, -16777216));
        }
        context.recycle();
    }

    protected void onMeasure(int i, int i2) {
        super.setMeasuredDimension(MeasureSpec.getSize(i), MeasureSpec.getSize(i2));
        View view = this.mWaveView;
        View view2 = this.mCircleView;
        int makeMeasureSpec = MeasureSpec.makeMeasureSpec(this.mProgress.getIntrinsicWidth(), 1073741824);
        view2.measure(makeMeasureSpec, makeMeasureSpec);
        view.measure(MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(i), 1073741824), MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(i2), 1073741824));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = this.mWaveView;
        i = this.mCircleView;
        z.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        z = getMeasuredWidth();
        i2 = i.getMeasuredWidth();
        i.layout((z - i2) / 2, -i.getMeasuredHeight(), (z + i2) / 2, 0);
        if (isInEditMode()) {
            onMoving(true, 0.99f, SmartUtil.dp2px(true), SmartUtil.dp2px(100.0f), SmartUtil.dp2px(100.0f));
        }
    }

    public void setColorSchemeColors(int... iArr) {
        this.mProgress.setColorSchemeColors(iArr);
    }

    public void setColorSchemeColorIds(@IdRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.getColor(context, iArr[1]);
        }
        this.mProgress.setColorSchemeColors(iArr2);
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        if (z) {
            if (this.mState != RefreshState.Refreshing) {
                z = this.mCircleView;
                double min = (double) Math.min(1.0f, f);
                Double.isNaN(min);
                float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                float f2 = f > 3.0f ? 2.0f : f > 1.0f ? f - 1.0f : 0.0f;
                float f3 = ((4.0f - f2) * f2) / 8.0f;
                if (f < 1.0f) {
                    this.mProgress.setStartEndTrim(0.0f, Math.min(MAX_PROGRESS_ROTATION_RATE, max * MAX_PROGRESS_ROTATION_RATE));
                    this.mProgress.setArrowScale(Math.min(1.0f, max));
                }
                this.mProgress.setProgressRotation((((max * 1053609165) - 16.0f) + (f3 * 2.0f)) * 0.5f);
                z.setTranslationY(this.mWaveView.getCurrentCircleCenterY());
                z = (((float) i) * true) / ((float) Math.min(getMeasuredWidth(), getMeasuredHeight()));
                z = (z * (5.0f - (2.0f * z))) / true;
                f = z - VERTICAL_DRAG_THRESHOLD.FIRST.val;
                i = (z - VERTICAL_DRAG_THRESHOLD.SECOND.val) / 1084227584;
                this.mLastFirstBounds = z;
                if (z < VERTICAL_DRAG_THRESHOLD.FIRST.val) {
                    this.mWaveView.beginPhase(z);
                } else if (z < VERTICAL_DRAG_THRESHOLD.SECOND.val) {
                    this.mWaveView.appearPhase(z, f);
                } else {
                    this.mWaveView.expandPhase(z, f, i);
                }
            }
        } else if (this.mLastFirstBounds && this.mState == RefreshState.None) {
            this.mProgress.showArrow(0.0f);
            this.mProgress.setProgressRotation(0.0f);
            this.mProgress.setStartEndTrim(0.0f, 0.0f);
            this.mWaveView.startWaveAnimation(this.mLastFirstBounds);
            this.mLastFirstBounds = 0.0f;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onReleased(@androidx.annotation.NonNull com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout r1, int r2, int r3) {
        /*
        r0 = this;
        r1 = 0;
        r0.mLastFirstBounds = r1;
        r1 = r0.mWaveView;
        r1.animationDropCircle();
        r1 = r0.mProgress;
        r2 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        r1.setAlpha(r2);
        r1 = r0.mProgress;
        r1.start();
        r1 = 2;
        r1 = new float[r1];
        r1 = {0, 0};
        r1 = android.animation.ValueAnimator.ofFloat(r1);
        r2 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
        r1.setDuration(r2);
        r2 = new android.view.animation.AccelerateDecelerateInterpolator;
        r2.<init>();
        r1.setInterpolator(r2);
        r2 = new com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaveSwipeHeader$1;
        r2.<init>();
        r1.addUpdateListener(r2);
        r1.start();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaveSwipeHeader.onReleased(com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout, int, int):void");
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        refreshLayout = this.mCircleView;
        this.mState = refreshState2;
        refreshState = AnonymousClass4.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
        if (refreshState != 1 && refreshState != 2 && refreshState != 3) {
            if (refreshState == 4) {
                this.mProgress.showArrow(true);
                refreshLayout.setScaleX(1.0f);
                refreshLayout.setScaleY(1.0f);
                this.mProgress.setAlpha(255);
            } else if (refreshState == 5) {
                this.mProgress.showArrow(null);
                this.mProgress.setProgressRotation(0.0f);
                this.mProgress.setStartEndTrim(0.0f, 0.0f);
                this.mWaveView.startWaveAnimation(this.mLastFirstBounds);
                this.mLastFirstBounds = 0.0f;
            }
        }
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        refreshLayout = this.mCircleView;
        z = new Animation() {
            public void applyTransformation(float f, Transformation transformation) {
                float f2 = 1.0f - f;
                refreshLayout.setScaleX(f2);
                refreshLayout.setScaleY(f2);
            }
        };
        z.setDuration(200);
        this.mCircleView.setAnimationListener(new AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                WaveSwipeHeader.this.mProgress.stop();
                WaveSwipeHeader.this.mProgress.setAlpha(255);
                WaveSwipeHeader.this.mWaveView.startDisappearCircleAnimation();
            }
        });
        refreshLayout.clearAnimation();
        refreshLayout.startAnimation(z);
        return null;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mWaveView.setWaveColor(iArr[0]);
            if (iArr.length > 1) {
                this.mProgress.setColorSchemeColors(iArr[1]);
            }
        }
    }

    public static boolean isOver600dp() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return ((float) displayMetrics.widthPixels) / displayMetrics.density >= 600.0f;
    }
}
