package com.seven.movie.im.app.service;

import com.seven.movie.commonservice.dialog.service.OnSelect;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "select"}, k = 3, mv = {1, 4, 0})
final class IUploadManager$addImageOrVideo$1 implements OnSelect {
    final /* synthetic */ IUploadManager this$0;

    IUploadManager$addImageOrVideo$1(IUploadManager iUploadManager) {
        this.this$0 = iUploadManager;
    }

    public final void select(int i) {
        i = i == 0 ? 1 : 2;
        IUploadManager iUploadManager = this.this$0;
        iUploadManager.showPostFileView(iUploadManager.getPhoneMedia(), i);
    }
}
