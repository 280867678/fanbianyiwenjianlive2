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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a */
    public final Chip f23886a;

    /* renamed from: b */
    public final TextInputLayout f23887b;

    /* renamed from: c */
    public final EditText f23888c;

    /* renamed from: d */
    public TextWatcher f23889d;

    /* renamed from: e */
    public TextView f23890e;

    /* loaded from: classes.dex */
    private class TextFormatter extends TextWatcherAdapter {
        public TextFormatter() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f23886a.setText(ChipTextInputComboView.this.m19516a("00"));
            } else {
                ChipTextInputComboView.this.f23886a.setText(ChipTextInputComboView.this.m19516a(editable));
            }
        }
    }

    public ChipTextInputComboView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m19515b() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f23888c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f23886a.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m19515b();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f23886a.setChecked(z);
        int i = 0;
        this.f23888c.setVisibility(z ? 0 : 4);
        Chip chip = this.f23886a;
        if (z) {
            i = 8;
        }
        chip.setVisibility(i);
        if (isChecked()) {
            this.f23888c.requestFocus();
            if (!TextUtils.isEmpty(this.f23888c.getText())) {
                EditText editText = this.f23888c;
                editText.setSelection(editText.getText().length());
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f23886a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f23886a.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f23886a.toggle();
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater from = LayoutInflater.from(context);
        this.f23886a = (Chip) from.inflate(C3162R.C3168layout.material_time_chip, (ViewGroup) this, false);
        this.f23887b = (TextInputLayout) from.inflate(C3162R.C3168layout.material_time_input, (ViewGroup) this, false);
        this.f23888c = this.f23887b.getEditText();
        this.f23888c.setVisibility(4);
        this.f23889d = new TextFormatter();
        this.f23888c.addTextChangedListener(this.f23889d);
        m19515b();
        addView(this.f23886a);
        addView(this.f23887b);
        this.f23890e = (TextView) findViewById(C3162R.C3166id.material_label);
        this.f23888c.setSaveEnabled(false);
    }

    /* renamed from: a */
    public final String m19516a(CharSequence charSequence) {
        return TimeModel.m19468a(getResources(), charSequence);
    }

    /* renamed from: a */
    public void m19520a(InputFilter inputFilter) {
        InputFilter[] filters = this.f23888c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f23888c.setFilters(inputFilterArr);
    }

    /* renamed from: b */
    public void m19514b(CharSequence charSequence) {
        this.f23886a.setText(m19516a(charSequence));
        if (!TextUtils.isEmpty(this.f23888c.getText())) {
            this.f23888c.removeTextChangedListener(this.f23889d);
            this.f23888c.setText((CharSequence) null);
            this.f23888c.addTextChangedListener(this.f23889d);
        }
    }

    /* renamed from: a */
    public TextInputLayout m19521a() {
        return this.f23887b;
    }

    /* renamed from: a */
    public void m19519a(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.m39642a(this.f23886a, accessibilityDelegateCompat);
    }
}
