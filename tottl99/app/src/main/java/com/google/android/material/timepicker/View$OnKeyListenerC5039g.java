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
class View$OnKeyListenerC5039g implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* renamed from: a */
    private final ChipTextInputComboView f19594a;

    /* renamed from: b */
    private final ChipTextInputComboView f19595b;

    /* renamed from: c */
    private final C5035d f19596c;

    /* renamed from: d */
    private boolean f19597d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnKeyListenerC5039g(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, C5035d c5035d) {
        this.f19594a = chipTextInputComboView;
        this.f19595b = chipTextInputComboView2;
        this.f19596c = c5035d;
    }

    /* renamed from: b */
    private void m22563b(int i) {
        boolean z = true;
        this.f19595b.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f19594a;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        this.f19596c.f19584f = i;
    }

    /* renamed from: c */
    private boolean m22564c(int i, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (!(i >= 7 && i <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2)) {
            return false;
        }
        m22563b(12);
        return true;
    }

    /* renamed from: d */
    private boolean m22565d(int i, KeyEvent keyEvent, EditText editText) {
        if (i == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            m22563b(10);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void mo18379a() {
        TextInputLayout mo18301e = this.f19594a.mo18301e();
        TextInputLayout mo18301e2 = this.f19595b.mo18301e();
        EditText editText = mo18301e.getEditText();
        EditText editText2 = mo18301e2.getEditText();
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
            m22563b(12);
        }
        return z;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (this.f19597d) {
            return false;
        }
        this.f19597d = true;
        EditText editText = (EditText) view;
        boolean m22565d = this.f19596c.f19584f == 12 ? m22565d(i, keyEvent, editText) : m22564c(i, keyEvent, editText);
        this.f19597d = false;
        return m22565d;
    }
}
