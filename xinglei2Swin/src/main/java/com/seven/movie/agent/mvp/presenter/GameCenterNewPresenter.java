package com.seven.movie.agent.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract$Model;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.MarqueeService;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class GameCenterNewPresenter extends HLWBasePresenter<GameCenterNewContract$Model, GameCenterNewContract$View> {
    public boolean isEnterApplet = null;
    private MarqueeService mMarqueeService = ((MarqueeService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_MARQUEE_SERVICE));
    WalletModelService mWalletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));

    @Inject
    public GameCenterNewPresenter(GameCenterNewContract$Model gameCenterNewContract$Model, GameCenterNewContract$View gameCenterNewContract$View) {
        super(gameCenterNewContract$Model, gameCenterNewContract$View);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        queryGameList();
        topNoticeAD();
    }

    public void queryGameList() {
        ((GameCenterNewContract$View) this.mRootView).showLoadingView();
        this.mWalletModelService.queryGameList(composeNoLoading(), new GameCenterNewPresenter$1(this), new Integer[]{Integer.valueOf(1), Integer.valueOf(3)});
    }

    public void loginGame(Gamep gamep) {
        ((GameCenterNewContract$View) this.mRootView).showNewLoading();
        this.mWalletModelService.login(composeNoLoading(), new GameCenterNewPresenter$2(this, gamep), gamep.getId(), gamep.getPlatformId());
    }

    public void getBottomGameHeight(int i, int i2) {
        ((GameCenterNewContract$View) this.mRootView).setBottomGameHeight((int) ((((float) i) - DeviceUtils.dpToPixel(((GameCenterNewContract$View) this.mRootView).getHActivity(), 144.0f)) - ((float) i2)));
    }

    public void exitRecord(int i) {
        this.mWalletModelService.exitRecord(composeNoLoading(), new GameCenterNewPresenter$3(this), i);
    }

    public void topNoticeAD() {
        ((GameCenterNewContract$View) this.mRootView).showTopNotice(this.mMarqueeService.getMarqueeData());
    }

    public void setMarqueeText(SessionNotice sessionNotice, View view) {
        this.mMarqueeService.setMarqueeText(sessionNotice, view);
    }

    public void topNoticeToAD(int i) {
        PBootADs noticeToAd = this.mMarqueeService.getNoticeToAd(i);
        if (noticeToAd != null && noticeToAd.getTargetType() == 20) {
            ((GameCenterNewContract$View) this.mRootView).showGameError();
            this.isEnterApplet = true;
            ((GameCenterNewContract$View) this.mRootView).clearWebviewData();
            ((GameCenterNewContract$View) this.mRootView).destoryWebview();
        }
        this.mMarqueeService.topNoticeToAD(i);
    }

    @Subscriber(tag = "close_game")
    public void closeGame(Gamep gamep) {
        this.isEnterApplet = true;
        ((GameCenterNewContract$View) this.mRootView).clearWebviewData();
        ((GameCenterNewContract$View) this.mRootView).destoryWebview();
        ((GameCenterNewContract$View) this.mRootView).setGamep(gamep);
    }

    @Subscriber(tag = "refresh_timber_notice_data")
    public void refreshNotice(int i) {
        topNoticeAD();
    }

    @Subscriber(tag = "game_history_refresh")
    public void refreshHistory(boolean z) {
        ((GameCenterNewContract$View) this.mRootView).addHistory();
    }
}
