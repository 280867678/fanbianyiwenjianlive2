package com.seven.movie.player.app.service;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.player.mvp.model.entity.req.SearchLikeRep;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$FileCacheServiceImpl$RQla5CTsii0ilt0Ta7-w-dUt94M implements Runnable {
    private final /* synthetic */ FileCacheServiceImpl f$0;
    private final /* synthetic */ SearchLikeRep f$1;
    private final /* synthetic */ BasePageReq f$2;
    private final /* synthetic */ NetModelCallback f$3;

    public /* synthetic */ -$$Lambda$FileCacheServiceImpl$RQla5CTsii0ilt0Ta7-w-dUt94M(FileCacheServiceImpl fileCacheServiceImpl, SearchLikeRep searchLikeRep, BasePageReq basePageReq, NetModelCallback netModelCallback) {
        this.f$0 = fileCacheServiceImpl;
        this.f$1 = searchLikeRep;
        this.f$2 = basePageReq;
        this.f$3 = netModelCallback;
    }

    public final void run() {
        this.f$0.lambda$handelData$0$FileCacheServiceImpl(this.f$1, this.f$2, this.f$3);
    }
}
