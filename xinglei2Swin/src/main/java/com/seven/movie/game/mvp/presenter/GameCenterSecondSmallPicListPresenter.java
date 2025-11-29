package com.seven.movie.game.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.GameComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameBookMarkq;
import com.seven.movie.commonservice.game.service.GameBizService;
import com.seven.movie.commonservice.game.service.GameModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.game.R;
import com.seven.movie.game.mvp.adapter.GameCenterSmallPicAdapter;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract$Model;
import com.seven.movie.game.mvp.contract.GameCenterSecondSmallPicListContract$View;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014J\u0006\u0010\u001f\u001a\u00020\u0019J,\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010$j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`%H\u0002J\u0012\u0010&\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\u0014H\u0002J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010*\u001a\u00020\u0014J\b\u0010+\u001a\u00020\u0019H\u0014J,\u0010,\u001a\u00020\u00192\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0010H\u0002J \u00104\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002J\u0010\u00105\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030.H\u0014J\u0010\u00106\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0007J\u0018\u00107\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/seven/movie/game/mvp/presenter/GameCenterSecondSmallPicListPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$Model;", "Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$View;", "", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "model", "rootView", "(Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$Model;Lcom/seven/movie/game/mvp/contract/GameCenterSecondSmallPicListContract$View;)V", "gameBizService", "Lcom/seven/movie/commonservice/game/service/GameBizService;", "gameCenterSmallPicAdapter", "Lcom/seven/movie/game/mvp/adapter/GameCenterSmallPicAdapter;", "gameModelService", "Lcom/seven/movie/commonservice/game/service/GameModelService;", "gameTypeId", "", "gamep", "id", "isFirstRequest", "", "isLoginGame", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "changeLike", "", "ivLike", "Landroid/widget/ImageView;", "like", "exePageRequest", "Lio/reactivex/Observable;", "exitRecord", "favoriteRefresh", "gameLikeRefreshBean", "Lcom/seven/movie/game/mvp/model/GameLikeRefreshBean;", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "init", "dataBundle", "Landroid/os/Bundle;", "isFavoriteBookMark", "isRequestGameList", "loadPageEnd", "onClickView", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "otherListRefresh", "providerAdapter", "refreshGameLike", "requestLike", "module_game_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class GameCenterSecondSmallPicListPresenter extends HLWBasePagePresenter<GameCenterSecondSmallPicListContract$Model, GameCenterSecondSmallPicListContract$View, List<? extends Gamep>> {
    private GameBizService gameBizService;
    private GameCenterSmallPicAdapter gameCenterSmallPicAdapter;
    private GameModelService gameModelService;
    private int gameTypeId;
    private Gamep gamep;
    private int id;
    private boolean isFirstRequest = true;
    private boolean isLoginGame;
    private WalletModelService walletModelService;

    @Inject
    public GameCenterSecondSmallPicListPresenter(@NotNull GameCenterSecondSmallPicListContract$Model gameCenterSecondSmallPicListContract$Model, @NotNull GameCenterSecondSmallPicListContract$View gameCenterSecondSmallPicListContract$View) {
        Intrinsics.checkNotNullParameter(gameCenterSecondSmallPicListContract$Model, "model");
        Intrinsics.checkNotNullParameter(gameCenterSecondSmallPicListContract$View, "rootView");
        super(gameCenterSecondSmallPicListContract$Model, gameCenterSecondSmallPicListContract$View);
        gameCenterSecondSmallPicListContract$Model = ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(gameCenterSecondSmallPicListContract$Model, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.walletModelService = (WalletModelService) gameCenterSecondSmallPicListContract$Model;
        gameCenterSecondSmallPicListContract$Model = ARouterUtils.convertServiceForUri(GameComponent.GAME_CENTER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(gameCenterSecondSmallPicListContract$Model, "ARouterUtils.convertServ…AME_CENTER_MODEL_SERVICE)");
        this.gameModelService = (GameModelService) gameCenterSecondSmallPicListContract$Model;
        gameCenterSecondSmallPicListContract$Model = ARouterUtils.convertServiceForUri(GameComponent.GAME_CENTER_BIZ_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(gameCenterSecondSmallPicListContract$Model, "ARouterUtils.convertServ…CENTER_BIZ_MODEL_SERVICE)");
        this.gameBizService = (GameBizService) gameCenterSecondSmallPicListContract$Model;
    }

    public void init(@Nullable Bundle bundle) {
        this.mPageEngine.newBuilder().setPageSize(24).builder();
        int i = 0;
        this.id = bundle != null ? bundle.getInt(ApiConstant.GAME_BOOK_MARK_ID) : 0;
        if (bundle != null) {
            i = bundle.getInt(ApiConstant.GAME_GROUP_TYPE_ID);
        }
        this.gameTypeId = i;
        super.init(bundle);
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.gameCenterSmallPicAdapter = new GameCenterSmallPicAdapter();
        BaseQuickAdapter baseQuickAdapter = this.gameCenterSmallPicAdapter;
        String str = "gameCenterSmallPicAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.setOnItemChildClickListener(new GameCenterSecondSmallPicListPresenter$providerAdapter$1(this));
        baseQuickAdapter = this.gameCenterSmallPicAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        return baseQuickAdapter;
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        GameBookMarkq gameBookMarkq = new GameBookMarkq();
        gameBookMarkq.setGroupId(this.gameTypeId);
        gameBookMarkq.setId(this.id);
        this.mPageEngine.setParam(gameBookMarkq);
        GameModelService gameModelService = this.gameModelService;
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return gameModelService.queryHomePageDetailForSmallIcon(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.game.bean.GameBookMarkq>");
    }

    private final void onClickView(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Object obj = baseQuickAdapter.getData().get(i);
        if (obj != null) {
            this.gamep = (Gamep) obj;
            baseQuickAdapter = baseQuickAdapter.getViewByPosition(i, R.id.iv_like);
            if (baseQuickAdapter != null) {
                ImageView imageView = (ImageView) baseQuickAdapter;
                view = view.getId();
                if (view == R.id.iv_like) {
                    view = this.gamep;
                    Intrinsics.checkNotNull(view);
                    requestLike(view, imageView);
                    return;
                } else if (view == R.id.fl_layout) {
                    baseQuickAdapter = this.gameBizService;
                    view = composeNoLoading();
                    Intrinsics.checkNotNullExpressionValue(view, "composeNoLoading<GameLoginp>()");
                    i = new GameCenterSecondSmallPicListPresenter$onClickView$1(this);
                    Gamep gamep = this.gamep;
                    if (gamep == null) {
                        gamep = new Gamep();
                    }
                    baseQuickAdapter.gameLogin(view, i, gamep);
                    return;
                } else {
                    return;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.wallet.bean.Gamep");
    }

    private final void requestLike(Gamep gamep, ImageView imageView) {
        GameModelService gameModelService = this.gameModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        gameModelService.likeGame(composeNoLoading, new GameCenterSecondSmallPicListPresenter$requestLike$1(this, imageView, gamep), gamep.getId());
    }

    private final void changeLike(ImageView imageView, boolean z, Gamep gamep) {
        ((GameCenterSecondSmallPicListContract$View) this.mRootView).showMessage(z ? "收藏成功" : "取消收藏成功");
        imageView.setImageResource(z ? R.mipmap.home_game_like_sel : R.mipmap.home_game_like_nor);
        gamep.setLikeFlag(Boolean.valueOf(z));
        imageView = new GameLikeRefreshBean();
        imageView.setGameId(gamep.getId());
        imageView.setGamep(gamep);
        imageView.setGameTypeId(this.gameTypeId);
        EventBus.getDefault().post(imageView, EventBusHub.REFRESH_GAME_LIKE);
    }

    public final boolean isLoginGame() {
        return this.isLoginGame;
    }

    public final void exitRecord() {
        WalletModelService walletModelService = this.walletModelService;
        ObservableTransformer composeNoLoading = composeNoLoading();
        NetModelCallback gameCenterSecondSmallPicListPresenter$exitRecord$1 = new GameCenterSecondSmallPicListPresenter$exitRecord$1(this);
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, gameCenterSecondSmallPicListPresenter$exitRecord$1, valueOf.intValue());
    }

    protected void loadPageEnd() {
        this.isFirstRequest = false;
    }

    @Subscriber(tag = "refresh_game_like")
    public final void refreshGameLike(@NotNull GameLikeRefreshBean gameLikeRefreshBean) {
        Intrinsics.checkNotNullParameter(gameLikeRefreshBean, "gameLikeRefreshBean");
        BaseQuickAdapter baseQuickAdapter = this.gameCenterSmallPicAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
        }
        List data = baseQuickAdapter.getData();
        Intrinsics.checkNotNullExpressionValue(data, "gameCenterSmallPicAdapter.data");
        if (gameLikeRefreshBean.getGameTypeId() != this.gameTypeId || isFavoriteBookMark() || gameLikeRefreshBean.isSearch()) {
            if (!isFavoriteBookMark()) {
                otherListRefresh(gameLikeRefreshBean, data);
            } else if (data != null) {
                favoriteRefresh(gameLikeRefreshBean, (ArrayList) data);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commonservice.wallet.bean.Gamep> /* = java.util.ArrayList<com.seven.movie.commonservice.wallet.bean.Gamep> */");
            }
        }
    }

    private final void favoriteRefresh(GameLikeRefreshBean gameLikeRefreshBean, ArrayList<Gamep> arrayList) {
        Gamep gamep = gameLikeRefreshBean.getGamep();
        Integer num = null;
        String str = "gameCenterSmallPicAdapter";
        if (Intrinsics.areEqual(gamep != null ? gamep.getLikeFlag() : null, Boolean.valueOf(true))) {
            if (arrayList != null) {
                gameLikeRefreshBean = gameLikeRefreshBean.getGamep();
                Intrinsics.checkNotNull(gameLikeRefreshBean);
                arrayList.add(gameLikeRefreshBean);
            }
            if (arrayList != null && arrayList.size() == 1) {
                ((GameCenterSecondSmallPicListContract$View) this.mRootView).hiddenLoading();
            }
            gameLikeRefreshBean = this.gameCenterSmallPicAdapter;
            if (gameLikeRefreshBean == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            if (arrayList != null) {
                num = Integer.valueOf(arrayList.size());
            }
            Intrinsics.checkNotNull(num);
            gameLikeRefreshBean.notifyItemInserted(num.intValue() - 1);
        } else {
            Object obj;
            int size;
            int i;
            Object obj2;
            Object obj3 = null;
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    obj = null;
                    if (obj == null) {
                        size = arrayList.size();
                        for (i = 0; i < size; i++) {
                            obj2 = arrayList.get(i);
                            Intrinsics.checkNotNullExpressionValue(obj2, "datas[i]");
                            if (((Gamep) obj2).getId() != gameLikeRefreshBean.getGameId()) {
                                arrayList.remove(arrayList.get(i));
                                gameLikeRefreshBean = this.gameCenterSmallPicAdapter;
                                if (gameLikeRefreshBean == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(str);
                                }
                                gameLikeRefreshBean.notifyItemRemoved(i);
                                if (arrayList == null || arrayList.isEmpty() != null) {
                                    obj3 = 1;
                                }
                                if (obj3 != null) {
                                    ((GameCenterSecondSmallPicListContract$View) this.mRootView).showEmptyView();
                                }
                                return;
                            }
                        }
                    }
                }
            }
            obj = 1;
            if (obj == null) {
                size = arrayList.size();
                while (i < size) {
                    obj2 = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj2, "datas[i]");
                    if (((Gamep) obj2).getId() != gameLikeRefreshBean.getGameId()) {
                    } else {
                        arrayList.remove(arrayList.get(i));
                        gameLikeRefreshBean = this.gameCenterSmallPicAdapter;
                        if (gameLikeRefreshBean == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(str);
                        }
                        gameLikeRefreshBean.notifyItemRemoved(i);
                        obj3 = 1;
                        if (obj3 != null) {
                            ((GameCenterSecondSmallPicListContract$View) this.mRootView).showEmptyView();
                        }
                        return;
                    }
                }
            }
        }
    }

    private final void otherListRefresh(GameLikeRefreshBean gameLikeRefreshBean, List<? extends Gamep> list) {
        Object obj;
        int size;
        int i;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj == null) {
                    size = list.size();
                    for (i = 0; i < size; i++) {
                        if (((Gamep) list.get(i)).getId() != gameLikeRefreshBean.getGameId()) {
                            Gamep gamep = (Gamep) list.get(i);
                            gameLikeRefreshBean = gameLikeRefreshBean.getGamep();
                            gamep.setLikeFlag(gameLikeRefreshBean == null ? gameLikeRefreshBean.getLikeFlag() : null);
                            gameLikeRefreshBean = this.gameCenterSmallPicAdapter;
                            if (gameLikeRefreshBean == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
                            }
                            gameLikeRefreshBean.notifyItemChanged(i);
                            return;
                        }
                    }
                }
            }
        }
        obj = 1;
        if (obj == null) {
            size = list.size();
            while (i < size) {
                if (((Gamep) list.get(i)).getId() != gameLikeRefreshBean.getGameId()) {
                } else {
                    Gamep gamep2 = (Gamep) list.get(i);
                    gameLikeRefreshBean = gameLikeRefreshBean.getGamep();
                    if (gameLikeRefreshBean == null) {
                    }
                    gamep2.setLikeFlag(gameLikeRefreshBean == null ? gameLikeRefreshBean.getLikeFlag() : null);
                    gameLikeRefreshBean = this.gameCenterSmallPicAdapter;
                    if (gameLikeRefreshBean == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gameCenterSmallPicAdapter");
                    }
                    gameLikeRefreshBean.notifyItemChanged(i);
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
