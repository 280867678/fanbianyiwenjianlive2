package com.seven.movie.net.global;

import com.common.use.util.TimerHandler;
import com.common.use.util.TimerHandler.ExecTimerListener;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class CheckTokenManager {
    private static final long CHECK_TOKEN_TIME = 120000;
    private static final long NOW_TOKEN_TIME_KEEP = 90000;
    private static final long REFRESH_TOKEN_TIME = 300;
    public static final int UPDATE_TOKEN_STATUS_FETCHING = 1;
    public static final int UPDATE_TOKEN_STATUS_KEEP = 2;
    public static final int UPDATE_TOKEN_STATUS_NONE = 0;
    public static final int UPDATE_TOKEN_STATUS_RE_FETCH = 3;
    private static CheckTokenManager instance;
    private TimerHandler delayRefreshTimerHandler;
    private NetModelService netModelService = ((NetModelService) ARouterUtils.convertServiceForUri(NetComponent.NET_MODEL_SERVICE));
    int requestCount = 0;
    private volatile long startUpdateTokenTime;
    private volatile int updateTokenStatus = 0;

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
        this.delayRefreshTimerHandler.setExecTimerListener(new ExecTimerListener() {
            public void autoFinish() {
            }

            public void execInterval(int i) {
                Tree tag = Timber.tag("RefreshToken");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("intervalTime:");
                stringBuilder.append(i);
                tag.i(stringBuilder.toString(), new Object[0]);
                CheckTokenManager.this.checkToken();
            }
        });
        this.delayRefreshTimerHandler.startTime(120000);
    }

    public void checkToken() {
        long accessTokenExpired = SessionManager.getDefault().getSessionToken().getAccessTokenExpired() - SessionManager.getDefault().getDiffServerTime();
        String str = "RefreshToken";
        Tree tag = Timber.tag(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("partTime:");
        stringBuilder.append(accessTokenExpired);
        tag.i(stringBuilder.toString(), new Object[0]);
        checkUpdateToken();
        if (this.updateTokenStatus == 2) {
            Timber.tag(str).i("UPDATE_TOKEN_STATUS_KEEP", new Object[0]);
            return;
        }
        if (accessTokenExpired <= 0) {
            nowUpdateToken();
        }
    }

    public void fetchToken(final NetModelCallback<Boolean> netModelCallback) {
        this.netModelService.initModelService(ArmsUtils.obtainAppComponentFromContext(AppManager.getAppManager().getApp()).repositoryManager());
        this.netModelService.retryToken(-$$Lambda$CheckTokenManager$H6on5fQYxq5E1lDFZpRAyZbbZ_Y.INSTANCE, new NetModelCallback<Boolean>() {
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

    public boolean isNowUpdateToken() {
        Tree tag = Timber.tag("RefreshToken");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isNowUpdateToken updateTokenStatus1:");
        stringBuilder.append(this.updateTokenStatus);
        tag.i(stringBuilder.toString(), new Object[0]);
        synchronized (ChannelInfoMgr.class) {
            checkUpdateToken();
            Tree tag2 = Timber.tag("RefreshToken");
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
                Tree tag = Timber.tag("RefreshToken");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("checkUpdateToken: ");
                stringBuilder.append(currentTimeMillis);
                stringBuilder.append(",startUpdateTokenTime:");
                stringBuilder.append(this.startUpdateTokenTime);
                tag.i(stringBuilder.toString(), new Object[0]);
                if (currentTimeMillis > NOW_TOKEN_TIME_KEEP) {
                    this.startUpdateTokenTime = 0;
                    this.updateTokenStatus = 3;
                }
            }
        }
    }

    public synchronized void nowUpdateToken() {
        this.updateTokenStatus = 1;
        Timber.tag("RefreshToken").i("start nowUpdateToken", new Object[0]);
        fetchToken(new NetModelCallback() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(Object obj) {
                CheckTokenManager.this.updateTokenStatus = 2;
                CheckTokenManager.this.startUpdateTokenTime = System.currentTimeMillis();
                obj = Timber.tag("RefreshToken");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onSuccess nowUpdateToken:");
                stringBuilder.append(CheckTokenManager.this.updateTokenStatus);
                obj.i(stringBuilder.toString(), new Object[0]);
            }

            public void onFail(String str) {
                CheckTokenManager.this.updateTokenStatus = 3;
                CheckTokenManager.this.startUpdateTokenTime = 0;
                str = Timber.tag("RefreshToken");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onFail nowUpdateToken:");
                stringBuilder.append(CheckTokenManager.this.updateTokenStatus);
                str.i(stringBuilder.toString(), new Object[0]);
            }
        });
    }
}
