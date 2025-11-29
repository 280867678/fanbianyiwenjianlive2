package com.seven.movie.im.app.service;

import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class IUploadManager$sendPost$2$1 implements OnConfirm {
    final /* synthetic */ IUploadManager$sendPost$2 this$0;

    IUploadManager$sendPost$2$1(IUploadManager$sendPost$2 iUploadManager$sendPost$2) {
        this.this$0 = iUploadManager$sendPost$2;
    }

    public final void onConfirm() {
        IUploadManager.access$getUploadService$p(this.this$0.this$0).cancelUploadTask();
        IUploadManager.access$getUploadService$p(this.this$0.this$0).deleteAllTask();
        this.this$0.this$0.getPopupWindowService().hiddenUploadLoading();
    }
}
