package com.niming.weipa.utils;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.niming.weipa.utils.g */
/* loaded from: classes2.dex */
public class CashierInputFilter implements InputFilter {

    /* renamed from: b */
    private static final int f29119b = Integer.MAX_VALUE;

    /* renamed from: c */
    private static final int f29120c = 0;

    /* renamed from: d */
    private static final String f29121d = ".";

    /* renamed from: e */
    private static final String f29122e = "0";

    /* renamed from: a */
    Pattern f29123a = Pattern.compile("([0-9]|\\.)*");

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String charSequence2 = charSequence.toString();
        String obj = spanned.toString();
        if ((charSequence2.length() > 1 && obj.contains(f29121d)) || TextUtils.isEmpty(charSequence2)) {
            return "";
        }
        Matcher matcher = this.f29123a.matcher(charSequence);
        if (obj.contains(f29121d)) {
            if (!matcher.matches() || f29121d.equals(charSequence)) {
                return "";
            }
            if (i4 - obj.indexOf(f29121d) > 0) {
                return spanned.subSequence(i3, i4);
            }
        } else if (!matcher.matches()) {
            return "";
        } else {
            if (f29121d.equals(charSequence) && TextUtils.isEmpty(obj)) {
                charSequence2 = "0.";
            }
            if (f29122e.equals(charSequence) && !TextUtils.isEmpty(obj) && m6477a(obj) == 0.0d) {
                return "";
            }
        }
        if (m6477a(obj + charSequence2) > 2.147483647E9d) {
            return spanned.subSequence(i3, i4);
        }
        return ((Object) spanned.subSequence(i3, i4)) + charSequence2;
    }

    /* renamed from: a */
    private double m6477a(String str) {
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
            } else if (!String.valueOf(str.charAt(i)).equals(f29122e)) {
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
