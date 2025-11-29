package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.GameCenterKContract;
import com.seven.movie.agent.mvp.model.data.GameCenterNewHelper;
import com.seven.movie.agent.mvp.model.data.TopSmoothScroller;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.bean.GameGiftp;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterListp;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010#\u001a\u00020$2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\nJ\u0006\u0010'\u001a\u00020$J\u0012\u0010(\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u000e\u0010+\u001a\u00020$2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010,\u001a\u00020$J\u0006\u0010-\u001a\u00020$J\u0006\u0010.\u001a\u00020$J\u0010\u0010/\u001a\u00020$2\u0006\u00100\u001a\u00020\u0019H\u0007J\u001c\u00101\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\n2\u0006\u00102\u001a\u00020\u0019J\u0016\u00103\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00102\u001a\u00020\u0019J\u0016\u00106\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00102\u001a\u00020\u0019J\u0018\u00107\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u00102\u001a\u00020\u0019H\u0002J \u00108\u001a\u00020$2\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u0001052\u0006\u00102\u001a\u00020\u0019R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, m104d2 = {"Lcom/seven/movie/agent/mvp/presenter/GameCenterKPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$Model;", "Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$View;", "model", "rootView", "(Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$Model;Lcom/seven/movie/agent/mvp/contract/GameCenterKContract$View;)V", "gameCenterNewHelper", "Lcom/seven/movie/agent/mvp/model/data/GameCenterNewHelper;", "gameGifts", "", "Lcom/seven/movie/commonservice/game/bean/GameGiftp;", "gamep", "Lcom/seven/movie/commonservice/wallet/bean/Gamep;", "isJumpGame", "", "()Z", "setJumpGame", "(Z)V", "mADService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "mShouldScroll", "getMShouldScroll", "setMShouldScroll", "mToPosition", "", "getMToPosition", "()I", "setMToPosition", "(I)V", "userInfoRefresh", "getUserInfoRefresh", "setUserInfoRefresh", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "clearSelectData", "", "data", "Lcom/seven/movie/commonservice/wallet/bean/GameCenterListp;", "exitRecord", "init", "dataBundle", "Landroid/os/Bundle;", "loginGame", "queryGameList", "queryHomeGameGiftList", "refreshHistoryRecord", "refreshInfo", "status", "setSelectPositionData", "position", "smoothMoveToPosition", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "smoothScrollTo1Position", "smoothScrollToPosition", "titleScrollCenter", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerView", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes.dex */
public final class GameCenterKPresenter extends HLWBasePresenter<GameCenterKContract.Model, GameCenterKContract.View> {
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
        GameCenterNewHelper gameCenterNewHelper = gameCenterKPresenter.gameCenterNewHelper;
        if (gameCenterNewHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterNewHelper");
        }
        return gameCenterNewHelper;
    }

    public static final /* synthetic */ GameCenterKContract.View access$getMRootView$p(GameCenterKPresenter gameCenterKPresenter) {
        return (GameCenterKContract.View) gameCenterKPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public GameCenterKPresenter(@NotNull GameCenterKContract.Model model, @NotNull GameCenterKContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.walletModelService = (WalletModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…mponent.FETCH_AD_SERVICE)");
        this.mADService = (ADBizService) convertServiceForUri2;
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.initModelService(this.mRepositoryManager);
        this.gameCenterNewHelper = new GameCenterNewHelper();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void queryHomeGameGiftList() {
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.queryHomeGameGiftList(composeNoLoading(), new NetModelCallback<List<? extends GameGiftp>>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterKPresenter$queryHomeGameGiftList$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends GameGiftp> list) {
                onSuccess2((List<GameGiftp>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<GameGiftp> list) {
                GameCenterKPresenter.this.gameGifts = list;
                GameCenterKPresenter.this.queryGameList();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                GameCenterKPresenter.this.queryGameList();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void queryGameList() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        sessionManager.isSystemStartup();
        if (((GameCenterKContract.View) this.mRootView).getItemNum() == 0) {
            ((GameCenterKContract.View) this.mRootView).showLoadingView();
        }
        Integer[] numArr = {1};
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.queryGameListNew(composeNoLoading(), new NetModelCallback<List<? extends List<? extends GameCenterListp>>>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterKPresenter$queryGameList$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends List<? extends GameCenterListp>> list) {
                onSuccess2((List<? extends List<GameCenterListp>>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@NotNull List<? extends List<GameCenterListp>> data) {
                List list;
                List<GameGiftp> list2;
                Intrinsics.checkNotNullParameter(data, "data");
                GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).hiddenLoading();
                if (!(!data.isEmpty()) || data.get(0) == null || !(!((Collection) data.get(0)).isEmpty())) {
                    GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).showEmptyView();
                } else {
                    Object obj = data.get(0);
                    if (obj != null) {
                        ArrayList arrayList = (ArrayList) obj;
                        GameCenterKPresenter.access$getGameCenterNewHelper$p(GameCenterKPresenter.this).setGameMapList(arrayList);
                        GameCenterListp historyGame = GameCenterKPresenter.access$getGameCenterNewHelper$p(GameCenterKPresenter.this).getHistoryGame();
                        if ((historyGame != null ? historyGame.getGames() : null) != null) {
                            List<Gamep> games = historyGame.getGames();
                            Intrinsics.checkNotNull(games);
                            if (!games.isEmpty()) {
                                arrayList.add(0, historyGame);
                            }
                        }
                        list = GameCenterKPresenter.this.gameGifts;
                        if (list != null && (!list.isEmpty())) {
                            GameCenterNewHelper access$getGameCenterNewHelper$p = GameCenterKPresenter.access$getGameCenterNewHelper$p(GameCenterKPresenter.this);
                            list2 = GameCenterKPresenter.this.gameGifts;
                            Intrinsics.checkNotNull(list2);
                            arrayList.add(0, access$getGameCenterNewHelper$p.getGameGift(list2));
                        }
                        List<GameCenterListp> handleGameCenterData = GameCenterKPresenter.access$getGameCenterNewHelper$p(GameCenterKPresenter.this).handleGameCenterData(arrayList);
                        GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).setCenterData(handleGameCenterData);
                        GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).setTitleData(handleGameCenterData);
                        GameCenterKPresenter gameCenterKPresenter = GameCenterKPresenter.this;
                        gameCenterKPresenter.setSelectPositionData(handleGameCenterData, GameCenterKPresenter.access$getMRootView$p(gameCenterKPresenter).getPostiion());
                        if (GameCenterKPresenter.this.getUserInfoRefresh()) {
                            GameCenterKPresenter.this.setUserInfoRefresh(false);
                            GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).smoothMoveToTop();
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commonservice.wallet.bean.GameCenterListp> /* = java.util.ArrayList<com.seven.movie.commonservice.wallet.bean.GameCenterListp> */");
                    }
                }
                if (GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).getItemNum() == 0) {
                    GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).showEmptyView();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).getItemNum() == 0) {
                    GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).hiddenLoading();
                    GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).showErrorView();
                    GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).showMessage(msg);
                }
            }
        }, numArr);
    }

    public final void loginGame(@NotNull final Gamep gamep) {
        Intrinsics.checkNotNullParameter(gamep, "gamep");
        this.gamep = gamep;
        ((GameCenterKContract.View) this.mRootView).showDialog();
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        walletModelService.login(composeNoLoading(), new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterKPresenter$loginGame$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable GameLoginp gameLoginp) {
                GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).hiddenDialog();
                if (!Intrinsics.areEqual(Gamep.HISTORY, StringUtils.emptyString(gamep.getPlatformCode()))) {
                    GameCenterKPresenter.this.refreshHistoryRecord();
                }
                GameCenterKPresenter.this.setJumpGame(true);
                if (gameLoginp == null || gameLoginp.getOpenType() != 2) {
                    StringBuilder sb = new StringBuilder();
                    String str = null;
                    sb.append(gameLoginp != null ? gameLoginp.getAppId() : null);
                    sb.append("?");
                    if (gameLoginp != null) {
                        str = gameLoginp.getParams();
                    }
                    sb.append(str);
                    String sb2 = sb.toString();
                    SessionManager.getDefault().putCommonCache(ApiConstant.GAME_PLATFORMID, gamep.getPlatformId());
                    StartActivityUtils.gameApplets(sb2);
                    return;
                }
                StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                boolean contains$default;
                String emptyString = StringUtils.emptyString(str);
                Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(code)");
                contains$default = StringsKt__StringsKt.contains$default((CharSequence) emptyString, (CharSequence) ResultCode.GAME_MAINTAIN_ERROR, false, 2, (Object) null);
                if (contains$default) {
                    GameCenterKPresenter.this.queryGameList();
                }
                GameCenterKPresenter.access$getMRootView$p(GameCenterKPresenter.this).hiddenDialog();
            }
        }, gamep.getId(), gamep.getPlatformId());
    }

    public final void exitRecord() {
        WalletModelService walletModelService = this.walletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletModelService");
        }
        ObservableTransformer composeNoLoading = composeNoLoading();
        NetModelCallback<Object> gameCenterKPresenter$exitRecord$1 = new NetModelCallback<Object>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterKPresenter$exitRecord$1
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

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
            }
        };
        Gamep gamep = this.gamep;
        Integer valueOf = gamep != null ? Integer.valueOf(gamep.getId()) : null;
        Intrinsics.checkNotNull(valueOf);
        walletModelService.exitRecord(composeNoLoading, gameCenterKPresenter$exitRecord$1, valueOf.intValue());
    }

    public final void clearSelectData(@Nullable List<GameCenterListp> list) {
        IntRange indices = list != null ? CollectionsKt__CollectionsKt.getIndices(list) : null;
        Intrinsics.checkNotNull(indices);
        int first = indices.getFirst();
        int last = indices.getLast();
        if (first <= last) {
            while (true) {
                if (list != null) {
                    GameCenterListp gameCenterListp = list.get(first);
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

    public final void setSelectPositionData(@NotNull List<GameCenterListp> data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i < data.size() && i != -1) {
            data.get(i).setSelect(true);
        }
    }

    public final void smoothMoveToPosition(@NotNull RecyclerView mRecyclerView, int i) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        int childLayoutPosition = mRecyclerView.getChildLayoutPosition(mRecyclerView.getChildAt(0));
        int childLayoutPosition2 = mRecyclerView.getChildLayoutPosition(mRecyclerView.getChildAt(mRecyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            smoothScrollToPosition(mRecyclerView, i);
        } else if (i <= childLayoutPosition2) {
            smoothScrollToPosition(mRecyclerView, i);
        } else {
            smoothScrollToPosition(mRecyclerView, i);
            this.mToPosition = i;
            this.mShouldScroll = true;
        }
    }

    private final void smoothScrollToPosition(RecyclerView recyclerView, int i) {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        TopSmoothScroller topSmoothScroller = new TopSmoothScroller(((GameCenterKContract.View) mRootView).getHActivity());
        topSmoothScroller.setTargetPosition(i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(topSmoothScroller);
        }
    }

    public final void smoothScrollTo1Position(@NotNull RecyclerView mRecyclerView, int i) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        RecyclerView.LayoutManager layoutManager = mRecyclerView.getLayoutManager();
        if (layoutManager != null) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
    }

    public final void refreshHistoryRecord() {
        boolean equals$default;
        boolean equals$default2;
        GameCenterNewHelper gameCenterNewHelper = this.gameCenterNewHelper;
        if (gameCenterNewHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameCenterNewHelper");
        }
        GameCenterListp historyGame = gameCenterNewHelper.getHistoryGame();
        List<GameCenterListp> titleData = ((GameCenterKContract.View) this.mRootView).getTitleData();
        if (!(titleData == null || titleData.isEmpty())) {
            equals$default = StringsKt__StringsJVMKt.equals$default(titleData.get(0).getBookmarkName(), "历史记录", false, 2, null);
            if (equals$default) {
                ((GameCenterKContract.View) this.mRootView).setGameHistoryListData(historyGame);
                return;
            } else if (titleData.size() > 1) {
                equals$default2 = StringsKt__StringsJVMKt.equals$default(titleData.get(1).getBookmarkName(), "历史记录", false, 2, null);
                if (equals$default2) {
                    ((GameCenterKContract.View) this.mRootView).setGameHistoryListData(historyGame);
                    return;
                }
            }
        }
        ((GameCenterKContract.View) this.mRootView).addTitleData(historyGame);
        ((GameCenterKContract.View) this.mRootView).addGameHistoryListData(historyGame);
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public final void refreshInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            ((GameCenterKContract.View) this.mRootView).setPosition(0);
            this.userInfoRefresh = true;
        }
    }

    public final void titleScrollCenter(@NotNull LinearLayoutManager layoutManager, @Nullable RecyclerView recyclerView, int i) {
        View childAt;
        View childAt2;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int findFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
        Integer num = null;
        Integer valueOf = (recyclerView == null || (childAt2 = recyclerView.getChildAt(i - findFirstVisibleItemPosition)) == null) ? null : Integer.valueOf(childAt2.getBottom());
        if (!(recyclerView == null || (childAt = recyclerView.getChildAt(findLastVisibleItemPosition - i)) == null)) {
            num = Integer.valueOf(childAt.getBottom());
        }
        if (valueOf != null && num != null) {
            recyclerView.smoothScrollBy(0, (valueOf.intValue() - num.intValue()) / 2);
        }
    }
}
