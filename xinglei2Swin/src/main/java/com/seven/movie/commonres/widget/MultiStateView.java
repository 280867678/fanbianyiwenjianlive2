package com.seven.movie.commonres.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.loading.LoadingView;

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

    public interface RefreshListener {
        void onRefresh();
    }

    public interface StateListener {
        void onStateChanged(int i);

        void onStateInflated(int i, @NonNull View view);
    }

    public void setStateEy(int i) {
        this.stateEy = DeviceUtils.dpToPixel(getContext(), (float) i);
    }

    public MultiStateView(Context context) {
        this(context, null);
    }

    public MultiStateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.stateEy = null;
        this.mAnimateViewChanges = null;
        this.mViewState = -1;
        init(attributeSet);
    }

    public MultiStateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.stateEy = null;
        this.mAnimateViewChanges = null;
        this.mViewState = -1;
        init(attributeSet);
    }

    private void init(AttributeSet attributeSet) {
        this.mInflater = LayoutInflater.from(getContext());
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.MultiStateView);
        this.mLoadingViewResId = attributeSet.getResourceId(R$styleable.MultiStateView_msv_loadingView, -1);
        this.mEmptyViewResId = attributeSet.getResourceId(R$styleable.MultiStateView_msv_emptyView, -1);
        this.mErrorViewResId = attributeSet.getResourceId(R$styleable.MultiStateView_msv_errorView, -1);
        int i = attributeSet.getInt(R$styleable.MultiStateView_msv_viewState, 0);
        this.mAnimateViewChanges = attributeSet.getBoolean(R$styleable.MultiStateView_msv_animateViewChanges, false);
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
        attributeSet.recycle();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mContentView != null) {
            setView(-1);
            return;
        }
        throw new IllegalArgumentException("Content view is not defined");
    }

    public void addView(View view) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view);
    }

    public void addView(View view, int i) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view, i);
    }

    public void addView(View view, int i, LayoutParams layoutParams) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view, i, layoutParams);
    }

    public void addView(View view, LayoutParams layoutParams) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        view.setY(view.getY() - this.stateEy);
        super.addView(view, layoutParams);
    }

    public void addView(View view, int i, int i2) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        super.addView(view, i, i2);
    }

    protected boolean addViewInLayout(View view, int i, LayoutParams layoutParams) {
        if (isValidContentView(view)) {
            this.mContentView = view;
        }
        return super.addViewInLayout(view, i, layoutParams);
    }

    protected boolean addViewInLayout(View view, int i, LayoutParams layoutParams, boolean z) {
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
            return 0;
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
            i = this.mListener;
            if (i != 0) {
                i.onStateChanged(this.mViewState);
            }
        }
    }

    private void setView(int i) {
        int i2 = this.mViewState;
        View view;
        if (i2 == 1) {
            ensureErrorView();
            if (this.mErrorView != null) {
                view = this.mLoadingView;
                if (view != null) {
                    view.setVisibility(8);
                }
                view = this.mContentView;
                if (view != null) {
                    view.setVisibility(8);
                }
                view = this.mEmptyView;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (this.mAnimateViewChanges) {
                    animateLayoutChange(getView(i));
                    return;
                } else {
                    this.mErrorView.setVisibility(0);
                    return;
                }
            }
            throw new NullPointerException("Error View");
        } else if (i2 == 2) {
            ensureEmptyView();
            if (this.mEmptyView != null) {
                view = this.mLoadingView;
                if (view != null) {
                    view.setVisibility(8);
                }
                view = this.mErrorView;
                if (view != null) {
                    view.setVisibility(8);
                }
                view = this.mContentView;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (this.mAnimateViewChanges) {
                    animateLayoutChange(getView(i));
                    return;
                } else {
                    this.mEmptyView.setVisibility(0);
                    return;
                }
            }
            throw new NullPointerException("Empty View");
        } else if (i2 == 3) {
            ensureLoadingView();
            if (this.mLoadingView != null) {
                view = this.mContentView;
                if (view != null) {
                    view.setVisibility(8);
                }
                view = this.mErrorView;
                if (view != null) {
                    view.setVisibility(8);
                }
                view = this.mEmptyView;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (this.mAnimateViewChanges) {
                    animateLayoutChange(getView(i));
                    return;
                } else {
                    this.mLoadingView.setVisibility(0);
                    return;
                }
            }
            throw new NullPointerException("Loading View");
        } else if (this.mContentView != null) {
            view = this.mLoadingView;
            if (view != null) {
                view.setVisibility(8);
            }
            view = this.mErrorView;
            if (view != null) {
                view.setVisibility(8);
            }
            view = this.mEmptyView;
            if (view != null) {
                view.setVisibility(8);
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
        view = view.getTag(R$id.tag_multistateview);
        if (view != null && (view instanceof String)) {
            String str = (String) view;
            if (TextUtils.equals(str, TAG_EMPTY) || TextUtils.equals(str, "error") || TextUtils.equals(str, "loading") != null) {
                return false;
            }
        }
        return true;
    }

    public void setViewForState(View view, int i, boolean z) {
        View view2;
        if (i == 0) {
            view2 = this.mContentView;
            if (view2 != null) {
                removeView(view2);
            }
            this.mContentView = view;
            addView(this.mContentView);
        } else if (i == 1) {
            view2 = this.mErrorView;
            if (view2 != null) {
                removeView(view2);
            }
            this.mErrorView = view;
            this.mErrorView.setTag(R$id.tag_multistateview, "error");
            addView(this.mErrorView);
        } else if (i == 2) {
            view2 = this.mEmptyView;
            if (view2 != null) {
                removeView(view2);
            }
            this.mEmptyView = view;
            this.mEmptyView.setTag(R$id.tag_multistateview, TAG_EMPTY);
            addView(this.mEmptyView);
        } else if (i == 3) {
            view2 = this.mLoadingView;
            if (view2 != null) {
                removeView(view2);
            }
            this.mLoadingView = view;
            this.mLoadingView.setTag(R$id.tag_multistateview, "loading");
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
        setViewForState(this.mInflater.inflate(i, this, false), i2, z);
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
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.0f}).setDuration(250);
        duration.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
                animator = MultiStateView.this;
                animator.getView(animator.mViewState).setVisibility(0);
                animator = MultiStateView.this;
                ObjectAnimator.ofFloat(animator.getView(animator.mViewState), "alpha", new float[]{0.0f, 1.0f}).setDuration(250).start();
            }
        });
        duration.start();
    }

    private void ensureLoadingView() {
        if (this.mLoadingView == null) {
            int i = this.mLoadingViewResId;
            if (i > -1) {
                this.mLoadingView = this.mInflater.inflate(i, this, false);
                this.mLoadingView.setTag(R$id.tag_multistateview, "loading");
                View view = this.mLoadingView;
                addView(view, view.getLayoutParams());
                LoadingView loadingView = (LoadingView) this.mLoadingView.findViewById(R$id.iv_load);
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
    }

    private void ensureEmptyView() {
        if (this.mEmptyView == null) {
            int i = this.mEmptyViewResId;
            if (i > -1) {
                this.mEmptyView = this.mInflater.inflate(i, this, false);
                this.mEmptyView.setTag(R$id.tag_multistateview, TAG_EMPTY);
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
    }

    private void ensureErrorView() {
        if (this.mErrorView == null) {
            int i = this.mErrorViewResId;
            if (i > -1) {
                this.mErrorView = this.mInflater.inflate(i, this, false);
                this.mErrorView.setTag(R$id.tag_multistateview, "error");
                View view = this.mErrorView;
                addView(view, view.getLayoutParams());
                if (this.refershListener != null) {
                    this.mErrorView.findViewById(R$id.btn_refresh).setOnClickListener(new OnClickListener() {
                        public void onClick(View view) {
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
}
