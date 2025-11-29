package com.seven.movie.live.mvp.presenter;

import android.app.Activity;
import com.jess.arms.integration.EventBusManager;
import com.seven.movie.common.live.StartupLive;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.live.service.LiveModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.live.app.LiveManager;
import com.seven.movie.live.mvp.contract.ILiveHomeView;
import com.slzhibo.library.SLLiveSDK;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

/* loaded from: classes.dex */
public class HLiveHomePresenter {
    private boolean isInitLive = false;
    private ILiveHomeView liveHomeView;
    private Activity mActivity;
    private LiveBizService mLiveBizService;
    private LiveModelService mLiveModelService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$0(Disposable disposable) throws Exception {
    }

    public HLiveHomePresenter(Activity activity, ILiveHomeView iLiveHomeView) {
        this.mActivity = activity;
        this.liveHomeView = iLiveHomeView;
        init();
        EventBusManager.getInstance().register(this);
    }

    private void init() {
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
        this.mLiveModelService = (LiveModelService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_MODEL_SERVICE);
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA.INSTANCE;
    }

    public void updateLiveConfig() {
        if (LiveManager.getInstance().isEnterOpenLive()) {
            refreshLiveData();
            LiveManager.getInstance().enterLive();
        }
    }

    private void refreshLiveData() {
        LiveManager.getInstance().refreshToken(new BizCallback() { // from class: com.seven.movie.live.mvp.presenter.HLiveHomePresenter.1
            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError() {
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(int i) {
                BizCallback.CC.$default$onError(this, i);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onSuccess() {
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess(T t) {
                BizCallback.CC.$default$onSuccess(this, t);
            }
        });
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE)
    public void onRefreshData(int i) {
        this.mLiveBizService.clearUserToken();
    }

    @Subscriber(tag = EventBusHub.REFRESH_VIP_BUY_SUCCESS)
    public void onAccountRefresh(boolean z) {
        Timber.Tree tag = Timber.tag("Live");
        tag.mo18i("onAccountRefresh:" + z, new Object[0]);
        SLLiveSDK.getSingleton().onUpdateBalance();
        LiveManager.getInstance().reLogin();
    }

    @Subscriber(tag = StartupLive.EVENT_LIVE_INIT_MESSAGE)
    public void onLiveInit(int i) {
        if (i == 1) {
            this.liveHomeView.showLiveInitLoading();
        } else if (i == 2) {
            this.liveHomeView.hiddenLiveIntLoading();
        }
    }

    public void onDestroy() {
        EventBusManager.getInstance().unregister(this);
    }
}
