package com.slzhibo.library.ui.view.widget.guideview;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnKeyListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.AnimationUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder.OnSlideListener;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder.OnVisibilityChangedListener;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder.SlideState;

public class Guide implements OnKeyListener, OnTouchListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int SLIDE_THRESHOLD = 30;
    private Component[] mComponents;
    private Configuration mConfiguration;
    private MaskView mMaskView;
    private OnSlideListener mOnSlideListener;
    private OnVisibilityChangedListener mOnVisibilityChangedListener;
    private boolean mShouldCheckLocInWindow = true;
    float startY = -1.0f;

    static {
        Class cls = Guide.class;
    }

    Guide() {
    }

    void setConfiguration(Configuration configuration) {
        this.mConfiguration = configuration;
    }

    void setComponents(Component[] componentArr) {
        this.mComponents = componentArr;
    }

    void setCallback(OnVisibilityChangedListener onVisibilityChangedListener) {
        this.mOnVisibilityChangedListener = onVisibilityChangedListener;
    }

    public void setOnSlideListener(OnSlideListener onSlideListener) {
        this.mOnSlideListener = onSlideListener;
    }

    public void show(Activity activity) {
        show(activity, null);
    }

    public void show(Activity activity, ViewGroup viewGroup) {
        this.mMaskView = onCreateView(activity, viewGroup);
        this.mMaskView.findViewById(R.id.fq_guide_confirm).setOnClickListener(new -$$Lambda$Guide$09PY8Aovg9Gkn7A6HTrbghDwdag());
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        }
        if (this.mMaskView.getParent() == null && this.mConfiguration.mTargetView != null) {
            viewGroup.addView(this.mMaskView);
            viewGroup = this.mConfiguration.mEnterAnimationId;
            if (viewGroup != -1) {
                activity = AnimationUtils.loadAnimation(activity, viewGroup);
                activity.setAnimationListener(new AnimationListener() {
                    public void onAnimationRepeat(Animation animation) {
                    }

                    public void onAnimationStart(Animation animation) {
                    }

                    public void onAnimationEnd(Animation animation) {
                        if (Guide.this.mOnVisibilityChangedListener != null) {
                            Guide.this.mOnVisibilityChangedListener.onShown();
                        }
                    }
                });
                this.mMaskView.startAnimation(activity);
                return;
            }
            activity = this.mOnVisibilityChangedListener;
            if (activity != null) {
                activity.onShown();
            }
        }
    }

    public /* synthetic */ void lambda$show$0$Guide(View view) {
        dismiss();
    }

    public void clear() {
        ViewGroup viewGroup = this.mMaskView;
        if (viewGroup != null) {
            viewGroup = (ViewGroup) viewGroup.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.mMaskView);
                onDestroy();
            }
        }
    }

    public void dismiss() {
        ViewGroup viewGroup = this.mMaskView;
        if (viewGroup != null) {
            viewGroup = (ViewGroup) viewGroup.getParent();
            if (viewGroup != null) {
                if (this.mConfiguration.mExitAnimationId != -1) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(this.mMaskView.getContext(), this.mConfiguration.mExitAnimationId);
                    loadAnimation.setAnimationListener(new AnimationListener() {
                        public void onAnimationRepeat(Animation animation) {
                        }

                        public void onAnimationStart(Animation animation) {
                        }

                        public void onAnimationEnd(Animation animation) {
                            viewGroup.removeView(Guide.this.mMaskView);
                            if (Guide.this.mOnVisibilityChangedListener != null) {
                                Guide.this.mOnVisibilityChangedListener.onDismiss();
                            }
                            Guide.this.onDestroy();
                        }
                    });
                    this.mMaskView.startAnimation(loadAnimation);
                } else {
                    viewGroup.removeView(this.mMaskView);
                    OnVisibilityChangedListener onVisibilityChangedListener = this.mOnVisibilityChangedListener;
                    if (onVisibilityChangedListener != null) {
                        onVisibilityChangedListener.onDismiss();
                    }
                    onDestroy();
                }
            }
        }
    }

    public void setShouldCheckLocInWindow(boolean z) {
        this.mShouldCheckLocInWindow = z;
    }

    private MaskView onCreateView(Activity activity, ViewGroup viewGroup) {
        int i;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        }
        ViewGroup maskView = new MaskView(activity);
        maskView.setFullingColor(activity.getResources().getColor(this.mConfiguration.mFullingColorId));
        maskView.setFullingAlpha(this.mConfiguration.mAlpha);
        maskView.setHighTargetCorner(this.mConfiguration.mCorner);
        maskView.setPadding(this.mConfiguration.mPadding);
        maskView.setPaddingLeft(this.mConfiguration.mPaddingLeft);
        maskView.setPaddingTop(this.mConfiguration.mPaddingTop);
        maskView.setPaddingRight(this.mConfiguration.mPaddingRight);
        maskView.setPaddingBottom(this.mConfiguration.mPaddingBottom);
        maskView.setHighTargetGraphStyle(this.mConfiguration.mGraphStyle);
        maskView.setOverlayTarget(this.mConfiguration.mOverlayTarget);
        maskView.setOnKeyListener(this);
        int i2 = 0;
        if (viewGroup != null) {
            int[] iArr = new int[2];
            viewGroup.getLocationInWindow(iArr);
            viewGroup = iArr[0];
            i = iArr[1];
        } else {
            viewGroup = null;
            i = 0;
        }
        Configuration configuration = this.mConfiguration;
        View view = configuration.mTargetView;
        if (view != null) {
            maskView.setTargetRect(Common.getViewAbsRect(view, viewGroup, i));
        } else {
            View findViewById = activity.findViewById(configuration.mTargetViewId);
            if (findViewById != null) {
                maskView.setTargetRect(Common.getViewAbsRect(findViewById, viewGroup, i));
            }
        }
        viewGroup = this.mConfiguration.mBitmap;
        if (viewGroup != null) {
            maskView.setBitmap(viewGroup);
        }
        if (this.mConfiguration.mOutsideTouchable != null) {
            maskView.setClickable(false);
        } else {
            maskView.setOnTouchListener(null);
        }
        viewGroup = this.mComponents;
        i = viewGroup.length;
        while (i2 < i) {
            maskView.addView(Common.componentToView(activity.getLayoutInflater(), viewGroup[i2]));
            i2++;
        }
        return maskView;
    }

    private void onDestroy() {
        this.mConfiguration = null;
        this.mComponents = null;
        this.mOnVisibilityChangedListener = null;
        this.mOnSlideListener = null;
        this.mMaskView.removeAllViews();
        this.mMaskView = null;
    }

    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            i = this.mConfiguration;
            if (!(i == 0 || i.mAutoDismiss == 0)) {
                dismiss();
                return true;
            }
        }
        return null;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.startY = motionEvent.getY();
        } else if (motionEvent.getAction() == 1) {
            if (this.startY - motionEvent.getY() > ((float) DimenUtil.dp2px(view.getContext(), 30.0f))) {
                view = this.mOnSlideListener;
                if (view != null) {
                    view.onSlideListener(SlideState.UP);
                }
            } else if (motionEvent.getY() - this.startY > ((float) DimenUtil.dp2px(view.getContext(), 30.0f))) {
                view = this.mOnSlideListener;
                if (view != null) {
                    view.onSlideListener(SlideState.DOWN);
                }
            }
            view = this.mConfiguration;
            if (!(view == null || view.mAutoDismiss == null)) {
                dismiss();
            }
        }
        return true;
    }
}
