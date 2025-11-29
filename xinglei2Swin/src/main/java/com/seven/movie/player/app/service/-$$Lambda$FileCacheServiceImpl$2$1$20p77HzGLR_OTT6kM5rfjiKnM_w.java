package com.seven.movie.player.app.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.player.app.service.FileCacheServiceImpl.2.AnonymousClass1;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$FileCacheServiceImpl$2$1$20p77HzGLR_OTT6kM5rfjiKnM_w implements Runnable {
    private final /* synthetic */ AnonymousClass1 f$0;
    private final /* synthetic */ String f$1;
    private final /* synthetic */ BasePageReq f$2;
    private final /* synthetic */ NetModelCallback f$3;

    public /* synthetic */ -$$Lambda$FileCacheServiceImpl$2$1$20p77HzGLR_OTT6kM5rfjiKnM_w(AnonymousClass1 anonymousClass1, String str, BasePageReq basePageReq, NetModelCallback netModelCallback) {
        this.f$0 = anonymousClass1;
        this.f$1 = str;
        this.f$2 = basePageReq;
        this.f$3 = netModelCallback;
    }

    public final void run() {
        this.f$0.lambda$onSuccess$0$FileCacheServiceImpl$2$1(this.f$1, this.f$2, this.f$3);
    }
}
