package com.one.cucumber.utils;

import android.os.Build;
import android.text.InputFilter;
import android.text.Spanned;
import java.lang.Character;

/* renamed from: com.one.cucumber.utils.j */
/* loaded from: classes4.dex */
public class C10704j implements InputFilter {
    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        while (i < i2) {
            if (!m36173a(charSequence.charAt(i))) {
                return "";
            }
            i++;
        }
        return charSequence;
    }

    /* renamed from: a */
    private boolean m36173a(char c) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Character.UnicodeScript.of(c) == Character.UnicodeScript.HAN;
        }
        Character.UnicodeBlock of = Character.UnicodeBlock.of(c);
        return of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B || of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_C || of == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_D || of == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || of == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT;
    }
}
