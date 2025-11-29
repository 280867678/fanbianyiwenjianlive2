package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.util.XPopupUtils;

public class InputConfirmPopupView extends ConfirmPopupView implements OnClickListener {
    OnCancelListener cancelListener;
    EditText et_input;
    OnInputConfirmListener inputConfirmListener;
    public CharSequence inputContent;

    public InputConfirmPopupView(@NonNull Context context) {
        super(context);
    }

    public InputConfirmPopupView bindLayout(int i) {
        this.bindLayoutId = i;
        return this;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.et_input = (EditText) findViewById(R.id.et_input);
        this.et_input.setVisibility(0);
        if (!TextUtils.isEmpty(this.hint)) {
            this.et_input.setHint(this.hint);
        }
        if (!TextUtils.isEmpty(this.inputContent)) {
            this.et_input.setText(this.inputContent);
            this.et_input.setSelection(this.inputContent.length());
        }
        applyPrimary();
    }

    public EditText getEditText() {
        return this.et_input;
    }

    protected void applyPrimary() {
        super.applyPrimaryColor();
        if (this.bindItemLayoutId == 0) {
            XPopupUtils.setCursorDrawableColor(this.et_input, XPopup.getPrimaryColor());
            this.et_input.post(new InputConfirmPopupView$1(this));
        }
    }

    public void setListener(OnInputConfirmListener onInputConfirmListener, OnCancelListener onCancelListener) {
        this.cancelListener = onCancelListener;
        this.inputConfirmListener = onInputConfirmListener;
    }

    public void onClick(View view) {
        if (view == this.tv_cancel) {
            view = this.cancelListener;
            if (view != null) {
                view.onCancel();
            }
            dismiss();
        } else if (view == this.tv_confirm) {
            view = this.inputConfirmListener;
            if (view != null) {
                view.onConfirm(this.et_input.getText().toString().trim());
            }
            if (this.popupInfo.autoDismiss.booleanValue() != null) {
                dismiss();
            }
        }
    }
}
