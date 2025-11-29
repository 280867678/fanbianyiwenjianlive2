package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$Model;
import com.seven.movie.community.mvp.contract.CommunityEditListContract$View;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import com.seven.movie.community.mvp.ui.adapter.CommunityEditAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\"\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00152\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0015H\u0014J\u0016\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0002J\f\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\rH\u0014J\b\u0010!\u001a\u00020\u0018H\u0014J\u0010\u0010\"\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030#H\u0014J\u0006\u0010$\u001a\u00020\u0018R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityEditListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$View;", "", "Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityEditListContract$View;)V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "", "isDelete", "", "isRefreshRequest", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "totalNum", "", "type", "convertPageHiddenData", "", "l", "deleteVideo", "", "ids", "exePageRequest", "Lio/reactivex/Observable;", "initEditHelper", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadPageBefore", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshList", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityEditListPresenter extends HLWBasePagePresenter<CommunityEditListContract$Model, CommunityEditListContract$View, List<? extends PageEditRep>> {
    private HEditHelper<Object> hEditHelper;
    private boolean isDelete;
    private boolean isRefreshRequest = true;
    private PopupWindowService mPopupWindowService;
    private int totalNum;
    private int type = 2;

    @Inject
    public CommunityEditListPresenter(@NotNull CommunityEditListContract$Model communityEditListContract$Model, @NotNull CommunityEditListContract$View communityEditListContract$View) {
        Intrinsics.checkNotNullParameter(communityEditListContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityEditListContract$View, "rootView");
        super(communityEditListContract$Model, communityEditListContract$View);
    }

    protected void initParameter(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt(Community.POSTS_STATE);
        }
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
        this.mPageEngine.setParam(Integer.valueOf(this.type));
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new CommunityEditAdapter(false, 1, null);
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        CommunityEditListContract$Model communityEditListContract$Model = (CommunityEditListContract$Model) this.mModel;
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return communityEditListContract$Model.queryAppPostsList(basePageReq);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return false;
    }

    private final void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        CommunityEditListContract$View communityEditListContract$View = (CommunityEditListContract$View) this.mRootView;
        HEditHelper hEditHelper = this.hEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        communityEditListContract$View.setEditOperation(hEditHelper);
        HEditHelper hEditHelper2 = this.hEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setEditListener(new CommunityEditListPresenter$initEditHelper$1(this));
        }
        hEditHelper2 = this.hEditHelper;
        if (hEditHelper2 != null) {
            hEditHelper2.setOnItemClick(new CommunityEditListPresenter$initEditHelper$2(this));
        }
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            CommunityEditAdapter communityEditAdapter = (CommunityEditAdapter) baseQuickAdapter;
            hEditHelper = this.hEditHelper;
            Intrinsics.checkNotNull(hEditHelper);
            communityEditAdapter.sethEditHelper(hEditHelper);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("type==1 ");
            boolean z = false;
            stringBuilder.append(this.type == 1);
            Log.e("type", stringBuilder.toString());
            if (this.type == 1) {
                z = true;
            }
            communityEditAdapter.setIsCanGoDetail(z);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.CommunityEditAdapter");
    }

    private final void deleteVideo(List<Integer> list) {
        CommunityEditListContract$Model communityEditListContract$Model = (CommunityEditListContract$Model) this.mModel;
        if (communityEditListContract$Model != null) {
            Observable batchPostsDel = communityEditListContract$Model.batchPostsDel(list);
            if (batchPostsDel != null) {
                batchPostsDel = batchPostsDel.compose(composeHasLoading(this.mRootView));
                if (batchPostsDel != null) {
                    batchPostsDel.subscribe(new CommunityEditListPresenter$deleteVideo$1(this, list));
                }
            }
        }
    }

    @NotNull
    protected List<Object> convertPageHiddenData(@Nullable List<Object> list) {
        HEditHelper hEditHelper;
        list = list != null ? CollectionsKt.filterNotNull(list) : null;
        int i = this.requestDataType;
        if (i != 1) {
            if (i != 2) {
                hEditHelper = this.hEditHelper;
                Intrinsics.checkNotNull(hEditHelper);
                list = hEditHelper.addConvertData(list);
                Intrinsics.checkNotNullExpressionValue(list, "hEditHelper!!.addConvertData(list)");
                ((CommunityEditListContract$View) this.mRootView).showItemSelectState();
                return CollectionsKt.toMutableList(list);
            }
        }
        EventBus.getDefault().post(Integer.valueOf(this.type - 1), EventBusHub.TITLE_EDIT_CHANGE);
        hEditHelper = this.hEditHelper;
        Intrinsics.checkNotNull(hEditHelper);
        list = hEditHelper.convertData(list);
        Intrinsics.checkNotNullExpressionValue(list, "hEditHelper!!.convertData(list)");
        return CollectionsKt.toMutableList(list);
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        PageEngine pageEngine = this.mPageEngine;
        Intrinsics.checkNotNullExpressionValue(pageEngine, "mPageEngine");
        this.totalNum = pageEngine.getTotalCount();
        ((CommunityEditListContract$View) this.mRootView).setDataCount(this.totalNum);
        if (((CommunityEditListContract$View) this.mRootView).getRefreshTotalNumListener() != null && !this.isDelete && this.isRefreshRequest) {
            RefreshTotalNumListener refreshTotalNumListener = ((CommunityEditListContract$View) this.mRootView).getRefreshTotalNumListener();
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
