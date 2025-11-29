package com.google.android.exoplayer2.util;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.py */
/* loaded from: classes5.dex */
public class C1766py extends C1730oy {
    public static final boolean OooOO0(String str, String str2, boolean z) {
        C1907tw.OooO0o0(str, "$this$endsWith");
        C1907tw.OooO0o0(str2, "suffix");
        if (!z) {
            return str.endsWith(str2);
        }
        return OooOOO0(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean OooOO0O(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return OooOO0(str, str2, z);
    }

    public static final boolean OooOO0o(CharSequence charSequence) {
        boolean z;
        C1907tw.OooO0o0(charSequence, "$this$isBlank");
        if (charSequence.length() != 0) {
            C1479hx OooOo0O = C1801qy.OooOo0O(charSequence);
            if (!(OooOo0O instanceof Collection) || !((Collection) OooOo0O).isEmpty()) {
                Iterator<Integer> it = OooOo0O.iterator();
                while (it.hasNext()) {
                    if (!C1339dy.OooO0OO(charSequence.charAt(((AbstractC2013wt) it).nextInt()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public static final String OooOOO(String str, String str2, String str3, boolean z) {
        C1907tw.OooO0o0(str, "$this$replace");
        C1907tw.OooO0o0(str2, "oldValue");
        C1907tw.OooO0o0(str3, "newValue");
        int i = 0;
        int OooOoO0 = C1801qy.OooOoO0(str, str2, 0, z);
        if (OooOoO0 < 0) {
            return str;
        }
        int length = str2.length();
        int OooO00o = C1550jx.OooO00o(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i, OooOoO0);
                sb.append(str3);
                i = OooOoO0 + length;
                if (OooOoO0 >= str.length()) {
                    break;
                }
                OooOoO0 = C1801qy.OooOoO0(str, str2, OooOoO0 + OooO00o, z);
            } while (OooOoO0 > 0);
            sb.append((CharSequence) str, i, str.length());
            String sb2 = sb.toString();
            C1907tw.OooO0Oo(sb2, "stringBuilder.append(this, i, length).toString()");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static final boolean OooOOO0(String str, int i, String str2, int i2, int i3, boolean z) {
        C1907tw.OooO0o0(str, "$this$regionMatches");
        C1907tw.OooO0o0(str2, "other");
        if (!z) {
            return str.regionMatches(i, str2, i2, i3);
        }
        return str.regionMatches(z, i, str2, i2, i3);
    }

    public static /* synthetic */ String OooOOOO(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return OooOOO(str, str2, str3, z);
    }

    public static final boolean OooOOOo(String str, String str2, boolean z) {
        C1907tw.OooO0o0(str, "$this$startsWith");
        C1907tw.OooO0o0(str2, "prefix");
        if (!z) {
            return str.startsWith(str2);
        }
        return OooOOO0(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean OooOOo0(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return OooOOOo(str, str2, z);
    }
}
