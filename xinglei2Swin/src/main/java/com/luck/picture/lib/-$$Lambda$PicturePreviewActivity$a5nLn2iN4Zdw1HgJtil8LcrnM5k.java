package com.luck.picture.lib;

import com.luck.picture.lib.listener.OnQueryDataResultListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PicturePreviewActivity$a5nLn2iN4Zdw1HgJtil8LcrnM5k implements OnQueryDataResultListener {
    private final /* synthetic */ PicturePreviewActivity f$0;

    public /* synthetic */ -$$Lambda$PicturePreviewActivity$a5nLn2iN4Zdw1HgJtil8LcrnM5k(PicturePreviewActivity picturePreviewActivity) {
        this.f$0 = picturePreviewActivity;
    }

    public final void onComplete(List list, int i, boolean z) {
        this.f$0.lambda$loadMoreData$2$PicturePreviewActivity(list, i, z);
    }
}
