package com.one.tomato.thirdpart.emotion;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import p123sj.keyboard.interfaces.EmoticonFilter;

public class EmotionEditText extends EditText {
    private static final int ID_PASTE = 16908322;
    private List<EmoticonFilter> mFilterList;
    OnBackKeyClickListener onBackKeyClickListener;
    OnSizeChangedListener onSizeChangedListener;

    public interface OnBackKeyClickListener {
        void onBackKeyClick();
    }

    public interface OnSizeChangedListener {
        void onSizeChanged(int i, int i2, int i3, int i4);
    }

    public EmotionEditText(Context context) {
        this(context, null);
    }

    public EmotionEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmotionEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        addEmoticonFilter();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            setText(getText().toString());
            super.onMeasure(i, i2);
        }
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        OnSizeChangedListener onSizeChangedListener2;
        super.onSizeChanged(i, i2, i3, i4);
        if (i4 > 0 && (onSizeChangedListener2 = this.onSizeChangedListener) != null) {
            onSizeChangedListener2.onSizeChanged(i, i2, i3, i4);
        }
    }

    public void setGravity(int i) {
        try {
            super.setGravity(i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            setText(getText().toString());
            super.setGravity(i);
        }
    }

    @Override // android.widget.TextView, android.widget.EditText
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        try {
            super.setText(charSequence, bufferType);
        } catch (ArrayIndexOutOfBoundsException unused) {
            setText(charSequence.toString());
        }
    }

    /* access modifiers changed from: protected */
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        List<EmoticonFilter> list = this.mFilterList;
        if (list != null) {
            for (EmoticonFilter emoticonFilter : list) {
                emoticonFilter.filter(this, charSequence, i, i2, i3);
            }
        }
    }

    public void addEmoticonFilter() {
        if (this.mFilterList == null) {
            this.mFilterList = new ArrayList();
        }
        this.mFilterList.add(new EmotionEditFilter());
    }

    public void removedEmoticonFilter(EmoticonFilter emoticonFilter) {
        List<EmoticonFilter> list = this.mFilterList;
        if (list != null && list.contains(emoticonFilter)) {
            this.mFilterList.remove(emoticonFilter);
        }
    }

    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        OnBackKeyClickListener onBackKeyClickListener2 = this.onBackKeyClickListener;
        if (onBackKeyClickListener2 != null) {
            onBackKeyClickListener2.onBackKeyClick();
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public boolean onTextContextMenuItem(int i) {
        if (i == ID_PASTE) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    public void setOnBackKeyClickListener(OnBackKeyClickListener onBackKeyClickListener2) {
        this.onBackKeyClickListener = onBackKeyClickListener2;
    }

    public void setOnSizeChangedListener(OnSizeChangedListener onSizeChangedListener2) {
        this.onSizeChangedListener = onSizeChangedListener2;
    }
}
