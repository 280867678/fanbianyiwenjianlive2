package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.mvp.contract.CommunityEditListContract;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityEditAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\"\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00152\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0015H\u0014J\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002J\f\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\rH\u0014J\b\u0010!\u001a\u00020\u0018H\u0014J\u0010\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030#H\u0014J\u0006\u0010$\u001a\u00020\u0018R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityEditListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$View;", "", "Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$View;)V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "", "isDelete", "", "isRefreshRequest", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "totalNum", "", "type", "convertPageHiddenData", "", "l", "deleteVideo", "", "ids", "exePageRequest", "Lio/reactivex/Observable;", "initEditHelper", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadPageBefore", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshList", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityEditListPresenter extends HLWBasePagePresenter<CommunityEditListContract.Model, CommunityEditListContract.View, List<? extends PageEditRep>> {
    private HEditHelper<Object> hEditHelper;
    private boolean isDelete;
    private PopupWindowService mPopupWindowService;
    private int totalNum;
    private int type = 2;
    private boolean isRefreshRequest = true;

    public static final /* synthetic */ CommunityEditListContract.View access$getMRootView$p(CommunityEditListPresenter communityEditListPresenter) {
        return (CommunityEditListContract.View) communityEditListPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityEditListPresenter(@NotNull CommunityEditListContract.Model model, @NotNull CommunityEditListContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt(EventBusHub.Community.POSTS_STATE);
        }
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
        this.mPageEngine.setParam(Integer.valueOf(this.type));
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new CommunityEditAdapter(false, 1, null);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return ((CommunityEditListContract.Model) this.mModel).queryAppPostsList(basePageReq);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return false;
    }

    private final void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        HEditHelper<Object> hEditHelper = this.hEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        ((CommunityEditListContract.View) this.mRootView).setEditOperation(hEditHelper);
        HEditHelper<Object> hEditHelper2 = this.hEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setEditListener(new CommunityEditListPresenter$initEditHelper$1(this));
        }
        HEditHelper<Object> hEditHelper3 = this.hEditHelper;
        if (hEditHelper3 != null) {
            hEditHelper3.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.community.mvp.presenter.CommunityEditListPresenter$initEditHelper$2
                @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
                public final void onItemClick() {
                    CommunityEditListPresenter.access$getMRootView$p(CommunityEditListPresenter.this).showItemSelectState();
                }
            });
        }
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            CommunityEditAdapter communityEditAdapter = (CommunityEditAdapter) baseQuickAdapter;
            HEditHelper<Object> hEditHelper4 = this.hEditHelper;
            Intrinsics.checkNotNull(hEditHelper4);
            communityEditAdapter.sethEditHelper(hEditHelper4);
            StringBuilder sb = new StringBuilder();
            sb.append("type==1 ");
            boolean z = false;
            sb.append(this.type == 1);
            Log.e("type", sb.toString());
            if (this.type == 1) {
                z = true;
            }
            communityEditAdapter.setIsCanGoDetail(z);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.CommunityEditAdapter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteVideo(final List<Integer> list) {
        Observable<BaseRep<Integer>> batchPostsDel;
        ObservableSource compose;
        CommunityEditListContract.Model model = (CommunityEditListContract.Model) this.mModel;
        if (model != null && (batchPostsDel = model.batchPostsDel(list)) != null && (compose = batchPostsDel.compose(composeHasLoading(this.mRootView))) != null) {
            compose.subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityEditListPresenter$deleteVideo$1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public /* bridge */ /* synthetic */ void onSuccessHandler(Integer num) {
                    onSuccessHandler(num.intValue());
                }

                public void onSuccessHandler(int i) {
                    int i2;
                    int i3;
                    ToastUtils.showShort("删除成功");
                    CommunityEditListPresenter.this.isDelete = true;
                    CommunityEditListPresenter.this.loadFirstData();
                    CommunityEditListPresenter.access$getMRootView$p(CommunityEditListPresenter.this).showDeleteSuccess();
                    if (CommunityEditListPresenter.access$getMRootView$p(CommunityEditListPresenter.this).getRefreshTotalNumListener() != null) {
                        RefreshTotalNumListener refreshTotalNumListener = CommunityEditListPresenter.access$getMRootView$p(CommunityEditListPresenter.this).getRefreshTotalNumListener();
                        Intrinsics.checkNotNull(refreshTotalNumListener);
                        i2 = CommunityEditListPresenter.this.type;
                        i3 = CommunityEditListPresenter.this.totalNum;
                        refreshTotalNumListener.getTotalNum(i2 - 1, i3 - list.size());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    public List<Object> convertPageHiddenData(@Nullable List<Object> list) {
        List<Object> mutableList;
        List<Object> mutableList2;
        List<Object> filterNotNull = list != null ? CollectionsKt___CollectionsKt.filterNotNull(list) : null;
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            EventBus.getDefault().post(Integer.valueOf(this.type - 1), EventBusHub.TITLE_EDIT_CHANGE);
            HEditHelper<Object> hEditHelper = this.hEditHelper;
            Intrinsics.checkNotNull(hEditHelper);
            List<HEditBean<Object>> convertData = hEditHelper.convertData(filterNotNull);
            Intrinsics.checkNotNullExpressionValue(convertData, "hEditHelper!!.convertData(list)");
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) convertData);
            return mutableList;
        }
        HEditHelper<Object> hEditHelper2 = this.hEditHelper;
        Intrinsics.checkNotNull(hEditHelper2);
        List<HEditBean<Object>> addConvertData = hEditHelper2.addConvertData(filterNotNull);
        Intrinsics.checkNotNullExpressionValue(addConvertData, "hEditHelper!!.addConvertData(list)");
        ((CommunityEditListContract.View) this.mRootView).showItemSelectState();
        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) addConvertData);
        return mutableList2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        PageEngine mPageEngine = this.mPageEngine;
        Intrinsics.checkNotNullExpressionValue(mPageEngine, "mPageEngine");
        this.totalNum = mPageEngine.getTotalCount();
        ((CommunityEditListContract.View) this.mRootView).setDataCount(this.totalNum);
        if (((CommunityEditListContract.View) this.mRootView).getRefreshTotalNumListener() != null && !this.isDelete && this.isRefreshRequest) {
            RefreshTotalNumListener refreshTotalNumListener = ((CommunityEditListContract.View) this.mRootView).getRefreshTotalNumListener();
            if (refreshTotalNumListener != null) {
                refreshTotalNumListener.getTotalNum(this.type - 1, this.totalNum);
            }
            this.isRefreshRequest = false;
            this.isDelete = false;
        }
    }

    public final void refreshList() {
        super.onRefresh();
    }
}
