package com.seven.movie.dialog.view;

import android.text.Editable;
import android.text.TextWatcher;

class VerificationView$1 implements TextWatcher {
    final /* synthetic */ VerificationView this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    VerificationView$1(VerificationView verificationView) {
        this.this$0 = verificationView;
    }

    public void afterTextChanged(Editable editable) {
        this.this$0.setSelectBtn(editable.toString().length() > null ? true : null);
    }
}
