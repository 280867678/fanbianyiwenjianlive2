package com.seven.movie.player.app.service;

import com.seven.movie.commonservice.common.NetModelCallback;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$FileCacheServiceImpl$3$CU2muTcsGJ0ludXTP7KR4sw0X-o implements Runnable {
    private final /* synthetic */ NetModelCallback f$0;
    private final /* synthetic */ String f$1;

    public /* synthetic */ -$$Lambda$FileCacheServiceImpl$3$CU2muTcsGJ0ludXTP7KR4sw0X-o(NetModelCallback netModelCallback, String str) {
        this.f$0 = netModelCallback;
        this.f$1 = str;
    }

    public final void run() {
        this.f$0.onSuccess(this.f$1);
    }
}
