package com.seven.movie.dialog.view;

import android.text.Editable;
import android.text.TextWatcher;
import com.common.use.util.ToastUtils;

class CommentInputView$3 implements TextWatcher {
    String oldTextString = "";
    final /* synthetic */ CommentInputView this$0;

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    CommentInputView$3(CommentInputView commentInputView) {
        this.this$0 = commentInputView;
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.oldTextString = charSequence.toString();
    }

    public void afterTextChanged(Editable editable) {
        CharSequence obj = editable.toString();
        boolean z = false;
        if (!this.oldTextString.equals(obj) && Character.codePointCount(obj, 0, obj.length()) > CommentInputView.access$100(this.this$0)) {
            Object obj2 = this.oldTextString;
            this.this$0.commentInput.setText(obj2);
            this.this$0.commentInput.setSelection(obj2.length());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("输入最多");
            stringBuilder.append(CommentInputView.access$100(this.this$0));
            stringBuilder.append("个字");
            ToastUtils.showShort(stringBuilder.toString());
        }
        if (editable.toString().length() > null) {
            z = true;
        }
        this.this$0.tvSend.setSelected(z);
        CommentInputView.access$200(this.this$0, z);
    }
}
