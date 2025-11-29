package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;

class LVideoDownView$1 implements OnClickListener {
    final /* synthetic */ LVideoDownView this$0;

    LVideoDownView$1(LVideoDownView lVideoDownView) {
        this.this$0 = lVideoDownView;
    }

    public void onClick(View view) {
        LVideoDownView.access$200(this.this$0).cancelUploadView(LVideoDownView.access$000(this.this$0), "确定取消下载视频？", new LVideoDownView$1$1(this), new LVideoDownView$1$2(this));
    }
}
