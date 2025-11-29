package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$mbRZweNBmmgwSNlxYJ38Tq2ibSU implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$mbRZweNBmmgwSNlxYJ38Tq2ibSU(SLLiveFragment sLLiveFragment, ResultData resultData) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
    }

    public final void run() {
        this.f$0.lambda$dealSysNotice$71$SLLiveFragment(this.f$1);
    }
}
