package com.seven.movie.commonres.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import com.seven.movie.commonres.C4053R;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes10.dex */
public class HEditText extends EditText {
    public static final Integer TAG_KEYBOARD_HIDDEN = 0;
    public static final Integer TAG_KEYBOARD_SHOW = 1;
    private BackListener listener;

    /* loaded from: classes10.dex */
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

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        BackListener backListener;
        if (i != 4 || keyEvent.getAction() != 1 || (backListener = this.listener) == null) {
            return false;
        }
        backListener.back(this);
        return false;
    }

    public void hasKeyboard() {
        setTag(C4053R.C4058id.view_tag_key_keyboard, TAG_KEYBOARD_SHOW);
    }

    public boolean isShowKeyboard() {
        Object tag = getTag(C4053R.C4058id.view_tag_key_keyboard);
        return tag != null && ((Integer) tag).intValue() == TAG_KEYBOARD_SHOW.intValue();
    }
}
