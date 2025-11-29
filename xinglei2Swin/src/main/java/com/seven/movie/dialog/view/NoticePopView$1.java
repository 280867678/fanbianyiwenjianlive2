package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;

class NoticePopView$1 implements OnClickListener {
    final /* synthetic */ NoticePopView this$0;

    NoticePopView$1(NoticePopView noticePopView) {
        this.this$0 = noticePopView;
    }

    public void onClick(View view) {
        if (NoticePopView.access$000(this.this$0) != null) {
            NoticePopView.access$000(this.this$0).onClose();
        }
        this.this$0.dismiss();
    }
}
