package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.SocketMessageEvent.ResultData;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$jTOqQpg9k_7yCTl7pHGBKto-S-c implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ResultData f$1;
    private final /* synthetic */ List f$2;

    public /* synthetic */ -$$Lambda$SLLiveFragment$jTOqQpg9k_7yCTl7pHGBKto-S-c(SLLiveFragment sLLiveFragment, ResultData resultData, List list) {
        this.f$0 = sLLiveFragment;
        this.f$1 = resultData;
        this.f$2 = list;
    }

    public final void run() {
        this.f$0.lambda$dealPrivateMsg$63$SLLiveFragment(this.f$1, this.f$2);
    }
}
