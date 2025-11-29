package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$NBiPZXf-ONm9HdzzuhWvP08MgQ8 implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;
    private final /* synthetic */ String f$2;

    public /* synthetic */ -$$Lambda$SLLiveFragment$NBiPZXf-ONm9HdzzuhWvP08MgQ8(SLLiveFragment sLLiveFragment, ResultData resultData, String str) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
        this.f$2 = str;
    }

    public final void run() {
        this.f$0.lambda$dealEnterMsg$73$SLLiveFragment(this.f$1, this.f$2);
    }
}
