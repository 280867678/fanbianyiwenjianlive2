package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.ChatEntity;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$AHF05y5SJlTWMB9kago6TCNm5Yg implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ ChatEntity f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$AHF05y5SJlTWMB9kago6TCNm5Yg(SLLiveFragment sLLiveFragment, ChatEntity chatEntity) {
        this.f$0 = sLLiveFragment;
        this.f$1 = chatEntity;
    }

    public final void run() {
        this.f$0.lambda$onSendSocketMsg$59$SLLiveFragment(this.f$1);
    }
}
