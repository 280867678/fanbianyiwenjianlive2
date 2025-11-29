package com.seven.movie.game.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.service.GameBizService;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.game.mvp.adapter.GameCenterBigPicAdapter;
import com.seven.movie.game.mvp.contract.GameCenterSecondBigPicListContract;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\f\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0014J\u0006\u0010\u0018\u001a\u00020\u0019J\u0012\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u001d\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001eH\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/game/mvp/presenter/GameCenterSecondBigPicListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$Model;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$View;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$Model;Lcom/seven/movie/game/mvp/contract/GameCenterSecondBigPicListContract$View;)V", "gameBizService", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "gameCenterBigPicAdapter", "Lcom/seven/movie/game/mvp/adapter/GameCenterBigPicAdapter;", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "gamep", "id", "", "isLoginGame", "", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "exePageRequest", "Lio/reactivex/Observable;", "exitRecord", "", "init", "dataBundle", "Landroid/os/Bundle;", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class GameCenterSecondBigPicListPresenter extends HLWBasePagePresenter<GameCenterSecondBigPicListContract.Model, GameCenterSecondBigPicListContract.View, List<? extends Gamep>> {
    private GameBizService gameBizService;
    private GameCenterBigPicAdapter gameCenterBigPicAdapter;
    private GameModelService gameModelService;
    private Gamep gamep;

    /* renamed from: id */
    private int f2141id;
    private boolean isLoginGame;
    private WalletModelService walletModelService;

    public static final /* synthetic */ GameCenterBigPicAdapter access$getGameCenterBigPicAdapter$p(GameCenterSecondBigPicListPresenter gameCenterSecondBigPicListPresenter) {
        GameCenterBigPicAdapter gameCenterBigPicAdapter = gameCenterSecondBigPicListPresenter.gameCenterBigPicAdapter;
        if (gameCenterBigPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterBigPicAdapter");
        }
        return gameCenterBigPicAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GameCenterSecondBigPicListPresenter(@NotNull GameCenterSecondBigPicListContract.Model model, @NotNull GameCenterSecondBigPicListContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.walletModelService = (WalletModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.GameComponent.GAME_CENTER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…AME_CENTER_MODEL_SERVICE)");
        this.gameModelService = (GameModelService) convertServiceForUri2;
        Object convertServiceForUri3 = ARouterUtils.convertServiceForUri(RouterHub.GameComponent.GAME_CENTER_BIZ_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri3, "ARouterUtils.convertServ…CENTER_BIZ_MODEL_SERVICE)");
        this.gameBizService = (GameBizService) convertServiceForUri3;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        this.mPageEngine.newBuilder().setPageSize(24).builder();
        this.f2141id = bundle != null ? bundle.getInt(ApiConstant.GAME_BOOK_MARK_ID) : 0;
        super.init(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.gameCenterBigPicAdapter = new GameCenterBigPicAdapter();
        GameCenterBigPicAdapter gameCenterBigPicAdapter = this.gameCenterBigPicAdapter;
        if (gameCenterBigPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterBigPicAdapter");
        }
        gameCenterBigPicAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter$providerAdapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                GameBizService gameBizService;
                Gamep gamep;
                GameCenterSecondBigPicListPresenter gameCenterSecondBigPicListPresenter = GameCenterSecondBigPicListPresenter.this;
                gameCenterSecondBigPicListPresenter.gamep = GameCenterSecondBigPicListPresenter.access$getGameCenterBigPicAdapter$p(gameCenterSecondBigPicListPresenter).getData().get(i);
                gameBizService = GameCenterSecondBigPicListPresenter.this.gameBizService;
                ObservableTransformer<?, ?> composeNoLoading = GameCenterSecondBigPicListPresenter.this.composeNoLoading();
                Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<GameLoginp>()");
                NetModelCallback<GameLoginp> netModelCallback = new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter$providerAdapter$1.1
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

                    public void onSuccess(@Nullable GameLoginp gameLoginp) {
                        GameCenterSecondBigPicListPresenter.this.isLoginGame = true;
                    }
                };
                gamep = GameCenterSecondBigPicListPresenter.this.gamep;
                if (gamep == null) {
                    gamep = new Gamep();
                }
                gameBizService.gameLogin(composeNoLoading, netModelCallback, gamep);
            }
        });
        GameCenterBigPicAdapter gameCenterBigPicAdapter2 = this.gameCenterBigPicAdapter;
        if (gameCenterBigPicAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterBigPicAdapter");
        }
        return gameCenterBigPicAdapter2;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(this.f2141id));
        GameModelService gameModelService = this.gameModelService;
        BasePageReq<Integer> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return gameModelService.queryHomePageDetailForBigIcon(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<kotlin.Int>");
    }

    public final boolean isLoginGame() {
        return this.isLoginGame;
    }

    public final void exitRecord() {
        WalletModelService walletModelService = this.walletModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        NetModelCallback<Object> gameCenterSecondBigPicListPresenter$exitRecord$1 = new NetModelCallback<Object>() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondBigPicListPresenter$exitRecord$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
                GameCenterSecondBigPicListPresenter.this.isLoginGame = false;
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                GameCenterSecondBigPicListPresenter.this.isLoginGame = false;
            }
        };
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, gameCenterSecondBigPicListPresenter$exitRecord$1, valueOf.intValue());
    }
}
