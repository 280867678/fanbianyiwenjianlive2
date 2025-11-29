package com.niming.weipa.utils;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.niming.weipa.utils.h */
/* loaded from: classes2.dex */
public class CashierInputFilter implements InputFilter {

    /* renamed from: b */
    private static final int f32643b = Integer.MAX_VALUE;

    /* renamed from: c */
    private static final int f32644c = 0;

    /* renamed from: d */
    private static final String f32645d = ".";

    /* renamed from: e */
    private static final String f32646e = "0";

    /* renamed from: a */
    Pattern f32647a = Pattern.compile("([0-9]|\\.)*");

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String charSequence2 = charSequence.toString();
        String obj = spanned.toString();
        if ((charSequence2.length() > 1 && obj.contains(f32645d)) || TextUtils.isEmpty(charSequence2)) {
            return "";
        }
        Matcher matcher = this.f32647a.matcher(charSequence);
        if (obj.contains(f32645d)) {
            if (!matcher.matches() || f32645d.equals(charSequence)) {
                return "";
            }
            if (i4 - obj.indexOf(f32645d) > 0) {
                return spanned.subSequence(i3, i4);
            }
        } else if (!matcher.matches()) {
            return "";
        } else {
            if (f32645d.equals(charSequence) && TextUtils.isEmpty(obj)) {
                charSequence2 = "0.";
            }
            if (f32646e.equals(charSequence) && !TextUtils.isEmpty(obj) && m6562a(obj) == 0.0d) {
                return "";
            }
        }
        if (m6562a(obj + charSequence2) > 2.147483647E9d) {
            return spanned.subSequence(i3, i4);
        }
        return ((Object) spanned.subSequence(i3, i4)) + charSequence2;
    }

    /* renamed from: a */
    private double m6562a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        String str2 = null;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = 0;
                break;
            } else if (!String.valueOf(str.charAt(i)).equals(f32646e)) {
                break;
            } else {
                i++;
            }
        }
        String substring = str.substring(i, length);
        if (!TextUtils.isEmpty(substring) && substring.length() > 0) {
            str2 = substring.charAt(0) == '.' ? "0." : substring;
        }
        return Double.parseDouble(str2.replace(",", ""));
    }
}
