package com.luck.picture.lib;

import com.luck.picture.lib.listener.OnQueryDataResultListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PictureSelectorActivity$pGXWId0a-641n28B0yLL3o_rbYg implements OnQueryDataResultListener {
    private final /* synthetic */ PictureSelectorActivity f$0;
    private final /* synthetic */ long f$1;

    public /* synthetic */ -$$Lambda$PictureSelectorActivity$pGXWId0a-641n28B0yLL3o_rbYg(PictureSelectorActivity pictureSelectorActivity, long j) {
        this.f$0 = pictureSelectorActivity;
        this.f$1 = j;
    }

    public final void onComplete(List list, int i, boolean z) {
        this.f$0.lambda$loadMoreData$1$PictureSelectorActivity(this.f$1, list, i, z);
    }
}
