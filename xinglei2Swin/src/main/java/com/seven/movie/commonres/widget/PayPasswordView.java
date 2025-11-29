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
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;

public class PayPasswordView extends RelativeLayout {
    private static int MAX = 6;
    private EditText editText;
    private InputCompleteListener inputCompleteListener;
    private String inputContent;
    private TextView[] textViews;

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
        View.inflate(getContext(), R$layout.view_pay_password, this);
        this.textViews = new TextView[MAX];
        this.textViews[0] = (TextView) findViewById(R$id.tv_0);
        this.textViews[1] = (TextView) findViewById(R$id.tv_1);
        this.textViews[2] = (TextView) findViewById(R$id.tv_2);
        this.textViews[3] = (TextView) findViewById(R$id.tv_3);
        this.textViews[4] = (TextView) findViewById(R$id.tv_4);
        this.textViews[5] = (TextView) findViewById(R$id.tv_5);
        this.editText = (EditText) findViewById(R$id.edit_text);
        this.editText.setCursorVisible(false);
        setEditTextListener();
    }

    private void setEditTextListener() {
        this.editText.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void afterTextChanged(Editable editable) {
                editable = PayPasswordView.this;
                editable.inputContent = editable.editText.getText().toString();
                int i = 0;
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
                while (i < PayPasswordView.MAX) {
                    if (i < PayPasswordView.this.inputContent.length()) {
                        PayPasswordView.this.textViews[i].setText(String.valueOf(PayPasswordView.this.inputContent.charAt(i)));
                    } else {
                        PayPasswordView.this.textViews[i].setText("");
                    }
                    i++;
                }
            }
        });
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.textViews;
            if (i < textViewArr.length) {
                textViewArr[i].setOnClickListener(new -$$Lambda$PayPasswordView$ousid3Xe6fgn4lkL9dsMWFKo_lc());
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
            View view = this.editText;
            inputMethodManager.showSoftInput(view, view.getText().toString().trim().length());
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
        str = this.editText;
        str.setSelection(str.getText().toString().length() > 0 ? this.editText.getText().toString().length() : 0);
    }

    public void clearData() {
        this.editText.setText("");
    }

    public void setEditTextInputType() {
        this.editText.setVisibility(8);
    }

    public void setPassword(String str) {
        if (this.inputContent.length() < 6) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.inputContent);
            stringBuilder.append(str);
            this.inputContent = stringBuilder.toString();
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
        CharSequence charSequence = "";
        this.inputContent = charSequence;
        int i = 0;
        while (true) {
            TextView[] textViewArr = this.textViews;
            if (i < textViewArr.length) {
                textViewArr[i].setText(charSequence);
                i++;
            } else {
                return;
            }
        }
    }
}
