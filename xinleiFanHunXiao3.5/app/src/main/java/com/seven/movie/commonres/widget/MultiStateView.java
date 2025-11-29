package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.loading.LoadingView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes10.dex */
public class MultiStateView extends FrameLayout {
    private static final String TAG_EMPTY = "empty";
    private static final String TAG_ERROR = "error";
    private static final String TAG_LOADING = "loading";
    public static final int VIEW_STATE_CONTENT = 0;
    public static final int VIEW_STATE_EMPTY = 2;
    public static final int VIEW_STATE_ERROR = 1;
    public static final int VIEW_STATE_LOADING = 3;
    public static final int VIEW_STATE_UNKNOWN = -1;
    private boolean mAnimateViewChanges;
    private View mContentView;
    private View mEmptyView;
    private int mEmptyViewResId;
    private View mErrorView;
    private int mErrorViewResId;
    private LayoutInflater mInflater;
    @Nullable
    private StateListener mListener;
    private View mLoadingView;
    private int mLoadingViewResId;
    private int mViewState;
    private RefreshListener refershListener;
    float stateEy;

    /* loaded from: classes10.dex */
    public interface RefreshListener {
        void onRefresh();
    }

    /* loaded from: classes10.dex */
    public interface StateListener {
        void onStateChanged(int i);

        void onStateInflated(int i, @NonNull View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ViewState {
    }

    public void setStateEy(int i) {
        this.stateEy = DeviceUtils.dpToPixel(getContext(), i);
    }

    public MultiStateView(Context context) {
        this(context, null);
    }

    public MultiStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateEy = 0.0f;
        this.mAnimateViewChanges = false;
        this.mViewState = -1;
        init(attributeSet);
    }

