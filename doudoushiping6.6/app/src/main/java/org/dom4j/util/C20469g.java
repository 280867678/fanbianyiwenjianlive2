package org.dom4j.util;

/* renamed from: org.dom4j.util.g */
/* loaded from: classes.dex */
public final class C20469g {
    private C20469g() {
    }

    /* renamed from: a */
    public static boolean m6022a(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return false;
        }
        return Character.isWhitespace(charSequence.charAt(0));
    }

    /* renamed from: b */
    public static boolean m6021b(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return false;
        }
        return Character.isWhitespace(charSequence.charAt(charSequence.length() - 1));
    }
}
