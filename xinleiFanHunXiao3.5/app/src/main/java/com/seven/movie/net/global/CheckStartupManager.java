package com.seven.movie.net.global;

import com.common.use.util.TimerHandler;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import io.reactivex.ObservableTransformer;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class CheckStartupManager {
    private static final long NOW_TOKEN_TIME_KEEP = 1000;
    public static final String TAG = "RefreshStartup";
    public static final int UPDATE_TOKEN_STATUS_FETCHING = 1;
    public static final int UPDATE_TOKEN_STATUS_KEEP = 2;
    public static final int UPDATE_TOKEN_STATUS_NONE = 0;
    public static final int UPDATE_TOKEN_STATUS_RE_FETCH = 3;
    private static CheckStartupManager instance;
    private TimerHandler delayRefreshTimerHandler;
    private volatile long startUpdateTokenTime;
    private volatile int updateTokenStatus = 0;
    int requestCount = 0;
    private NetModelService netModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);

    public void checkToken() {
    }

    private CheckStartupManager() {
    }

    public static CheckStartupManager getInstance() {
        if (instance == null) {
            instance = new CheckStartupManager();
        }
        return instance;
    }

    public void requestStartup(final NetModelCallback<Boolean> netModelCallback) {
        this.netModelService.initModelService(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager());
        this.netModelService.startup(true, (ObservableTransformer) $$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104.INSTANCE, new NetModelCallback<Boolean>() { // from class: com.seven.movie.net.global.CheckStartupManager.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Boolean bool) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(true);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                NetModelCallback netModelCallback2 = netModelCallback;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    public boolean isNowStartup() {
        Timber.Tree tag = Timber.tag(TAG);
        tag.mo18i("isNowUpdateToken updateTokenStatus1:" + this.updateTokenStatus, new Object[0]);
        synchronized (ChannelInfoMgr.class) {
            checkUpdateStartup();
            Timber.Tree tag2 = Timber.tag(TAG);
            tag2.mo18i("isNowUpdateToken updateTokenStatus2:" + this.updateTokenStatus, new Object[0]);
            if (this.updateTokenStatus == 2) {
                return true;
            }
            if (!(this.updateTokenStatus == 0 || this.updateTokenStatus == 3)) {
                return false;
            }
            nowStartup();
            return false;
        }
    }

    private void checkUpdateStartup() {
        if (this.updateTokenStatus != 1) {
            if (this.startUpdateTokenTime == 0) {
                this.updateTokenStatus = 3;
            } else if (this.updateTokenStatus == 2) {
                long currentTimeMillis = System.currentTimeMillis() - this.startUpdateTokenTime;
                Timber.Tree tag = Timber.tag(TAG);
                tag.mo18i("checkUpdateStartup: " + currentTimeMillis + ",startUpdateTokenTime:" + this.startUpdateTokenTime, new Object[0]);
                if (currentTimeMillis > 1000) {
                    this.startUpdateTokenTime = 0L;
                    this.updateTokenStatus = 3;
                }
            }
        }
    }

    public synchronized void nowRequestStartup() {
        this.updateTokenStatus = 1;
        Timber.tag(TAG).mo18i("start nowRequestStartup", new Object[0]);
        requestStartup(new NetModelCallback() { // from class: com.seven.movie.net.global.CheckStartupManager.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
                CheckStartupManager.this.updateTokenStatus = 2;
                CheckStartupManager.this.startUpdateTokenTime = System.currentTimeMillis();
                Timber.Tree tag = Timber.tag(CheckStartupManager.TAG);
                tag.mo18i("onSuccess nowRequestStartup:" + CheckStartupManager.this.updateTokenStatus, new Object[0]);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckStartupManager.this.updateTokenStatus = 3;
                CheckStartupManager.this.startUpdateTokenTime = 0L;
                Timber.Tree tag = Timber.tag(CheckStartupManager.TAG);
                tag.mo18i("onFail nowRequestStartup:" + CheckStartupManager.this.updateTokenStatus, new Object[0]);
            }
        });
    }

    public synchronized void nowStartup() {
        SessionManager.getDefault().clearToken();
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(true, EventBusHub.CLEAR_PROMOTION_DATA);
        ToastUtils.showShort("您的账号在其他地方登陆，请尝试重新登陆");
        nowRequestStartup();
    }
}
