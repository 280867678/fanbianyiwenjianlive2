package com.seven.movie.commonres.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.KeyboardUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonservice.dialog.service.TagInputListener;

public class TagInputDialog extends Dialog {
    private Activity mContext;
    private EditText mHEditText;
    private InputMethodManager mInputMethodManager;
    private TagInputListener mTagInputListener;
    private TextView tvSend;

    public TagInputDialog(@NonNull Activity activity) {
        super(activity, R$style.Dialog_base);
        this.mContext = activity;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_tag_input);
        bundle = getWindow();
        LayoutParams attributes = bundle.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        bundle.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        initView();
    }

    private void initView() {
        this.mHEditText = (EditText) findViewById(R$id.editComment);
        this.tvSend = (TextView) findViewById(R$id.tvSend);
        popupInputMethodWindow(this.mHEditText);
        this.mHEditText.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void afterTextChanged(Editable editable) {
                boolean z = true;
                TagInputDialog.this.tvSend.setSelected(editable.toString().length() > 0);
                TextView access$000 = TagInputDialog.this.tvSend;
                if (editable.toString().length() <= null) {
                    z = false;
                }
                access$000.setEnabled(z);
            }
        });
        this.tvSend.setOnClickListener(new -$$Lambda$TagInputDialog$Sw9AevBBzEDa-9O53Yp5jFmOPvU());
    }

    public /* synthetic */ void lambda$initView$0$TagInputDialog(View view) {
        view = this.mTagInputListener;
        if (view != null) {
            view.getInputData(this.mHEditText.getText().toString());
        }
        dismiss();
    }

    public void showDialog() {
        if (!(this.mHEditText == null || KeyboardUtils.isSoftInputVisible(this.mContext))) {
            popupInputMethodWindow(this.mHEditText);
        }
        show();
    }

    private void popupInputMethodWindow(View view) {
        new Handler().postDelayed(new -$$Lambda$TagInputDialog$iRNk9V2N3cPaox5XZ8VJ8YOaEh0(this, view), 10);
    }

    public /* synthetic */ void lambda$popupInputMethodWindow$1$TagInputDialog(View view) {
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        this.mInputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        this.mInputMethodManager.toggleSoftInput(0, 2);
    }

    public void setTagInputListener(TagInputListener tagInputListener) {
        this.mTagInputListener = tagInputListener;
    }
}
