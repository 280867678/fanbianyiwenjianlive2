package com.one.cucumber.utils;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: com.one.cucumber.utils.k */
/* loaded from: classes4.dex */
public class C10705k implements InputFilter {
    /* renamed from: a */
    private boolean m36172a(char c) {
        return c == 0 || c == '\t' || c == '\n' || c == '\r' || (c >= ' ' && c <= 55295) || (c >= 57344 && c <= 65533);
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        while (i < i2) {
            if (!m36172a(charSequence.charAt(i))) {
                return "";
            }
            i++;
        }
        return charSequence;
    }
}
