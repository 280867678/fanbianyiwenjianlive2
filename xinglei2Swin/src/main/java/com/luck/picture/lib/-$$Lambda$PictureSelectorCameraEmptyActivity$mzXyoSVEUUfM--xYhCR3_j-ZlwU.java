package com.luck.picture.lib;

import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnCallbackListener;
import java.util.List;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU implements OnCallbackListener {
    private final /* synthetic */ PictureSelectorCameraEmptyActivity f$0;
    private final /* synthetic */ List f$1;

    public /* synthetic */ -$$Lambda$PictureSelectorCameraEmptyActivity$mzXyoSVEUUfM--xYhCR3_j-ZlwU(PictureSelectorCameraEmptyActivity pictureSelectorCameraEmptyActivity, List list) {
        this.f$0 = pictureSelectorCameraEmptyActivity;
        this.f$1 = list;
    }

    public final void onCall(Object obj) {
        this.f$0.lambda$singleCropHandleResult$0$PictureSelectorCameraEmptyActivity(this.f$1, (LocalMedia) obj);
    }
}
