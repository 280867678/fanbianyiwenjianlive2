package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public class TimePickerTextInputKeyController implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* renamed from: a */
    public final ChipTextInputComboView f23962a;

    /* renamed from: b */
    public final ChipTextInputComboView f23963b;

    /* renamed from: c */
    public final TimeModel f23964c;

    /* renamed from: d */
    public boolean f23965d = false;

    public TimePickerTextInputKeyController(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, TimeModel timeModel) {
        this.f23962a = chipTextInputComboView;
        this.f23963b = chipTextInputComboView2;
        this.f23964c = timeModel;
    }

    /* renamed from: a */
    public void m19451a() {
        TextInputLayout a = this.f23962a.m19521a();
        TextInputLayout a2 = this.f23963b.m19521a();
        EditText editText = a.getEditText();
        EditText editText2 = a2.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    /* renamed from: b */
    public final boolean m19448b(int i, KeyEvent keyEvent, EditText editText) {
        if (!(i == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText()))) {
            return false;
        }
        m19450a(10);
        return true;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean z = i == 5;
        if (z) {
            m19450a(12);
        }
        return z;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        boolean z;
        if (this.f23965d) {
            return false;
        }
        this.f23965d = true;
        EditText editText = (EditText) view;
        if (this.f23964c.f23952f == 12) {
            z = m19448b(i, keyEvent, editText);
        } else {
            z = m19449a(i, keyEvent, editText);
        }
        this.f23965d = false;
        return z;
    }

    /* renamed from: a */
    public final void m19450a(int i) {
        boolean z = true;
        this.f23963b.setChecked(i == 12);
        ChipTextInputComboView chipTextInputComboView = this.f23962a;
        if (i != 10) {
            z = false;
        }
        chipTextInputComboView.setChecked(z);
        this.f23964c.f23952f = i;
    }

    /* renamed from: a */
    public final boolean m19449a(int i, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (!(i >= 7 && i <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2)) {
            return false;
        }
        m19450a(12);
        return true;
    }
}
