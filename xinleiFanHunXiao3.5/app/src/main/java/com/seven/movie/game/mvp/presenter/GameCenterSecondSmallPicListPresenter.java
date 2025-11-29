package com.seven.movie.game.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameBookMarkq;
import com.seven.movie.commonservice.game.bean.GameLikep;
import com.seven.movie.commonservice.game.service.GameBizService;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.game.C4510R;
import com.seven.movie.game.mvp.adapter.GameCenterSmallPicAdapter;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract;
import com.seven.movie.game.mvp.model.GameLikeRefreshBean;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014J\u0006\u0010\u001f\u001a\u00020\u0019J,\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`%H\u0002J\u0012\u0010&\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\u0014H\u0002J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010*\u001a\u00020\u0014J\b\u0010+\u001a\u00020\u0019H\u0014J,\u0010,\u001a\u00020\u00192\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0010H\u0002J \u00104\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002J\u0010\u00105\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030.H\u0014J\u0010\u00106\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0007J\u0018\u00107\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, m104d2 = {"Lcom/seven/movie/game/mvp/presenter/GameCenterSecondSmallPicListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$Model;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$View;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$Model;Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$View;)V", "gameBizService", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "gameCenterSmallPicAdapter", "Lcom/seven/movie/game/mvp/adapter/GameCenterSmallPicAdapter;", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "gameTypeId", "", "gamep", "id", "isFirstRequest", "", "isLoginGame", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "changeLike", "", "ivLike", "Landroid/widget/ImageView;", "like", "exePageRequest", "Lio/reactivex/Observable;", "exitRecord", "favoriteRefresh", "gameLikeRefreshBean", "Lcom/seven/movie/game/mvp/model/GameLikeRefreshBean;", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "init", "dataBundle", "Landroid/os/Bundle;", "isFavoriteBookMark", "isRequestGameList", "loadPageEnd", "onClickView", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "otherListRefresh", "providerAdapter", "refreshGameLike", "requestLike", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class GameCenterSecondSmallPicListPresenter extends HLWBasePagePresenter<GameCenterSecondSmallPicListContract.Model, GameCenterSecondSmallPicListContract.View, List<? extends Gamep>> {
    private GameBizService gameBizService;
    private GameCenterSmallPicAdapter gameCenterSmallPicAdapter;
    private GameModelService gameModelService;
    private int gameTypeId;
    private Gamep gamep;

    /* renamed from: id */
    private int f2142id;
    private boolean isFirstRequest = true;
    private boolean isLoginGame;
    private WalletModelService walletModelService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GameCenterSecondSmallPicListPresenter(@NotNull GameCenterSecondSmallPicListContract.Model model, @NotNull GameCenterSecondSmallPicListContract.View rootView) {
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
        int i = 0;
        this.f2142id = bundle != null ? bundle.getInt(ApiConstant.GAME_BOOK_MARK_ID) : 0;
        if (bundle != null) {
            i = bundle.getInt(ApiConstant.GAME_GROUP_TYPE_ID);
        }
        this.gameTypeId = i;
        super.init(bundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.gameCenterSmallPicAdapter = new GameCenterSmallPicAdapter();
        GameCenterSmallPicAdapter gameCenterSmallPicAdapter = this.gameCenterSmallPicAdapter;
        if (gameCenterSmallPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
        }
        gameCenterSmallPicAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter$providerAdapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                GameCenterSecondSmallPicListPresenter gameCenterSecondSmallPicListPresenter = GameCenterSecondSmallPicListPresenter.this;
                Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "baseQuickAdapter");
                Intrinsics.checkNotNullExpressionValue(view, "view");
                gameCenterSecondSmallPicListPresenter.onClickView(baseQuickAdapter, view, i);
            }
        });
        GameCenterSmallPicAdapter gameCenterSmallPicAdapter2 = this.gameCenterSmallPicAdapter;
        if (gameCenterSmallPicAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
        }
        return gameCenterSmallPicAdapter2;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        GameBookMarkq gameBookMarkq = new GameBookMarkq();
        gameBookMarkq.setGroupId(this.gameTypeId);
        gameBookMarkq.setId(this.f2142id);
        this.mPageEngine.setParam(gameBookMarkq);
        GameModelService gameModelService = this.gameModelService;
        BasePageReq<GameBookMarkq> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return gameModelService.queryHomePageDetailForSmallIcon(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.game.bean.GameBookMarkq>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickView(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Object obj = baseQuickAdapter.getData().get(i);
        if (obj != null) {
            this.gamep = (Gamep) obj;
            View viewByPosition = baseQuickAdapter.getViewByPosition(i, C4510R.C4515id.iv_like);
            if (viewByPosition != null) {
                ImageView imageView = (ImageView) viewByPosition;
                int id = view.getId();
                if (id == C4510R.C4515id.iv_like) {
                    Gamep gamep = this.gamep;
                    Intrinsics.checkNotNull(gamep);
                    requestLike(gamep, imageView);
                } else if (id == C4510R.C4515id.fl_layout) {
                    GameBizService gameBizService = this.gameBizService;
                    ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
                    Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<GameLoginp>()");
                    NetModelCallback<GameLoginp> gameCenterSecondSmallPicListPresenter$onClickView$1 = new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter$onClickView$1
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
                            GameCenterSecondSmallPicListPresenter.this.isLoginGame = true;
                        }
                    };
                    Gamep gamep2 = this.gamep;
                    if (gamep2 == null) {
                        gamep2 = new Gamep();
                    }
                    gameBizService.gameLogin(composeNoLoading, gameCenterSecondSmallPicListPresenter$onClickView$1, gamep2);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
        }
    }

    private final void requestLike(final Gamep gamep, final ImageView imageView) {
        GameModelService gameModelService = this.gameModelService;
        ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        gameModelService.likeGame(composeNoLoading, new NetModelCallback<GameLikep>() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter$requestLike$1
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

            public void onSuccess(@Nullable GameLikep gameLikep) {
                GameCenterSecondSmallPicListPresenter.this.changeLike(imageView, gameLikep != null ? gameLikep.getLikeFlag() : false, gamep);
            }
        }, gamep.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeLike(ImageView imageView, boolean z, Gamep gamep) {
        ((GameCenterSecondSmallPicListContract.View) this.mRootView).showMessage(z ? "收藏成功" : "取消收藏成功");
        imageView.setImageResource(z ? C4510R.mipmap.home_game_like_sel : C4510R.mipmap.home_game_like_nor);
        gamep.setLikeFlag(Boolean.valueOf(z));
        GameLikeRefreshBean gameLikeRefreshBean = new GameLikeRefreshBean();
        gameLikeRefreshBean.setGameId(gamep.getId());
        gameLikeRefreshBean.setGamep(gamep);
        gameLikeRefreshBean.setGameTypeId(this.gameTypeId);
        EventBus.getDefault().post(gameLikeRefreshBean, EventBusHub.REFRESH_GAME_LIKE);
    }

    public final boolean isLoginGame() {
        return this.isLoginGame;
    }

    public final void exitRecord() {
        WalletModelService walletModelService = this.walletModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        NetModelCallback<Object> gameCenterSecondSmallPicListPresenter$exitRecord$1 = new NetModelCallback<Object>() { // from class: com.seven.movie.game.mvp.presenter.GameCenterSecondSmallPicListPresenter$exitRecord$1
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
                GameCenterSecondSmallPicListPresenter.this.isLoginGame = false;
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                GameCenterSecondSmallPicListPresenter.this.isLoginGame = false;
            }
        };
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, gameCenterSecondSmallPicListPresenter$exitRecord$1, valueOf.intValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        this.isFirstRequest = false;
    }

    @Subscriber(tag = EventBusHub.REFRESH_GAME_LIKE)
    public final void refreshGameLike(@NotNull GameLikeRefreshBean gameLikeRefreshBean) {
        Intrinsics.checkNotNullParameter(gameLikeRefreshBean, "gameLikeRefreshBean");
        GameCenterSmallPicAdapter gameCenterSmallPicAdapter = this.gameCenterSmallPicAdapter;
        if (gameCenterSmallPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
        }
        List<Gamep> data = gameCenterSmallPicAdapter.getData();
        Intrinsics.checkNotNullExpressionValue(data, "gameCenterSmallPicAdapter.data");
        if (gameLikeRefreshBean.getGameTypeId() == this.gameTypeId && !isFavoriteBookMark() && !gameLikeRefreshBean.isSearch()) {
            return;
        }
        if (!isFavoriteBookMark()) {
            otherListRefresh(gameLikeRefreshBean, data);
        } else if (data != null) {
            favoriteRefresh(gameLikeRefreshBean, (ArrayList) data);
        } else {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commonservice.wallet.bean.Gamep> /* = java.util.ArrayList<com.seven.movie.commonservice.wallet.bean.Gamep> */");
        }
    }

    private final void favoriteRefresh(GameLikeRefreshBean gameLikeRefreshBean, ArrayList<Gamep> arrayList) {
        Gamep gamep = gameLikeRefreshBean.getGamep();
        Integer num = null;
        if (Intrinsics.areEqual((Object) (gamep != null ? gamep.getLikeFlag() : null), (Object) true)) {
            if (arrayList != null) {
                Gamep gamep2 = gameLikeRefreshBean.getGamep();
                Intrinsics.checkNotNull(gamep2);
                arrayList.add(gamep2);
            }
            if (arrayList != null && arrayList.size() == 1) {
                ((GameCenterSecondSmallPicListContract.View) this.mRootView).hiddenLoading();
            }
            GameCenterSmallPicAdapter gameCenterSmallPicAdapter = this.gameCenterSmallPicAdapter;
            if (gameCenterSmallPicAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
            }
            if (arrayList != null) {
                num = Integer.valueOf(arrayList.size());
            }
            Intrinsics.checkNotNull(num);
            gameCenterSmallPicAdapter.notifyItemInserted(num.intValue() - 1);
            return;
        }
        boolean z = false;
        if (!(arrayList == null || arrayList.isEmpty())) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Gamep gamep3 = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(gamep3, "datas[i]");
                if (gamep3.getId() == gameLikeRefreshBean.getGameId()) {
                    arrayList.remove(arrayList.get(i));
                    GameCenterSmallPicAdapter gameCenterSmallPicAdapter2 = this.gameCenterSmallPicAdapter;
                    if (gameCenterSmallPicAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
                    }
                    gameCenterSmallPicAdapter2.notifyItemRemoved(i);
                    if (arrayList == null || arrayList.isEmpty()) {
                        z = true;
                    }
                    if (z) {
                        ((GameCenterSecondSmallPicListContract.View) this.mRootView).showEmptyView();
                        return;
                    }
                    return;
                }
            }
        }
    }

    private final void otherListRefresh(GameLikeRefreshBean gameLikeRefreshBean, List<? extends Gamep> list) {
        if (!(list == null || list.isEmpty())) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((Gamep) list.get(i)).getId() == gameLikeRefreshBean.getGameId()) {
                    Gamep gamep = (Gamep) list.get(i);
                    Gamep gamep2 = gameLikeRefreshBean.getGamep();
                    gamep.setLikeFlag(gamep2 != null ? gamep2.getLikeFlag() : null);
                    GameCenterSmallPicAdapter gameCenterSmallPicAdapter = this.gameCenterSmallPicAdapter;
                    if (gameCenterSmallPicAdapter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
                    }
                    gameCenterSmallPicAdapter.notifyItemChanged(i);
                    return;
                }
            }
        }
    }

    private final boolean isFavoriteBookMark() {
        return this.gameTypeId == -3;
    }

    public final boolean isRequestGameList() {
        return isFavoriteBookMark() && !this.isFirstRequest;
    }
}
