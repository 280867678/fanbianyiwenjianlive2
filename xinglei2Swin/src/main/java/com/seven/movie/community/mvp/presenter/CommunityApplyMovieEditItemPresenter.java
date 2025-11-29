package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.RefreshBestMovieData;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$View;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%H\u0014J\u0016\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0%H\u0002J\u0016\u0010,\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%H\u0002J\f\u0010-\u001a\u0006\u0012\u0002\b\u00030.H\u0014J\b\u0010/\u001a\u00020)H\u0002J\u0012\u00100\u001a\u00020)2\b\u00101\u001a\u0004\u0018\u000102H\u0014J\b\u00103\u001a\u00020\u001aH\u0014J\b\u00104\u001a\u00020)H\u0016J\u0012\u00105\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u000106H\u0014J\u0010\u00107\u001a\u00020)2\u0006\u00108\u001a\u000209H\u0007J\u0006\u0010:\u001a\u00020)J\u0006\u0010;\u001a\u00020)R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieEditItemPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$View;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "communityApplyMovieAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieEditAdapter;", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "hEditHelper", "Lcom/seven/movie/common/helper/HEditNewHelper;", "isDelete", "", "isRefreshRequest", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "position", "", "type", "convertPageHiddenData", "", "", "l", "deleteMyVideo", "", "ids", "Lcom/seven/movie/commonservice/community/bean/OperationRep;", "deleteVideo", "exePageRequest", "Lio/reactivex/Observable;", "initEditHelper", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadPageBefore", "onRefresh", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshBestId", "data", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshBestMovieData;", "refreshList", "uploadConfig", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityApplyMovieEditItemPresenter extends HLWBasePagePresenter<CommunityApplyMovieEditItemContract$Model, CommunityApplyMovieEditItemContract$View, List<? extends PageResponse>> {
    @NotNull
    private AskQueryPostsReq askQueryPostsReq = new AskQueryPostsReq();
    private CommunityApplyMovieEditAdapter communityApplyMovieAdapter;
    private final Lazy communityModelService$delegate = LazyKt.lazy(CommunityApplyMovieEditItemPresenter$communityModelService$2.INSTANCE);
    private HEditNewHelper hEditHelper;
    private boolean isDelete;
    private boolean isRefreshRequest = true;
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(CommunityApplyMovieEditItemPresenter$mPopupWindowService$2.INSTANCE);
    private int position;
    private int type = 2;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    @Inject
    public CommunityApplyMovieEditItemPresenter(@NotNull CommunityApplyMovieEditItemContract$Model communityApplyMovieEditItemContract$Model, @NotNull CommunityApplyMovieEditItemContract$View communityApplyMovieEditItemContract$View) {
        Intrinsics.checkNotNullParameter(communityApplyMovieEditItemContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityApplyMovieEditItemContract$View, "rootView");
        super(communityApplyMovieEditItemContract$Model, communityApplyMovieEditItemContract$View);
    }

    @NotNull
    public final AskQueryPostsReq getAskQueryPostsReq() {
        return this.askQueryPostsReq;
    }

    public final void setAskQueryPostsReq(@NotNull AskQueryPostsReq askQueryPostsReq) {
        Intrinsics.checkNotNullParameter(askQueryPostsReq, "<set-?>");
        this.askQueryPostsReq = askQueryPostsReq;
    }

    protected void initParameter(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.position = bundle.getInt("position");
        }
        bundle = this.askQueryPostsReq;
        bundle.setBounty(Integer.valueOf(0));
        bundle.setQueryType(Integer.valueOf(this.type));
        bundle.setStatus(Integer.valueOf(this.position));
        bundle.setLastDay(Integer.valueOf(30));
        this.mPageEngine.setParam(this.askQueryPostsReq);
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        boolean z = true;
        boolean z2 = this.position == 0 && this.type == 0;
        if (this.type != 0) {
            z = false;
        }
        this.communityApplyMovieAdapter = new CommunityApplyMovieEditAdapter(z2, z);
        return this.communityApplyMovieAdapter;
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        CommunityModelService communityModelService = getCommunityModelService();
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return communityModelService.queryAppPostsList(basePageReq);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return false;
    }

    private final void initEditHelper() {
        this.hEditHelper = new HEditNewHelper();
        ((CommunityApplyMovieEditItemContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        HEditNewHelper hEditNewHelper = this.hEditHelper;
        if (hEditNewHelper != null) {
            hEditNewHelper.setEditListener(new CommunityApplyMovieEditItemPresenter$initEditHelper$1(this));
        }
        hEditNewHelper = this.hEditHelper;
        if (hEditNewHelper != null) {
            hEditNewHelper.setOnItemClick(new CommunityApplyMovieEditItemPresenter$initEditHelper$2(this));
        }
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            CommunityApplyMovieEditAdapter communityApplyMovieEditAdapter = (CommunityApplyMovieEditAdapter) baseQuickAdapter;
            HEditNewHelper hEditNewHelper2 = this.hEditHelper;
            Intrinsics.checkNotNull(hEditNewHelper2);
            communityApplyMovieEditAdapter.sethEditHelper(hEditNewHelper2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter");
    }

    private final void deleteVideo(List<Integer> list) {
        CommunityModelService communityModelService = getCommunityModelService();
        if (communityModelService != null) {
            ObservableTransformer composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            communityModelService.batchAskDel(composeHasLoading, new CommunityApplyMovieEditItemPresenter$deleteVideo$1(this), list);
        }
    }

    private final void deleteMyVideo(List<OperationRep> list) {
        CommunityModelService communityModelService = getCommunityModelService();
        if (communityModelService != null) {
            ObservableTransformer composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            communityModelService.batchRemove(composeHasLoading, new CommunityApplyMovieEditItemPresenter$deleteMyVideo$1(this), list);
        }
    }

    @NotNull
    protected List<Object> convertPageHiddenData(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "l");
        list = CollectionsKt.filterNotNull(list);
        if (list != null) {
            HEditNewHelper hEditNewHelper;
            TypeIntrinsics.asMutableList(list);
            int i = this.requestDataType;
            if (i != 1) {
                if (i != 2) {
                    hEditNewHelper = this.hEditHelper;
                    list = hEditNewHelper != null ? hEditNewHelper.addConvertData(list) : null;
                    ((CommunityApplyMovieEditItemContract$View) this.mRootView).showItemSelectState();
                    Intrinsics.checkNotNull(list);
                    return CollectionsKt.toMutableList(list);
                }
            }
            EventBus.getDefault().post(Integer.valueOf(this.type), EventBusHub.TITLE_EDIT_CHANGE);
            hEditNewHelper = this.hEditHelper;
            Intrinsics.checkNotNull(hEditNewHelper);
            list = hEditNewHelper.convertData(list);
            Intrinsics.checkNotNull(list);
            return CollectionsKt.toMutableList(list);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage>");
    }

    public final void uploadConfig() {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        StartActivityUtils.communitySendPost(((CommunityApplyMovieEditItemContract$View) iView).getHActivity(), null, "成为【SVIP】即可发布求片帖子", 2);
    }

    public final void refreshList() {
        super.onRefresh();
    }

    public void onRefresh() {
        this.isRefreshRequest = true;
        super.onRefresh();
    }

    @Subscriber(tag = "refresh_best_movie_id")
    public final void refreshBestId(@NotNull RefreshBestMovieData refreshBestMovieData) {
        Intrinsics.checkNotNullParameter(refreshBestMovieData, "data");
        refreshBestMovieData = (this.position == null && this.type == null) ? true : null;
        if (refreshBestMovieData != null) {
            loadFirstData();
        }
    }
}
