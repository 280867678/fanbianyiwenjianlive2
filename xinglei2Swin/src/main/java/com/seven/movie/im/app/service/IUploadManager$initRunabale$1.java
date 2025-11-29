package com.seven.movie.im.app.service;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class IUploadManager$initRunabale$1 implements Runnable {
    final /* synthetic */ IUploadManager this$0;

    IUploadManager$initRunabale$1(IUploadManager iUploadManager) {
        this.this$0 = iUploadManager;
    }

    public final void run() {
        this.this$0.getUploadService().setListener(new IUploadManager$initRunabale$1$1(this));
    }
}
