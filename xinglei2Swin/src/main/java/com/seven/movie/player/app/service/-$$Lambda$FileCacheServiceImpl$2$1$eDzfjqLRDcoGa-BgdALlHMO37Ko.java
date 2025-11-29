package com.seven.movie.player.app.service;

import com.seven.movie.commonservice.common.NetModelCallback;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$FileCacheServiceImpl$2$1$eDzfjqLRDcoGa-BgdALlHMO37Ko implements Runnable {
    private final /* synthetic */ NetModelCallback f$0;
    private final /* synthetic */ String f$1;

    public /* synthetic */ -$$Lambda$FileCacheServiceImpl$2$1$eDzfjqLRDcoGa-BgdALlHMO37Ko(NetModelCallback netModelCallback, String str) {
        this.f$0 = netModelCallback;
        this.f$1 = str;
    }

    public final void run() {
        this.f$0.onFail(this.f$1);
    }
}
