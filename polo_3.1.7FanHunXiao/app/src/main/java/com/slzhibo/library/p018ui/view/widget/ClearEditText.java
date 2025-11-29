package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p001v4.content.ContextCompat;
import android.support.p001v4.graphics.drawable.DrawableCompat;
import android.support.p004v7.widget.AppCompatEditText;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.slzhibo.library.R$drawable;

/* renamed from: com.slzhibo.library.ui.view.widget.ClearEditText */
/* loaded from: classes2.dex */
public class ClearEditText extends AppCompatEditText implements View.OnTouchListener, View.OnFocusChangeListener, TextWatcher {

    /* renamed from: b */
    public Drawable f8086b;

    /* renamed from: c */
    public final Context f8087c;

    /* renamed from: d */
    public View.OnFocusChangeListener f8088d;

    /* renamed from: e */
    public View.OnTouchListener f8089e;

    public ClearEditText(Context context) {
        super(context);
        this.f8087c = context;
        m14376a(context);
    }

    private void setClearIconVisible(boolean z) {
        this.f8086b.setVisible(z, false);
        Drawable[] compoundDrawables = getCompoundDrawables();
        setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], z ? this.f8086b : null, compoundDrawables[3]);
    }

    /* renamed from: a */
    public final void m14376a(Context context) {
        Drawable drawable = ContextCompat.getDrawable(context, R$drawable.fq_ic_et_close);
        if (drawable != null) {
            Drawable wrap = DrawableCompat.wrap(drawable);
            DrawableCompat.setTint(wrap, getCurrentHintTextColor());
            this.f8086b = wrap;
            Drawable drawable2 = this.f8086b;
            drawable2.setBounds(0, 0, drawable2.getIntrinsicHeight(), this.f8086b.getIntrinsicHeight());
        }
        setClearIconVisible(false);
        super.setOnTouchListener(this);
        super.setOnFocusChangeListener(this);
        addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        boolean z2 = false;
        if (z) {
            if (getText().length() > 0) {
                z2 = true;
            }
            setClearIconVisible(z2);
        } else {
            m14375a(this.f8087c, view);
            setClearIconVisible(false);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f8088d;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (isFocused()) {
            setClearIconVisible(charSequence.length() > 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        if (!this.f8086b.isVisible() || x <= (getWidth() - getPaddingRight()) - this.f8086b.getIntrinsicWidth()) {
            View.OnTouchListener onTouchListener = this.f8089e;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
        if (motionEvent.getAction() == 1) {
            setError(null);
            setText("");
        }
        return true;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f8088d = onFocusChangeListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f8089e = onTouchListener;
    }

    public ClearEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8087c = context;
        m14376a(context);
    }

    public ClearEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8087c = context;
        m14376a(context);
    }

    /* renamed from: a */
    public final void m14375a(Context context, View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
