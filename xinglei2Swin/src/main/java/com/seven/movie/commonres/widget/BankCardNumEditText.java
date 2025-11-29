package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.slzhibo.library.utils.ConstantUtils;

public class BankCardNumEditText extends AppCompatEditText {
    private OnWatcherListener onClickListener;

    class BankCardNumWatcher implements TextWatcher {
        int beforeTextLength = 0;
        private StringBuffer buffer = new StringBuffer();
        boolean isChanged = false;
        int konggeNumberB = 0;
        int location = 0;
        int onTextLength = 0;
        private char[] tempChar;

        BankCardNumWatcher() {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.onTextLength = charSequence.length();
            this.buffer.append(charSequence.toString());
            charSequence = this.onTextLength;
            if (charSequence != this.beforeTextLength && charSequence > 3) {
                if (this.isChanged == null) {
                    this.isChanged = true;
                    return;
                }
            }
            this.isChanged = null;
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.beforeTextLength = charSequence.length();
            i2 = 0;
            if (this.buffer.length() > 0) {
                i = this.buffer;
                i.delete(0, i.length());
            }
            this.konggeNumberB = 0;
            while (i2 < charSequence.length()) {
                if (charSequence.charAt(i2) == 32) {
                    this.konggeNumberB++;
                }
                i2++;
            }
        }

        public void afterTextChanged(Editable editable) {
            boolean z = false;
            if (this.isChanged != null) {
                this.location = BankCardNumEditText.this.getSelectionEnd();
                editable = null;
                while (editable < this.buffer.length()) {
                    if (this.buffer.charAt(editable) == ' ') {
                        this.buffer.deleteCharAt(editable);
                    } else {
                        editable++;
                    }
                }
                editable = null;
                int i = 0;
                while (editable < this.buffer.length()) {
                    if (editable == 4 || editable == 9 || editable == 14 || editable == 19) {
                        this.buffer.insert(editable, ' ');
                        i++;
                    }
                    editable++;
                }
                editable = this.konggeNumberB;
                if (i > editable) {
                    this.location += i - editable;
                }
                this.tempChar = new char[this.buffer.length()];
                editable = this.buffer;
                editable.getChars(0, editable.length(), this.tempChar, 0);
                editable = this.buffer.toString();
                if (this.location > editable.length()) {
                    this.location = editable.length();
                } else if (this.location < 0) {
                    this.location = 0;
                }
                BankCardNumEditText.this.setText(editable);
                Selection.setSelection(BankCardNumEditText.this.getText(), this.location);
                this.isChanged = false;
            }
            if (BankCardNumEditText.this.onClickListener != null) {
                editable = BankCardNumEditText.this.onClickListener;
                if (BankCardNumEditText.this.getTextWithoutSpace().length() > 0) {
                    z = true;
                }
                editable.setSelectListener(z);
            }
        }
    }

    public interface OnWatcherListener {
        void setSelectListener(boolean z);
    }

    public BankCardNumEditText(Context context) {
        super(context);
        addTextChangedListener(new BankCardNumWatcher());
    }

    public BankCardNumEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        addTextChangedListener(new BankCardNumWatcher());
    }

    public String getTextWithoutSpace() {
        Object obj = super.getText().toString();
        CharSequence charSequence = "";
        if (TextUtils.isEmpty(obj)) {
            return charSequence;
        }
        return obj.replace(ConstantUtils.PLACEHOLDER_STR_ONE, charSequence);
    }

    public void setTextOnClickListener(OnWatcherListener onWatcherListener) {
        this.onClickListener = onWatcherListener;
    }
}
