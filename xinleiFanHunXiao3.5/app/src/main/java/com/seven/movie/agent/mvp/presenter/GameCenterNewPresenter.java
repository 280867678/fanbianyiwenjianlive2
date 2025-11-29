package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.MarqueeService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class GameCenterNewPresenter extends HLWBasePresenter<GameCenterNewContract.Model, GameCenterNewContract.View> {
    public boolean isEnterApplet = false;
    WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    private MarqueeService mMarqueeService = (MarqueeService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_MARQUEE_SERVICE);

    @Inject
    public GameCenterNewPresenter(GameCenterNewContract.Model model, GameCenterNewContract.View view) {
        super(model, view);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        queryGameList();
        topNoticeAD();
    }

    public void queryGameList() {
        ((GameCenterNewContract.View) this.mRootView).showLoadingView();
        this.mWalletModelService.queryGameList(composeNoLoading(), new NetModelCallback<List<GameCenterp>>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterNewPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<GameCenterp> list) {
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).setGameData(GamePlayerDetailHelper.INSTANCE.getHandleGameData(list, 1));
                GamePlayerDetailHelper gamePlayerDetailHelper = GamePlayerDetailHelper.INSTANCE;
                ArrayList<Gamep> handleListGamep = gamePlayerDetailHelper.getHandleListGamep(gamePlayerDetailHelper.getHandleGameData(list, 3));
                if (handleListGamep.size() > 0) {
                    handleListGamep.get(0).setSelect(true);
                }
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).setGameDetailData(handleListGamep);
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).hiddenLoading();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).hiddenLoading();
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).showErrorView();
            }
        }, new Integer[]{1, 3});
    }

    public void loginGame(final Gamep gamep) {
        ((GameCenterNewContract.View) this.mRootView).showNewLoading();
        this.mWalletModelService.login(composeNoLoading(), new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterNewPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(GameLoginp gameLoginp) {
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).showGameSuccess();
                if (gameLoginp != null && gameLoginp.getOpenType() == 3) {
                    ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).loadWebView(gameLoginp.getParams(), gamep.getPlatformCode(), gamep.getPlatformId());
                } else if (gameLoginp != null && gameLoginp.getOpenType() == 2) {
                    WebViewUtils.startWebViewActivity(((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).getHActivity(), StringUtils.emptyString(gameLoginp.getParams()), "地址错误");
                } else if (gameLoginp != null && gameLoginp.getOpenType() == 1) {
                    StartActivityUtils.gameApplets(StringUtils.emptyString(gameLoginp.getAppId()) + "?" + gameLoginp.getParams());
                    GameCenterNewPresenter.this.isEnterApplet = true;
                }
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).hideNewLoading();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).showGameError();
                ((GameCenterNewContract.View) ((BasePresenter) GameCenterNewPresenter.this).mRootView).hideNewLoading();
            }
        }, gamep.getId(), gamep.getPlatformId());
    }

    public void getBottomGameHeight(int i, int i2) {
        ((GameCenterNewContract.View) this.mRootView).setBottomGameHeight((int) ((i - DeviceUtils.dpToPixel(((GameCenterNewContract.View) this.mRootView).getHActivity(), 144.0f)) - i2));
    }

    public void exitRecord(int i) {
        this.mWalletModelService.exitRecord(composeNoLoading(), new NetModelCallback() { // from class: com.seven.movie.agent.mvp.presenter.GameCenterNewPresenter.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
            }
        }, i);
    }

    public void topNoticeAD() {
        ((GameCenterNewContract.View) this.mRootView).showTopNotice(this.mMarqueeService.getMarqueeData());
    }

    public void setMarqueeText(SessionNotice sessionNotice, View view) {
        this.mMarqueeService.setMarqueeText(sessionNotice, view);
    }

    public void topNoticeToAD(int i) {
        PBootADs noticeToAd = this.mMarqueeService.getNoticeToAd(i);
        if (noticeToAd != null && noticeToAd.getTargetType() == 20) {
            ((GameCenterNewContract.View) this.mRootView).showGameError();
            this.isEnterApplet = true;
            ((GameCenterNewContract.View) this.mRootView).clearWebviewData();
            ((GameCenterNewContract.View) this.mRootView).destoryWebview();
        }
        this.mMarqueeService.topNoticeToAD(i);
    }

    @Subscriber(tag = EventBusHub.CLOSE_GAME)
    public void closeGame(Gamep gamep) {
        this.isEnterApplet = true;
        ((GameCenterNewContract.View) this.mRootView).clearWebviewData();
        ((GameCenterNewContract.View) this.mRootView).destoryWebview();
        ((GameCenterNewContract.View) this.mRootView).setGamep(gamep);
    }

    @Subscriber(tag = EventBusHub.MAIN.REFRESH_TIMBER_NOTICE_DATA)
    public void refreshNotice(int i) {
        topNoticeAD();
    }

    @Subscriber(tag = EventBusHub.GAME_HISTORY_REFRESH)
    public void refreshHistory(boolean z) {
        ((GameCenterNewContract.View) this.mRootView).addHistory();
    }
}
