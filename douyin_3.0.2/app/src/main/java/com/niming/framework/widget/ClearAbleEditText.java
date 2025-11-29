package com.niming.framework.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.niming.framework.C4728R;

/* loaded from: classes2.dex */
public class ClearAbleEditText extends AppCompatEditText {

    /* renamed from: a */
    private static final int f26581a = 0;

    /* renamed from: b */
    private static final int f26582b = 1;

    /* renamed from: c */
    private static final int f26583c = 2;

    /* renamed from: d */
    private static final int f26584d = 3;

    /* renamed from: e */
    private Drawable f26585e;

    public ClearAbleEditText(Context context) {
        super(context);
        m9379a();
    }

    public ClearAbleEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m9379a();
    }

    public ClearAbleEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m9379a();
    }

    /* renamed from: a */
    private void m9379a() {
        this.f26585e = getResources().getDrawable(C4728R.C4729drawable.ic_edit_text_clear);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        setClearIconVisible(hasFocus() && charSequence.length() > 0);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        setClearIconVisible(z && length() > 0);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Drawable drawable;
        if (motionEvent.getAction() == 1 && (drawable = getCompoundDrawables()[2]) != null && motionEvent.getX() <= getWidth() - getPaddingRight() && motionEvent.getX() >= (getWidth() - getPaddingRight()) - drawable.getBounds().width()) {
            setText("");
        }
        return super.onTouchEvent(motionEvent);
    }

    private void setClearIconVisible(boolean z) {
        setCompoundDrawablesWithIntrinsicBounds(getCompoundDrawables()[0], getCompoundDrawables()[1], z ? this.f26585e : null, getCompoundDrawables()[3]);
    }
}
