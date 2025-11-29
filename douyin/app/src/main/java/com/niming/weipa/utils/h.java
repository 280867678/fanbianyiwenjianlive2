package com.niming.weipa.utils;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: CashierInputFilter.java */
/* loaded from: classes2.dex */
public class h implements InputFilter {
    private static final int p0 = Integer.MAX_VALUE;
    private static final int q0 = 0;
    private static final String r0 = ".";
    private static final String s0 = "0";
    Pattern o0 = Pattern.compile("([0-9]|\\.)*");

    private double a(String str) {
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
            } else if (!String.valueOf(str.charAt(i)).equals(s0)) {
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

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String charSequence2 = charSequence.toString();
        String obj = spanned.toString();
        if ((charSequence2.length() > 1 && obj.contains(r0)) || TextUtils.isEmpty(charSequence2)) {
            return "";
        }
        Matcher matcher = this.o0.matcher(charSequence);
        if (obj.contains(r0)) {
            if (!matcher.matches() || r0.equals(charSequence)) {
                return "";
            }
            if (i4 - obj.indexOf(r0) > 0) {
                return spanned.subSequence(i3, i4);
            }
        } else if (!matcher.matches()) {
            return "";
        } else {
            if (r0.equals(charSequence) && TextUtils.isEmpty(obj)) {
                charSequence2 = "0.";
            }
            if (s0.equals(charSequence) && !TextUtils.isEmpty(obj) && a(obj) == 0.0d) {
                return "";
            }
        }
        if (a(obj + charSequence2) > 2.147483647E9d) {
            return spanned.subSequence(i3, i4);
        }
        return ((Object) spanned.subSequence(i3, i4)) + charSequence2;
    }
}