    public MultiStateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateEy = 0.0f;
        this.mAnimateViewChanges = false;
        this.mViewState = -1;
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        this.mInflater = LayoutInflater.from(getContext());
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.MultiStateView);
        this.mLoadingViewResId = obtainStyledAttributes.getResourceId(C4053R.styleable.MultiStateView_msv_loadingView, -1);
        this.mEmptyViewResId = obtainStyledAttributes.getResourceId(C4053R.styleable.MultiStateView_msv_emptyView, -1);
        this.mErrorViewResId = obtainStyledAttributes.getResourceId(C4053R.styleable.MultiStateView_msv_errorView, -1);
        int i = obtainStyledAttributes.getInt(C4053R.styleable.MultiStateView_msv_viewState, 0);
        this.mAnimateViewChanges = obtainStyledAttributes.getBoolean(C4053R.styleable.MultiStateView_msv_animateViewChanges, false);
        if (i == 0) {
            this.mViewState = 0;
        } else if (i == 1) {
            this.mViewState = 1;
        } else if (i == 2) {
            this.mViewState = 2;
        } else if (i != 3) {
            this.mViewState = -1;
        } else {
            this.mViewState = 3;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mContentView != null) {
            setView(-1);
            return;
        }
        throw new IllegalArgumentException("Content view is not defined");
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        view.setY(view.getY() - this.stateEy);
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        return super.addViewInLayout(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Nullable
    public View getView(int i) {
        if (i == 0) {
            return this.mContentView;
        }
        if (i == 1) {
            ensureErrorView();
            return this.mErrorView;
        } else if (i == 2) {
            ensureEmptyView();
            return this.mEmptyView;
        } else if (i != 3) {
            return null;
        } else {
            ensureLoadingView();
            return this.mLoadingView;
        }
    }

    public int getViewState() {
        return this.mViewState;
    }

    public void setViewState(int i) {
        int i2 = this.mViewState;
        if (i != i2) {
            this.mViewState = i;
            setView(i2);
            StateListener stateListener = this.mListener;
            if (stateListener != null) {
                stateListener.onStateChanged(this.mViewState);
            }
        }
    }

    private void setView(int i) {
        int i2 = this.mViewState;
        if (i2 == 1) {
            ensureErrorView();
            if (this.mErrorView != null) {
                View view = this.mLoadingView;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.mContentView;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.mEmptyView;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                if (this.mAnimateViewChanges) {
                    animateLayoutChange(getView(i));
                } else {
                    this.mErrorView.setVisibility(0);
                }
            } else {
                throw new NullPointerException("Error View");
            }
        } else if (i2 == 2) {
            ensureEmptyView();
            if (this.mEmptyView != null) {
                View view4 = this.mLoadingView;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                View view5 = this.mErrorView;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
                View view6 = this.mContentView;
                if (view6 != null) {
                    view6.setVisibility(8);
                }
                if (this.mAnimateViewChanges) {
                    animateLayoutChange(getView(i));
                } else {
                    this.mEmptyView.setVisibility(0);
                }
            } else {
                throw new NullPointerException("Empty View");
            }
        } else if (i2 == 3) {
            ensureLoadingView();
            if (this.mLoadingView != null) {
                View view7 = this.mContentView;
                if (view7 != null) {
                    view7.setVisibility(8);
                }
                View view8 = this.mErrorView;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                View view9 = this.mEmptyView;
                if (view9 != null) {
                    view9.setVisibility(8);
                }
                if (this.mAnimateViewChanges) {
                    animateLayoutChange(getView(i));
                } else {
                    this.mLoadingView.setVisibility(0);
                }
            } else {
                throw new NullPointerException("Loading View");
            }
        } else if (this.mContentView != null) {
            View view10 = this.mLoadingView;
            if (view10 != null) {
                view10.setVisibility(8);
            }
            View view11 = this.mErrorView;
            if (view11 != null) {
                view11.setVisibility(8);
            }
            View view12 = this.mEmptyView;
            if (view12 != null) {
                view12.setVisibility(8);
            }
            if (this.mAnimateViewChanges) {
                animateLayoutChange(getView(i));
            } else {
                this.mContentView.setVisibility(0);
            }
        } else {
            throw new NullPointerException("Content View");
        }
    }

    private boolean isValidContentView(View view) {
        View view2 = this.mContentView;
        if (view2 != null && view2 != view) {
            return false;
        }
        Object tag = view.getTag(C4053R.C4058id.tag_multistateview);
        if (tag != null && (tag instanceof String)) {
            String str = (String) tag;
            if (TextUtils.equals(str, TAG_EMPTY) || TextUtils.equals(str, "error") || TextUtils.equals(str, "loading")) {
                return false;
            }
        }
        return true;
    }

    public void setViewForState(View view, int i, boolean z) {
        if (i == 0) {
            View view2 = this.mContentView;
            if (view2 != null) {
                removeView(view2);
            }
            this.mContentView = view;
            addView(this.mContentView);
        } else if (i == 1) {
            View view3 = this.mErrorView;
            if (view3 != null) {
                removeView(view3);
            }
            this.mErrorView = view;
            this.mErrorView.setTag(C4053R.C4058id.tag_multistateview, "error");
            addView(this.mErrorView);
        } else if (i == 2) {
            View view4 = this.mEmptyView;
            if (view4 != null) {
                removeView(view4);
            }
            this.mEmptyView = view;
            this.mEmptyView.setTag(C4053R.C4058id.tag_multistateview, TAG_EMPTY);
            addView(this.mEmptyView);
        } else if (i == 3) {
            View view5 = this.mLoadingView;
            if (view5 != null) {
                removeView(view5);
            }
            this.mLoadingView = view;
            this.mLoadingView.setTag(C4053R.C4058id.tag_multistateview, "loading");
            addView(this.mLoadingView);
        }
        setView(-1);
        if (z) {
            setViewState(i);
        }
    }

    public void setViewForState(View view, int i) {
        setViewForState(view, i, false);
    }

    public void setViewForState(@LayoutRes int i, int i2, boolean z) {
        if (this.mInflater == null) {
            this.mInflater = LayoutInflater.from(getContext());
        }
        setViewForState(this.mInflater.inflate(i, (ViewGroup) this, false), i2, z);
    }

    public void setViewForState(@LayoutRes int i, int i2) {
        setViewForState(i, i2, false);
    }

    public void setAnimateLayoutChanges(boolean z) {
        this.mAnimateViewChanges = z;
    }

    public void setStateListener(StateListener stateListener) {
        this.mListener = stateListener;
    }

    public void setRefershListener(RefreshListener refreshListener) {
        this.refershListener = refreshListener;
    }

    private void animateLayoutChange(@Nullable final View view) {
        if (view == null) {
            getView(this.mViewState).setVisibility(0);
            return;
        }
        view.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(250L);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.seven.movie.commonres.widget.MultiStateView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
                MultiStateView multiStateView = MultiStateView.this;
                multiStateView.getView(multiStateView.mViewState).setVisibility(0);
                MultiStateView multiStateView2 = MultiStateView.this;
                ObjectAnimator.ofFloat(multiStateView2.getView(multiStateView2.mViewState), "alpha", 0.0f, 1.0f).setDuration(250L).start();
            }
        });
        duration.start();
    }

    private void ensureLoadingView() {
        int i;
        if (this.mLoadingView == null && (i = this.mLoadingViewResId) > -1) {
            this.mLoadingView = this.mInflater.inflate(i, (ViewGroup) this, false);
            this.mLoadingView.setTag(C4053R.C4058id.tag_multistateview, "loading");
            View view = this.mLoadingView;
            addView(view, view.getLayoutParams());
            LoadingView loadingView = (LoadingView) this.mLoadingView.findViewById(C4053R.C4058id.iv_load);
            loadingView.startLoading();
            StateListener stateListener = this.mListener;
            if (stateListener != null) {
                stateListener.onStateInflated(3, this.mLoadingView);
            }
            if (this.mViewState != 3) {
                this.mLoadingView.setVisibility(8);
                loadingView.releaseLoading();
            }
        }
    }

    private void ensureEmptyView() {
        int i;
        if (this.mEmptyView == null && (i = this.mEmptyViewResId) > -1) {
            this.mEmptyView = this.mInflater.inflate(i, (ViewGroup) this, false);
            this.mEmptyView.setTag(C4053R.C4058id.tag_multistateview, TAG_EMPTY);
            View view = this.mEmptyView;
            addView(view, view.getLayoutParams());
            StateListener stateListener = this.mListener;
            if (stateListener != null) {
                stateListener.onStateInflated(2, this.mEmptyView);
            }
            if (this.mViewState != 2) {
                this.mEmptyView.setVisibility(8);
            }
        }
    }

    private void ensureErrorView() {
        int i;
        if (this.mErrorView == null && (i = this.mErrorViewResId) > -1) {
            this.mErrorView = this.mInflater.inflate(i, (ViewGroup) this, false);
            this.mErrorView.setTag(C4053R.C4058id.tag_multistateview, "error");
            View view = this.mErrorView;
            addView(view, view.getLayoutParams());
            if (this.refershListener != null) {
                this.mErrorView.findViewById(C4053R.C4058id.btn_refresh).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.MultiStateView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        MultiStateView.this.refershListener.onRefresh();
                    }
                });
            }
            StateListener stateListener = this.mListener;
            if (stateListener != null) {
                stateListener.onStateInflated(1, this.mErrorView);
            }
            if (this.mViewState != 1) {
                this.mErrorView.setVisibility(8);
            }
        }
    }
}
