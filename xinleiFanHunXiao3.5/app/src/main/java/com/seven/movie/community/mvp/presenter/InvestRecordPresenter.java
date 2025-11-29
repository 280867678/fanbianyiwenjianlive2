package com.seven.movie.community.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.ActivityUserInfop;
import com.seven.movie.commonservice.community.bean.rep.ActivityRecordResponse;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.community.mvp.contract.InvestRecordContract;
import com.seven.movie.community.mvp.p073ui.adapter.InvestRecordAdapter;
import com.seven.movie.community.mvp.p073ui.widget.InvestRecordHeadView;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\f\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 H\u0014J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020'H\u0014J\b\u0010(\u001a\u00020\"H\u0014J\u0010\u0010)\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030*H\u0014J\u0006\u0010+\u001a\u00020\"R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/InvestRecordPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/InvestRecordContract$Model;", "Lcom/seven/movie/community/mvp/contract/InvestRecordContract$View;", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "Lkotlin/collections/ArrayList;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/InvestRecordContract$Model;Lcom/seven/movie/community/mvp/contract/InvestRecordContract$View;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "investRecordAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/InvestRecordAdapter;", "getInvestRecordAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/InvestRecordAdapter;", "investRecordAdapter$delegate", "investRecordHeadView", "Lcom/seven/movie/community/mvp/ui/widget/InvestRecordHeadView;", "oneDollarResponse", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "totalNum", "", "getTotalNum", "()I", "setTotalNum", "(I)V", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "dataIntent", "Landroid/content/Intent;", "initHeadView", "loadPageBefore", "", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "queryActUserBetting", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes11.dex */
public final class InvestRecordPresenter extends HLWBasePagePresenter<InvestRecordContract.Model, InvestRecordContract.View, ArrayList<ActivityRecordResponse>> {
    private final Lazy communityModelService$delegate;
    private final Lazy investRecordAdapter$delegate;
    private InvestRecordHeadView investRecordHeadView;
    private OneDollarResponse oneDollarResponse;
    private int totalNum;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    private final InvestRecordAdapter getInvestRecordAdapter() {
        return (InvestRecordAdapter) this.investRecordAdapter$delegate.getValue();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean loadPageBefore() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public InvestRecordPresenter(@NotNull InvestRecordContract.Model model, @NotNull InvestRecordContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(InvestRecordPresenter$investRecordAdapter$2.INSTANCE);
        this.investRecordAdapter$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(InvestRecordPresenter$communityModelService$2.INSTANCE);
        this.communityModelService$delegate = lazy2;
    }

    public final int getTotalNum() {
        return this.totalNum;
    }

    public final void setTotalNum(int i) {
        this.totalNum = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.oneDollarResponse = intent != null ? (OneDollarResponse) intent.getParcelableExtra(ApiConstant.DATA) : null;
        initHeadView();
        loadFirstData();
        queryActUserBetting();
    }

    public final void queryActUserBetting() {
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer<BaseRep<ActivityUserInfop>, BaseRep<ActivityUserInfop>> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        NetModelCallback<ActivityUserInfop> investRecordPresenter$queryActUserBetting$1 = new NetModelCallback<ActivityUserInfop>() { // from class: com.seven.movie.community.mvp.presenter.InvestRecordPresenter$queryActUserBetting$1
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

            public void onSuccess(@Nullable ActivityUserInfop activityUserInfop) {
                InvestRecordHeadView investRecordHeadView;
                investRecordHeadView = InvestRecordPresenter.this.investRecordHeadView;
                if (investRecordHeadView != null) {
                    investRecordHeadView.setActivityInfo(activityUserInfop);
                }
            }
        };
        OneDollarResponse oneDollarResponse = this.oneDollarResponse;
        communityModelService.queryActUserBetting(composeNoLoading, investRecordPresenter$queryActUserBetting$1, oneDollarResponse != null ? oneDollarResponse.getId() : 0);
    }

    private final void initHeadView() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((InvestRecordContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.investRecordHeadView = new InvestRecordHeadView(hActivity, null, 2, null);
        InvestRecordHeadView investRecordHeadView = this.investRecordHeadView;
        if (investRecordHeadView != null) {
            investRecordHeadView.setData(this.oneDollarResponse);
        }
        getInvestRecordAdapter().addHeaderView(this.investRecordHeadView);
        InvestRecordHeadView investRecordHeadView2 = this.investRecordHeadView;
        if (investRecordHeadView2 != null) {
            investRecordHeadView2.setVisibility(8);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return getInvestRecordAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        PageEngine pageEngine = this.mPageEngine;
        OneDollarResponse oneDollarResponse = this.oneDollarResponse;
        pageEngine.setParam(oneDollarResponse != null ? Integer.valueOf(oneDollarResponse.getId()) : null);
        CommunityModelService communityModelService = getCommunityModelService();
        BasePageReq<Integer> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return communityModelService.queryActivityHistory(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        boolean z = true;
        if (this.requestDataType == 1) {
            PageEngine mPageEngine = this.mPageEngine;
            Intrinsics.checkNotNullExpressionValue(mPageEngine, "mPageEngine");
            this.totalNum = mPageEngine.getTotalCount();
            InvestRecordHeadView investRecordHeadView = this.investRecordHeadView;
            if (investRecordHeadView != null) {
                investRecordHeadView.setPerson(this.totalNum);
            }
        }
        InvestRecordAdapter investRecordAdapter = getInvestRecordAdapter();
        int i = 0;
        if ((investRecordAdapter != null ? investRecordAdapter.getData() : null).size() <= 0) {
            z = false;
        }
        InvestRecordHeadView investRecordHeadView2 = this.investRecordHeadView;
        if (investRecordHeadView2 != null) {
            if (!z) {
                i = 8;
            }
            investRecordHeadView2.setVisibility(i);
        }
    }
}
