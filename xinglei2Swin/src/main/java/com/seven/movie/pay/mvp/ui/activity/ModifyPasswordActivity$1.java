package com.seven.movie.pay.mvp.ui.activity;

import com.seven.movie.commonres.widget.PayPasswordView.InputCompleteListener;

class ModifyPasswordActivity$1 implements InputCompleteListener {
    final /* synthetic */ ModifyPasswordActivity this$0;

    ModifyPasswordActivity$1(ModifyPasswordActivity modifyPasswordActivity) {
        this.this$0 = modifyPasswordActivity;
    }

    public void inputComplete() {
        this.this$0.setSelectBtn(true);
    }

    public void invalidContent() {
        this.this$0.setSelectBtn(false);
    }
}
