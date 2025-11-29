package com.seven.movie.net.global;

import com.common.use.util.TimerHandler;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.simple.eventbus.EventBus;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class CheckStartupManager {
    private static final long NOW_TOKEN_TIME_KEEP = 1000;
    public static final String TAG = "RefreshStartup";
    public static final int UPDATE_TOKEN_STATUS_FETCHING = 1;
    public static final int UPDATE_TOKEN_STATUS_KEEP = 2;
    public static final int UPDATE_TOKEN_STATUS_NONE = 0;
    public static final int UPDATE_TOKEN_STATUS_RE_FETCH = 3;
    private static CheckStartupManager instance;
    private TimerHandler delayRefreshTimerHandler;
    private NetModelService netModelService = ((NetModelService) ARouterUtils.convertServiceForUri(NetComponent.NET_MODEL_SERVICE));
    int requestCount = 0;
    private volatile long startUpdateTokenTime;
    private volatile int updateTokenStatus = 0;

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
        this.netModelService.startup(true, -$$Lambda$CheckStartupManager$d8rtAQPTx3OrilAlucxKmwDY104.INSTANCE, new NetModelCallback<Boolean>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(Boolean bool) {
                bool = netModelCallback;
                if (bool != null) {
                    bool.onSuccess(Boolean.valueOf(true));
                }
            }

            public void onFail(String str) {
                NetModelCallback netModelCallback = netModelCallback;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    public boolean isNowStartup() {
        Tree tag = Timber.tag(TAG);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isNowUpdateToken updateTokenStatus1:");
        stringBuilder.append(this.updateTokenStatus);
        tag.i(stringBuilder.toString(), new Object[0]);
        synchronized (ChannelInfoMgr.class) {
            checkUpdateStartup();
            Tree tag2 = Timber.tag(TAG);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("isNowUpdateToken updateTokenStatus2:");
            stringBuilder2.append(this.updateTokenStatus);
            tag2.i(stringBuilder2.toString(), new Object[0]);
            if (this.updateTokenStatus == 2) {
                return true;
            }
            if (this.updateTokenStatus != 0) {
                if (this.updateTokenStatus != 3) {
                    return false;
                }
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
                Tree tag = Timber.tag(TAG);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("checkUpdateStartup: ");
                stringBuilder.append(currentTimeMillis);
                stringBuilder.append(",startUpdateTokenTime:");
                stringBuilder.append(this.startUpdateTokenTime);
                tag.i(stringBuilder.toString(), new Object[0]);
                if (currentTimeMillis > 1000) {
                    this.startUpdateTokenTime = 0;
                    this.updateTokenStatus = 3;
                }
            }
        }
    }

    public synchronized void nowRequestStartup() {
        this.updateTokenStatus = 1;
        Timber.tag(TAG).i("start nowRequestStartup", new Object[0]);
        requestStartup(new NetModelCallback() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(Object obj) {
                CheckStartupManager.this.updateTokenStatus = 2;
                CheckStartupManager.this.startUpdateTokenTime = System.currentTimeMillis();
                obj = Timber.tag(CheckStartupManager.TAG);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onSuccess nowRequestStartup:");
                stringBuilder.append(CheckStartupManager.this.updateTokenStatus);
                obj.i(stringBuilder.toString(), new Object[0]);
            }

            public void onFail(String str) {
                CheckStartupManager.this.updateTokenStatus = 3;
                CheckStartupManager.this.startUpdateTokenTime = 0;
                str = Timber.tag(CheckStartupManager.TAG);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onFail nowRequestStartup:");
                stringBuilder.append(CheckStartupManager.this.updateTokenStatus);
                str.i(stringBuilder.toString(), new Object[0]);
            }
        });
    }

    public synchronized void nowStartup() {
        SessionManager.getDefault().clearToken();
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.CLEAR_PROMOTION_DATA);
        ToastUtils.showShort("您的账号在其他地方登陆，请尝试重新登陆");
        nowRequestStartup();
    }
}
