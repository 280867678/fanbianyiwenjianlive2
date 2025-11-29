package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$3EOrFxGt0CqFC65K5Qjt2SyZibk implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$3EOrFxGt0CqFC65K5Qjt2SyZibk(SLLiveFragment sLLiveFragment, ResultData resultData) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
    }

    public final void run() {
        this.f$0.lambda$dealConsumeMsgFormSocket$41$SLLiveFragment(this.f$1);
    }
}
