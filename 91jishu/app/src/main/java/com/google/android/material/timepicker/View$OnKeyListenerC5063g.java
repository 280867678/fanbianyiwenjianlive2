package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: com.google.android.material.timepicker.g */
/* loaded from: classes.dex */
class View$OnKeyListenerC5063g implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* renamed from: a */
    private final ChipTextInputComboView f19607a;

    /* renamed from: b */
    private final ChipTextInputComboView f19608b;

    /* renamed from: c */
    private final C5059d f19609c;

    /* renamed from: d */
    private boolean f19610d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnKeyListenerC5063g(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, C5059d c5059d) {
        this.f19607a = chipTextInputComboView;
        this.f19608b = chipTextInputComboView2;
        this.f19609c = c5059d;
    }

    /* renamed from: b */
    private void m8534b(int i) {
        boolean z = true;
        this.f19608b.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19607a;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        this.f19609c.f19597f = i;
    }

    /* renamed from: c */
    private boolean m8533c(int i, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (!(i >= 7 && i <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2)) {
            return false;
        }
        m8534b(12);
        return true;
    }

    /* renamed from: d */
    private boolean m8532d(int i, KeyEvent keyEvent, EditText editText) {
        if (i == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            m8534b(10);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m8535a() {
        TextInputLayout m8621e = this.f19607a.m8621e();
        TextInputLayout m8621e2 = this.f19608b.m8621e();
        EditText editText = m8621e.getEditText();
        EditText editText2 = m8621e2.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean z = i == 5;
        if (z) {
            m8534b(12);
        }
        return z;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.f19610d) {
            return false;
        }
        this.f19610d = true;
        EditText editText = (EditText) view;
        boolean m8532d = this.f19609c.f19597f == 12 ? m8532d(i, keyEvent, editText) : m8533c(i, keyEvent, editText);
        this.f19610d = false;
        return m8532d;
    }
}
