package com.seven.movie.game.mvp.presenter;

import android.content.Intent;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.GameComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameSearchq;
import com.seven.movie.commonservice.game.service.GameBizService;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.game.R;
import com.seven.movie.game.mvp.adapter.GameCenterBigPicAdapter;
import com.seven.movie.game.mvp.adapter.GameCenterSmallPicAdapter;
import com.seven.movie.game.mvp.contract.SearchGameContract$Model;
import com.seven.movie.game.mvp.contract.SearchGameContract$View;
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

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u000e\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014J\u0006\u0010!\u001a\u00020\u001bJ\u0012\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u001bH\u0002J\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010'\u001a\u00020\u0014H\u0014J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\nJ\u0010\u0010*\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000eH\u0014J\u0018\u0010+\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/seven/movie/game/mvp/presenter/SearchGamePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/game/mvp/contract/SearchGameContract$Model;", "Lcom/seven/movie/game/mvp/contract/SearchGameContract$View;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/SearchGameContract$Model;Lcom/seven/movie/game/mvp/contract/SearchGameContract$View;)V", "bookMarkId", "", "gameBizService", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "gameCenterAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "gamep", "groupId", "isLoginGame", "", "searchText", "", "type", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "changeLike", "", "ivLike", "Landroid/widget/ImageView;", "like", "exePageRequest", "Lio/reactivex/Observable;", "exitRecord", "init", "dataIntent", "Landroid/content/Intent;", "initOnClick", "isBigIcon", "loadPageBefore", "onClickLoginGame", "position", "providerAdapter", "requestLike", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SearchGamePresenter extends HLWBasePagePresenter<SearchGameContract$Model, SearchGameContract$View, List<? extends Gamep>> {
    private int bookMarkId;
    private GameBizService gameBizService;
    private BaseQuickAdapter<?, ?> gameCenterAdapter;
    private GameModelService gameModelService;
    private Gamep gamep;
    private int groupId;
    private boolean isLoginGame;
    private String searchText;
    private int type = 5;
    private WalletModelService walletModelService;

    protected boolean loadPageBefore() {
        return true;
    }

    public static final /* synthetic */ BaseQuickAdapter access$getGameCenterAdapter$p(SearchGamePresenter searchGamePresenter) {
        searchGamePresenter = searchGamePresenter.gameCenterAdapter;
        if (searchGamePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        return searchGamePresenter;
    }

    @Inject
    public SearchGamePresenter(@NotNull SearchGameContract$Model searchGameContract$Model, @NotNull SearchGameContract$View searchGameContract$View) {
        Intrinsics.checkNotNullParameter(searchGameContract$Model, "model");
        Intrinsics.checkNotNullParameter(searchGameContract$View, "rootView");
        super(searchGameContract$Model, searchGameContract$View);
        searchGameContract$Model = ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(searchGameContract$Model, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.walletModelService = (WalletModelService) searchGameContract$Model;
        searchGameContract$Model = ARouterUtils.convertServiceForUri(GameComponent.GAME_CENTER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(searchGameContract$Model, "ARouterUtils.convertServ…AME_CENTER_MODEL_SERVICE)");
        this.gameModelService = (GameModelService) searchGameContract$Model;
        searchGameContract$Model = ARouterUtils.convertServiceForUri(GameComponent.GAME_CENTER_BIZ_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(searchGameContract$Model, "ARouterUtils.convertServ…CENTER_BIZ_MODEL_SERVICE)");
        this.gameBizService = (GameBizService) searchGameContract$Model;
        this.searchText = "";
    }

    public void init(@Nullable Intent intent) {
        int i = 5;
        if (intent != null) {
            i = intent.getIntExtra("type", 5);
        }
        this.type = i;
        i = 0;
        this.bookMarkId = intent != null ? intent.getIntExtra(ApiConstant.GAME_BOOK_MARK_ID, 0) : 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.GAME_GROUP_TYPE_ID, 0);
        }
        this.groupId = i;
        super.init(intent);
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        BaseQuickAdapter gameCenterBigPicAdapter;
        if (this.type == 5) {
            gameCenterBigPicAdapter = new GameCenterBigPicAdapter();
        } else {
            gameCenterBigPicAdapter = new GameCenterSmallPicAdapter();
        }
        this.gameCenterAdapter = gameCenterBigPicAdapter;
        initOnClick();
        BaseQuickAdapter<?, ?> baseQuickAdapter = this.gameCenterAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        return baseQuickAdapter;
    }

    private final void initOnClick() {
        BaseQuickAdapter baseQuickAdapter = this.gameCenterAdapter;
        String str = "gameCenterAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.setOnItemClickListener(new SearchGamePresenter$initOnClick$1(this));
        baseQuickAdapter = this.gameCenterAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        if (baseQuickAdapter instanceof GameCenterSmallPicAdapter) {
            baseQuickAdapter = this.gameCenterAdapter;
            if (baseQuickAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            baseQuickAdapter.setOnItemChildClickListener(new SearchGamePresenter$initOnClick$2(this));
        }
    }

    public final void onClickLoginGame(int i) {
        BaseQuickAdapter baseQuickAdapter = this.gameCenterAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterAdapter");
        }
        i = baseQuickAdapter.getData().get(i);
        if (i != 0) {
            this.gamep = (Gamep) i;
            i = this.gameBizService;
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<GameLoginp>()");
            NetModelCallback searchGamePresenter$onClickLoginGame$1 = new SearchGamePresenter$onClickLoginGame$1(this);
            Gamep gamep = this.gamep;
            if (gamep == null) {
                gamep = new Gamep();
            }
            i.gameLogin(composeNoLoading, searchGamePresenter$onClickLoginGame$1, gamep);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        GameSearchq gameSearchq = new GameSearchq();
        gameSearchq.setGroupId(this.groupId);
        gameSearchq.setId(this.bookMarkId);
        gameSearchq.setKeyword(this.searchText);
        gameSearchq.setmType(this.type);
        this.mPageEngine.setParam(gameSearchq);
        GameModelService gameModelService = this.gameModelService;
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return gameModelService.queryHomePageDetailForGameName(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.game.bean.GameSearchq>");
    }

    private final void requestLike(Gamep gamep, ImageView imageView) {
        GameModelService gameModelService = this.gameModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        gameModelService.likeGame(composeNoLoading, new SearchGamePresenter$requestLike$1(this, imageView, gamep), gamep.getId());
    }

    private final void changeLike(ImageView imageView, boolean z, Gamep gamep) {
        ((SearchGameContract$View) this.mRootView).showMessage(z ? "收藏成功" : "取消收藏成功");
        imageView.setImageResource(z ? R.mipmap.home_game_like_sel : R.mipmap.home_game_like_nor);
        gamep.setLikeFlag(Boolean.valueOf(z));
        imageView = new GameLikeRefreshBean();
        imageView.setGameId(gamep.getId());
        imageView.setGamep(gamep);
        imageView.setGameTypeId(this.groupId);
        imageView.setSearch(true);
        EventBus.getDefault().post(imageView, EventBusHub.REFRESH_GAME_LIKE);
    }

    public final void searchText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "searchText");
        if ((str.length() == 0 ? 1 : null) != null) {
            ((SearchGameContract$View) this.mRootView).showMessage("搜索不能为空");
            return;
        }
        this.searchText = str;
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
        NetModelCallback searchGamePresenter$exitRecord$1 = new SearchGamePresenter$exitRecord$1(this);
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, searchGamePresenter$exitRecord$1, valueOf.intValue());
    }
}
