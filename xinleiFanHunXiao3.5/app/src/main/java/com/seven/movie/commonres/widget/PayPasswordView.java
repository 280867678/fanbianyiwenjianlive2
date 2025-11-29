package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.Utils;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class PayPasswordView extends RelativeLayout {
    private static int MAX = 6;
    private EditText editText;
    private InputCompleteListener inputCompleteListener;
    private String inputContent;
    private TextView[] textViews;

    /* loaded from: classes10.dex */
    public interface InputCompleteListener {
        void inputComplete();

        void invalidContent();
    }

    public PayPasswordView(@NonNull Context context) {
        this(context, null);
    }

    public PayPasswordView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PayPasswordView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.inputContent = "";
        View.inflate(getContext(), C4053R.C4060layout.view_pay_password, this);
        this.textViews = new TextView[MAX];
        this.textViews[0] = (TextView) findViewById(C4053R.C4058id.tv_0);
        this.textViews[1] = (TextView) findViewById(C4053R.C4058id.tv_1);
        this.textViews[2] = (TextView) findViewById(C4053R.C4058id.tv_2);
        this.textViews[3] = (TextView) findViewById(C4053R.C4058id.tv_3);
        this.textViews[4] = (TextView) findViewById(C4053R.C4058id.tv_4);
        this.textViews[5] = (TextView) findViewById(C4053R.C4058id.tv_5);
        this.editText = (EditText) findViewById(C4053R.C4058id.edit_text);
        this.editText.setCursorVisible(false);
        setEditTextListener();
    }

    private void setEditTextListener() {
        this.editText.addTextChangedListener(new TextWatcher() { // from class: com.seven.movie.commonres.widget.PayPasswordView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                PayPasswordView payPasswordView = PayPasswordView.this;
                payPasswordView.inputContent = payPasswordView.editText.getText().toString();
                if (PayPasswordView.this.inputContent.length() > PayPasswordView.MAX) {
                    PayPasswordView.this.editText.setText(PayPasswordView.this.inputContent.substring(0, 6));
                    PayPasswordView.this.editText.setSelection(PayPasswordView.this.inputContent.length());
                    return;
                }
                if (PayPasswordView.this.inputCompleteListener != null) {
                    if (PayPasswordView.this.inputContent.length() >= PayPasswordView.MAX) {
                        PayPasswordView.this.inputCompleteListener.inputComplete();
                    } else {
                        PayPasswordView.this.inputCompleteListener.invalidContent();
                    }
                }
                for (int i = 0; i < PayPasswordView.MAX; i++) {
                    if (i < PayPasswordView.this.inputContent.length()) {
                        PayPasswordView.this.textViews[i].setText(String.valueOf(PayPasswordView.this.inputContent.charAt(i)));
                    } else {
                        PayPasswordView.this.textViews[i].setText("");
                    }
                }
            }
        });
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.textViews;
            if (i < textViewArr.length) {
                textViewArr[i].setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$PayPasswordView$ousid3Xe6fgn4lkL9dsMWFKo_lc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PayPasswordView.this.lambda$setEditTextListener$0$PayPasswordView(view);
                    }
                });
                i++;
            } else {
                return;
            }
        }
    }

    public /* synthetic */ void lambda$setEditTextListener$0$PayPasswordView(View view) {
        showSoftInputFromWindow();
    }

    public void showSoftInputFromWindow() {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.getApp().getSystemService("input_method");
        if (inputMethodManager != null) {
            this.editText.setFocusable(true);
            this.editText.setFocusableInTouchMode(true);
            this.editText.requestFocus();
            EditText editText = this.editText;
            inputMethodManager.showSoftInput(editText, editText.getText().toString().trim().length());
        }
    }

    public void setInputCompleteListener(InputCompleteListener inputCompleteListener) {
        this.inputCompleteListener = inputCompleteListener;
    }

    public String getEditContent() {
        return this.inputContent;
    }

    public void setEditText(String str) {
        this.editText.setText(str);
        EditText editText = this.editText;
        editText.setSelection(editText.getText().toString().length() > 0 ? this.editText.getText().toString().length() : 0);
    }

    public void clearData() {
        this.editText.setText("");
    }

    public void setEditTextInputType() {
        this.editText.setVisibility(8);
    }

    public void setPassword(String str) {
        if (this.inputContent.length() < 6) {
            this.inputContent += str;
            this.textViews[this.inputContent.length() - 1].setText("*");
            if (this.inputContent.length() == 6 && this.inputCompleteListener != null) {
                if (this.inputContent.length() >= MAX) {
                    this.inputCompleteListener.inputComplete();
                } else {
                    this.inputCompleteListener.invalidContent();
                }
            }
        }
    }

    public void removePass() {
        if (this.inputContent.length() > 0) {
            this.textViews[this.inputContent.length() - 1].setText("");
            String str = this.inputContent;
            this.inputContent = str.substring(0, str.length() - 1);
        }
    }

    public void ClearAllInput() {
        this.inputContent = "";
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.textViews;
            if (i < textViewArr.length) {
                textViewArr[i].setText("");
                i++;
            } else {
                return;
            }
        }
    }
}
