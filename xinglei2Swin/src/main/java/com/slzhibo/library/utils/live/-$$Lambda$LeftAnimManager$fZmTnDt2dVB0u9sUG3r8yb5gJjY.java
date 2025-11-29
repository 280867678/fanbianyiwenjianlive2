package com.slzhibo.library.utils.live;

import com.slzhibo.library.ui.view.custom.LeftAnimView;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LeftAnimManager$fZmTnDt2dVB0u9sUG3r8yb5gJjY implements Runnable {
    private final /* synthetic */ LeftAnimManager f$0;
    private final /* synthetic */ LeftAnimView f$1;

    public /* synthetic */ -$$Lambda$LeftAnimManager$fZmTnDt2dVB0u9sUG3r8yb5gJjY(LeftAnimManager leftAnimManager, LeftAnimView leftAnimView) {
        this.f$0 = leftAnimManager;
        this.f$1 = leftAnimView;
    }

    public final void run() {
        this.f$0.lambda$onEnd$1$LeftAnimManager(this.f$1);
    }
}
