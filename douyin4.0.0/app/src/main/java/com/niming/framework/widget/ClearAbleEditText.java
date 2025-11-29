package com.niming.framework.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.niming.framework.C5124R;

/* loaded from: classes2.dex */
public class ClearAbleEditText extends AppCompatEditText {

    /* renamed from: a */
    private static final int f28791a = 0;

    /* renamed from: b */
    private static final int f28792b = 1;

    /* renamed from: c */
    private static final int f28793c = 2;

    /* renamed from: d */
    private static final int f28794d = 3;

    /* renamed from: e */
    private Drawable f28795e;

    public ClearAbleEditText(Context context) {
        super(context);
        m11759a();
    }

    public ClearAbleEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11759a();
    }

    public ClearAbleEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m11759a();
    }

    /* renamed from: a */
    private void m11759a() {
        this.f28795e = getResources().getDrawable(C5124R.C5125drawable.ic_edit_text_clear);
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
        setCompoundDrawablesWithIntrinsicBounds(getCompoundDrawables()[0], getCompoundDrawables()[1], z ? this.f28795e : null, getCompoundDrawables()[3]);
    }
}
