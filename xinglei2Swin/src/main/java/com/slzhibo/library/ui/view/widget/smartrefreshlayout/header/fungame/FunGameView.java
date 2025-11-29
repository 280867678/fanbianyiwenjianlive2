package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public abstract class FunGameView<T extends FunGameView> extends FunGameBase {
    protected static final int STATUS_GAME_FAIL = 4;
    protected static final int STATUS_GAME_FINISHED = 3;
    protected static final int STATUS_GAME_OVER = 2;
    protected static final int STATUS_GAME_PLAY = 1;
    protected static final int STATUS_GAME_PREPARE = 0;
    protected static final float VIEW_HEIGHT_RATIO = 0.161f;
    protected float DIVIDING_LINE_SIZE = 1065353216;
    protected float controllerPosition;
    protected int controllerSize;
    protected int lModelColor;
    protected int mBackColor;
    protected int mBoundaryColor = -10461088;
    protected int mHalfHeaderHeight;
    public String mMaskTextBottom;
    public String mMaskTextTopPull;
    public String mMaskTextTopRelease;
    protected TextView mMaskViewBottom;
    protected TextView mMaskViewTop;
    protected int mModelColor;
    protected Paint mPaint;
    protected Paint mPaintText;
    protected View mShadowView;
    public String mTextGameOver;
    public String mTextLoading;
    public String mTextLoadingFailed;
    public String mTextLoadingFinish;
    protected int rModelColor;
    protected int status = 0;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView$2 */
    static /* synthetic */ class AnonymousClass2 {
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
            r1 = com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState.PullDownToRefresh;	 Catch:{ NoSuchFieldError -> 0x0014 }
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
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView.2.<clinit>():void");
        }
    }

    protected abstract void drawGame(Canvas canvas, int i, int i2);

    protected abstract void resetConfigParams();

    public FunGameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.Common_FunGameView);
        this.mMaskTextBottom = getResources().getString(R.string.common_fgh_mask_bottom);
        this.mMaskTextTopPull = getResources().getString(R.string.common_fgh_mask_top_pull);
        this.mMaskTextTopRelease = getResources().getString(R.string.common_fgh_mask_top_release);
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextTop)) {
            String string = attributeSet.getString(R.styleable.Common_FunGameView_common_fghMaskTextTop);
            this.mMaskTextTopRelease = string;
            this.mMaskTextTopPull = string;
        }
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextTopPull)) {
            this.mMaskTextTopPull = attributeSet.getString(R.styleable.Common_FunGameView_common_fghMaskTextTopPull);
        }
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextTopRelease)) {
            this.mMaskTextTopRelease = attributeSet.getString(R.styleable.Common_FunGameView_common_fghMaskTextTopRelease);
        }
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextBottom)) {
            this.mMaskTextBottom = attributeSet.getString(R.styleable.Common_FunGameView_common_fghMaskTextBottom);
        }
        int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        int i2 = (applyDimension * 14) / 16;
        applyDimension = attributeSet.getDimensionPixelSize(R.styleable.Common_FunGameView_common_fghMaskTextSizeTop, applyDimension);
        i2 = attributeSet.getDimensionPixelSize(R.styleable.Common_FunGameView_common_fghMaskTextSizeBottom, i2);
        View relativeLayout = new RelativeLayout(context);
        this.mShadowView = new RelativeLayout(context);
        this.mShadowView.setBackgroundColor(-12961222);
        this.mMaskViewTop = createMaskView(context, this.mMaskTextTopPull, applyDimension, 80);
        this.mMaskViewBottom = createMaskView(context, this.mMaskTextBottom, i2, 48);
        if (!isInEditMode()) {
            applyDimension = SmartUtil.dp2px(100.0f);
            LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, applyDimension);
            addView(this.mShadowView, layoutParams);
            addView(relativeLayout, layoutParams);
            this.mHalfHeaderHeight = (int) (((float) applyDimension) * 0.5f);
            layoutParams = new RelativeLayout.LayoutParams(-1, this.mHalfHeaderHeight);
            LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.mHalfHeaderHeight);
            layoutParams2.topMargin = applyDimension - this.mHalfHeaderHeight;
            relativeLayout.addView(this.mMaskViewTop, layoutParams);
            relativeLayout.addView(this.mMaskViewBottom, layoutParams2);
        }
        this.DIVIDING_LINE_SIZE = (float) Math.max(1, SmartUtil.dp2px(0.5f));
        this.mPaint = new Paint(1);
        this.mPaint.setStrokeWidth(this.DIVIDING_LINE_SIZE);
        this.controllerPosition = this.DIVIDING_LINE_SIZE;
        this.mPaintText = new TextPaint(1);
        this.mPaintText.setColor(-4078910);
        this.mTextGameOver = context.getString(R.string.common_fgh_text_game_over);
        this.mTextLoading = context.getString(R.string.common_fgh_text_loading);
        this.mTextLoadingFinish = context.getString(R.string.common_fgh_text_loading_finish);
        this.mTextLoadingFailed = context.getString(R.string.common_fgh_text_loading_failed);
        this.mBackColor = attributeSet.getColor(R.styleable.Common_FunGameView_common_fghBackColor, 0);
        this.lModelColor = attributeSet.getColor(R.styleable.Common_FunGameView_common_fghLeftColor, -16777216);
        this.mModelColor = attributeSet.getColor(R.styleable.Common_FunGameView_common_fghMiddleColor, -16777216);
        this.rModelColor = attributeSet.getColor(R.styleable.Common_FunGameView_common_fghRightColor, -5921371);
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghTextGameOver) != null) {
            this.mTextGameOver = attributeSet.getString(R.styleable.Common_FunGameView_common_fghTextGameOver);
        }
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghTextLoading) != null) {
            this.mTextLoading = attributeSet.getString(R.styleable.Common_FunGameView_common_fghTextLoading);
        }
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghTextLoadingFinished) != null) {
            this.mTextLoadingFinish = attributeSet.getString(R.styleable.Common_FunGameView_common_fghTextLoadingFinished);
        }
        if (attributeSet.hasValue(R.styleable.Common_FunGameView_common_fghTextLoadingFailed) != null) {
            this.mTextLoadingFailed = attributeSet.getString(R.styleable.Common_FunGameView_common_fghTextLoadingFailed);
        }
        attributeSet.recycle();
    }

    protected TextView createMaskView(Context context, String str, int i, int i2) {
        View textView = new TextView(context);
        textView.setTextColor(-16777216);
        textView.setGravity(i2 | 1);
        textView.setTextSize(0, (float) i);
        textView.setText(str);
        textView.setBackgroundColor(-1);
        return textView;
    }

    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeaderHeight;
        drawBoundary(canvas, width, i);
        drawText(canvas, width, i);
        drawGame(canvas, width, i);
        super.dispatchDraw(canvas);
    }

    protected void drawBoundary(Canvas canvas, int i, int i2) {
        this.mPaint.setColor(this.mBackColor);
        i2 = (float) i2;
        Canvas canvas2 = canvas;
        int i3 = (float) i;
        canvas2.drawRect(0.0f, 0.0f, i3, i2, this.mPaint);
        this.mPaint.setColor(this.mBoundaryColor);
        canvas2.drawLine(0.0f, 0.0f, i3, 0.0f, this.mPaint);
        float f = this.DIVIDING_LINE_SIZE;
        canvas2.drawLine(0.0f, i2 - f, i3, i2 - f, this.mPaint);
    }

    protected void drawText(Canvas canvas, int i, int i2) {
        int i3 = this.status;
        if (i3 == 0 || i3 == 1) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(25.0f));
            promptText(canvas, this.mTextLoading, i, i2);
        } else if (i3 == 2) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(25.0f));
            promptText(canvas, this.mTextGameOver, i, i2);
        } else if (i3 == 3) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(20.0f));
            promptText(canvas, this.mTextLoadingFinish, i, i2);
        } else if (i3 == 4) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(20.0f));
            promptText(canvas, this.mTextLoadingFailed, i, i2);
        }
    }

    protected void promptText(Canvas canvas, String str, int i, int i2) {
        canvas.drawText(str, (((float) i) - this.mPaintText.measureText(str)) * 1056964608, (((float) i2) * 1056964608) - ((this.mPaintText.ascent() + this.mPaintText.descent()) * 0.5f), this.mPaintText);
    }

    public void postStatus(int i) {
        this.status = i;
        if (i == 0) {
            resetConfigParams();
        }
        postInvalidate();
    }

    protected void onManualOperationMove(float f, int i, int i2, int i3) {
        f = (float) Math.max(i, 0.0f);
        i = (((float) this.mHeaderHeight) - (this.DIVIDING_LINE_SIZE * 1073741824)) - ((float) this.controllerSize);
        if (f > i) {
            f = i;
        }
        this.controllerPosition = f;
        postInvalidate();
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        if (!(this.mHeaderHeight == i || isInEditMode())) {
            View view = this.mMaskViewTop;
            View view2 = this.mMaskViewBottom;
            this.mHalfHeaderHeight = (int) (((float) i) * 0.5f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
            int i3 = this.mHalfHeaderHeight;
            layoutParams2.height = i3;
            layoutParams.height = i3;
            layoutParams2.topMargin = i - i3;
            view.setLayoutParams(layoutParams);
            view2.setLayoutParams(layoutParams2);
        }
        super.onInitialized(refreshKernel, i, i2);
        postStatus(null);
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        super.setPrimaryColors(iArr);
        if (iArr.length > 0) {
            this.mMaskViewTop.setTextColor(iArr[0]);
            this.mMaskViewBottom.setTextColor(iArr[0]);
            int i = iArr[0];
            this.mBackColor = i;
            this.mBoundaryColor = i;
            i = this.mBackColor;
            if (i == 0 || i == -1) {
                this.mBoundaryColor = -10461088;
            }
            if (iArr.length > 1) {
                View view = this.mMaskViewTop;
                View view2 = this.mMaskViewBottom;
                this.mShadowView.setBackgroundColor(iArr[1]);
                view.setBackgroundColor(iArr[1]);
                view2.setBackgroundColor(iArr[1]);
                this.mModelColor = iArr[1];
                this.lModelColor = ColorUtils.setAlphaComponent(iArr[1], 225);
                this.rModelColor = ColorUtils.setAlphaComponent(iArr[1], 200);
                this.mPaintText.setColor(ColorUtils.setAlphaComponent(iArr[1], 150));
            }
        }
    }

    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        refreshLayout = AnonymousClass2.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
        if (refreshLayout == 1) {
            this.mMaskViewTop.setText(this.mMaskTextTopPull);
        } else if (refreshLayout == 2) {
            this.mMaskViewTop.setText(this.mMaskTextTopRelease);
        }
    }

    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        super.onStartAnimator(refreshLayout, i, i2);
        refreshLayout = this.mMaskViewTop;
        i = this.mShadowView;
        i2 = this.mMaskViewBottom;
        AnimatorSet animatorSet = new AnimatorSet();
        String str = "translationY";
        animatorSet.play(ObjectAnimator.ofFloat(refreshLayout, str, new float[]{refreshLayout.getTranslationY(), (float) (-this.mHalfHeaderHeight)})).with(ObjectAnimator.ofFloat(i2, str, new float[]{i2.getTranslationY(), (float) this.mHalfHeaderHeight})).with(ObjectAnimator.ofFloat(i, "alpha", new float[]{i.getAlpha(), 0.0f}));
        animatorSet.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                refreshLayout.setVisibility(8);
                i2.setVisibility(8);
                i.setVisibility(8);
                FunGameView.this.postStatus(1);
            }
        });
        animatorSet.setDuration(800);
        animatorSet.setStartDelay(200);
        animatorSet.start();
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (this.mManualOperation) {
            postStatus(z ? 3 : 4);
        } else {
            postStatus(0);
            View view = this.mMaskViewTop;
            View view2 = this.mMaskViewBottom;
            View view3 = this.mShadowView;
            view.setTranslationY(view.getTranslationY() + ((float) this.mHalfHeaderHeight));
            view2.setTranslationY(view2.getTranslationY() - ((float) this.mHalfHeaderHeight));
            view3.setAlpha(1.0f);
            view.setVisibility(0);
            view2.setVisibility(0);
            view3.setVisibility(0);
        }
        return super.onFinish(refreshLayout, z);
    }
}
