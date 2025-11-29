package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditNewHelper;
import com.seven.movie.common.mvp.model.entity.HEditNewBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.RefreshBestMovieData;
import com.seven.movie.commonservice.community.listener.EditListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import com.seven.movie.community.mvp.p073ui.adapter.CommunityApplyMovieEditAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%H\u0014J\u0016\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0%H\u0002J\u0016\u0010,\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%H\u0002J\f\u0010-\u001a\u0006\u0012\u0002\b\u00030.H\u0014J\b\u0010/\u001a\u00020)H\u0002J\u0012\u00100\u001a\u00020)2\b\u00101\u001a\u0004\u0018\u000102H\u0014J\b\u00103\u001a\u00020\u001aH\u0014J\b\u00104\u001a\u00020)H\u0016J\u0012\u00105\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u000106H\u0014J\u0010\u00107\u001a\u00020)2\u0006\u00108\u001a\u000209H\u0007J\u0006\u0010:\u001a\u00020)J\u0006\u0010;\u001a\u00020)R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieEditItemPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieEditItemContract$View;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "communityApplyMovieAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieEditAdapter;", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "hEditHelper", "Lcom/seven/movie/common/helper/HEditNewHelper;", "isDelete", "", "isRefreshRequest", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "position", "", "type", "convertPageHiddenData", "", "", "l", "deleteMyVideo", "", "ids", "Lcom/seven/movie/commonservice/community/bean/OperationRep;", "deleteVideo", "exePageRequest", "Lio/reactivex/Observable;", "initEditHelper", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadPageBefore", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshBestId", "data", "Lcom/seven/movie/commonservice/community/bean/rep/RefreshBestMovieData;", "refreshList", "uploadConfig", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class CommunityApplyMovieEditItemPresenter extends HLWBasePagePresenter<CommunityApplyMovieEditItemContract.Model, CommunityApplyMovieEditItemContract.View, List<? extends PageResponse>> {
    private CommunityApplyMovieEditAdapter communityApplyMovieAdapter;
    private final Lazy communityModelService$delegate;
    private HEditNewHelper hEditHelper;
    private boolean isDelete;
    private final Lazy mPopupWindowService$delegate;
    private int position;
    private boolean isRefreshRequest = true;
    private int type = 2;
    @NotNull
    private AskQueryPostsReq askQueryPostsReq = new AskQueryPostsReq();

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public static final /* synthetic */ CommunityApplyMovieEditItemContract.View access$getMRootView$p(CommunityApplyMovieEditItemPresenter communityApplyMovieEditItemPresenter) {
        return (CommunityApplyMovieEditItemContract.View) communityApplyMovieEditItemPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityApplyMovieEditItemPresenter(@NotNull CommunityApplyMovieEditItemContract.Model model, @NotNull CommunityApplyMovieEditItemContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieEditItemPresenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieEditItemPresenter$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy2;
    }

    @NotNull
    public final AskQueryPostsReq getAskQueryPostsReq() {
        return this.askQueryPostsReq;
    }

    public final void setAskQueryPostsReq(@NotNull AskQueryPostsReq askQueryPostsReq) {
        Intrinsics.checkNotNullParameter(askQueryPostsReq, "<set-?>");
        this.askQueryPostsReq = askQueryPostsReq;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.position = bundle.getInt("position");
        }
        AskQueryPostsReq askQueryPostsReq = this.askQueryPostsReq;
        askQueryPostsReq.setBounty(0);
        askQueryPostsReq.setQueryType(Integer.valueOf(this.type));
        askQueryPostsReq.setStatus(Integer.valueOf(this.position));
        askQueryPostsReq.setLastDay(30);
        this.mPageEngine.setParam(this.askQueryPostsReq);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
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

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        CommunityModelService communityModelService = getCommunityModelService();
        BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
        return communityModelService.queryAppPostsList(basePageReq);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return false;
    }

    private final void initEditHelper() {
        this.hEditHelper = new HEditNewHelper();
        ((CommunityApplyMovieEditItemContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        HEditNewHelper hEditNewHelper = this.hEditHelper;
        if (hEditNewHelper != null) {
            hEditNewHelper.setEditListener(new CommunityApplyMovieEditItemPresenter$initEditHelper$1(this));
        }
        HEditNewHelper hEditNewHelper2 = this.hEditHelper;
        if (hEditNewHelper2 != null) {
            hEditNewHelper2.setOnItemClick(new HEditNewHelper.IOnItemClick() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter$initEditHelper$2
                @Override // com.seven.movie.common.helper.HEditNewHelper.IOnItemClick
                public void onItemClick() {
                    CommunityApplyMovieEditItemPresenter.access$getMRootView$p(CommunityApplyMovieEditItemPresenter.this).showItemSelectState();
                }
            });
        }
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            HEditNewHelper hEditNewHelper3 = this.hEditHelper;
            Intrinsics.checkNotNull(hEditNewHelper3);
            ((CommunityApplyMovieEditAdapter) baseQuickAdapter).sethEditHelper(hEditNewHelper3);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieEditAdapter");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteVideo(List<Integer> list) {
        CommunityModelService communityModelService = getCommunityModelService();
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            communityModelService.batchAskDel(composeHasLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter$deleteVideo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    ToastUtils.showShort("删除成功");
                    CommunityApplyMovieEditItemPresenter.this.isDelete = true;
                    CommunityApplyMovieEditItemPresenter.this.loadFirstData();
                    CommunityApplyMovieEditItemPresenter.access$getMRootView$p(CommunityApplyMovieEditItemPresenter.this).showDeleteSuccess();
                }
            }, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteMyVideo(List<OperationRep> list) {
        CommunityModelService communityModelService = getCommunityModelService();
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            communityModelService.batchRemove(composeHasLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter$deleteMyVideo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    ToastUtils.showShort("删除成功");
                    CommunityApplyMovieEditItemPresenter.this.isDelete = true;
                    CommunityApplyMovieEditItemPresenter.this.loadFirstData();
                    CommunityApplyMovieEditItemPresenter.access$getMRootView$p(CommunityApplyMovieEditItemPresenter.this).showDeleteSuccess();
                }
            }, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    public List<Object> convertPageHiddenData(@NotNull List<Object> l) {
        List<? extends EditListener> filterNotNull;
        List<Object> mutableList;
        List<Object> mutableList2;
        Intrinsics.checkNotNullParameter(l, "l");
        filterNotNull = CollectionsKt___CollectionsKt.filterNotNull(l);
        if (filterNotNull != null) {
            TypeIntrinsics.asMutableList(filterNotNull);
            int i = this.requestDataType;
            if (i == 1 || i == 2) {
                EventBus.getDefault().post(Integer.valueOf(this.type), EventBusHub.TITLE_EDIT_CHANGE);
                HEditNewHelper hEditNewHelper = this.hEditHelper;
                Intrinsics.checkNotNull(hEditNewHelper);
                List<HEditNewBean> convertData = hEditNewHelper.convertData(filterNotNull);
                Intrinsics.checkNotNull(convertData);
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) convertData);
                return mutableList;
            }
            HEditNewHelper hEditNewHelper2 = this.hEditHelper;
            List<HEditNewBean> addConvertData = hEditNewHelper2 != null ? hEditNewHelper2.addConvertData(filterNotNull) : null;
            ((CommunityApplyMovieEditItemContract.View) this.mRootView).showItemSelectState();
            Intrinsics.checkNotNull(addConvertData);
            mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) addConvertData);
            return mutableList2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage>");
    }

    public final void uploadConfig() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        StartActivityUtils.communitySendPost(((CommunityApplyMovieEditItemContract.View) mRootView).getHActivity(), null, "成为【SVIP】即可发布求片帖子", 2);
    }

    public final void refreshList() {
        super.onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.isRefreshRequest = true;
        super.onRefresh();
    }

    @Subscriber(tag = EventBusHub.REFRESH_BEST_MOVIE_ID)
    public final void refreshBestId(@NotNull RefreshBestMovieData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.position == 0 && this.type == 0) {
            loadFirstData();
        }
    }
}
