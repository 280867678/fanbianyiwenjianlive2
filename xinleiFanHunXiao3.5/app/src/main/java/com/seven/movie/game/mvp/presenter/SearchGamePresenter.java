package com.seven.movie.game.mvp.presenter;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameLikep;
import com.seven.movie.commonservice.game.bean.GameSearchq;
import com.seven.movie.commonservice.game.service.GameBizService;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.game.C4510R;
import com.seven.movie.game.mvp.adapter.GameCenterBigPicAdapter;
import com.seven.movie.game.mvp.adapter.GameCenterSmallPicAdapter;
import com.seven.movie.game.mvp.contract.SearchGameContract;
import com.seven.movie.game.mvp.model.GameLikeRefreshBean;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u000e\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014J\u0006\u0010!\u001a\u00020\u001bJ\u0012\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u001bH\u0002J\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010'\u001a\u00020\u0014H\u0014J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\nJ\u0010\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000eH\u0014J\u0018\u0010+\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m104d2 = {"Lcom/seven/movie/game/mvp/presenter/SearchGamePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/game/mvp/contract/SearchGameContract$Model;", "Lcom/seven/movie/game/mvp/contract/SearchGameContract$View;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/SearchGameContract$Model;Lcom/seven/movie/game/mvp/contract/SearchGameContract$View;)V", "bookMarkId", "", "gameBizService", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "gameCenterAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "gamep", "groupId", "isLoginGame", "", "searchText", "", "type", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "changeLike", "", "ivLike", "Landroid/widget/ImageView;", "like", "exePageRequest", "Lio/reactivex/Observable;", "exitRecord", "init", "dataIntent", "Landroid/content/Intent;", "initOnClick", "isBigIcon", "loadPageBefore", "onClickLoginGame", "position", "providerAdapter", "requestLike", "module_game_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes12.dex */
public final class SearchGamePresenter extends HLWBasePagePresenter<SearchGameContract.Model, SearchGameContract.View, List<? extends Gamep>> {
    private int bookMarkId;
    private GameBizService gameBizService;
    private BaseQuickAdapter<?, ?> gameCenterAdapter;
    private GameModelService gameModelService;
    private Gamep gamep;
    private int groupId;
    private boolean isLoginGame;
    private WalletModelService walletModelService;
    private int type = 5;
    private String searchText = "";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    public static final /* synthetic */ BaseQuickAdapter access$getGameCenterAdapter$p(SearchGamePresenter searchGamePresenter) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = searchGamePresenter.gameCenterAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        return baseQuickAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchGamePresenter(@NotNull SearchGameContract.Model model, @NotNull SearchGameContract.View rootView) {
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
    public void init(@Nullable Intent intent) {
        int i = 5;
        if (intent != null) {
            i = intent.getIntExtra("type", 5);
        }
        this.type = i;
        int i2 = 0;
        this.bookMarkId = intent != null ? intent.getIntExtra(ApiConstant.GAME_BOOK_MARK_ID, 0) : 0;
        if (intent != null) {
            i2 = intent.getIntExtra(ApiConstant.GAME_GROUP_TYPE_ID, 0);
        }
        this.groupId = i2;
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        BaseQuickAdapter<?, ?> baseQuickAdapter;
        if (this.type == 5) {
            baseQuickAdapter = new GameCenterBigPicAdapter();
        } else {
            baseQuickAdapter = new GameCenterSmallPicAdapter();
        }
        this.gameCenterAdapter = baseQuickAdapter;
        initOnClick();
        BaseQuickAdapter<?, ?> baseQuickAdapter2 = this.gameCenterAdapter;
        if (baseQuickAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        return baseQuickAdapter2;
    }

    private final void initOnClick() {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.gameCenterAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.game.mvp.presenter.SearchGamePresenter$initOnClick$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter2, View view, int i) {
                SearchGamePresenter.this.onClickLoginGame(i);
            }
        });
        BaseQuickAdapter<?, ?> baseQuickAdapter2 = this.gameCenterAdapter;
        if (baseQuickAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        if (baseQuickAdapter2 instanceof GameCenterSmallPicAdapter) {
            BaseQuickAdapter<?, ?> baseQuickAdapter3 = this.gameCenterAdapter;
            if (baseQuickAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
            }
            baseQuickAdapter3.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.game.mvp.presenter.SearchGamePresenter$initOnClick$2
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter4, View view, int i) {
                    Object obj = SearchGamePresenter.access$getGameCenterAdapter$p(SearchGamePresenter.this).getData().get(i);
                    if (obj != null) {
                        Gamep gamep = (Gamep) obj;
                        View viewByPosition = baseQuickAdapter4.getViewByPosition(i, C4510R.C4515id.iv_like);
                        if (viewByPosition != null) {
                            ImageView imageView = (ImageView) viewByPosition;
                            Intrinsics.checkNotNullExpressionValue(view, "view");
                            int id = view.getId();
                            if (id == C4510R.C4515id.iv_like) {
                                SearchGamePresenter.this.requestLike(gamep, imageView);
                            } else if (id == C4510R.C4515id.fl_layout) {
                                SearchGamePresenter.this.onClickLoginGame(i);
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
                    }
                }
            });
        }
    }

    public final void onClickLoginGame(int i) {
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.gameCenterAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        Object obj = baseQuickAdapter.getData().get(i);
        if (obj != null) {
            this.gamep = (Gamep) obj;
            GameBizService gameBizService = this.gameBizService;
            ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<GameLoginp>()");
            NetModelCallback<GameLoginp> searchGamePresenter$onClickLoginGame$1 = new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.game.mvp.presenter.SearchGamePresenter$onClickLoginGame$1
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
                    SearchGamePresenter.this.isLoginGame = true;
                }
            };
            Gamep gamep = this.gamep;
            if (gamep == null) {
                gamep = new Gamep();
            }
            gameBizService.gameLogin(composeNoLoading, searchGamePresenter$onClickLoginGame$1, gamep);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        GameSearchq gameSearchq = new GameSearchq();
        gameSearchq.setGroupId(this.groupId);
        gameSearchq.setId(this.bookMarkId);
        gameSearchq.setKeyword(this.searchText);
        gameSearchq.setmType(this.type);
        this.mPageEngine.setParam(gameSearchq);
        GameModelService gameModelService = this.gameModelService;
        BasePageReq<GameSearchq> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return gameModelService.queryHomePageDetailForGameName(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.game.bean.GameSearchq>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestLike(final Gamep gamep, final ImageView imageView) {
        GameModelService gameModelService = this.gameModelService;
        ObservableTransformer<T, T> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        gameModelService.likeGame(composeNoLoading, new NetModelCallback<GameLikep>() { // from class: com.seven.movie.game.mvp.presenter.SearchGamePresenter$requestLike$1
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
                SearchGamePresenter.this.changeLike(imageView, gameLikep != null ? gameLikep.getLikeFlag() : false, gamep);
            }
        }, gamep.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeLike(ImageView imageView, boolean z, Gamep gamep) {
        ((SearchGameContract.View) this.mRootView).showMessage(z ? "收藏成功" : "取消收藏成功");
        imageView.setImageResource(z ? C4510R.mipmap.home_game_like_sel : C4510R.mipmap.home_game_like_nor);
        gamep.setLikeFlag(Boolean.valueOf(z));
        GameLikeRefreshBean gameLikeRefreshBean = new GameLikeRefreshBean();
        gameLikeRefreshBean.setGameId(gamep.getId());
        gameLikeRefreshBean.setGamep(gamep);
        gameLikeRefreshBean.setGameTypeId(this.groupId);
        gameLikeRefreshBean.setSearch(true);
        EventBus.getDefault().post(gameLikeRefreshBean, EventBusHub.REFRESH_GAME_LIKE);
    }

    public final void searchText(@NotNull String searchText) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        if (searchText.length() == 0) {
            ((SearchGameContract.View) this.mRootView).showMessage("搜索不能为空");
            return;
        }
        this.searchText = searchText;
        loadFirstData();
    }

    public final boolean isBigIcon() {
        return this.type == 5;
    }

    public final boolean isLoginGame() {
        return this.isLoginGame;
    }

    public final void exitRecord() {
        WalletModelService walletModelService = this.walletModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        NetModelCallback<Object> searchGamePresenter$exitRecord$1 = new NetModelCallback<Object>() { // from class: com.seven.movie.game.mvp.presenter.SearchGamePresenter$exitRecord$1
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
                SearchGamePresenter.this.isLoginGame = false;
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                SearchGamePresenter.this.isLoginGame = false;
            }
        };
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, searchGamePresenter$exitRecord$1, valueOf.intValue());
    }
}
