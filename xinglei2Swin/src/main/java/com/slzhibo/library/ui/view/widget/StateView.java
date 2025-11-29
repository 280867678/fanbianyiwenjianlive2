package com.slzhibo.library.ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.ScrollView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import com.slzhibo.library.R;

public class StateView extends View {
    private static final int EMPTY = 0;
    private static final int LOADING = 2;
    private static final int RETRY = 1;
    private int mEmptyResource;
    private View mEmptyView;
    private OnInflateListener mInflateListener;
    private LayoutInflater mInflater;
    private LayoutParams mLayoutParams;
    private LoadingView mLoadingImageView;
    private int mLoadingResource;
    private View mLoadingView;
    private AnimatorProvider mProvider;
    private OnRetryClickListener mRetryClickListener;
    private int mRetryResource;
    private View mRetryView;

    public interface OnRetryClickListener {
        void onRetryClick();
    }

    private interface OnInflateListener {
        void onInflate(int i, View view);
    }

    protected void dispatchDraw(Canvas canvas) {
    }

    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public static StateView inject(@NonNull Activity activity) {
        return inject(activity, false);
    }

    private static StateView inject(@NonNull Activity activity, boolean z) {
        return inject((ViewGroup) activity.getWindow().getDecorView().findViewById(16908290), z);
    }

    public static StateView inject(@NonNull ViewGroup viewGroup) {
        return inject(viewGroup, false);
    }

