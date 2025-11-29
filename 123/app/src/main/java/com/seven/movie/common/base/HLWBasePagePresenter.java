package com.seven.movie.common.base;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPagePresenter;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.page.PageAction;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonservice.api.ResultCode;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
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
    protected int requestDataType;
    protected int mCurrentPage = 0;
    protected boolean netHasNextPage = false;
    protected PageEngine mPageEngine = new PageEngine();
    protected StatusViewUse mStatusViewUse = new StatusViewUse((IPageView) this.mRootView);

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageHiddenData(List list) {
        return list;
    }

    protected abstract Observable exePageRequest();

    protected void handlerError(String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handlerError(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean loadPageBefore() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadPageEnd() {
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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

    public void loadData(final int i) {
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
        exePageRequest.compose(compose).subscribe(new ResultHandleSubscriber<P>() { // from class: com.seven.movie.common.base.HLWBasePagePresenter.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(P p) throws Exception {
                HLWBasePagePresenter.this.mPageEngine.onSaveState();
                HLWBasePagePresenter.this.mPageEngine.setTotalCount(this.mBaseResponse.getTotalCount());
                HLWBasePagePresenter.this.mPageEngine.setTotalPage(this.mBaseResponse.getTotalPage());
                HLWBasePagePresenter.this.handlerResponse(i, p);
                HLWBasePagePresenter.this.showDelayEnd();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(String str) {
                if (!str.contains(ResultCode.NET_WORK_IS_BAD)) {
                    super.onErrorHandlerMsg(str);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            protected void onPageHandler(int i2) {
                HLWBasePagePresenter.this.mCurrentPage = i2;
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            protected void onNextPage(boolean z) {
                super.onNextPage(z);
                HLWBasePagePresenter.this.netHasNextPage = z;
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                HLWBasePagePresenter.this.showErrorView(i);
                HLWBasePagePresenter.this.handlerError(str);
                PageEngine onRestoreState = HLWBasePagePresenter.this.mPageEngine.onRestoreState();
                if (onRestoreState != null) {
                    HLWBasePagePresenter.this.mPageEngine = onRestoreState;
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCodeMsg(String str, String str2) {
                super.onErrorHandlerCodeMsg(str, str2);
                HLWBasePagePresenter.this.handlerError(str, str2);
            }
        });
    }

    public void handlerResponse(int i, P p) {
        List convertPageData = convertPageData(p);
        if (convertPageData == null) {
            convertPageData = new ArrayList();
        }
        this.mPageEngine.setDataSize(convertPageData.size());
        List convertPageHiddenData = convertPageHiddenData(convertPageData);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(convertPageHiddenData);
        if (i == 1 || i == 2) {
            this.mAdapter.setNewData(arrayList);
        } else {
            this.mAdapter.addData((Collection) arrayList);
        }
        if (ArrayUtils.isEmpty(arrayList)) {
            showEmptyView(i);
            this.mPageEngine.doAction(PageAction.LOAD_MORE_ERROR);
            return;
        }
        this.mStatusViewUse.hiddenLoading(i);
        onNextPage();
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
        } else if (this.mPageEngine.haveNextPage()) {
            this.mStatusViewUse.showHasNextPage(this.requestDataType);
        } else {
            this.mStatusViewUse.showNoNextPage(this.requestDataType);
        }
    }

    protected void showEmptyView(int i) {
        this.mStatusViewUse.showEmptyView(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showErrorView(int i) {
        this.mStatusViewUse.showErrorView(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showDelayEnd() {
        loadPageEnd();
    }

    public int getRequestDataType() {
        return this.requestDataType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(P p) {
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

    @Override // com.seven.movie.common.mvp.IPagePresenter
    public void onLoadMore() {
        if (this.netHasNextPage) {
            this.mPageEngine.doAction(PageAction.LOAD_MORE);
            loadData(3);
        } else if (!this.mPageEngine.isNextPage()) {
            this.mStatusViewUse.showNoNextPage(2);
        } else {
            this.mPageEngine.doAction(PageAction.LOAD_MORE);
            loadData(3);
        }
    }

    public void loadFirstData() {
        this.mCurrentPage = 0;
        this.mPageEngine.doAction(PageAction.INIT);
        loadData(1);
    }
}
