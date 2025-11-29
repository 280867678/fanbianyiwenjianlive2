package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.ChatEntity;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$znZxLWUa2Y4cZ-7cSxSC99zDNWc implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ChatEntity f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$znZxLWUa2Y4cZ-7cSxSC99zDNWc(SLLiveFragment sLLiveFragment, ChatEntity chatEntity) {
        this.f$0 = sLLiveFragment;
        this.f$1 = chatEntity;
    }

    public final void run() {
        this.f$0.lambda$dealBroadcastMsgFromSocket$43$SLLiveFragment(this.f$1);
    }
}
