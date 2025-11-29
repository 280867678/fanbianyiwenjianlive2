package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$a8SznhKFUY-i2k7fq3yPjuue2to implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$a8SznhKFUY-i2k7fq3yPjuue2to(SLLiveFragment sLLiveFragment, ResultData resultData) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
    }

    public final void run() {
        this.f$0.lambda$onBackThreadReceiveMessage$32$SLLiveFragment(this.f$1);
    }
}
