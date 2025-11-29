package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;

public class UMExpandLayout extends RelativeLayout {
    private long animationDuration;
    private boolean isExpand;
    private View layoutView;
    private StateChangeListener stateChangeListener;
    private int viewHeight;

    public interface StateChangeListener {
        void onStateChange(boolean z);
    }

    public UMExpandLayout(Context context) {
        this(context, null);
    }

    public UMExpandLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UMExpandLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void setStateChangeListener(StateChangeListener stateChangeListener) {
        this.stateChangeListener = stateChangeListener;
    }

    private void initView() {
        this.layoutView = this;
        this.isExpand = true;
        this.animationDuration = 300;
        setViewDimensions();
    }

    public void initExpand(boolean z) {
        this.isExpand = z;
        if (!z) {
            animateToggle(10);
        }
    }

    public void setAnimationDuration(long j) {
        this.animationDuration = j;
    }

    private void setViewDimensions() {
        this.layoutView.post(new Runnable() {
            public void run() {
                if (UMExpandLayout.this.viewHeight <= 0) {
                    UMExpandLayout uMExpandLayout = UMExpandLayout.this;
                    uMExpandLayout.viewHeight = uMExpandLayout.layoutView.getMeasuredHeight();
                }
            }
        });
    }

    public static void setViewHeight(View view, int i) {
        view.getLayoutParams().height = i;
        view.requestLayout();
    }

    private void animateToggle(long j) {
        ValueAnimator ofFloat;
        if (this.isExpand) {
            ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, (float) this.viewHeight});
        } else {
            ofFloat = ValueAnimator.ofFloat(new float[]{(float) this.viewHeight, 0.0f});
        }
        j /= 2;
        ofFloat.setDuration(j);
        ofFloat.setStartDelay(j);
        ofFloat.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                UMExpandLayout.setViewHeight(UMExpandLayout.this.layoutView, (int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                if (UMExpandLayout.this.stateChangeListener != null) {
                    UMExpandLayout.this.stateChangeListener.onStateChange(UMExpandLayout.this.isExpand);
                }
            }
        });
        ofFloat.start();
    }

    public boolean isExpand() {
        return this.isExpand;
    }

    public void collapse() {
        if (this.viewHeight <= 0) {
            this.viewHeight = this.layoutView.getMeasuredHeight();
        }
        this.isExpand = false;
        animateToggle(this.animationDuration);
    }

    public void expand() {
        if (this.viewHeight <= 0) {
            this.viewHeight = this.layoutView.getMeasuredHeight();
        }
        this.isExpand = true;
        animateToggle(this.animationDuration);
    }

    public void toggleExpand() {
        if (this.isExpand) {
            collapse();
        } else {
            expand();
        }
    }

    public void reSetViewDimensions() {
        this.layoutView.post(new Runnable() {
            public void run() {
                if (UMExpandLayout.this.layoutView.getMeasuredHeight() > 0) {
                    UMExpandLayout uMExpandLayout = UMExpandLayout.this;
                    uMExpandLayout.viewHeight = uMExpandLayout.layoutView.getMeasuredHeight();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("viewHeight:");
                stringBuilder.append(UMExpandLayout.this.viewHeight);
                Log.e("viewHeight", stringBuilder.toString());
            }
        });
    }
}
