package org.apache.http.util;

/* loaded from: classes3.dex */
public final class TextUtils {
    /* renamed from: a */
    public static boolean m427a(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        for (int i = 0; i < charSequence.length(); i++) {
            if (Character.isWhitespace(charSequence.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m426b(CharSequence charSequence) {
        if (charSequence == null) {
            return true;
        }
        for (int i = 0; i < charSequence.length(); i++) {
            if (!Character.isWhitespace(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m425c(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }
}