    private static StateView inject(@NonNull ViewGroup viewGroup, boolean z) {
        View linearLayout;
        boolean z2 = viewGroup instanceof LinearLayout;
        int i = 0;
        if (z2 || (viewGroup instanceof ScrollView) || (viewGroup instanceof AdapterView) || (((viewGroup instanceof ScrollingView) && (viewGroup instanceof NestedScrollingChild)) || ((viewGroup instanceof NestedScrollingParent) && (viewGroup instanceof NestedScrollingChild)))) {
            ViewParent parent = viewGroup.getParent();
            if (parent == null) {
                View frameLayout = new FrameLayout(viewGroup.getContext());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (z2) {
                    linearLayout = new LinearLayout(viewGroup.getContext());
                    linearLayout.setLayoutParams(viewGroup.getLayoutParams());
                    linearLayout.setOrientation(((LinearLayout) viewGroup).getOrientation());
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(0);
                        viewGroup.removeView(childAt);
                        linearLayout.addView(childAt);
                    }
                    frameLayout.addView(linearLayout);
                } else {
                    if (!(viewGroup instanceof ScrollView)) {
                        if (!(viewGroup instanceof ScrollingView)) {
                            StringBuilder stringBuilder;
                            if (!(viewGroup instanceof NestedScrollingParent) || !(viewGroup instanceof NestedScrollingChild)) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("the view does not have parent, view = ");
                                stringBuilder.append(viewGroup.toString());
                                throw new IllegalStateException(stringBuilder.toString());
                            } else if (viewGroup.getChildCount() == 2) {
                                linearLayout = viewGroup.getChildAt(1);
                                viewGroup.removeView(linearLayout);
                                frameLayout.addView(linearLayout);
                            } else if (viewGroup.getChildCount() > 2) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("the view is not refresh layout? view = ");
                                stringBuilder.append(viewGroup.toString());
                                throw new IllegalStateException(stringBuilder.toString());
                            }
                        }
                    }
                    if (viewGroup.getChildCount() == 1) {
                        linearLayout = viewGroup.getChildAt(0);
                        viewGroup.removeView(linearLayout);
                        frameLayout.addView(linearLayout);
                        WindowManager windowManager = (WindowManager) viewGroup.getContext().getSystemService("window");
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                        i = displayMetrics.heightPixels;
                    } else {
                        throw new IllegalStateException("the ScrollView does not have one direct child");
                    }
                }
                viewGroup.addView(frameLayout);
                viewGroup = frameLayout;
            } else {
                linearLayout = new FrameLayout(viewGroup.getContext());
                linearLayout.setLayoutParams(viewGroup.getLayoutParams());
                viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    viewGroup2.removeView(viewGroup);
                    viewGroup2.addView(linearLayout);
                }
                linearLayout.addView(viewGroup);
                viewGroup = linearLayout;
            }
        }
        linearLayout = new StateView(viewGroup.getContext());
        if (i > 0) {
            if (z) {
                i -= linearLayout.getActionBarHeight();
            }
            viewGroup.addView(linearLayout, new ViewGroup.LayoutParams(-1, i));
        } else {
            viewGroup.addView(linearLayout);
        }
        if (z) {
            linearLayout.setTopMargin();
        }
        linearLayout.getLayoutParams().width = -1;
        linearLayout.getLayoutParams().height = -1;
        return linearLayout;
    }

    public static StateView inject(@NonNull View view) {
        return inject(view, false);
    }

    private static StateView inject(@NonNull View view, boolean z) {
        if (view instanceof ViewGroup) {
            return inject((ViewGroup) view, z);
        }
        view = view.getParent();
        if (view instanceof ViewGroup) {
            return inject((ViewGroup) view, z);
        }
        throw new ClassCastException("view or view.getParent() must be ViewGroup");
    }

    public static StateView wrap(@NonNull View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.removeView(view);
        View frameLayout = new FrameLayout(view.getContext());
        frameLayout.addView(view);
        View stateView = new StateView(view.getContext());
        frameLayout.addView(stateView, view.getLayoutParams());
        viewGroup.addView(frameLayout);
        return stateView;
    }

    public StateView(Context context) {
        this(context, null);
    }

    public StateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProvider = 0;
        i = context.obtainStyledAttributes(attributeSet, R.styleable.StateView);
        this.mEmptyResource = i.getResourceId(R.styleable.StateView_emptyResource, 0);
        this.mRetryResource = i.getResourceId(R.styleable.StateView_retryResource, 0);
        this.mLoadingResource = i.getResourceId(R.styleable.StateView_loadingResource, 0);
        i.recycle();
        if (this.mEmptyResource == 0) {
            this.mEmptyResource = R.layout.fq_base_empty;
        }
        if (this.mRetryResource == 0) {
            this.mRetryResource = R.layout.fq_base_retry;
        }
        if (this.mLoadingResource == 0) {
            this.mLoadingResource = R.layout.fq_base_loading;
        }
        if (attributeSet == null) {
            this.mLayoutParams = new LayoutParams(-1, -1);
        } else {
            this.mLayoutParams = new LayoutParams(context, attributeSet);
        }
        setVisibility(8);
        setWillNotDraw(true);
    }

    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setVisibility(int i) {
        setVisibility(this.mEmptyView, i);
        setVisibility(this.mRetryView, i);
        setVisibility(this.mLoadingView, i);
    }

    private void setVisibility(View view, int i) {
        if (view != null && i != view.getVisibility()) {
            if (this.mProvider != null) {
                startAnimation(view);
            } else {
                view.setVisibility(i);
            }
        }
    }

    public void showContent() {
        LoadingView loadingView = this.mLoadingImageView;
        if (loadingView != null) {
            loadingView.stopLoading();
        }
        setVisibility(8);
    }

    public View showEmpty() {
        if (this.mEmptyView == null) {
            this.mEmptyView = inflate(this.mEmptyResource, 0);
        }
        LoadingView loadingView = this.mLoadingImageView;
        if (loadingView != null) {
            loadingView.stopLoading();
        }
        showView(this.mEmptyView);
        return this.mEmptyView;
    }

    public View showRetry() {
        if (this.mRetryView == null) {
            this.mRetryView = inflate(this.mRetryResource, 1);
            final View findViewById = this.mRetryView.findViewById(R.id.tv_btn_reload);
            if (findViewById != null) {
                findViewById.setOnClickListener(new OnClickListener() {
                    public void onClick(View view) {
                        if (StateView.this.mRetryClickListener != null) {
                            StateView.this.showLoading();
                            findViewById.postDelayed(new Runnable() {
                                public void run() {
                                    StateView.this.mRetryClickListener.onRetryClick();
                                }
                            }, 400);
                        }
                    }
                });
            } else {
                this.mRetryView.setOnClickListener(new OnClickListener() {
                    public void onClick(View view) {
                        if (StateView.this.mRetryClickListener != null) {
                            StateView.this.showLoading();
                            StateView.this.mRetryView.postDelayed(new Runnable() {
                                public void run() {
                                    StateView.this.mRetryClickListener.onRetryClick();
                                }
                            }, 400);
                        }
                    }
                });
            }
        }
        LoadingView loadingView = this.mLoadingImageView;
        if (loadingView != null) {
            loadingView.stopLoading();
        }
        showView(this.mRetryView);
        return this.mRetryView;
    }

    public View showLoading() {
        if (this.mLoadingView == null) {
            this.mLoadingView = inflate(this.mLoadingResource, 2);
            this.mLoadingImageView = (LoadingView) this.mLoadingView.findViewById(R.id.iv_loading);
        }
        showView(this.mLoadingView);
        LoadingView loadingView = this.mLoadingImageView;
        if (loadingView != null) {
            loadingView.showLoading();
        }
        return this.mLoadingView;
    }

    private void showView(View view) {
        setVisibility(view, 0);
        hideViews(view);
    }

    private void hideViews(View view) {
        View view2 = this.mEmptyView;
        if (view2 == view) {
            setVisibility(this.mLoadingView, 8);
            setVisibility(this.mRetryView, 8);
        } else if (this.mLoadingView == view) {
            setVisibility(view2, 8);
            setVisibility(this.mRetryView, 8);
        } else {
            setVisibility(view2, 8);
            setVisibility(this.mLoadingView, 8);
        }
    }

    private void startAnimation(final View view) {
        int i = 0;
        final boolean z = view.getVisibility() == 8;
        AnimatorProvider animatorProvider = this.mProvider;
        Animator showAnimation = z ? animatorProvider.showAnimation(view) : animatorProvider.hideAnimation(view);
        if (showAnimation == null) {
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
            return;
        }
        showAnimation.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (z == null) {
                    view.setVisibility(8);
                }
            }

            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                if (z != null) {
                    view.setVisibility(0);
                }
            }
        });
        showAnimation.start();
    }

    public void setAnimatorProvider(AnimatorProvider animatorProvider) {
        this.mProvider = animatorProvider;
        reset(this.mEmptyView);
        reset(this.mLoadingView);
        reset(this.mRetryView);
    }

    private void reset(View view) {
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setRotation(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    private View inflate(@LayoutRes int i, int i2) {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("StateView must have a non-null ViewGroup viewParent");
        } else if (i != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.mInflater;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            i = layoutInflater.inflate(i, viewGroup, false);
            int indexOfChild = viewGroup.indexOfChild(this);
            i.setClickable(true);
            i.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                viewGroup.addView(i, indexOfChild);
            } else if (viewGroup instanceof RelativeLayout) {
                MarginLayoutParams marginLayoutParams = (MarginLayoutParams) layoutParams;
                this.mLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                viewGroup.addView(i, indexOfChild, this.mLayoutParams);
            } else {
                viewGroup.addView(i, indexOfChild, layoutParams);
            }
            if (!(this.mLoadingView == null || this.mRetryView == null || this.mEmptyView == null)) {
                viewGroup.removeViewInLayout(this);
            }
            OnInflateListener onInflateListener = this.mInflateListener;
            if (onInflateListener != null) {
                onInflateListener.onInflate(i2, i);
            }
            return i;
        } else {
            throw new IllegalArgumentException("StateView must have a valid layoutResource");
        }
    }

    private void setTopMargin() {
        ((MarginLayoutParams) getLayoutParams()).topMargin = getActionBarHeight();
    }

    private int getActionBarHeight() {
        TypedValue typedValue = new TypedValue();
        return getContext().getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : 0;
    }

    public void setEmptyResource(@LayoutRes int i) {
        this.mEmptyResource = i;
    }

    public void setRetryResource(@LayoutRes int i) {
        this.mRetryResource = i;
    }

    public void setLoadingResource(@LayoutRes int i) {
        this.mLoadingResource = i;
    }

    public LayoutInflater getInflater() {
        return this.mInflater;
    }

    public void setInflater(LayoutInflater layoutInflater) {
        this.mInflater = layoutInflater;
    }

    public void setOnRetryClickListener(OnRetryClickListener onRetryClickListener) {
        this.mRetryClickListener = onRetryClickListener;
    }

    public void setOnInflateListener(OnInflateListener onInflateListener) {
        this.mInflateListener = onInflateListener;
    }
}
