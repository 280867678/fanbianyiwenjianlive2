package com.seven.movie.dialog.view;

import com.seven.movie.commonservice.lvideo.service.OnConfirm;

class LVideoDownView$1$1 implements OnConfirm {
    final /* synthetic */ LVideoDownView$1 this$1;

    LVideoDownView$1$1(LVideoDownView$1 lVideoDownView$1) {
        this.this$1 = lVideoDownView$1;
    }

    public void onConfirm() {
        this.this$1.this$0.mVideoDownloadModelService.onCancelConcat();
        this.this$1.this$0.dismiss();
    }
}
