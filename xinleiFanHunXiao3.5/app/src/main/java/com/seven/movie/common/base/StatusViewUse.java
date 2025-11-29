package com.seven.movie.common.base;

import com.seven.movie.common.mvp.IPageView;

/* loaded from: classes10.dex */
public class StatusViewUse {
    private IPageView mIPageView;

    public StatusViewUse(IPageView iPageView) {
        this.mIPageView = iPageView;
    }

    public void showLoading(int i) {
        if (i == 1) {
            this.mIPageView.showLoadingView();
        } else if (i == 2) {
        }
    }

    public void hiddenLoading(int i) {
        if (i == 1) {
            this.mIPageView.hiddenLoading();
        } else if (i == 2) {
            this.mIPageView.hiddenLoading();
        } else if (i != 3) {
            this.mIPageView.hiddenLoading();
        } else {
            this.mIPageView.hiddenLoading();
        }
    }

    public void showErrorView(int i) {
        if (i == 1) {
            this.mIPageView.showErrorView();
            this.mIPageView.finishPullToRefresh(11);
        } else if (i == 2) {
            this.mIPageView.finishPullToRefresh(12);
            this.mIPageView.showMessage("刷新数据失败!");
        } else if (i == 3) {
            this.mIPageView.finishPullToRefresh(13);
            this.mIPageView.showMessage("加载更多失败!");
        }
    }

    public void showEmptyView(int i) {
        if (i == 1) {
            this.mIPageView.showEmptyView();
            this.mIPageView.finishPullToRefresh(20);
        } else if (i == 2) {
            this.mIPageView.finishPullToRefresh(1);
            this.mIPageView.showEmptyView();
        } else if (i == 3) {
            this.mIPageView.finishPullToRefresh(5);
        }
    }

    public void showHasNextPage(int i) {
        if (i == 1) {
            this.mIPageView.finishPullToRefresh(1);
        } else if (i == 2) {
            this.mIPageView.finishPullToRefresh(1);
        } else if (i == 3) {
            this.mIPageView.finishPullToRefresh(3);
        } else if (i == 20) {
            this.mIPageView.finishPullToRefresh(30);
        }
    }

    public void showNoNextPage(int i) {
        switch (i) {
            case 1:
                this.mIPageView.hiddenLoading();
                this.mIPageView.finishPullToRefresh(2);
                return;
            case 2:
                this.mIPageView.hiddenLoading();
                this.mIPageView.finishPullToRefresh(2);
                return;
            case 3:
                this.mIPageView.finishPullToRefresh(5);
                return;
            case 4:
                this.mIPageView.finishPullToRefresh(10);
                return;
            case 5:
                this.mIPageView.finishPullToRefresh(9);
                return;
            case 6:
                this.mIPageView.finishPullToRefresh(8);
                return;
            case 7:
                this.mIPageView.finishPullToRefresh(7);
                return;
            default:
                return;
        }
    }
}
