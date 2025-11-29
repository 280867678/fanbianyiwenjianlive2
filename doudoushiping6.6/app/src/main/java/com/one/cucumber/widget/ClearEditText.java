package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class ClearEditText extends EditText implements TextWatcher, View.OnFocusChangeListener {

    /* renamed from: a */
    private Drawable f36997a;

    /* renamed from: b */
    private AbstractC10868a f36998b;

    /* renamed from: com.one.cucumber.widget.ClearEditText$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10868a {
        /* renamed from: a */
        void m35578a();
    }

    @Override // android.text.TextWatcher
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
        m35579a();
    }

    /* renamed from: a */
    private void m35579a() {
        this.f36997a = getCompoundDrawables()[2];
        if (this.f36997a == null) {
            this.f36997a = getResources().getDrawable(C8607R.C8609drawable.icon_clear_edittext);
        }
        Drawable drawable = this.f36997a;
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.f36997a.getMinimumHeight());
        setClearIconVisible(false);
        setOnFocusChangeListener(this);
        addTextChangedListener(this);
    }

    private void setClearIconVisible(boolean z) {
        setCompoundDrawables(getCompoundDrawables()[0], getCompoundDrawables()[1], z ? this.f36997a : null, getCompoundDrawables()[3]);
        setCompoundDrawablePadding(20);
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        setClearIconVisible(charSequence.length() > 0);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        AbstractC10868a aVar;
        if (editable.toString().trim().length() == 0 && (aVar = this.f36998b) != null) {
            aVar.m35578a();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        boolean z2 = false;
        if (z) {
            if (getText().toString().trim().length() > 0) {
                z2 = true;
            }
            setClearIconVisible(z2);
            return;
        }
        setClearIconVisible(false);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getCompoundDrawables()[2] != null) {
            boolean z = true;
            if (motionEvent.getAction() == 1) {
                if (motionEvent.getX() <= (getWidth() - getPaddingRight()) - this.f36997a.getMinimumWidth() || motionEvent.getX() >= getWidth() - getPaddingRight()) {
                    z = false;
                }
                if (z) {
                    setText("");
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTextClearListener(AbstractC10868a aVar) {
        this.f36998b = aVar;
    }
}
