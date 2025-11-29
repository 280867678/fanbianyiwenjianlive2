package com.seven.movie.live.mvp.presenter;

import android.app.Activity;
import com.jess.arms.integration.EventBusManager;
import com.seven.movie.commonsdk.core.RouterHub.LiveComponent;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.live.service.LiveModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.live.app.LiveManager;
import com.slzhibo.library.SLLiveSDK;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class HLiveHomePresenter {
    private boolean isInitLive = false;
    private Activity mActivity;
    private LiveBizService mLiveBizService;
    private LiveModelService mLiveModelService;

    static /* synthetic */ void lambda$null$0(Disposable disposable) throws Exception {
    }

    public HLiveHomePresenter(Activity activity) {
        this.mActivity = activity;
        init();
        EventBusManager.getInstance().register(this);
    }

    private void init() {
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(LiveComponent.LIVE_BIZ_SERVICE);
        this.mLiveModelService = (LiveModelService) ARouterUtils.convertServiceForUri(LiveComponent.LIVE_MODEL_SERVICE);
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return -$$Lambda$HLiveHomePresenter$UKSs-PqfoeZcBllr9hw7QOAitcA.INSTANCE;
    }

    public void updateLiveConfig() {
        if (LiveManager.getInstance().isEnterOpenLive()) {
            refreshLiveData();
            LiveManager.getInstance().enterLive();
        }
    }

    private void refreshLiveData() {
        LiveManager.getInstance().refreshToken(new HLiveHomePresenter$1(this));
    }

    @Subscriber(tag = "account_change_token_isnot_use")
    public void onRefreshData(int i) {
        this.mLiveBizService.clearUserToken();
    }

    @Subscriber(tag = "refresh_vip_buy_success")
    public void onAccountRefresh(boolean z) {
        Tree tag = Timber.tag("Live");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onAccountRefresh:");
        stringBuilder.append(z);
        tag.i(stringBuilder.toString(), new Object[0]);
        SLLiveSDK.getSingleton().onUpdateBalance();
        LiveManager.getInstance().reLogin();
    }

    public void onDestroy() {
        EventBusManager.getInstance().unregister(this);
    }
}
