package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes10.dex */
public class BankCardNumEditText extends AppCompatEditText {
    private OnWatcherListener onClickListener;

    /* loaded from: classes10.dex */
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
        String obj = super.getText().toString();
        return TextUtils.isEmpty(obj) ? "" : obj.replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
    }

    public void setTextOnClickListener(OnWatcherListener onWatcherListener) {
        this.onClickListener = onWatcherListener;
    }

    /* loaded from: classes10.dex */
    class BankCardNumWatcher implements TextWatcher {
        private char[] tempChar;
        int beforeTextLength = 0;
        int onTextLength = 0;
        boolean isChanged = false;
        int location = 0;
        private StringBuffer buffer = new StringBuffer();
        int konggeNumberB = 0;

        BankCardNumWatcher() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.onTextLength = charSequence.length();
            this.buffer.append(charSequence.toString());
            int i4 = this.onTextLength;
            if (i4 == this.beforeTextLength || i4 <= 3 || this.isChanged) {
                this.isChanged = false;
            } else {
                this.isChanged = true;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.beforeTextLength = charSequence.length();
            if (this.buffer.length() > 0) {
                StringBuffer stringBuffer = this.buffer;
                stringBuffer.delete(0, stringBuffer.length());
            }
            this.konggeNumberB = 0;
            for (int i4 = 0; i4 < charSequence.length(); i4++) {
                if (charSequence.charAt(i4) == ' ') {
                    this.konggeNumberB++;
                }
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z = false;
            if (this.isChanged) {
                this.location = BankCardNumEditText.this.getSelectionEnd();
                int i = 0;
                while (i < this.buffer.length()) {
                    if (this.buffer.charAt(i) == ' ') {
                        this.buffer.deleteCharAt(i);
                    } else {
                        i++;
                    }
                }
                int i2 = 0;
                for (int i3 = 0; i3 < this.buffer.length(); i3++) {
                    if (i3 == 4 || i3 == 9 || i3 == 14 || i3 == 19) {
                        this.buffer.insert(i3, ' ');
                        i2++;
                    }
                }
                int i4 = this.konggeNumberB;
                if (i2 > i4) {
                    this.location += i2 - i4;
                }
                this.tempChar = new char[this.buffer.length()];
                StringBuffer stringBuffer = this.buffer;
                stringBuffer.getChars(0, stringBuffer.length(), this.tempChar, 0);
                String stringBuffer2 = this.buffer.toString();
                if (this.location > stringBuffer2.length()) {
                    this.location = stringBuffer2.length();
                } else if (this.location < 0) {
                    this.location = 0;
                }
                BankCardNumEditText.this.setText(stringBuffer2);
                Selection.setSelection(BankCardNumEditText.this.getText(), this.location);
                this.isChanged = false;
            }
            if (BankCardNumEditText.this.onClickListener != null) {
                OnWatcherListener onWatcherListener = BankCardNumEditText.this.onClickListener;
                if (BankCardNumEditText.this.getTextWithoutSpace().length() > 0) {
                    z = true;
                }
                onWatcherListener.setSelectListener(z);
            }
        }
    }
}
