package com.slzhibo.library.ui.activity.live;

import com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.OnLiveActionListener;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$SLLiveFragment$sRfdGZ6eEZYN0NU901s9Eb6Npwk implements OnLiveActionListener {
    private final /* synthetic */ SLLiveFragment f$0;
    private final /* synthetic */ String f$1;
    private final /* synthetic */ String f$2;

    public /* synthetic */ -$$Lambda$SLLiveFragment$sRfdGZ6eEZYN0NU901s9Eb6Npwk(SLLiveFragment sLLiveFragment, String str, String str2) {
        this.f$0 = sLLiveFragment;
        this.f$1 = str;
        this.f$2 = str2;
    }

    public final void onLiveAction(int i, boolean z) {
        this.f$0.lambda$showSuperControlPermissionDialog$53$SLLiveFragment(this.f$1, this.f$2, i, z);
    }
}
