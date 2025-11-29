package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.GameActivityDetailContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameGifAmountq;
import com.seven.movie.commonservice.game.bean.GameGiftDetailp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/agent/mvp/presenter/GameActivityDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$Model;", "Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$Model;Lcom/seven/movie/agent/mvp/contract/GameActivityDetailContract$View;)V", "gameGiftDetailp", "Lcom/seven/movie/commonservice/game/bean/GameGiftDetailp;", "gameGiftId", "", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "walletModelService$delegate", "Lkotlin/Lazy;", "gameGiftAmount", "", "init", "dataIntent", "Landroid/content/Intent;", "queryGameGiftDetail", "reflushUserInfoFromKd", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class GameActivityDetailPresenter extends HLWBasePresenter<GameActivityDetailContract.Model, GameActivityDetailContract.View> {
    private GameGiftDetailp gameGiftDetailp;
    private int gameGiftId;
    private final Lazy walletModelService$delegate;

    private final WalletModelService getWalletModelService() {
        return (WalletModelService) this.walletModelService$delegate.getValue();
    }

    public static final /* synthetic */ GameActivityDetailContract.View access$getMRootView$p(GameActivityDetailPresenter gameActivityDetailPresenter) {
        return (GameActivityDetailContract.View) gameActivityDetailPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GameActivityDetailPresenter(@NotNull GameActivityDetailContract.Model model, @NotNull GameActivityDetailContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(GameActivityDetailPresenter$walletModelService$2.INSTANCE);
        this.walletModelService$delegate = lazy;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.GAME_ID, 0);
        }
        this.gameGiftId = i;
        reflushUserInfoFromKd();
        queryGameGiftDetail();
    }

    private final void reflushUserInfoFromKd() {
        getWalletModelService().reflushUserInfoFromKd(composeNoLoading(), null);
    }

    private final void queryGameGiftDetail() {
        getWalletModelService().queryGameGiftDetail(composeNoLoading(), new NetModelCallback<GameGiftDetailp>() { // from class: com.seven.movie.agent.mvp.presenter.GameActivityDetailPresenter$queryGameGiftDetail$1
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

            public void onSuccess(@Nullable GameGiftDetailp gameGiftDetailp) {
                boolean z;
                GameActivityDetailPresenter.this.gameGiftDetailp = gameGiftDetailp;
                GameActivityDetailContract.View access$getMRootView$p = GameActivityDetailPresenter.access$getMRootView$p(GameActivityDetailPresenter.this);
                if (gameGiftDetailp == null || gameGiftDetailp.getAmount() != 0) {
                    if ((System.currentTimeMillis() / 1000) - (gameGiftDetailp != null ? gameGiftDetailp.getExpiresTime() : 0L) <= 0) {
                        z = false;
                        access$getMRootView$p.showEmpty(z);
                        GameActivityDetailPresenter.access$getMRootView$p(GameActivityDetailPresenter.this).setData(gameGiftDetailp);
                    }
                }
                z = true;
                access$getMRootView$p.showEmpty(z);
                GameActivityDetailPresenter.access$getMRootView$p(GameActivityDetailPresenter.this).setData(gameGiftDetailp);
            }
        }, this.gameGiftId);
    }

    public final void gameGiftAmount() {
        GameGifAmountq gameGifAmountq = new GameGifAmountq();
        GameGiftDetailp gameGiftDetailp = this.gameGiftDetailp;
        gameGifAmountq.setAmount(gameGiftDetailp != null ? gameGiftDetailp.getAmount() : 0);
        gameGifAmountq.setId(this.gameGiftId);
        getWalletModelService().gameGiftAmount(composeNoLoading(), new NetModelCallback<Integer>() { // from class: com.seven.movie.agent.mvp.presenter.GameActivityDetailPresenter$gameGiftAmount$1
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
                GameActivityDetailPresenter.access$getMRootView$p(GameActivityDetailPresenter.this).showEmpty(true);
                GameActivityDetailPresenter.access$getMRootView$p(GameActivityDetailPresenter.this).showMessage("领取成功！请至钱包查看");
                EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
            }
        }, gameGifAmountq);
    }
}
