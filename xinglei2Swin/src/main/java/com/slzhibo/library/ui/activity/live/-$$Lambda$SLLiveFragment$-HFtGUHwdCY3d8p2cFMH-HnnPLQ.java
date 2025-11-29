package com.slzhibo.library.ui.activity.live;

import android.view.View;
import android.view.View.OnClickListener;
import com.slzhibo.library.model.GuardItemEntity;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$-HFtGUHwdCY3d8p2cFMH-HnnPLQ implements OnClickListener {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ GuardItemEntity f$1;

    public /* synthetic */ -$$Lambda$SLLiveFragment$-HFtGUHwdCY3d8p2cFMH-HnnPLQ(SLLiveFragment sLLiveFragment, GuardItemEntity guardItemEntity) {
        this.f$0 = sLLiveFragment;
        this.f$1 = guardItemEntity;
    }

    public final void onClick(View view) {
        this.f$0.lambda$showGuardListDialog$74$SLLiveFragment(this.f$1, view);
    }
}
