package com.blankj.utilcode.util;

import android.support.v4.util.SimpleArrayMap;
import java.util.regex.Pattern;

/* compiled from: RegexUtils.java */
/* loaded from: classes.dex */
public final class j {
    static {
        new SimpleArrayMap();
    }

    public static boolean a(CharSequence charSequence) {
        return a("[a-zA-z]+://[^\\s]*", charSequence);
    }

    public static boolean a(String str, CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0 && Pattern.matches(str, charSequence);
    }
}
