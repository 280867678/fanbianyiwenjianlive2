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
class View$OnKeyListenerC5136g implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* renamed from: a */
    private final ChipTextInputComboView f19780a;

    /* renamed from: b */
    private final ChipTextInputComboView f19781b;

    /* renamed from: c */
    private final C5132d f19782c;

    /* renamed from: d */
    private boolean f19783d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnKeyListenerC5136g(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, C5132d c5132d) {
        this.f19780a = chipTextInputComboView;
        this.f19781b = chipTextInputComboView2;
        this.f19782c = c5132d;
    }

    /* renamed from: b */
    private void m9444b(int i) {
        boolean z = true;
        this.f19781b.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19780a;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        this.f19782c.f19770f = i;
    }

    /* renamed from: c */
    private boolean m9443c(int i, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (!(i >= 7 && i <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2)) {
            return false;
        }
        m9444b(12);
        return true;
    }

    /* renamed from: d */
    private boolean m9442d(int i, KeyEvent keyEvent, EditText editText) {
        if (i == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            m9444b(10);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m9445a() {
        TextInputLayout m9531e = this.f19780a.m9531e();
        TextInputLayout m9531e2 = this.f19781b.m9531e();
        EditText editText = m9531e.getEditText();
        EditText editText2 = m9531e2.getEditText();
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
            m9444b(12);
        }
        return z;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.f19783d) {
            return false;
        }
        this.f19783d = true;
        EditText editText = (EditText) view;
        boolean m9442d = this.f19782c.f19770f == 12 ? m9442d(i, keyEvent, editText) : m9443c(i, keyEvent, editText);
        this.f19783d = false;
        return m9442d;
    }
}
