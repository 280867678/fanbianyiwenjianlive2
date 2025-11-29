package com.slzhibo.library.ui.view.widget.magicindicator;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.ArrayList;
import java.util.List;

@TargetApi(11)
public class FragmentContainerHelper {
    private AnimatorListener mAnimatorListener = new AnimatorListenerAdapter() {
        public void onAnimationEnd(Animator animator) {
            FragmentContainerHelper.this.dispatchPageScrollStateChanged(0);
            FragmentContainerHelper.this.mScrollAnimator = null;
        }
    };
    private AnimatorUpdateListener mAnimatorUpdateListener = new AnimatorUpdateListener() {
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int i = (int) valueAnimator;
            float f = valueAnimator - ((float) i);
            if (valueAnimator < 0.0f) {
                i--;
                f += 1.0f;
            }
            FragmentContainerHelper.this.dispatchPageScrolled(i, f, 0);
        }
    };
    private int mDuration = 150;
    private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
    private int mLastSelectedIndex;
    private List<MagicIndicator> mMagicIndicators = new ArrayList();
    private ValueAnimator mScrollAnimator;

    public FragmentContainerHelper(MagicIndicator magicIndicator) {
        this.mMagicIndicators.add(magicIndicator);
    }

    public static PositionData getImitativePositionData(List<PositionData> list, int i) {
        if (i >= 0 && i <= list.size() - 1) {
            return (PositionData) list.get(i);
        }
        PositionData positionData = new PositionData();
        if (i < 0) {
            list = (PositionData) list.get(0);
        } else {
            i = (i - list.size()) + 1;
            list = (PositionData) list.get(list.size() - 1);
        }
        positionData.mLeft = list.mLeft + (list.width() * i);
        positionData.mTop = list.mTop;
        positionData.mRight = list.mRight + (list.width() * i);
        positionData.mBottom = list.mBottom;
        positionData.mContentLeft = list.mContentLeft + (list.width() * i);
        positionData.mContentTop = list.mContentTop;
        positionData.mContentRight = list.mContentRight + (i * list.width());
        positionData.mContentBottom = list.mContentBottom;
        return positionData;
    }

    public void handlePageSelected(int i) {
        handlePageSelected(i, true);
    }

    public void handlePageSelected(int i, boolean z) {
        if (this.mLastSelectedIndex != i) {
            if (z) {
                z = this.mScrollAnimator;
                if (!(z && z.isRunning())) {
                    dispatchPageScrollStateChanged(2);
                }
                dispatchPageSelected(i);
                z = (float) this.mLastSelectedIndex;
                ValueAnimator valueAnimator = this.mScrollAnimator;
                if (valueAnimator != null) {
                    z = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    this.mScrollAnimator.cancel();
                    this.mScrollAnimator = null;
                }
                this.mScrollAnimator = new ValueAnimator();
                this.mScrollAnimator.setFloatValues(new float[]{z, (float) i});
                this.mScrollAnimator.addUpdateListener(this.mAnimatorUpdateListener);
                this.mScrollAnimator.addListener(this.mAnimatorListener);
                this.mScrollAnimator.setInterpolator(this.mInterpolator);
                this.mScrollAnimator.setDuration((long) this.mDuration);
                this.mScrollAnimator.start();
            } else {
                dispatchPageSelected(i);
                z = this.mScrollAnimator;
                if (z && z.isRunning()) {
                    dispatchPageScrolled(this.mLastSelectedIndex, 0.0f, 0);
                }
                dispatchPageScrollStateChanged(0);
                dispatchPageScrolled(i, 0.0f, 0);
            }
            this.mLastSelectedIndex = i;
        }
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    public void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = new AccelerateDecelerateInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    public void attachMagicIndicator(MagicIndicator magicIndicator) {
        this.mMagicIndicators.add(magicIndicator);
    }

    private void dispatchPageSelected(int i) {
        for (MagicIndicator onPageSelected : this.mMagicIndicators) {
            onPageSelected.onPageSelected(i);
        }
    }

    private void dispatchPageScrollStateChanged(int i) {
        for (MagicIndicator onPageScrollStateChanged : this.mMagicIndicators) {
            onPageScrollStateChanged.onPageScrollStateChanged(i);
        }
    }

    private void dispatchPageScrolled(int i, float f, int i2) {
        for (MagicIndicator onPageScrolled : this.mMagicIndicators) {
            onPageScrolled.onPageScrolled(i, f, i2);
        }
    }
}
