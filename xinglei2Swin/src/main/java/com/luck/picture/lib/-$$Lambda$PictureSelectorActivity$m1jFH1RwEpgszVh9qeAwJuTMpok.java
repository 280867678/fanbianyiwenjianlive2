package com.luck.picture.lib;

import com.luck.picture.lib.listener.OnQueryDataResultListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PictureSelectorActivity$m1jFH1RwEpgszVh9qeAwJuTMpok implements OnQueryDataResultListener {
    private final /* synthetic */ PictureSelectorActivity f$0;

    public /* synthetic */ -$$Lambda$PictureSelectorActivity$m1jFH1RwEpgszVh9qeAwJuTMpok(PictureSelectorActivity pictureSelectorActivity) {
        this.f$0 = pictureSelectorActivity;
    }

    public final void onComplete(List list, int i, boolean z) {
        this.f$0.lambda$initPageModel$3$PictureSelectorActivity(list, i, z);
    }
}
