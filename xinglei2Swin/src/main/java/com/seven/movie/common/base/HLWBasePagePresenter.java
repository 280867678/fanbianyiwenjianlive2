package com.seven.movie.common.base;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPagePresenter;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.page.PageAction;
import com.seven.movie.common.page.PageEngine;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class HLWBasePagePresenter<M extends IModel, V extends IPageView, P> extends HLWBasePresenter<M, V> implements IPagePresenter {
    public static final int REQUEST_DATA_FIRST = 1;
    public static final int REQUEST_DATA_HAS_CONTROL = 7;
    public static final int REQUEST_DATA_JUST_LOAD_MORE = 5;
    public static final int REQUEST_DATA_JUST_REFRESH = 6;
    public static final int REQUEST_DATA_LOAD_MORE = 3;
    public static final int REQUEST_DATA_NO_CONTROL = 4;
    public static final int REQUEST_DATA_REFRESH = 2;
    public static final int REQUEST_LOAD_MORE_NO_DATA_HAS_PULL = 20;
    protected BaseQuickAdapter mAdapter;
    protected int mCurrentPage = 0;
    protected PageEngine mPageEngine = new PageEngine();
    protected StatusViewUse mStatusViewUse = new StatusViewUse((IPageView) this.mRootView);
    protected boolean netHasNextPage = false;
    protected int requestDataType;

    protected List convertPageHiddenData(List list) {
        return list;
    }

    protected abstract Observable exePageRequest();

    protected void handlerError(String str) {
    }

    protected void handlerError(String str, String str2) {
    }

    protected boolean loadPageBefore() {
        return false;
    }

    protected void loadPageEnd() {
    }

    protected abstract BaseQuickAdapter providerAdapter();

    protected boolean whileLoadMore() {
        return false;
    }

    public HLWBasePagePresenter(M m, V v) {
        super(m, v);
    }

    public HLWBasePagePresenter(V v) {
        super(v);
    }

    public void init() {
        super.init();
        initPageInfo();
    }

    private void initPageInfo() {
        this.mAdapter = providerAdapter();
        ((IPageView) this.mRootView).setAdapter(this.mAdapter);
        if (!loadPageBefore()) {
            loadFirstData();
        }
    }

    public void loadData(int i) {
        Observable exePageRequest = exePageRequest();
        this.requestDataType = i;
        if (exePageRequest == null) {
            handlerResponse(i, new ArrayList());
            this.mStatusViewUse.showNoNextPage(4);
            return;
        }
        ObservableTransformer compose = compose(this.mApplication, this.mRootView);
        if (i == 1) {
            ((IPageView) this.mRootView).showLoadingView();
        }
        exePageRequest.compose(compose).subscribe(new HLWBasePagePresenter$1(this, i));
    }

    public void handlerResponse(int i, P p) {
        p = convertPageData(p);
        if (p == null) {
            p = new ArrayList();
        }
        this.mPageEngine.setDataSize(p.size());
        p = convertPageHiddenData(p);
        Collection arrayList = new ArrayList();
        arrayList.addAll(p);
        if (i != 1) {
            if (i != 2) {
                this.mAdapter.addData(arrayList);
                if (ArrayUtils.isEmpty(arrayList) == null) {
                    showEmptyView(i);
                    this.mPageEngine.doAction(PageAction.LOAD_MORE_ERROR);
                }
                this.mStatusViewUse.hiddenLoading(i);
                onNextPage();
                return;
            }
        }
        this.mAdapter.setNewData(arrayList);
        if (ArrayUtils.isEmpty(arrayList) == null) {
            this.mStatusViewUse.hiddenLoading(i);
            onNextPage();
            return;
        }
        showEmptyView(i);
        this.mPageEngine.doAction(PageAction.LOAD_MORE_ERROR);
    }

    public void addAdapterData(List list) {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.addData((Collection) list);
        }
    }

    public void addAdapterData(int i, List list) {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.addData(i, (Collection) list);
        }
    }

    private void onNextPage() {
        if (this.netHasNextPage) {
            this.mStatusViewUse.showHasNextPage(this.requestDataType);
        } else if (whileLoadMore()) {
            this.mStatusViewUse.showHasNextPage(this.requestDataType);
        } else {
            if (this.mPageEngine.haveNextPage()) {
                this.mStatusViewUse.showHasNextPage(this.requestDataType);
            } else {
                this.mStatusViewUse.showNoNextPage(this.requestDataType);
            }
        }
    }

    protected void showEmptyView(int i) {
        this.mStatusViewUse.showEmptyView(i);
    }

    protected void showErrorView(int i) {
        this.mStatusViewUse.showErrorView(i);
    }

    protected void showDelayEnd() {
        loadPageEnd();
    }

    public int getRequestDataType() {
        return this.requestDataType;
    }

    protected List convertPageData(P p) {
        return (List) p;
    }

    public void setRequestDataType(int i) {
        this.requestDataType = i;
    }

    public void onRefresh() {
        this.mCurrentPage = 0;
        this.mPageEngine.doAction(PageAction.REFRESH);
        loadData(2);
    }

    public void onLoadMore() {
        if (this.netHasNextPage) {
            this.mPageEngine.doAction(PageAction.LOAD_MORE);
            loadData(3);
            return;
        }
        if (this.mPageEngine.isNextPage()) {
            this.mPageEngine.doAction(PageAction.LOAD_MORE);
            loadData(3);
        } else {
            this.mStatusViewUse.showNoNextPage(2);
        }
    }

    public void loadFirstData() {
        this.mCurrentPage = 0;
        this.mPageEngine.doAction(PageAction.INIT);
        loadData(1);
    }
}
