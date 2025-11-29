package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.flyrefresh.MountainSceneView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.FalsifyHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class FlyRefreshHeader extends FalsifyHeader implements RefreshHeader {
    protected float mCurrentPercent;
    protected AnimatorSet mFlyAnimator;
    protected View mFlyView;
    protected boolean mIsRefreshing = false;
    protected int mOffset = 0;
    protected RefreshKernel mRefreshKernel;
    protected RefreshLayout mRefreshLayout;
    protected MountainSceneView mSceneView;

    public FlyRefreshHeader(Context context) {
        super(context);
    }

    public FlyRefreshHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        if (z || !this.mIsRefreshing) {
            if (i < 0) {
                if (this.mOffset <= false) {
                    i = 0;
                    f = 0.0f;
                } else {
                    return;
                }
            }
            this.mOffset = i;
            this.mCurrentPercent = f;
            z = this.mSceneView;
            if (z) {
                z.updatePercent(f);
                this.mSceneView.postInvalidate();
            }
            z = this.mFlyView;
            if (z) {
                i2 += i3;
                if (i2 > 0) {
                    z.setRotation((((float) i) * -45.0f) / ((float) i2));
                } else {
                    z.setRotation(f * -45.0f);
                }
            }
        }
    }

    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mRefreshKernel.animSpinner(0);
        if (this.mCurrentPercent > 0) {
            i = ValueAnimator.ofFloat(new float[]{this.mCurrentPercent, 0.0f});
            i.setDuration(300);
            i.addUpdateListener(new AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FlyRefreshHeader.this.onMoving(true, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 0, 0, 0);
                }
            });
            i.start();
            this.mCurrentPercent = 0.0f;
        }
        if (this.mFlyView != 0 && this.mIsRefreshing == 0) {
            i = this.mFlyAnimator;
            if (i != 0) {
                i.end();
                this.mFlyView.clearAnimation();
            }
            this.mIsRefreshing = true;
            refreshLayout.setEnableRefresh(false);
            refreshLayout = ((View) this.mRefreshLayout).getWidth() - this.mFlyView.getLeft();
            i = ((-(this.mFlyView.getTop() - this.mOffset)) * 2) / 3;
            refreshLayout = ObjectAnimator.ofFloat(this.mFlyView, "translationX", new float[]{0.0f, (float) refreshLayout});
            i = ObjectAnimator.ofFloat(this.mFlyView, "translationY", new float[]{0.0f, (float) i});
            i.setInterpolator(PathInterpolatorCompat.create(0.7f, 1.0f));
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mFlyView, "rotation", new float[]{this.mFlyView.getRotation(), 0.0f});
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mFlyView, "rotationX", new float[]{this.mFlyView.getRotationX(), 50.0f});
            ofFloat2.setInterpolator(new DecelerateInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(800);
            Animator[] animatorArr = new Animator[6];
            animatorArr[0] = refreshLayout;
            animatorArr[1] = i;
            animatorArr[2] = ofFloat;
            animatorArr[3] = ofFloat2;
            animatorArr[4] = ObjectAnimator.ofFloat(this.mFlyView, "scaleX", new float[]{this.mFlyView.getScaleX(), 0.5f});
            animatorArr[5] = ObjectAnimator.ofFloat(this.mFlyView, "scaleY", new float[]{this.mFlyView.getScaleY(), 0.5f});
            animatorSet.playTogether(animatorArr);
            this.mFlyAnimator = animatorSet;
            this.mFlyAnimator.start();
        }
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            MountainSceneView mountainSceneView = this.mSceneView;
            if (mountainSceneView != null) {
                mountainSceneView.setPrimaryColor(iArr[0]);
            }
        }
    }

    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        this.mRefreshLayout = refreshKernel.getRefreshLayout();
        this.mRefreshLayout.setEnableOverScrollDrag(0);
    }

    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (this.mIsRefreshing) {
            finishRefresh();
        }
        return super.onFinish(refreshLayout, z);
    }

    public void setUp(@Nullable MountainSceneView mountainSceneView, @Nullable View view) {
        this.mFlyView = view;
        this.mSceneView = mountainSceneView;
    }

    public void finishRefresh() {
        finishRefresh(null);
    }

    public void finishRefresh(AnimatorListenerAdapter animatorListenerAdapter) {
        if (this.mFlyView != null && r0.mIsRefreshing) {
            if (r0.mRefreshLayout != null) {
                AnimatorSet animatorSet = r0.mFlyAnimator;
                if (animatorSet != null) {
                    animatorSet.end();
                    r0.mFlyView.clearAnimation();
                }
                r0.mIsRefreshing = false;
                r0.mRefreshLayout.finishRefresh(0);
                int i = -r0.mFlyView.getRight();
                int i2 = -SmartUtil.dp2px(10.0f);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(800);
                View view = r0.mFlyView;
                float[] fArr = new float[2];
                fArr[0] = view.getTranslationX();
                fArr[1] = (float) i;
                String str = "translationX";
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, fArr);
                View view2 = r0.mFlyView;
                float[] fArr2 = new float[2];
                fArr2[0] = view2.getTranslationY();
                fArr2[1] = (float) i2;
                String str2 = "translationY";
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, str2, fArr2);
                ofFloat2.setInterpolator(PathInterpolatorCompat.create(0.1f, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(r0.mFlyView, "rotation", new float[]{r0.mFlyView.getRotation(), 0.0f});
                String str3 = "rotationX";
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(r0.mFlyView, str3, new float[]{r0.mFlyView.getRotationX(), 30.0f});
                ofFloat3.setInterpolator(new AccelerateInterpolator());
                Animator[] animatorArr = new Animator[6];
                animatorArr[0] = ofFloat;
                animatorArr[1] = ofFloat2;
                animatorArr[2] = ofFloat3;
                animatorArr[3] = ofFloat4;
                animatorArr[4] = ObjectAnimator.ofFloat(r0.mFlyView, r15, new float[]{r0.mFlyView.getScaleX(), 0.9f});
                animatorArr[5] = ObjectAnimator.ofFloat(r0.mFlyView, r12, new float[]{r0.mFlyView.getScaleY(), 0.9f});
                animatorSet2.playTogether(animatorArr);
                animatorSet2.addListener(new AnimatorListenerAdapter() {
                    public void onAnimationStart(Animator animator) {
                        animator = FlyRefreshHeader.this.mFlyView;
                        if (animator != null) {
                            animator.setRotationY(180.0f);
                        }
                    }
                });
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.setDuration(800);
                animatorSet3.setInterpolator(new DecelerateInterpolator());
                ofFloat2 = ObjectAnimator.ofFloat(r0.mFlyView, str, new float[]{r2, 0.0f});
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(r0.mFlyView, str2, new float[]{r3, 0.0f});
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(r0.mFlyView, str3, new float[]{30.0f, 0.0f});
                animatorSet3.playTogether(new Animator[]{ofFloat2, ofFloat5, ofFloat6, ObjectAnimator.ofFloat(r0.mFlyView, "scaleX", new float[]{0.9f, 1.0f}), ObjectAnimator.ofFloat(r0.mFlyView, "scaleY", new float[]{0.9f, 1.0f})});
                animatorSet3.setStartDelay(100);
                final AnimatorListenerAdapter animatorListenerAdapter2 = animatorListenerAdapter;
                animatorSet3.addListener(new AnimatorListenerAdapter() {
                    public void onAnimationStart(Animator animator) {
                        animator = FlyRefreshHeader.this.mFlyView;
                        if (animator != null) {
                            animator.setRotationY(0.0f);
                        }
                    }

                    public void onAnimationEnd(Animator animator) {
                        RefreshLayout refreshLayout = FlyRefreshHeader.this.mRefreshLayout;
                        if (refreshLayout != null) {
                            refreshLayout.setEnableRefresh(true);
                        }
                        AnimatorListenerAdapter animatorListenerAdapter = animatorListenerAdapter2;
                        if (animatorListenerAdapter != null) {
                            animatorListenerAdapter.onAnimationEnd(animator);
                        }
                    }
                });
                r0.mFlyAnimator = new AnimatorSet();
                r0.mFlyAnimator.playSequentially(new Animator[]{animatorSet2, animatorSet3});
                r0.mFlyAnimator.start();
            }
        }
    }
}
