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
import com.google.android.material.internal.C4858m;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;

/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a */
    private final Chip f19500a;

    /* renamed from: b */
    private final TextInputLayout f19501b;

    /* renamed from: c */
    private final EditText f19502c;

    /* renamed from: d */
    private TextWatcher f19503d;

    /* renamed from: e */
    private TextView f19504e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    /* loaded from: classes.dex */
    public class C5013b extends C4858m {
        private C5013b() {
            ChipTextInputComboView.this = r1;
        }

        @Override // com.google.android.material.internal.C4858m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f19500a.setText(ChipTextInputComboView.this.m22463d("00"));
            } else {
                ChipTextInputComboView.this.f19500a.setText(ChipTextInputComboView.this.m22463d(editable));
            }
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(C2537h.f11095r, (ViewGroup) this, false);
        this.f19500a = chip;
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(C2537h.f11096s, (ViewGroup) this, false);
        this.f19501b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f19502c = editText;
        editText.setVisibility(4);
        C5013b c5013b = new C5013b();
        this.f19503d = c5013b;
        editText.addTextChangedListener(c5013b);
        m22464h();
        addView(chip);
        addView(textInputLayout);
        this.f19504e = (TextView) findViewById(C2535f.f11064t);
        editText.setSaveEnabled(false);
    }

    /* renamed from: d */
    public String m22463d(CharSequence charSequence) {
        return C5035d.m22540l(getResources(), charSequence);
    }

    /* renamed from: h */
    private void m22464h() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f19502c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    /* renamed from: c */
    public void mo18300c(InputFilter inputFilter) {
        InputFilter[] filters = this.f19502c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f19502c.setFilters(inputFilterArr);
    }

    /* renamed from: e */
    public TextInputLayout mo18301e() {
        return this.f19501b;
    }

    /* renamed from: f */
    public void mo18302f(C1065a c1065a) {
        C1132w.m6319n0(this.f19500a, c1065a);
    }

    /* renamed from: g */
    public void mo18303g(CharSequence charSequence) {
        this.f19500a.setText(m22463d(charSequence));
        if (!TextUtils.isEmpty(this.f19502c.getText())) {
            this.f19502c.removeTextChangedListener(this.f19503d);
            this.f19502c.setText((CharSequence) null);
            this.f19502c.addTextChangedListener(this.f19503d);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f19500a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m22464h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f19500a.setChecked(z);
        int i = 0;
        this.f19502c.setVisibility(z ? 0 : 4);
        Chip chip = this.f19500a;
        if (z) {
            i = 8;
        }
        chip.setVisibility(i);
        if (isChecked()) {
            this.f19502c.requestFocus();
            if (TextUtils.isEmpty(this.f19502c.getText())) {
                return;
            }
            EditText editText = this.f19502c;
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f19500a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f19500a.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f19500a.toggle();
    }
}
