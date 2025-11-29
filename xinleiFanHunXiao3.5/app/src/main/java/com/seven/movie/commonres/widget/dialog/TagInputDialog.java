package com.seven.movie.commonres.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.KeyboardUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.dialog.service.TagInputListener;

/* loaded from: classes10.dex */
public class TagInputDialog extends Dialog {
    private Activity mContext;
    private EditText mHEditText;
    private InputMethodManager mInputMethodManager;
    private TagInputListener mTagInputListener;
    private TextView tvSend;

    public TagInputDialog(@NonNull Activity activity) {
        super(activity, C4053R.C4061style.Dialog_base);
        this.mContext = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_tag_input);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        initView();
    }

    private void initView() {
        this.mHEditText = (EditText) findViewById(C4053R.C4058id.editComment);
        this.tvSend = (TextView) findViewById(C4053R.C4058id.tvSend);
        popupInputMethodWindow(this.mHEditText);
        this.mHEditText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.commonres.widget.dialog.TagInputDialog.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z = true;
                TagInputDialog.this.tvSend.setSelected(editable.toString().length() > 0);
                TextView textView = TagInputDialog.this.tvSend;
                if (editable.toString().length() <= 0) {
                    z = false;
                }
                textView.setEnabled(z);
            }
        });
        this.tvSend.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$TagInputDialog$Sw9AevBBzEDa-9O53Yp5jFmOPvU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagInputDialog.this.lambda$initView$0$TagInputDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$TagInputDialog(View view) {
        TagInputListener tagInputListener = this.mTagInputListener;
        if (tagInputListener != null) {
            tagInputListener.getInputData(this.mHEditText.getText().toString());
        }
        dismiss();
    }

    public void showDialog() {
        if (this.mHEditText != null && !KeyboardUtils.isSoftInputVisible(this.mContext)) {
            popupInputMethodWindow(this.mHEditText);
        }
        show();
    }

    private void popupInputMethodWindow(final View view) {
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$TagInputDialog$iRNk9V2N3cPaox5XZ8VJ8YOaEh0
            @Override // java.lang.Runnable
            public final void run() {
                TagInputDialog.this.lambda$popupInputMethodWindow$1$TagInputDialog(view);
            }
        }, 10L);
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
