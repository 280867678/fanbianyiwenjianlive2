package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.bean.CreatorRankInfop;
import com.seven.movie.commonservice.user.bean.CreatorRankInfoq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.CreatorMostContract;
import com.seven.movie.user.widget.CreatorMostHeadView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\u0012\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/CreatorMostPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/CreatorMostContract$Model;", "Lcom/seven/movie/user/mvp/contract/CreatorMostContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/CreatorMostContract$Model;Lcom/seven/movie/user/mvp/contract/CreatorMostContract$View;)V", "headerView", "Lcom/seven/movie/user/widget/CreatorMostHeadView;", "rankRange", "", "rankType", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "createCenterRank", "", "getHandlerLastSenvenData", "", "Lcom/seven/movie/commonservice/user/bean/CreatorRankInfop;", "datas", "getHandlerTopThreeData", "init", "dataBundle", "Landroid/os/Bundle;", "setTopThreeData", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CreatorMostPresenter extends HLWBasePresenter<CreatorMostContract.Model, CreatorMostContract.View> {
    private CreatorMostHeadView headerView;
    private String rankRange;
    private String rankType = ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY;
    private UserModelService userModelService;

    public static final /* synthetic */ CreatorMostContract.View access$getMRootView$p(CreatorMostPresenter creatorMostPresenter) {
        return (CreatorMostContract.View) creatorMostPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CreatorMostPresenter(@NotNull CreatorMostContract.Model model, @NotNull CreatorMostContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.userModelService = (UserModelService) convertServiceForUri;
        String str = null;
        this.rankRange = bundle != null ? bundle.getString(RouterHub.UserComponent.ARGS_RANK_RANGE) : null;
        if (bundle != null) {
            str = bundle.getString(RouterHub.UserComponent.ARGS_RANK_TYPE);
        }
        this.rankType = str;
        super.init(bundle);
        ((CreatorMostContract.View) this.mRootView).initRecyclerView(this.rankType);
        createCenterRank();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void createCenterRank() {
        CreatorRankInfoq creatorRankInfoq = new CreatorRankInfoq();
        creatorRankInfoq.setRankRange(this.rankRange);
        creatorRankInfoq.setRankType(this.rankType);
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(0);
        basePageReq.setCurrentPage(10);
        basePageReq.setData(creatorRankInfoq);
        ((CreatorMostContract.View) this.mRootView).showLoadingView();
        UserModelService userModelService = this.userModelService;
        if (userModelService == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("userModelService");
        }
        userModelService.createCenterRank(composeHasLoading(this.mRootView), new NetModelCallback<List<? extends CreatorRankInfop>>() { // from class: com.seven.movie.user.mvp.presenter.CreatorMostPresenter$createCenterRank$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends CreatorRankInfop> list) {
                onSuccess2((List<CreatorRankInfop>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<CreatorRankInfop> list) {
                List<CreatorRankInfop> handlerTopThreeData;
                String str;
                List<CreatorRankInfop> handlerLastSenvenData;
                if (list == null || list.isEmpty()) {
                    CreatorMostPresenter.access$getMRootView$p(CreatorMostPresenter.this).showEmptyView();
                    return;
                }
                if (list.size() <= 3) {
                    CreatorMostPresenter.access$getMRootView$p(CreatorMostPresenter.this).showOnlyTextNum(list.size());
                } else {
                    CreatorMostContract.View access$getMRootView$p = CreatorMostPresenter.access$getMRootView$p(CreatorMostPresenter.this);
                    handlerLastSenvenData = CreatorMostPresenter.this.getHandlerLastSenvenData(list);
                    Intrinsics.checkNotNull(handlerLastSenvenData);
                    access$getMRootView$p.setData(handlerLastSenvenData);
                    if (list.size() < 10) {
                        CreatorMostPresenter.access$getMRootView$p(CreatorMostPresenter.this).setRankNum(list.size());
                    }
                }
                CreatorMostContract.View access$getMRootView$p2 = CreatorMostPresenter.access$getMRootView$p(CreatorMostPresenter.this);
                handlerTopThreeData = CreatorMostPresenter.this.getHandlerTopThreeData(list);
                Intrinsics.checkNotNull(handlerTopThreeData);
                str = CreatorMostPresenter.this.rankType;
                Intrinsics.checkNotNull(str);
                access$getMRootView$p2.setHeaderData(handlerTopThreeData, str);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                CreatorMostPresenter.access$getMRootView$p(CreatorMostPresenter.this).showErrorView();
            }
        }, basePageReq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CreatorRankInfop> getHandlerTopThreeData(List<CreatorRankInfop> list) {
        List<CreatorRankInfop> take;
        if (list == null) {
            return null;
        }
        take = CollectionsKt___CollectionsKt.take(list, 3);
        return take;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CreatorRankInfop> getHandlerLastSenvenData(List<CreatorRankInfop> list) {
        List<CreatorRankInfop> drop;
        if (list == null) {
            return null;
        }
        drop = CollectionsKt___CollectionsKt.drop(list, 3);
        return drop;
    }

    private final void setTopThreeData(List<CreatorRankInfop> list) {
        CreatorMostHeadView creatorMostHeadView = this.headerView;
        if (creatorMostHeadView != null) {
            Intrinsics.checkNotNull(list);
            String str = this.rankType;
            Intrinsics.checkNotNull(str);
            creatorMostHeadView.setData(list, str);
        }
    }
}
