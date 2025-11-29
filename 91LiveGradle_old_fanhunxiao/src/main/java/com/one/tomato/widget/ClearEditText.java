package com.one.tomato.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.totfq.liverr.R;

public class ClearEditText extends EditText implements View.OnFocusChangeListener, TextWatcher {
    private Drawable mClearDrawable;
    private OnTextClearListener onTextClearListener;

    public interface OnTextClearListener {
        void onTextClear();
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public ClearEditText(Context context) {
        this(context, null);
    }

    public ClearEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842862);
    }

    public ClearEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initialize();
    }

    private void initialize() {
        this.mClearDrawable = getCompoundDrawables()[2];
        if (this.mClearDrawable == null) {
            this.mClearDrawable = getResources().getDrawable(R.drawable.icon_clear_edittext);
        }
        Drawable drawable = this.mClearDrawable;
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.mClearDrawable.getMinimumHeight());
        setClearIconVisible(false);
        setOnFocusChangeListener(this);
        addTextChangedListener(this);
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setClearIconVisible(z);
    }

    private void setClearIconVisible(boolean z) {
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], z ? this.mClearDrawable : null, getCompoundDrawables()[3]);
        setCompoundDrawablePadding(20);
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int length = charSequence.length();
        if (isEnabled()) {
            setClearIconVisible(length > 0);
        }
    }

    public void afterTextChanged(Editable editable) {
        OnTextClearListener onTextClearListener2;
        if (editable.toString().trim().length() == 0 && (onTextClearListener2 = this.onTextClearListener) != null) {
            onTextClearListener2.onTextClear();
        }
    }

    public void onFocusChange(View view, boolean z) {
        boolean z2 = false;
        if (z) {
            int length = getText().toString().trim().length();
            if (isEnabled()) {
                if (length > 0) {
                    z2 = true;
                }
                setClearIconVisible(z2);
                return;
            }
            return;
        }
        setClearIconVisible(false);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getCompoundDrawables()[2] != null) {
            boolean z = true;
            if (motionEvent.getAction() == 1) {
                if (motionEvent.getX() <= ((float) ((getWidth() - getPaddingRight()) - this.mClearDrawable.getMinimumWidth())) || motionEvent.getX() >= ((float) (getWidth() - getPaddingRight()))) {
                    z = false;
                }
                if (z) {
                    setText("");
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTextClearListener(OnTextClearListener onTextClearListener2) {
        this.onTextClearListener = onTextClearListener2;
    }
}
