package com.seven.movie.dialog.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/dialog/view/NoticeView$init$2", "Landroid/view/View$OnTouchListener;", "onTouch", "", "view", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class NoticeView$init$2 implements OnTouchListener {
    final /* synthetic */ NoticeView this$0;

    NoticeView$init$2(NoticeView noticeView) {
        this.this$0 = noticeView;
    }

    public boolean onTouch(@Nullable View view, @Nullable MotionEvent motionEvent) {
        Integer num = null;
        Integer valueOf = motionEvent != null ? Integer.valueOf((int) motionEvent.getX()) : null;
        Integer valueOf2 = motionEvent != null ? Integer.valueOf((int) motionEvent.getY()) : null;
        if (motionEvent != null) {
            num = Integer.valueOf(motionEvent.getAction());
        }
        int i = 0;
        if (num != null) {
            if (num.intValue() == 0) {
                this.this$0.setLastX(valueOf != null ? valueOf.intValue() : 0);
                view = this.this$0;
                if (valueOf2 != null) {
                    i = valueOf2.intValue();
                }
                view.setLastY(i);
                return true;
            }
        }
        if (num != null) {
            if (num.intValue() == 2) {
                if (valueOf != null) {
                    valueOf.intValue();
                } else {
                    this.this$0.getLastX();
                }
                if (Math.abs(valueOf2 != null ? valueOf2.intValue() : 0 - this.this$0.getLastY()) > 50) {
                    this.this$0.setLastX(0);
                    this.this$0.setLastY(0);
                    this.this$0.setMoveDismiss(true);
                    this.this$0.dismiss();
                }
                return true;
            }
        }
        if (num != null) {
            if (num.intValue() == 1) {
                if (this.this$0.isMoveDismiss()) {
                    this.this$0.setMoveDismiss(false);
                } else {
                    OnClickListener onMClickListener = this.this$0.getOnMClickListener();
                    if (onMClickListener != null) {
                        onMClickListener.onClick(view);
                    }
                }
            }
        }
        return true;
    }
}
