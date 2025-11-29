package com.seven.movie.net.global;

import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class CheckTokenManager {
    private static final long CHECK_TOKEN_TIME = 120000;
    private static final long NOW_TOKEN_TIME_KEEP = 90000;
    public static final int UPDATE_TOKEN_STATUS_FETCHING = 1;
    public static final int UPDATE_TOKEN_STATUS_KEEP = 2;
    public static final int UPDATE_TOKEN_STATUS_NONE = 0;
    public static final int UPDATE_TOKEN_STATUS_RE_FETCH = 3;
    private static CheckTokenManager instance;
    private TimerHandler delayRefreshTimerHandler;
    private volatile long startUpdateTokenTime;
    private volatile int updateTokenStatus = 0;
    private NetModelService netModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);

    private CheckTokenManager() {
    }

    public static CheckTokenManager getInstance() {
        if (instance == null) {
            instance = new CheckTokenManager();
        }
        return instance;
    }

    public void startCheckToken() {
        this.delayRefreshTimerHandler = new TimerHandler(Integer.MAX_VALUE, CHECK_TOKEN_TIME);
        this.delayRefreshTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.net.global.CheckTokenManager.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                Timber.Tree tag = Timber.tag("RefreshToken");
                tag.mo18i("intervalTime:" + i, new Object[0]);
                CheckTokenManager.this.checkToken();
            }
        });
        this.delayRefreshTimerHandler.startTime(120000);
    }

    public void checkToken() {
        long accessTokenExpired = SessionManager.getDefault().getSessionToken().getAccessTokenExpired();
        long diffServerTime = SessionManager.getDefault().getDiffServerTime();
        long j = (accessTokenExpired - diffServerTime) - 600;
        Timber.Tree tag = Timber.tag("RefreshToken");
        tag.mo18i("partTime:" + j + ",accessTokenExpired:" + accessTokenExpired + ",curServiceTime:" + diffServerTime + ",beforeTime:600", new Object[0]);
        checkUpdateToken();
        if (this.updateTokenStatus == 2) {
            Timber.tag("RefreshToken").mo18i("UPDATE_TOKEN_STATUS_KEEP", new Object[0]);
        } else if (j <= 0) {
            nowUpdateToken();
        }
    }

    public void fetchToken(final NetModelCallback<Boolean> netModelCallback) {
        this.netModelService.initModelService(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager());
        this.netModelService.retryToken($$Lambda$CheckTokenManager$H6on5fQYxq5E1lDFZpRAyZbbZ_Y.INSTANCE, new NetModelCallback<Boolean>() { // from class: com.seven.movie.net.global.CheckTokenManager.2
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

    public boolean isNowUpdateToken() {
        Timber.Tree tag = Timber.tag("RefreshToken");
        tag.mo18i("isNowUpdateToken updateTokenStatus1:" + this.updateTokenStatus, new Object[0]);
        synchronized (ChannelInfoMgr.class) {
            checkUpdateToken();
            Timber.Tree tag2 = Timber.tag("RefreshToken");
            tag2.mo18i("isNowUpdateToken updateTokenStatus2:" + this.updateTokenStatus, new Object[0]);
            if (this.updateTokenStatus == 2) {
                return true;
            }
            if (!(this.updateTokenStatus == 0 || this.updateTokenStatus == 3)) {
                return false;
            }
            nowUpdateToken();
            return false;
        }
    }

    private void checkUpdateToken() {
        if (this.updateTokenStatus != 1) {
            if (this.startUpdateTokenTime == 0) {
                this.updateTokenStatus = 3;
            } else if (this.updateTokenStatus == 2) {
                long currentTimeMillis = System.currentTimeMillis() - this.startUpdateTokenTime;
                Timber.Tree tag = Timber.tag("RefreshToken");
                tag.mo18i("checkUpdateToken: " + currentTimeMillis + ",startUpdateTokenTime:" + this.startUpdateTokenTime, new Object[0]);
                if (currentTimeMillis > NOW_TOKEN_TIME_KEEP) {
                    this.startUpdateTokenTime = 0L;
                    this.updateTokenStatus = 3;
                }
            }
        }
    }

    public synchronized void nowUpdateToken() {
        this.updateTokenStatus = 1;
        Timber.tag("RefreshToken").mo18i("start nowUpdateToken", new Object[0]);
        fetchToken(new NetModelCallback() { // from class: com.seven.movie.net.global.CheckTokenManager.3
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
                CheckTokenManager.this.updateTokenStatus = 2;
                CheckTokenManager.this.startUpdateTokenTime = System.currentTimeMillis();
                Timber.Tree tag = Timber.tag("RefreshToken");
                tag.mo18i("onSuccess nowUpdateToken:" + CheckTokenManager.this.updateTokenStatus, new Object[0]);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckTokenManager.this.updateTokenStatus = 3;
                CheckTokenManager.this.startUpdateTokenTime = 0L;
                Timber.Tree tag = Timber.tag("RefreshToken");
                tag.mo18i("onFail nowUpdateToken:" + CheckTokenManager.this.updateTokenStatus, new Object[0]);
            }
        });
    }
}
