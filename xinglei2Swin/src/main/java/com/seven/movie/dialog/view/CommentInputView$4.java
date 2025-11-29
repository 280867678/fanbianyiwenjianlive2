package com.seven.movie.dialog.view;

import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.TextView.OnEditorActionListener;
import com.common.use.util.StringUtils;

class CommentInputView$4 implements OnEditorActionListener {
    final /* synthetic */ CommentInputView this$0;

    CommentInputView$4(CommentInputView commentInputView) {
        this.this$0 = commentInputView;
    }

    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 4) {
            i = this.this$0.commentInput.getText().toString();
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - CommentInputView.access$300(this.this$0) < 500) {
                return true;
            }
            CommentInputView.access$302(this.this$0, currentTimeMillis);
            if (StringUtils.isEmpty(i)) {
                return true;
            }
            keyEvent = this.this$0.confirmListener;
            if (keyEvent != null) {
                keyEvent.onConfirm(i);
            }
        }
        return null;
    }
}
