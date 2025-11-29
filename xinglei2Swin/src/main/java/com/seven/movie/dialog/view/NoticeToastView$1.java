package com.seven.movie.dialog.view;

import android.view.View;
import com.hjq.xtoast.XToast;
import com.hjq.xtoast.XToast.OnClickListener;

class NoticeToastView$1 implements OnClickListener<View> {
    final /* synthetic */ NoticeToastView this$0;

    NoticeToastView$1(NoticeToastView noticeToastView) {
        this.this$0 = noticeToastView;
    }

    public void onClick(XToast<?> xToast, View view) {
        if (NoticeToastView.access$000(this.this$0) != null) {
            NoticeToastView.access$000(this.this$0).onClick(view);
        }
        this.this$0.hiddenToast();
    }
}
