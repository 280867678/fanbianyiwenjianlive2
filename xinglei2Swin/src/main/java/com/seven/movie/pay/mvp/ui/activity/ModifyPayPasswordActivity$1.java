package com.seven.movie.pay.mvp.ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ImageView;

class ModifyPayPasswordActivity$1 implements TextWatcher {
    final /* synthetic */ ModifyPayPasswordActivity this$0;

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    ModifyPayPasswordActivity$1(ModifyPayPasswordActivity modifyPayPasswordActivity) {
        this.this$0 = modifyPayPasswordActivity;
    }

    public void afterTextChanged(Editable editable) {
        int i = 0;
        this.this$0.setSelectBtn(editable.toString().length() > 0);
        ImageView imageView = this.this$0.ivVercodeClose;
        if (editable.toString().length() <= null) {
            i = 8;
        }
        imageView.setVisibility(i);
    }
}
