package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C4882m;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;

/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a */
    private final Chip f19513a;

    /* renamed from: b */
    private final TextInputLayout f19514b;

    /* renamed from: c */
    private final EditText f19515c;

    /* renamed from: d */
    private TextWatcher f19516d;

    /* renamed from: e */
    private TextView f19517e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    /* loaded from: classes.dex */
    public class C5037b extends C4882m {
        private C5037b() {
            ChipTextInputComboView.this = r1;
        }

        @Override // com.google.android.material.internal.C4882m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f19513a.setText(ChipTextInputComboView.this.m8622d("00"));
            } else {
                ChipTextInputComboView.this.f19513a.setText(ChipTextInputComboView.this.m8622d(editable));
            }
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(C2555h.f11101r, (ViewGroup) this, false);
        this.f19513a = chip;
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(C2555h.f11102s, (ViewGroup) this, false);
        this.f19514b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f19515c = editText;
        editText.setVisibility(4);
        C5037b c5037b = new C5037b();
        this.f19516d = c5037b;
        editText.addTextChangedListener(c5037b);
        m8618h();
        addView(chip);
        addView(textInputLayout);
        this.f19517e = (TextView) findViewById(C2553f.f11070t);
        editText.setSaveEnabled(false);
    }

    /* renamed from: d */
    public String m8622d(CharSequence charSequence) {
        return C5059d.m8549l(getResources(), charSequence);
    }

    /* renamed from: h */
    private void m8618h() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f19515c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    /* renamed from: c */
    public void m8623c(InputFilter inputFilter) {
        InputFilter[] filters = this.f19515c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f19515c.setFilters(inputFilterArr);
    }

    /* renamed from: e */
    public TextInputLayout m8621e() {
        return this.f19514b;
    }

    /* renamed from: f */
    public void m8620f(C1083a c1083a) {
        C1150w.m21529n0(this.f19513a, c1083a);
    }

    /* renamed from: g */
    public void m8619g(CharSequence charSequence) {
        this.f19513a.setText(m8622d(charSequence));
        if (!TextUtils.isEmpty(this.f19515c.getText())) {
            this.f19515c.removeTextChangedListener(this.f19516d);
            this.f19515c.setText((CharSequence) null);
            this.f19515c.addTextChangedListener(this.f19516d);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f19513a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m8618h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f19513a.setChecked(z);
        int i = 0;
        this.f19515c.setVisibility(z ? 0 : 4);
        Chip chip = this.f19513a;
        if (z) {
            i = 8;
        }
        chip.setVisibility(i);
        if (isChecked()) {
            this.f19515c.requestFocus();
            if (TextUtils.isEmpty(this.f19515c.getText())) {
                return;
            }
            EditText editText = this.f19515c;
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f19513a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f19513a.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f19513a.toggle();
    }
}
