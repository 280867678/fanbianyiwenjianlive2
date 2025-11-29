package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$t4zQ7cyn8kOLnB9xKqk1mVVlcyY implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ boolean f$1;
    private final /* synthetic */ ResultData f$2;

    public /* synthetic */ -$$Lambda$SLLiveFragment$t4zQ7cyn8kOLnB9xKqk1mVVlcyY(SLLiveFragment sLLiveFragment, boolean z, ResultData resultData) {
        this.f$0 = sLLiveFragment;
        this.f$1 = z;
        this.f$2 = resultData;
    }

    public final void run() {
        this.f$0.lambda$dealBanPostMsgFromSocket$48$SLLiveFragment(this.f$1, this.f$2);
    }
}
