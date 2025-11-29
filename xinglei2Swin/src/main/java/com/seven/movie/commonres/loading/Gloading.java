package com.seven.movie.commonres.loading;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;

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

    public interface Adapter {
        View getView(Holder holder, View view, int i);
    }

    public static class Holder {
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

        private Holder(Adapter adapter, Context context, ViewGroup viewGroup) {
            this.mStatusViews = new SparseArray(4);
            this.mAdapter = adapter;
            this.mContext = context;
            this.mWrapper = viewGroup;
            this.mViewType = 1;
        }

        private Holder(Adapter adapter, Context context, FragmentManager fragmentManager, int i) {
            this.mStatusViews = new SparseArray(4);
            this.mAdapter = adapter;
            this.mContext = context;
            this.mViewType = i;
            this.mFragmentManager = fragmentManager;
        }

        public Holder withRetry(Runnable runnable) {
            this.mRetryTask = runnable;
            return this;
        }

        public Holder withData(Object obj) {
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
                return;
            }
            if (this.curState != i) {
                if (validate()) {
                    this.curState = i;
                    View view = (View) this.mStatusViews.get(i);
                    if (view == null) {
                        view = this.mCurStatusView;
                    }
                    try {
                        view = this.mAdapter.getView(this, view, i);
                        if (view == null) {
                            i = new StringBuilder();
                            i.append(this.mAdapter.getClass().getName());
                            i.append(".getView returns null");
                            Gloading.printLog(i.toString());
                            return;
                        }
                        if (view == this.mCurStatusView) {
                            if (this.mWrapper.indexOfChild(view) >= 0) {
                                if (this.mWrapper.indexOfChild(view) != this.mWrapper.getChildCount() - 1) {
                                    view.bringToFront();
                                }
                                this.mCurStatusView = view;
                                this.mStatusViews.put(i, view);
                            }
                        }
                        if (this.mCurStatusView != null) {
                            this.mWrapper.removeView(this.mCurStatusView);
                        }
                        this.mWrapper.addView(view);
                        LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = -1;
                            layoutParams.height = -1;
                        }
                        this.mCurStatusView = view;
                        this.mStatusViews.put(i, view);
                    } catch (int i2) {
                        if (Gloading.DEBUG) {
                            i2.printStackTrace();
                        }
                    }
                }
            }
        }

        public void showLoadingStatusDialog(int i) {
            View view = (View) this.mStatusViews.get(i);
            if (view == null) {
                view = this.mCurStatusView;
            }
            view = this.mAdapter.getView(this, view, i);
            this.mCurStatusView = view;
            this.mStatusViews.put(i, view);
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
                return this.mData;
            } catch (Exception e) {
                if (Gloading.DEBUG) {
                    e.printStackTrace();
                }
                return null;
            }
        }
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

    public Holder wrap(Activity activity) {
        return new Holder(this.mAdapter, (Context) activity, (ViewGroup) activity.findViewById(16908290));
    }

    public Holder wrap(View view) {
        ViewGroup frameLayout = new FrameLayout(view.getContext());
        LayoutParams layoutParams = view.getLayoutParams();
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
        return new Holder(this.mAdapter, view.getContext(), frameLayout);
    }

    public Holder wrapDialog(Context context, FragmentManager fragmentManager) {
        return new Holder(this.mAdapter, context, fragmentManager, 2);
    }

    private static void printLog(String str) {
        if (DEBUG) {
            Log.e("Gloading", str);
        }
    }
}
