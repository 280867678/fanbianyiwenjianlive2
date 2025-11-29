package com.seven.movie.dialog.view;

import android.view.MotionEvent;
import android.view.View;
import com.hjq.xtoast.XToast;
import com.hjq.xtoast.XToast.OnTouchListener;

class NoticeToastView$2 implements OnTouchListener {
    final /* synthetic */ NoticeToastView this$0;

    NoticeToastView$2(NoticeToastView noticeToastView) {
        this.this$0 = noticeToastView;
    }

    public boolean onTouch(XToast xToast, View view, MotionEvent motionEvent) {
        xToast = (int) motionEvent.getX();
        view = (int) motionEvent.getY();
        motionEvent = motionEvent.getAction();
        if (motionEvent == null) {
            NoticeToastView.access$102(this.this$0, xToast);
            NoticeToastView.access$202(this.this$0, view);
        } else if (motionEvent == 2) {
            NoticeToastView.access$100(this.this$0);
            if (Math.abs(view - NoticeToastView.access$200(this.this$0)) > 50) {
                NoticeToastView.access$102(this.this$0, 0);
                NoticeToastView.access$202(this.this$0, 0);
                NoticeToastView.access$300(this.this$0).cancel();
            }
        }
        return false;
    }
}
