package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$sc9szmsjNrLNUGF_zxnVgXV75JY implements Runnable {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ MsgListEntity f$1;
    private final /* synthetic */ MsgDetailListEntity f$2;

    public /* synthetic */ -$$Lambda$SLLiveFragment$sc9szmsjNrLNUGF_zxnVgXV75JY(SLLiveFragment sLLiveFragment, MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        this.f$0 = sLLiveFragment;
        this.f$1 = msgListEntity;
        this.f$2 = msgDetailListEntity;
    }

    public final void run() {
        this.f$0.lambda$addPrivateMsgData$78$SLLiveFragment(this.f$1, this.f$2);
    }
}
