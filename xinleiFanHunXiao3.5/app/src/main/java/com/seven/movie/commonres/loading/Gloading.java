package com.seven.movie.commonres.loading;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;

/* loaded from: classes10.dex */
public class Gloading {
    private static boolean DEBUG = false;
    public static final int STATUS_EMPTY_DATA = 4;
    public static final int STATUS_EMPTY_GO_DOWNLOAD = 7;
    public static final int STATUS_HIDDEN_VIEW = 6;
    public static final int STATUS_LOADING = 1;
    public static final int STATUS_LOAD_FAILED = 3;
    public static final int STATUS_LOAD_SUCCESS = 2;
    public static final int STATUS_NO_NETWORK = 5;
    private static volatile Gloading mDefault;
    private Adapter mAdapter;

    /* loaded from: classes10.dex */
    public interface Adapter {
        View getView(C4088Holder holder, View view, int i);
    }

    public static void debug(boolean z) {
        DEBUG = z;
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

    public static void initDefault(Adapter adapter) {
        getDefault().mAdapter = adapter;
    }

    public C4088Holder wrap(Activity activity) {
        return new C4088Holder(this.mAdapter, activity, (ViewGroup) activity.findViewById(16908290));
    }

    public C4088Holder wrap(View view) {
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
        return new C4088Holder(this.mAdapter, view.getContext(), frameLayout);
    }

    public C4088Holder wrapDialog(Context context, FragmentManager fragmentManager) {
        return new C4088Holder(this.mAdapter, context, fragmentManager, 2);
    }

    /* renamed from: com.seven.movie.commonres.loading.Gloading$Holder */
    /* loaded from: classes10.dex */
    public static class C4088Holder {
        public static final int VIEW_TYPE_DIALOG = 2;
        public static final int VIEW_TYPE_VIEW = 1;
        private int curState;
        private Adapter mAdapter;
        private Context mContext;
        private View mCurStatusView;
        private Object mData;
        private FragmentManager mFragmentManager;
        private Runnable mRetryTask;
        private SparseArray<View> mStatusViews;
        private int mViewType;
        private ViewGroup mWrapper;

        private C4088Holder(Adapter adapter, Context context, ViewGroup viewGroup) {
            this.mStatusViews = new SparseArray<>(4);
            this.mAdapter = adapter;
            this.mContext = context;
            this.mWrapper = viewGroup;
            this.mViewType = 1;
        }

        private C4088Holder(Adapter adapter, Context context, FragmentManager fragmentManager, int i) {
            this.mStatusViews = new SparseArray<>(4);
            this.mAdapter = adapter;
            this.mContext = context;
            this.mViewType = i;
            this.mFragmentManager = fragmentManager;
        }

        public C4088Holder withRetry(Runnable runnable) {
            this.mRetryTask = runnable;
            return this;
        }

        public C4088Holder withData(Object obj) {
            this.mData = obj;
            return this;
        }

        public void showLoading() {
            showLoadingStatus(1);
        }

        public void showLoadSuccess() {
            showLoadingStatus(2);
        }

        public void showLoadFailed() {
            showLoadingStatus(3);
        }

        public void showEmpty() {
            showLoadingStatus(4);
        }

        public void showNoNetwork() {
            showLoadingStatus(5);
        }

        public void showGoDownload() {
            showLoadingStatus(7);
        }

        public void hiddenView() {
            showLoadingStatus(6);
        }

        public void showLoadingStatus(int i) {
            if (this.mViewType == 2) {
                showLoadingStatusDialog(i);
            } else if (this.curState != i && validate()) {
                this.curState = i;
                View view = this.mStatusViews.get(i);
                if (view == null) {
                    view = this.mCurStatusView;
                }
                try {
                    View view2 = this.mAdapter.getView(this, view, i);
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

        public void showLoadingStatusDialog(int i) {
            View view = this.mStatusViews.get(i);
            if (view == null) {
                view = this.mCurStatusView;
            }
            View view2 = this.mAdapter.getView(this, view, i);
            this.mCurStatusView = view2;
            this.mStatusViews.put(i, view2);
        }

        private boolean validate() {
            if (this.mAdapter == null) {
                Gloading.printLog("Gloading.Adapter is not specified.");
            }
            if (this.mContext == null) {
                Gloading.printLog("Context is null.");
            }
            return (this.mAdapter == null || this.mContext == null || this.mWrapper == null) ? false : true;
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

        public FragmentManager getmFragmentManager() {
            return this.mFragmentManager;
        }

        public int getmViewType() {
            return this.mViewType;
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void printLog(String str) {
        if (DEBUG) {
            Log.e("Gloading", str);
        }
    }
}
