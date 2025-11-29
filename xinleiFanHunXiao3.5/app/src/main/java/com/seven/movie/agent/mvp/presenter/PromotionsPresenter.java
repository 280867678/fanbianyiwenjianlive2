package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.adapter.PromotionsAdapter;
import com.seven.movie.agent.mvp.contract.PromotionsContract;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.pay.bean.rep.AgentIncomeDetailp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\f\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0014J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001bH\u0014R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, m104d2 = {"Lcom/seven/movie/agent/mvp/presenter/PromotionsPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/agent/mvp/contract/PromotionsContract$Model;", "Lcom/seven/movie/agent/mvp/contract/PromotionsContract$View;", "", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentIncomeDetailp;", "model", "rootView", "(Lcom/seven/movie/agent/mvp/contract/PromotionsContract$Model;Lcom/seven/movie/agent/mvp/contract/PromotionsContract$View;)V", "promotionsAdAdapter", "Lcom/seven/movie/agent/mvp/adapter/PromotionsAdapter;", "getPromotionsAdAdapter", "()Lcom/seven/movie/agent/mvp/adapter/PromotionsAdapter;", "promotionsAdAdapter$delegate", "Lkotlin/Lazy;", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "walletModelService$delegate", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "dataBundle", "Landroid/os/Bundle;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class PromotionsPresenter extends HLWBasePagePresenter<PromotionsContract.Model, PromotionsContract.View, List<? extends AgentIncomeDetailp>> {
    private final Lazy promotionsAdAdapter$delegate;
    private final Lazy walletModelService$delegate;

    /* JADX INFO: Access modifiers changed from: private */
    public final PromotionsAdapter getPromotionsAdAdapter() {
        return (PromotionsAdapter) this.promotionsAdAdapter$delegate.getValue();
    }

    private final WalletModelService getWalletModelService() {
        return (WalletModelService) this.walletModelService$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PromotionsPresenter(@NotNull PromotionsContract.Model model, @NotNull PromotionsContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(PromotionsPresenter$walletModelService$2.INSTANCE);
        this.walletModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(PromotionsPresenter$promotionsAdAdapter$2.INSTANCE);
        this.promotionsAdAdapter$delegate = lazy2;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        Observable<BaseRep<List<GameGiftp>>> queryGameGiftList = getWalletModelService().queryGameGiftList(this.mPageEngine.getmPage());
        Intrinsics.checkNotNullExpressionValue(queryGameGiftList, "walletModelService.query…t(mPageEngine.getmPage())");
        return queryGameGiftList;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        getPromotionsAdAdapter().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.agent.mvp.presenter.PromotionsPresenter$providerAdapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                PromotionsAdapter promotionsAdAdapter;
                promotionsAdAdapter = PromotionsPresenter.this.getPromotionsAdAdapter();
                PBootADs pBootADs = promotionsAdAdapter.getData().get(i).toPBootADs();
                if (pBootADs != null) {
                    EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
                }
            }
        });
        return getPromotionsAdAdapter();
    }
}
