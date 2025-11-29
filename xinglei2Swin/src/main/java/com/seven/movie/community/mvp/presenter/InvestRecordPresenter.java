package com.seven.movie.community.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.page.PageEngine;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.rep.ActivityRecordResponse;
import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.community.mvp.contract.InvestRecordContract$Model;
import com.seven.movie.community.mvp.contract.InvestRecordContract$View;
import com.seven.movie.community.mvp.ui.adapter.InvestRecordAdapter;
import com.seven.movie.community.mvp.ui.widget.InvestRecordHeadView;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\f\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 H\u0014J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020'H\u0014J\b\u0010(\u001a\u00020\"H\u0014J\u0010\u0010)\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030*H\u0014J\u0006\u0010+\u001a\u00020\"R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/InvestRecordPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/InvestRecordContract$Model;", "Lcom/seven/movie/community/mvp/contract/InvestRecordContract$View;", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "Lkotlin/collections/ArrayList;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/InvestRecordContract$Model;Lcom/seven/movie/community/mvp/contract/InvestRecordContract$View;)V", "communityModelService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getCommunityModelService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "communityModelService$delegate", "Lkotlin/Lazy;", "investRecordAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/InvestRecordAdapter;", "getInvestRecordAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/InvestRecordAdapter;", "investRecordAdapter$delegate", "investRecordHeadView", "Lcom/seven/movie/community/mvp/ui/widget/InvestRecordHeadView;", "oneDollarResponse", "Lcom/seven/movie/commonservice/community/bean/rep/OneDollarResponse;", "totalNum", "", "getTotalNum", "()I", "setTotalNum", "(I)V", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "dataIntent", "Landroid/content/Intent;", "initHeadView", "loadPageBefore", "", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "queryActUserBetting", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class InvestRecordPresenter extends HLWBasePagePresenter<InvestRecordContract$Model, InvestRecordContract$View, ArrayList<ActivityRecordResponse>> {
    private final Lazy communityModelService$delegate = LazyKt.lazy(InvestRecordPresenter$communityModelService$2.INSTANCE);
    private final Lazy investRecordAdapter$delegate = LazyKt.lazy(InvestRecordPresenter$investRecordAdapter$2.INSTANCE);
    private InvestRecordHeadView investRecordHeadView;
    private OneDollarResponse oneDollarResponse;
    private int totalNum;

    private final CommunityModelService getCommunityModelService() {
        return (CommunityModelService) this.communityModelService$delegate.getValue();
    }

    private final InvestRecordAdapter getInvestRecordAdapter() {
        return (InvestRecordAdapter) this.investRecordAdapter$delegate.getValue();
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public InvestRecordPresenter(@NotNull InvestRecordContract$Model investRecordContract$Model, @NotNull InvestRecordContract$View investRecordContract$View) {
        Intrinsics.checkNotNullParameter(investRecordContract$Model, "model");
        Intrinsics.checkNotNullParameter(investRecordContract$View, "rootView");
        super(investRecordContract$Model, investRecordContract$View);
    }

    public final int getTotalNum() {
        return this.totalNum;
    }

    public final void setTotalNum(int i) {
        this.totalNum = i;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.oneDollarResponse = intent != null ? (OneDollarResponse) intent.getParcelableExtra(ApiConstant.DATA) : null;
        initHeadView();
        loadFirstData();
        queryActUserBetting();
    }

    public final void queryActUserBetting() {
        CommunityModelService communityModelService = getCommunityModelService();
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        NetModelCallback investRecordPresenter$queryActUserBetting$1 = new InvestRecordPresenter$queryActUserBetting$1(this);
        OneDollarResponse oneDollarResponse = this.oneDollarResponse;
        communityModelService.queryActUserBetting(composeNoLoading, investRecordPresenter$queryActUserBetting$1, oneDollarResponse != null ? oneDollarResponse.getId() : 0);
    }

    private final void initHeadView() {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Context hActivity = ((InvestRecordContract$View) iView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.investRecordHeadView = new InvestRecordHeadView(hActivity, null, 2, null);
        InvestRecordHeadView investRecordHeadView = this.investRecordHeadView;
        if (investRecordHeadView != null) {
            investRecordHeadView.setData(this.oneDollarResponse);
        }
        getInvestRecordAdapter().addHeaderView(this.investRecordHeadView);
        LinearLayout linearLayout = this.investRecordHeadView;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return getInvestRecordAdapter();
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        PageEngine pageEngine = this.mPageEngine;
        OneDollarResponse oneDollarResponse = this.oneDollarResponse;
        pageEngine.setParam(oneDollarResponse != null ? Integer.valueOf(oneDollarResponse.getId()) : null);
        CommunityModelService communityModelService = getCommunityModelService();
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return communityModelService.queryActivityHistory(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        Object obj = 1;
        if (this.requestDataType == 1) {
            PageEngine pageEngine = this.mPageEngine;
            Intrinsics.checkNotNullExpressionValue(pageEngine, "mPageEngine");
            this.totalNum = pageEngine.getTotalCount();
            InvestRecordHeadView investRecordHeadView = this.investRecordHeadView;
            if (investRecordHeadView != null) {
                investRecordHeadView.setPerson(this.totalNum);
            }
        }
        BaseQuickAdapter investRecordAdapter = getInvestRecordAdapter();
        int i = 0;
        if ((investRecordAdapter != null ? investRecordAdapter.getData() : null).size() <= 0) {
            obj = null;
        }
        LinearLayout linearLayout = this.investRecordHeadView;
        if (linearLayout != null) {
            if (obj == null) {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }
}
