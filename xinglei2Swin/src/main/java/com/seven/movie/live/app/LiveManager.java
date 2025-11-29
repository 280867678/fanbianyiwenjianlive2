package com.seven.movie.live.app;

import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.BizCallback.-CC;

public class LiveManager {
    private static LiveManager instance;
    private boolean isEnterOpenLive;
    private LiveInterface mLiveInterface = new LiveInterface();

    private LiveManager() {
    }

    public static LiveManager getInstance() {
        if (instance == null) {
            instance = new LiveManager();
        }
        return instance;
    }

    public void enterOpenLive() {
        this.isEnterOpenLive = true;
    }

    public void enterLive() {
        this.isEnterOpenLive = false;
    }

    public boolean isEnterOpenLive() {
        return this.isEnterOpenLive;
    }

    public void initSDK(BizCallback bizCallback) {
        this.mLiveInterface.setupConfig(true, bizCallback);
    }

    public void refreshToken(BizCallback bizCallback) {
        this.mLiveInterface.setupConfig(false, bizCallback);
    }

    public void reLogin() {
        this.mLiveInterface.setupConfig(true, new BizCallback() {
            public void onError() {
            }

            public /* synthetic */ void onError(int i) {
                -CC.$default$onError(this, i);
            }

            public /* synthetic */ void onError(String str) {
                -CC.$default$onError(this, str);
            }

            public /* synthetic */ void onProgress() {
                -CC.$default$onProgress(this);
            }

            public void onSuccess() {
            }

            public /* synthetic */ void onSuccess(T t) {
                -CC.$default$onSuccess(this, t);
            }
        });
    }
}
