package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$AosqeuIx2oufjfzl3IoJPD-JbQc implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$AosqeuIx2oufjfzl3IoJPD-JbQc(SLLiveFragment sLLiveFragment, ResultData resultData) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
    }

    public final void run() {
        this.f$0.lambda$onBackThreadReceiveMessage$33$SLLiveFragment(this.f$1);
    }
}
