package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class UpLoadVideoView$2 extends HOnClickListener {
    final /* synthetic */ UpLoadVideoView this$0;

    UpLoadVideoView$2(UpLoadVideoView upLoadVideoView) {
        this.this$0 = upLoadVideoView;
    }

    public void onMultiClick(View view) {
        this.this$0.showVideo(false);
        UpLoadVideoView.access$002(this.this$0, false);
        if (UpLoadVideoView.access$100(this.this$0) != null) {
            UpLoadVideoView.access$100(this.this$0).isShowVideo(false);
        }
    }
}
