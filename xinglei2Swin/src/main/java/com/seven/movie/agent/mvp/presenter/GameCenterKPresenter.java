package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.SmoothScroller;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.agent.mvp.contract.GameCenterKContract$Model;
import com.seven.movie.agent.mvp.contract.GameCenterKContract$View;
import com.seven.movie.agent.mvp.model.data.GameCenterNewHelper;
import com.seven.movie.agent.mvp.model.data.TopSmoothScroller;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010#\u001a\u00020$2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\nJ\u0006\u0010'\u001a\u00020$J\u0012\u0010(\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u000e\u0010+\u001a\u00020$2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010,\u001a\u00020$J\u0006\u0010-\u001a\u00020$J\u0006\u0010.\u001a\u00020$J\u0010\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020\u0019H\u0007J\u001c\u00101\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\n2\u0006\u00102\u001a\u00020\u0019J\u0016\u00103\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00102\u001a\u00020\u0019J\u0016\u00106\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00102\u001a\u00020\u0019J\u0018\u00107\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00102\u001a\u00020\u0019H\u0002J \u00108\u001a\u00020$2\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u0001052\u0006\u00102\u001a\u00020\u0019R\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X.¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u000e\u0010!\u001a\u00020\"X.¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/seven/movie/agent/mvp/presenter/GameCenterKPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$Model;", "Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$View;", "model", "rootView", "(Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$Model;Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$View;)V", "gameCenterNewHelper", "Lcom/seven/movie/agent/mvp/model/data/GameCenterNewHelper;", "gameGifts", "", "Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "isJumpGame", "", "()Z", "setJumpGame", "(Z)V", "mADService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "mShouldScroll", "getMShouldScroll", "setMShouldScroll", "mToPosition", "", "getMToPosition", "()I", "setMToPosition", "(I)V", "userInfoRefresh", "getUserInfoRefresh", "setUserInfoRefresh", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "clearSelectData", "", "data", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "exitRecord", "init", "dataBundle", "Landroid/os/Bundle;", "loginGame", "queryGameList", "queryHomeGameGiftList", "refreshHistoryRecord", "refreshInfo", "status", "setSelectPositionData", "position", "smoothMoveToPosition", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "smoothScrollTo1Position", "smoothScrollToPosition", "titleScrollCenter", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerView", "module_agent_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class GameCenterKPresenter extends HLWBasePresenter<GameCenterKContract$Model, GameCenterKContract$View> {
    private GameCenterNewHelper gameCenterNewHelper;
    private List<GameGiftp> gameGifts;
    private Gamep gamep;
    private boolean isJumpGame;
    private ADBizService mADService;
    private boolean mShouldScroll;
    private int mToPosition;
    private boolean userInfoRefresh;
    private WalletModelService walletModelService;

    public static final /* synthetic */ GameCenterNewHelper access$getGameCenterNewHelper$p(GameCenterKPresenter gameCenterKPresenter) {
        gameCenterKPresenter = gameCenterKPresenter.gameCenterNewHelper;
        if (gameCenterKPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterNewHelper");
        }
        return gameCenterKPresenter;
    }

    @Inject
    public GameCenterKPresenter(@NotNull GameCenterKContract$Model gameCenterKContract$Model, @NotNull GameCenterKContract$View gameCenterKContract$View) {
        Intrinsics.checkNotNullParameter(gameCenterKContract$Model, "model");
        Intrinsics.checkNotNullParameter(gameCenterKContract$View, "rootView");
        super(gameCenterKContract$Model, gameCenterKContract$View);
    }

    public final boolean isJumpGame() {
        return this.isJumpGame;
    }

    public final void setJumpGame(boolean z) {
        this.isJumpGame = z;
    }

    public final boolean getUserInfoRefresh() {
        return this.userInfoRefresh;
    }

    public final void setUserInfoRefresh(boolean z) {
        this.userInfoRefresh = z;
    }

    public final boolean getMShouldScroll() {
        return this.mShouldScroll;
    }

    public final void setMShouldScroll(boolean z) {
        this.mShouldScroll = z;
    }

    public final int getMToPosition() {
        return this.mToPosition;
    }

    public final void setMToPosition(int i) {
        this.mToPosition = i;
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        bundle = ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.walletModelService = (WalletModelService) bundle;
        bundle = ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…mponent.FETCH_AD_SERVICE)");
        this.mADService = (ADBizService) bundle;
        bundle = this.walletModelService;
        if (bundle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        bundle.initModelService(this.mRepositoryManager);
        this.gameCenterNewHelper = new GameCenterNewHelper();
    }

    public final void queryHomeGameGiftList() {
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.queryHomeGameGiftList(composeNoLoading(), new GameCenterKPresenter$queryHomeGameGiftList$1(this));
    }

    public final void queryGameList() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        sessionManager.isSystemStartup();
        if (((GameCenterKContract$View) this.mRootView).getItemNum() == 0) {
            ((GameCenterKContract$View) this.mRootView).showLoadingView();
        }
        Integer[] numArr = new Integer[]{Integer.valueOf(1)};
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.queryGameListNew(composeNoLoading(), new GameCenterKPresenter$queryGameList$1(this), numArr);
    }

    public final void loginGame(@NotNull Gamep gamep) {
        Intrinsics.checkNotNullParameter(gamep, "gamep");
        this.gamep = gamep;
        ((GameCenterKContract$View) this.mRootView).showDialog();
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.login(composeNoLoading(), new GameCenterKPresenter$loginGame$1(this, gamep), gamep.getId(), gamep.getPlatformId());
    }

    public final void exitRecord() {
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        ObservableTransformer composeNoLoading = composeNoLoading();
        NetModelCallback gameCenterKPresenter$exitRecord$1 = new GameCenterKPresenter$exitRecord$1();
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, gameCenterKPresenter$exitRecord$1, valueOf.intValue());
    }

    public final void clearSelectData(@Nullable List<GameCenterListp> list) {
        IntProgression indices = list != null ? CollectionsKt.getIndices(list) : null;
        Intrinsics.checkNotNull(indices);
        int first = indices.getFirst();
        int last = indices.getLast();
        if (first <= last) {
            while (true) {
                if (list != null) {
                    GameCenterListp gameCenterListp = (GameCenterListp) list.get(first);
                    if (gameCenterListp != null) {
                        gameCenterListp.setSelect(false);
                    }
                }
                if (first != last) {
                    first++;
                } else {
                    return;
                }
            }
        }
    }

    public final void setSelectPositionData(@NotNull List<GameCenterListp> list, int i) {
        Intrinsics.checkNotNullParameter(list, "data");
        if (i < list.size() && i != -1) {
            ((GameCenterListp) list.get(i)).setSelect(1);
        }
    }

    public final void smoothMoveToPosition(@NotNull RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "mRecyclerView");
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            smoothScrollToPosition(recyclerView, i);
        } else if (i <= childLayoutPosition2) {
            smoothScrollToPosition(recyclerView, i);
        } else {
            smoothScrollToPosition(recyclerView, i);
            this.mToPosition = i;
            this.mShouldScroll = true;
        }
    }

    private final void smoothScrollToPosition(RecyclerView recyclerView, int i) {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        SmoothScroller topSmoothScroller = new TopSmoothScroller(((GameCenterKContract$View) iView).getHActivity());
        topSmoothScroller.setTargetPosition(i);
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView != null) {
            recyclerView.startSmoothScroll(topSmoothScroller);
        }
    }

    public final void smoothScrollTo1Position(@NotNull RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "mRecyclerView");
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView != null) {
            ((LinearLayoutManager) recyclerView).scrollToPositionWithOffset(i, 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
    }

    public final void refreshHistoryRecord() {
        Object obj;
        String str;
        GameCenterNewHelper gameCenterNewHelper = this.gameCenterNewHelper;
        if (gameCenterNewHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterNewHelper");
        }
        GameCenterListp historyGame = gameCenterNewHelper.getHistoryGame();
        List titleData = ((GameCenterKContract$View) this.mRootView).getTitleData();
        if (titleData != null) {
            if (!titleData.isEmpty()) {
                obj = null;
                if (obj == null) {
                    str = "历史记录";
                    if (StringsKt.equals$default(((GameCenterListp) titleData.get(0)).getBookmarkName(), str, false, 2, null)) {
                        ((GameCenterKContract$View) this.mRootView).setGameHistoryListData(historyGame);
                        return;
                    } else if (titleData.size() > 1 && StringsKt.equals$default(((GameCenterListp) titleData.get(1)).getBookmarkName(), str, false, 2, null)) {
                        ((GameCenterKContract$View) this.mRootView).setGameHistoryListData(historyGame);
                        return;
                    }
                }
                ((GameCenterKContract$View) this.mRootView).addTitleData(historyGame);
                ((GameCenterKContract$View) this.mRootView).addGameHistoryListData(historyGame);
            }
        }
        obj = 1;
        if (obj == null) {
            str = "历史记录";
            if (StringsKt.equals$default(((GameCenterListp) titleData.get(0)).getBookmarkName(), str, false, 2, null)) {
                ((GameCenterKContract$View) this.mRootView).setGameHistoryListData(historyGame);
                return;
            } else {
                ((GameCenterKContract$View) this.mRootView).setGameHistoryListData(historyGame);
                return;
            }
        }
        ((GameCenterKContract$View) this.mRootView).addTitleData(historyGame);
        ((GameCenterKContract$View) this.mRootView).addGameHistoryListData(historyGame);
    }

    @Subscriber(tag = "refresh_userInfo")
    public final void refreshInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            ((GameCenterKContract$View) this.mRootView).setPosition(0);
            this.userInfoRefresh = true;
        }
    }

    public final void titleScrollCenter(@NotNull LinearLayoutManager linearLayoutManager, @Nullable RecyclerView recyclerView, int i) {
        Integer valueOf;
        Intrinsics.checkNotNullParameter(linearLayoutManager, "layoutManager");
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        linearLayoutManager = linearLayoutManager.findLastVisibleItemPosition();
        Integer num = null;
        if (recyclerView != null) {
            View childAt = recyclerView.getChildAt(i - findFirstVisibleItemPosition);
            if (childAt != null) {
                valueOf = Integer.valueOf(childAt.getBottom());
                if (recyclerView != null) {
                    linearLayoutManager = recyclerView.getChildAt(linearLayoutManager - i);
                    if (linearLayoutManager != null) {
                        num = Integer.valueOf(linearLayoutManager.getBottom());
                    }
                }
                if (valueOf != null && num != null) {
                    recyclerView.smoothScrollBy(null, (valueOf.intValue() - num.intValue()) / 2);
                    return;
                }
            }
        }
        valueOf = null;
        if (recyclerView != null) {
            linearLayoutManager = recyclerView.getChildAt(linearLayoutManager - i);
            if (linearLayoutManager != null) {
                num = Integer.valueOf(linearLayoutManager.getBottom());
            }
        }
        if (valueOf != null) {
        }
    }
}
