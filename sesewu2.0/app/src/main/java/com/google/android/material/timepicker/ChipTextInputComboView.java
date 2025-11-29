package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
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
import com.google.android.material.textfield.TextInputLayout;
import com.qq.ssw6.R;
import tencent.p342k8.TextWatcherAdapter;

/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a */
    public final Chip f2558a;

    /* renamed from: b */
    public final TextInputLayout f2559b;

    /* renamed from: c */
    public final EditText f2560c;

    /* renamed from: d */
    public TextWatcher f2561d;

    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    /* loaded from: classes.dex */
    public class C0445b extends TextWatcherAdapter {
        public C0445b(C0444a aVar) {
        }

        @Override // tencent.p342k8.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView chipTextInputComboView = ChipTextInputComboView.this;
                chipTextInputComboView.f2558a.setText(ChipTextInputComboView.m11660a(chipTextInputComboView, "00"));
                return;
            }
            ChipTextInputComboView chipTextInputComboView2 = ChipTextInputComboView.this;
            chipTextInputComboView2.f2558a.setText(ChipTextInputComboView.m11660a(chipTextInputComboView2, editable));
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(R.layout.material_time_chip, (ViewGroup) this, false);
        this.f2558a = chip;
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(R.layout.material_time_input, (ViewGroup) this, false);
        this.f2559b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f2560c = editText;
        editText.setVisibility(4);
        C0445b bVar = new C0445b(null);
        this.f2561d = bVar;
        editText.addTextChangedListener(bVar);
        m11659b();
        addView(chip);
        addView(textInputLayout);
        TextView textView = (TextView) findViewById(R.id.material_label);
        editText.setSaveEnabled(false);
    }

    /* renamed from: a */
    public static String m11660a(ChipTextInputComboView chipTextInputComboView, CharSequence charSequence) {
        return String.format(chipTextInputComboView.getResources().getConfiguration().locale, "%02d", Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    /* renamed from: b */
    public final void m11659b() {
        this.f2560c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2558a.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m11659b();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f2558a.setChecked(z);
        int i = 0;
        this.f2560c.setVisibility(z ? 0 : 4);
        Chip chip = this.f2558a;
        if (z) {
            i = 8;
        }
        chip.setVisibility(i);
        if (isChecked()) {
            this.f2560c.requestFocus();
            if (!TextUtils.isEmpty(this.f2560c.getText())) {
                EditText editText = this.f2560c;
                editText.setSelection(editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f2558a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f2558a.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f2558a.toggle();
    }
}
