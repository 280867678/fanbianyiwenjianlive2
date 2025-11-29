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
import com.google.android.material.internal.C4955m;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;

/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a */
    private final Chip f19686a;

    /* renamed from: b */
    private final TextInputLayout f19687b;

    /* renamed from: c */
    private final EditText f19688c;

    /* renamed from: d */
    private TextWatcher f19689d;

    /* renamed from: e */
    private TextView f19690e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    /* loaded from: classes.dex */
    public class C5110b extends C4955m {
        private C5110b() {
            ChipTextInputComboView.this = r1;
        }

        @Override // com.google.android.material.internal.C4955m, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f19686a.setText(ChipTextInputComboView.this.m9532d("00"));
            } else {
                ChipTextInputComboView.this.f19686a.setText(ChipTextInputComboView.this.m9532d(editable));
            }
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(C2579h.f11129r, (ViewGroup) this, false);
        this.f19686a = chip;
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(C2579h.f11130s, (ViewGroup) this, false);
        this.f19687b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f19688c = editText;
        editText.setVisibility(4);
        C5110b c5110b = new C5110b();
        this.f19689d = c5110b;
        editText.addTextChangedListener(c5110b);
        m9528h();
        addView(chip);
        addView(textInputLayout);
        this.f19690e = (TextView) findViewById(C2577f.f11098t);
        editText.setSaveEnabled(false);
    }

    /* renamed from: d */
    public String m9532d(CharSequence charSequence) {
        return C5132d.m9459n(getResources(), charSequence);
    }

    /* renamed from: h */
    private void m9528h() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f19688c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    /* renamed from: c */
    public void m9533c(InputFilter inputFilter) {
        InputFilter[] filters = this.f19688c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f19688c.setFilters(inputFilterArr);
    }

    /* renamed from: e */
    public TextInputLayout m9531e() {
        return this.f19687b;
    }

    /* renamed from: f */
    public void m9530f(C1091a c1091a) {
        C1158w.m22574n0(this.f19686a, c1091a);
    }

    /* renamed from: g */
    public void m9529g(CharSequence charSequence) {
        this.f19686a.setText(m9532d(charSequence));
        if (!TextUtils.isEmpty(this.f19688c.getText())) {
            this.f19688c.removeTextChangedListener(this.f19689d);
            this.f19688c.setText((CharSequence) null);
            this.f19688c.addTextChangedListener(this.f19689d);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f19686a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m9528h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f19686a.setChecked(z);
        int i = 0;
        this.f19688c.setVisibility(z ? 0 : 4);
        Chip chip = this.f19686a;
        if (z) {
            i = 8;
        }
        chip.setVisibility(i);
        if (isChecked()) {
            this.f19688c.requestFocus();
            if (TextUtils.isEmpty(this.f19688c.getText())) {
                return;
            }
            EditText editText = this.f19688c;
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f19686a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f19686a.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f19686a.toggle();
    }
}
