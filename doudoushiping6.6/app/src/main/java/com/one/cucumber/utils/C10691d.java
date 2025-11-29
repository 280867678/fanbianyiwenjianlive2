package com.one.cucumber.utils;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: com.one.cucumber.utils.d */
/* loaded from: classes4.dex */
public class C10691d implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        return !charSequence.toString().matches("[a-zA-z|0-9|\\-|_]+") ? "" : charSequence;
    }
}
