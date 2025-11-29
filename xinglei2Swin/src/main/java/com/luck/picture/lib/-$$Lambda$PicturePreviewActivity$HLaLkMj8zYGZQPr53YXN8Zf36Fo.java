package com.luck.picture.lib;

import com.luck.picture.lib.listener.OnQueryDataResultListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PicturePreviewActivity$HLaLkMj8zYGZQPr53YXN8Zf36Fo implements OnQueryDataResultListener {
    private final /* synthetic */ PicturePreviewActivity f$0;

    public /* synthetic */ -$$Lambda$PicturePreviewActivity$HLaLkMj8zYGZQPr53YXN8Zf36Fo(PicturePreviewActivity picturePreviewActivity) {
        this.f$0 = picturePreviewActivity;
    }

    public final void onComplete(List list, int i, boolean z) {
        this.f$0.lambda$loadData$1$PicturePreviewActivity(list, i, z);
    }
}
