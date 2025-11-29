package com.one.cucumber.loading;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.loading.LoadingStatusView;
import com.one.cucumber.utils.C10624ag;

/* loaded from: classes4.dex */
public class Gloading {
    private static boolean DEBUG = false;
    public static final int STATUS_EMPTY_DATA = 4;
    public static final int STATUS_LOADING = 1;
    public static final int STATUS_LOAD_FAILED = 3;
    public static final int STATUS_LOAD_SUCCESS = 2;
    private static volatile Gloading mDefault;
    private Adapter mAdapter = new LoadingAdapter();

    /* loaded from: classes4.dex */
    public interface Adapter {
        View getView(Holder holder, View view, int i, int i2, int i3, boolean z, int i4, LoadingStatusView.StyleMode styleMode);
    }

    public static Holder inject(View view) {
        return inject(view, LoadingStatusView.StyleMode.WHITE);
    }

    public static Holder inject(View view, LoadingStatusView.StyleMode styleMode) {
        return getDefault().wrap(view, styleMode);
    }

    public static Holder inject(Activity activity) {
        return inject(activity, LoadingStatusView.StyleMode.WHITE);
    }

    public static Holder inject(Activity activity, LoadingStatusView.StyleMode styleMode) {
        return getDefault().wrap(activity, styleMode);
    }

    private Gloading() {
    }

    public static Gloading from(Adapter adapter) {
        Gloading gloading = new Gloading();
        gloading.mAdapter = adapter;
        return gloading;
    }

    public static Gloading getDefault() {
        if (mDefault == null) {
            synchronized (Gloading.class) {
                if (mDefault == null) {
                    mDefault = new Gloading();
                }
            }
        }
        return mDefault;
    }

    public Holder wrap(Activity activity, LoadingStatusView.StyleMode styleMode) {
        return new Holder(this.mAdapter, activity, (ViewGroup) activity.findViewById(16908290), styleMode);
    }

    public Holder wrap(Activity activity) {
        return wrap(activity, LoadingStatusView.StyleMode.WHITE);
    }

    public Holder wrap(View view, LoadingStatusView.StyleMode styleMode) {
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            frameLayout.setLayoutParams(layoutParams);
        }
        if (view.getParent() != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int indexOfChild = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            viewGroup.addView(frameLayout, indexOfChild);
        }
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        return new Holder(this.mAdapter, view.getContext(), frameLayout, styleMode);
    }

    public Holder wrap(View view) {
        return wrap(view, LoadingStatusView.StyleMode.WHITE);
    }

    /* loaded from: classes4.dex */
    public static class Holder {
        public int curState;
        private Adapter mAdapter;
        private Context mContext;
        private View mCurStatusView;
        private Object mData;
        private Runnable mRetryTask;
        private SparseArray<View> mStatusViews;
        private LoadingStatusView.StyleMode mStyleMode;
        private ViewGroup mWrapper;

        private Holder(Adapter adapter, Context context, ViewGroup viewGroup, LoadingStatusView.StyleMode styleMode) {
            this.mStatusViews = new SparseArray<>(4);
            this.mAdapter = adapter;
            this.mContext = context;
            this.mWrapper = viewGroup;
            this.mStyleMode = styleMode;
        }

        public int getState() {
            return this.curState;
        }

        public Holder withRetry(Runnable runnable) {
            this.mRetryTask = runnable;
            return this;
        }

        public <T> Holder withData(T t) {
            this.mData = t;
            return this;
        }

        public Context getContext() {
            return this.mContext;
        }

        public ViewGroup getWrapper() {
            return this.mWrapper;
        }

        public Runnable getRetryTask() {
            return this.mRetryTask;
        }

        public <T> T getData() {
            try {
                return (T) this.mData;
            } catch (Exception e) {
                if (!Gloading.DEBUG) {
                    return null;
                }
                e.printStackTrace();
                return null;
            }
        }

        public void showLoading() {
            showLoadingStatus(1, -1, C8607R.string.txt_loading, false, C8607R.string.net_retry, this.mStyleMode);
        }

        public void showLoadSuccess() {
            showLoadingStatus(2, -1, -1, false, C8607R.string.net_retry, this.mStyleMode);
        }

        public void showLoadFailed() {
            showLoadFailed(C8607R.C8609drawable.interaction_page_abnormal_usuallyused_img, C8607R.string.network_not_work, this.mRetryTask != null);
        }

        public void showLoadFailed(int i, int i2, boolean z) {
            showLoadingStatus(3, i, i2, z, C8607R.string.net_retry, this.mStyleMode);
        }

        public void showEmpty() {
            showLoadingStatus(4, C8607R.C8609drawable.interaction_page_video_empty_img, C8607R.string.txt_empty, false, C8607R.string.net_retry, this.mStyleMode);
        }

        public void showEmpty(int i, int i2) {
            showLoadingStatus(4, i, i2, false, C8607R.string.net_retry, this.mStyleMode);
        }

        public void showEmpty(int i, int i2, int i3) {
            showLoadingStatus(4, i, i2, true, i3, this.mStyleMode);
        }

        public void showNetError() {
            showLoadingStatus(3, C8607R.C8609drawable.interaction_page_abnormal_usuallyused_img, C8607R.string.network_not_work, this.mRetryTask != null, C8607R.string.net_retry, this.mStyleMode);
        }

        public void showNetError(boolean z) {
            showLoadingStatus(3, C8607R.C8609drawable.interaction_page_abnormal_usuallyused_img, C8607R.string.network_not_work, z, C8607R.string.net_retry, this.mStyleMode);
        }

        private void showLoadingStatus(int i, int i2, int i3, boolean z, int i4, LoadingStatusView.StyleMode styleMode) {
            if (this.curState != i && validate()) {
                this.curState = i;
                View view = this.mStatusViews.get(i);
                if (view == null) {
                    view = this.mCurStatusView;
                }
                try {
                    View view2 = this.mAdapter.getView(this, view, i, i2, i3, z, i4, styleMode);
                    if (view2 == null) {
                        Gloading.printLog(this.mAdapter.getClass().getName() + ".getView returns null");
                        return;
                    }
                    if (view2 == this.mCurStatusView && this.mWrapper.indexOfChild(view2) >= 0) {
                        if (this.mWrapper.indexOfChild(view2) != this.mWrapper.getChildCount() - 1) {
                            view2.bringToFront();
                        }
                        this.mCurStatusView = view2;
                        this.mStatusViews.put(i, view2);
                    }
                    if (this.mCurStatusView != null) {
                        this.mWrapper.removeView(this.mCurStatusView);
                    }
                    this.mWrapper.addView(view2);
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                    }
                    this.mCurStatusView = view2;
                    this.mStatusViews.put(i, view2);
                } catch (Exception e) {
                    if (Gloading.DEBUG) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public void showLoadingStatus(int i, int i2, int i3, boolean z) {
            showLoadingStatus(i, i2, i3, z, C8607R.string.net_retry, this.mStyleMode);
        }

        private boolean validate() {
            if (this.mAdapter == null) {
                Gloading.printLog("Gloading.Adapter is not specified.");
            }
            if (this.mContext == null) {
                Gloading.printLog("Context is null.");
            }
            if (this.mWrapper == null) {
                Gloading.printLog("The mWrapper of loading status view is null.");
            }
            return (this.mAdapter == null || this.mContext == null || this.mWrapper == null) ? false : true;
        }
    }

    public static void debug(boolean z) {
        DEBUG = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void printLog(String str) {
        if (DEBUG) {
            C10624ag.m36653d("Gloading", str);
        }
    }
}
