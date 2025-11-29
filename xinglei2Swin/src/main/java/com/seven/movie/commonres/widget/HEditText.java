package com.seven.movie.commonres.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.seven.movie.commonres.R$id;

@SuppressLint({"AppCompatCustomView"})
public class HEditText extends EditText {
    public static final Integer TAG_KEYBOARD_HIDDEN = Integer.valueOf(0);
    public static final Integer TAG_KEYBOARD_SHOW = Integer.valueOf(1);
    private BackListener listener;

    public interface BackListener {
        void back(TextView textView);
    }

    public HEditText(Context context) {
        super(context);
    }

    public HEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setBackListener(BackListener backListener) {
        this.listener = backListener;
    }

    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            i = this.listener;
            if (i != 0) {
                i.back(this);
            }
        }
        return false;
    }

    public void hasKeyboard() {
        setTag(R$id.view_tag_key_keyboard, TAG_KEYBOARD_SHOW);
    }

    public boolean isShowKeyboard() {
        Object tag = getTag(R$id.view_tag_key_keyboard);
        if (tag != null && ((Integer) tag).intValue() == TAG_KEYBOARD_SHOW.intValue()) {
            return true;
        }
        return false;
    }
}
