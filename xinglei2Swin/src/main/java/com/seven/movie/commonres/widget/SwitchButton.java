package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.Checkable;

public class SwitchButton extends View implements Checkable {
    private static final int DEFAULT_HEIGHT = dp2pxInt(36.0f);
    private static final int DEFAULT_WIDTH = dp2pxInt(58.0f);
    private final int ANIMATE_STATE_DRAGING = 2;
    private final int ANIMATE_STATE_NONE = 0;
    private final int ANIMATE_STATE_PENDING_DRAG = 1;
    private final int ANIMATE_STATE_PENDING_RESET = 3;
    private final int ANIMATE_STATE_PENDING_SETTLE = 4;
    private final int ANIMATE_STATE_SWITCH = 5;
    private ViewState afterState;
    private int animateState = 0;
    private AnimatorListener animatorListener = new AnimatorListener() {
        public void onAnimationCancel(Animator animator) {
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }

        public void onAnimationEnd(Animator animator) {
            animator = SwitchButton.this.animateState;
            if (animator == 1) {
                SwitchButton.this.animateState = 2;
                SwitchButton.this.viewState.checkedLineColor = 0;
                SwitchButton.this.viewState.radius = SwitchButton.this.viewRadius;
                SwitchButton.this.postInvalidate();
            } else if (animator == 2) {
            } else {
                if (animator == 3) {
                    SwitchButton.this.animateState = 0;
                    SwitchButton.this.postInvalidate();
                } else if (animator == 4) {
                    SwitchButton.this.animateState = 0;
                    SwitchButton.this.postInvalidate();
                    SwitchButton.this.broadcastEvent();
                } else if (animator == 5) {
                    animator = SwitchButton.this;
                    animator.isChecked = animator.isChecked ^ true;
                    SwitchButton.this.animateState = 0;
                    SwitchButton.this.postInvalidate();
                    SwitchButton.this.broadcastEvent();
                }
            }
        }
    };
    private AnimatorUpdateListener animatorUpdateListener = new AnimatorUpdateListener() {
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int access$300 = SwitchButton.this.animateState;
            if (access$300 == 1 || access$300 == 3 || access$300 == 4) {
                SwitchButton.this.viewState.checkedLineColor = ((Integer) SwitchButton.this.argbEvaluator.evaluate(valueAnimator, Integer.valueOf(SwitchButton.this.beforeState.checkedLineColor), Integer.valueOf(SwitchButton.this.afterState.checkedLineColor))).intValue();
                SwitchButton.this.viewState.radius = SwitchButton.this.beforeState.radius + ((SwitchButton.this.afterState.radius - SwitchButton.this.beforeState.radius) * valueAnimator);
                if (SwitchButton.this.animateState != 1) {
                    SwitchButton.this.viewState.buttonX = SwitchButton.this.beforeState.buttonX + ((SwitchButton.this.afterState.buttonX - SwitchButton.this.beforeState.buttonX) * valueAnimator);
                }
                SwitchButton.this.viewState.checkStateColor = ((Integer) SwitchButton.this.argbEvaluator.evaluate(valueAnimator, Integer.valueOf(SwitchButton.this.beforeState.checkStateColor), Integer.valueOf(SwitchButton.this.afterState.checkStateColor))).intValue();
            } else if (access$300 == 5) {
                SwitchButton.this.viewState.buttonX = SwitchButton.this.beforeState.buttonX + ((SwitchButton.this.afterState.buttonX - SwitchButton.this.beforeState.buttonX) * valueAnimator);
                valueAnimator = (SwitchButton.this.viewState.buttonX - SwitchButton.this.buttonMinX) / (SwitchButton.this.buttonMaxX - SwitchButton.this.buttonMinX);
                SwitchButton.this.viewState.checkStateColor = ((Integer) SwitchButton.this.argbEvaluator.evaluate(valueAnimator, Integer.valueOf(SwitchButton.this.uncheckColor), Integer.valueOf(SwitchButton.this.checkedColor))).intValue();
                SwitchButton.this.viewState.radius = SwitchButton.this.viewRadius * valueAnimator;
                SwitchButton.this.viewState.checkedLineColor = ((Integer) SwitchButton.this.argbEvaluator.evaluate(valueAnimator, Integer.valueOf(0), Integer.valueOf(SwitchButton.this.checkLineColor))).intValue();
            }
            SwitchButton.this.postInvalidate();
        }
    };
    private final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    private int background;
    private ViewState beforeState;
    private int borderWidth;
    private float bottom;
    private float buttonMaxX;
    private float buttonMinX;
    private Paint buttonPaint;
    private float buttonRadius;
    private float centerX;
    private float centerY;
    private int checkLineColor;
    private float checkLineLength;
    private int checkLineWidth;
    private int checkedColor;
    private float checkedLineOffsetX;
    private float checkedLineOffsetY;
    private boolean enableEffect;
    private float height;
    private boolean isChecked;
    private boolean isEventBroadcast = false;
    private boolean isTouchingDown = false;
    private boolean isUiInited = false;
    private float left;
    private OnCheckedChangeListener onCheckedChangeListener;
    private Paint paint;
    private Runnable postPendingDrag = new Runnable() {
        public void run() {
            if (!SwitchButton.this.isInAnimating()) {
                SwitchButton.this.pendingDragState();
            }
        }
    };
    private RectF rect = new RectF();
    private float right;
    private int shadowColor;
    private boolean shadowEffect;
    private int shadowOffset;
    private int shadowRadius;
    private boolean showIndicator;
    private float top;
    private long touchDownTime;
    private int uncheckCircleColor;
    private float uncheckCircleOffsetX;
    private float uncheckCircleRadius;
    private int uncheckCircleWidth;
    private int uncheckColor;
    private ValueAnimator valueAnimator;
    private float viewRadius;
    private ViewState viewState;
    private float width;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(SwitchButton switchButton, boolean z);
    }

    private static class ViewState {
        float buttonX;
        int checkStateColor;
        int checkedLineColor;
        float radius;

        ViewState() {
        }

        private void copy(ViewState viewState) {
            this.buttonX = viewState.buttonX;
            this.checkStateColor = viewState.checkStateColor;
            this.checkedLineColor = viewState.checkedLineColor;
            this.radius = viewState.radius;
        }
    }

    public final void setOnClickListener(OnClickListener onClickListener) {
    }

    public final void setOnLongClickListener(OnLongClickListener onLongClickListener) {
    }

    public SwitchButton(Context context) {
        super(context);
        init(context, null);
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    @TargetApi(21)
    public SwitchButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context, attributeSet);
    }

    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(0, 0, 0, 0);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void init(android.content.Context r8, android.util.AttributeSet r9) {
        /*
        r7 = this;
        r0 = 0;
        if (r9 == 0) goto L_0x000a;
    L_0x0003:
        r1 = com.seven.movie.commonres.R$styleable.SwitchButton;
        r8 = r8.obtainStyledAttributes(r9, r1);
        goto L_0x000b;
    L_0x000a:
        r8 = r0;
    L_0x000b:
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_shadow_effect;
        r1 = 1;
        r9 = optBoolean(r8, r9, r1);
        r7.shadowEffect = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_uncheckcircle_color;
        r2 = -5592406; // 0xffffffffffaaaaaa float:NaN double:NaN;
        r9 = optColor(r8, r9, r2);
        r7.uncheckCircleColor = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_uncheckcircle_width;
        r2 = 1069547520; // 0x3fc00000 float:1.5 double:5.28426686E-315;
        r3 = dp2pxInt(r2);
        r9 = optPixelSize(r8, r9, r3);
        r7.uncheckCircleWidth = r9;
        r9 = 1092616192; // 0x41200000 float:10.0 double:5.398241246E-315;
        r9 = dp2px(r9);
        r7.uncheckCircleOffsetX = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_uncheckcircle_radius;
        r3 = 1082130432; // 0x40800000 float:4.0 double:5.34643471E-315;
        r4 = dp2px(r3);
        r9 = optPixelSize(r8, r9, r4);
        r7.uncheckCircleRadius = r9;
        r9 = dp2px(r3);
        r7.checkedLineOffsetX = r9;
        r9 = dp2px(r3);
        r7.checkedLineOffsetY = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_shadow_radius;
        r3 = 1075838976; // 0x40200000 float:2.5 double:5.315350785E-315;
        r3 = dp2pxInt(r3);
        r9 = optPixelSize(r8, r9, r3);
        r7.shadowRadius = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_shadow_offset;
        r2 = dp2pxInt(r2);
        r9 = optPixelSize(r8, r9, r2);
        r7.shadowOffset = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_shadow_color;
        r2 = 855638016; // 0x33000000 float:2.9802322E-8 double:4.22741349E-315;
        r9 = optColor(r8, r9, r2);
        r7.shadowColor = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_uncheck_color;
        r2 = -2236963; // 0xffffffffffdddddd float:NaN double:NaN;
        r9 = optColor(r8, r9, r2);
        r7.uncheckColor = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_checked_color;
        r2 = -11414681; // 0xffffffffff51d367 float:-2.7890631E38 double:NaN;
        r9 = optColor(r8, r9, r2);
        r7.checkedColor = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_border_width;
        r2 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r3 = dp2pxInt(r2);
        r9 = optPixelSize(r8, r9, r3);
        r7.borderWidth = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_checkline_color;
        r3 = -1;
        r9 = optColor(r8, r9, r3);
        r7.checkLineColor = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_checkline_width;
        r2 = dp2pxInt(r2);
        r9 = optPixelSize(r8, r9, r2);
        r7.checkLineWidth = r9;
        r9 = 1086324736; // 0x40c00000 float:6.0 double:5.367157323E-315;
        r9 = dp2px(r9);
        r7.checkLineLength = r9;
        r9 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_button_color;
        r9 = optColor(r8, r9, r3);
        r2 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_effect_duration;
        r4 = 300; // 0x12c float:4.2E-43 double:1.48E-321;
        r2 = optInt(r8, r2, r4);
        r4 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_checked;
        r5 = 0;
        r4 = optBoolean(r8, r4, r5);
        r7.isChecked = r4;
        r4 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_show_indicator;
        r4 = optBoolean(r8, r4, r1);
        r7.showIndicator = r4;
        r4 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_background;
        r3 = optColor(r8, r4, r3);
        r7.background = r3;
        r3 = com.seven.movie.commonres.R$styleable.SwitchButton_sb_enable_effect;
        r3 = optBoolean(r8, r3, r1);
        r7.enableEffect = r3;
        if (r8 == 0) goto L_0x00e8;
    L_0x00e5:
        r8.recycle();
    L_0x00e8:
        r8 = new android.graphics.Paint;
        r8.<init>(r1);
        r7.paint = r8;
        r8 = new android.graphics.Paint;
        r8.<init>(r1);
        r7.buttonPaint = r8;
        r8 = r7.buttonPaint;
        r8.setColor(r9);
        r8 = r7.shadowEffect;
        if (r8 == 0) goto L_0x010d;
    L_0x00ff:
        r8 = r7.buttonPaint;
        r9 = r7.shadowRadius;
        r9 = (float) r9;
        r3 = 0;
        r4 = r7.shadowOffset;
        r4 = (float) r4;
        r6 = r7.shadowColor;
        r8.setShadowLayer(r9, r3, r4, r6);
    L_0x010d:
        r8 = new com.seven.movie.commonres.widget.SwitchButton$ViewState;
        r8.<init>();
        r7.viewState = r8;
        r8 = new com.seven.movie.commonres.widget.SwitchButton$ViewState;
        r8.<init>();
        r7.beforeState = r8;
        r8 = new com.seven.movie.commonres.widget.SwitchButton$ViewState;
        r8.<init>();
        r7.afterState = r8;
        r8 = 2;
        r8 = new float[r8];
        r8 = {0, 1065353216};
        r8 = android.animation.ValueAnimator.ofFloat(r8);
        r7.valueAnimator = r8;
        r8 = r7.valueAnimator;
        r2 = (long) r2;
        r8.setDuration(r2);
        r8 = r7.valueAnimator;
        r8.setRepeatCount(r5);
        r8 = r7.valueAnimator;
        r9 = r7.animatorUpdateListener;
        r8.addUpdateListener(r9);
        r8 = r7.valueAnimator;
        r9 = r7.animatorListener;
        r8.addListener(r9);
        super.setClickable(r1);
        r7.setPadding(r5, r5, r5, r5);
        r8 = android.os.Build.VERSION.SDK_INT;
        r9 = 11;
        if (r8 < r9) goto L_0x0156;
    L_0x0153:
        r7.setLayerType(r1, r0);
    L_0x0156:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.widget.SwitchButton.init(android.content.Context, android.util.AttributeSet):void");
    }

    protected void onMeasure(int i, int i2) {
        int mode = MeasureSpec.getMode(i);
        int mode2 = MeasureSpec.getMode(i2);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i = MeasureSpec.makeMeasureSpec(DEFAULT_WIDTH, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i2 = MeasureSpec.makeMeasureSpec(DEFAULT_HEIGHT, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        i3 = (float) Math.max(this.shadowRadius + this.shadowOffset, this.borderWidth);
        i2 = ((float) i2) - i3;
        this.height = i2 - i3;
        i = ((float) i) - i3;
        this.width = i - i3;
        this.viewRadius = this.height * 1056964608;
        i4 = this.viewRadius;
        this.buttonRadius = i4 - ((float) this.borderWidth);
        this.left = i3;
        this.top = i3;
        this.right = i;
        this.bottom = i2;
        i = this.left;
        i2 = this.right;
        this.centerX = (i + i2) * 1056964608;
        this.centerY = (this.top + this.bottom) * 1056964608;
        this.buttonMinX = i + i4;
        this.buttonMaxX = i2 - i4;
        if (isChecked() != 0) {
            setCheckedViewState(this.viewState);
        } else {
            setUncheckViewState(this.viewState);
        }
        this.isUiInited = true;
        postInvalidate();
    }

    private void setUncheckViewState(ViewState viewState) {
        viewState.radius = 0.0f;
        viewState.checkStateColor = this.uncheckColor;
        viewState.checkedLineColor = 0;
        viewState.buttonX = this.buttonMinX;
    }

    private void setCheckedViewState(ViewState viewState) {
        viewState.radius = this.viewRadius;
        viewState.checkStateColor = this.checkedColor;
        viewState.checkedLineColor = this.checkLineColor;
        viewState.buttonX = this.buttonMaxX;
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.paint.setStrokeWidth((float) this.borderWidth);
        this.paint.setStyle(Style.FILL);
        this.paint.setColor(this.background);
        Canvas canvas2 = canvas;
        drawRoundRect(canvas2, this.left, this.top, this.right, this.bottom, this.viewRadius, this.paint);
        this.paint.setStyle(Style.STROKE);
        this.paint.setColor(this.uncheckColor);
        drawRoundRect(canvas2, this.left, this.top, this.right, this.bottom, this.viewRadius, this.paint);
        if (this.showIndicator) {
            drawUncheckIndicator(canvas);
        }
        float f = this.viewState.radius * 0.5f;
        this.paint.setStyle(Style.STROKE);
        this.paint.setColor(this.viewState.checkStateColor);
        this.paint.setStrokeWidth(((float) this.borderWidth) + (f * 2.0f));
        Canvas canvas3 = canvas;
        drawRoundRect(canvas3, this.left + f, this.top + f, this.right - f, this.bottom - f, this.viewRadius, this.paint);
        this.paint.setStyle(Style.FILL);
        this.paint.setStrokeWidth(1.0f);
        float f2 = this.left;
        float f3 = this.top;
        f = this.viewRadius;
        drawArc(canvas3, f2, f3, f2 + (f * 2.0f), f3 + (f * 2.0f), 90.0f, 180.0f, this.paint);
        f = this.left;
        float f4 = this.viewRadius;
        float f5 = f + f4;
        f2 = this.top;
        canvas.drawRect(f5, f2, this.viewState.buttonX, f2 + (f4 * 2.0f), this.paint);
        if (this.showIndicator) {
            drawCheckedIndicator(canvas);
        }
        drawButton(canvas, this.viewState.buttonX, this.centerY);
    }

    protected void drawCheckedIndicator(Canvas canvas) {
        int i = this.viewState.checkedLineColor;
        float f = (float) this.checkLineWidth;
        float f2 = this.left;
        float f3 = this.viewRadius;
        float f4 = (f2 + f3) - this.checkedLineOffsetX;
        float f5 = this.centerY;
        float f6 = this.checkLineLength;
        float f7 = f5 - f6;
        drawCheckedIndicator(canvas, i, f, f4, f7, (f2 + f3) - this.checkedLineOffsetY, f5 + f6, this.paint);
    }

    protected void drawCheckedIndicator(Canvas canvas, int i, float f, float f2, float f3, float f4, float f5, Paint paint) {
        paint.setStyle(Style.STROKE);
        paint.setColor(i);
        paint.setStrokeWidth(f);
        canvas.drawLine(f2, f3, f4, f5, paint);
    }

    private void drawUncheckIndicator(Canvas canvas) {
        drawUncheckIndicator(canvas, this.uncheckCircleColor, (float) this.uncheckCircleWidth, this.right - this.uncheckCircleOffsetX, this.centerY, this.uncheckCircleRadius, this.paint);
    }

    protected void drawUncheckIndicator(Canvas canvas, int i, float f, float f2, float f3, float f4, Paint paint) {
        paint.setStyle(Style.STROKE);
        paint.setColor(i);
        paint.setStrokeWidth(f);
        canvas.drawCircle(f2, f3, f4, paint);
    }

    private void drawArc(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        SwitchButton switchButton = this;
        if (VERSION.SDK_INT >= 21) {
            canvas.drawArc(f, f2, f3, f4, f5, f6, true, paint);
            return;
        }
        float f7 = f;
        float f8 = f2;
        switchButton.rect.set(f, f2, f3, f4);
        canvas.drawArc(switchButton.rect, f5, f6, true, paint);
    }

    private void drawRoundRect(Canvas canvas, float f, float f2, float f3, float f4, float f5, Paint paint) {
        if (VERSION.SDK_INT >= 21) {
            canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
            return;
        }
        this.rect.set(f, f2, f3, f4);
        canvas.drawRoundRect(this.rect, f5, f5, paint);
    }

    private void drawButton(Canvas canvas, float f, float f2) {
        canvas.drawCircle(f, f2, this.buttonRadius, this.buttonPaint);
        this.paint.setStyle(Style.STROKE);
        this.paint.setStrokeWidth(1.0f);
        this.paint.setColor(-2236963);
        canvas.drawCircle(f, f2, this.buttonRadius, this.paint);
    }

    public void setChecked(boolean z) {
        if (z == isChecked()) {
            postInvalidate();
        } else {
            toggle(this.enableEffect, false);
        }
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void toggle() {
        toggle(true);
    }

    public void toggle(boolean z) {
        toggle(z, true);
    }

    private void toggle(boolean z, boolean z2) {
        if (!isEnabled()) {
            return;
        }
        if (this.isEventBroadcast) {
            throw new RuntimeException("should NOT switch the state in method: [onCheckedChanged]!");
        } else if (this.isUiInited) {
            if (this.valueAnimator.isRunning()) {
                this.valueAnimator.cancel();
            }
            if (this.enableEffect) {
                if (z) {
                    this.animateState = true;
                    this.beforeState.copy(this.viewState);
                    if (isChecked()) {
                        setUncheckViewState(this.afterState);
                    } else {
                        setCheckedViewState(this.afterState);
                    }
                    this.valueAnimator.start();
                    return;
                }
            }
            this.isChecked ^= 1;
            if (isChecked()) {
                setCheckedViewState(this.viewState);
            } else {
                setUncheckViewState(this.viewState);
            }
            postInvalidate();
            if (z2) {
                broadcastEvent();
            }
        } else {
            this.isChecked ^= 1;
            if (z2) {
                broadcastEvent();
            }
        }
    }

    private void broadcastEvent() {
        OnCheckedChangeListener onCheckedChangeListener = this.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            this.isEventBroadcast = true;
            onCheckedChangeListener.onCheckedChanged(this, isChecked());
        }
        this.isEventBroadcast = false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.isTouchingDown = true;
            this.touchDownTime = System.currentTimeMillis();
            removeCallbacks(this.postPendingDrag);
            postDelayed(this.postPendingDrag, 100);
        } else if (actionMasked == 1) {
            this.isTouchingDown = false;
            removeCallbacks(this.postPendingDrag);
            if (System.currentTimeMillis() - this.touchDownTime <= 300) {
                toggle();
            } else if (isDragState()) {
                if (Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / ((float) getWidth()))) > 0.5f) {
                    z = true;
                }
                if (z == isChecked()) {
                    pendingCancelDragState();
                } else {
                    this.isChecked = z;
                    pendingSettleState();
                }
            } else if (isPendingDragState() != null) {
                pendingCancelDragState();
            }
        } else if (actionMasked == 2) {
            motionEvent = motionEvent.getX();
            ViewState viewState;
            float f;
            if (isPendingDragState()) {
                motionEvent = Math.max(0.0f, Math.min(1.0f, motionEvent / ((float) getWidth())));
                viewState = this.viewState;
                f = this.buttonMinX;
                viewState.buttonX = f + ((this.buttonMaxX - f) * motionEvent);
            } else if (isDragState()) {
                motionEvent = Math.max(0.0f, Math.min(1.0f, motionEvent / ((float) getWidth())));
                viewState = this.viewState;
                f = this.buttonMinX;
                viewState.buttonX = f + ((this.buttonMaxX - f) * motionEvent);
                viewState.checkStateColor = ((Integer) this.argbEvaluator.evaluate(motionEvent, Integer.valueOf(this.uncheckColor), Integer.valueOf(this.checkedColor))).intValue();
                postInvalidate();
            }
        } else if (actionMasked == 3) {
            this.isTouchingDown = false;
            removeCallbacks(this.postPendingDrag);
            if (!(isPendingDragState() == null && isDragState() == null)) {
                pendingCancelDragState();
            }
        }
        return true;
    }

    private boolean isInAnimating() {
        return this.animateState != 0;
    }

    private boolean isPendingDragState() {
        int i = this.animateState;
        if (i != 1) {
            return i == 3;
        } else {
            return true;
        }
    }

    private boolean isDragState() {
        return this.animateState == 2;
    }

    public void setShadowEffect(boolean z) {
        if (this.shadowEffect != z) {
            this.shadowEffect = z;
            if (this.shadowEffect) {
                this.buttonPaint.setShadowLayer((float) this.shadowRadius, 0.0f, (float) this.shadowOffset, this.shadowColor);
            } else {
                this.buttonPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
    }

    public void setEnableEffect(boolean z) {
        this.enableEffect = z;
    }

    private void pendingDragState() {
        if (!isInAnimating() && this.isTouchingDown) {
            if (this.valueAnimator.isRunning()) {
                this.valueAnimator.cancel();
            }
            this.animateState = 1;
            this.beforeState.copy(this.viewState);
            this.afterState.copy(this.viewState);
            ViewState viewState;
            if (isChecked()) {
                viewState = this.afterState;
                int i = this.checkedColor;
                viewState.checkStateColor = i;
                viewState.buttonX = this.buttonMaxX;
                viewState.checkedLineColor = i;
            } else {
                viewState = this.afterState;
                viewState.checkStateColor = this.uncheckColor;
                viewState.buttonX = this.buttonMinX;
                viewState.radius = this.viewRadius;
            }
            this.valueAnimator.start();
        }
    }

    private void pendingCancelDragState() {
        if (isDragState() || isPendingDragState()) {
            if (this.valueAnimator.isRunning()) {
                this.valueAnimator.cancel();
            }
            this.animateState = 3;
            this.beforeState.copy(this.viewState);
            if (isChecked()) {
                setCheckedViewState(this.afterState);
            } else {
                setUncheckViewState(this.afterState);
            }
            this.valueAnimator.start();
        }
    }

    private void pendingSettleState() {
        if (this.valueAnimator.isRunning()) {
            this.valueAnimator.cancel();
        }
        this.animateState = 4;
        this.beforeState.copy(this.viewState);
        if (isChecked()) {
            setCheckedViewState(this.afterState);
        } else {
            setUncheckViewState(this.afterState);
        }
        this.valueAnimator.start();
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.onCheckedChangeListener = onCheckedChangeListener;
    }

    private static float dp2px(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    private static int dp2pxInt(float f) {
        return (int) dp2px(f);
    }

    private static int optInt(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getInt(i, i2);
    }

    private static float optPixelSize(TypedArray typedArray, int i, float f) {
        return typedArray == null ? f : typedArray.getDimension(i, f);
    }

    private static int optPixelSize(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getDimensionPixelOffset(i, i2);
    }

    private static int optColor(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getColor(i, i2);
    }

    private static boolean optBoolean(TypedArray typedArray, int i, boolean z) {
        return typedArray == null ? z : typedArray.getBoolean(i, z);
    }
}
