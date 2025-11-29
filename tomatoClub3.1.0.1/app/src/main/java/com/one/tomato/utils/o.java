package com.one.tomato.utils;

import android.content.Context;

/* compiled from: LanguageSwithUtils.kt */
/* loaded from: classes2.dex */
public final class o {
    private static Boolean a;
    private static String b;
    private static Context c;
    public static final o d = new o();

    private o() {
    }

    public final void a(boolean z) {
        a = Boolean.valueOf(z);
    }

    public final boolean b() {
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String c() {
        return b;
    }

    public final void a(String str) {
        b = str;
    }

    public final void a(Context context) {
        c = context;
    }

    public final Context a() {
        return c;
    }
}
