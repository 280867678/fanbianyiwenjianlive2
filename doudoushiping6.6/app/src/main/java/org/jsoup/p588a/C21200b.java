package org.jsoup.p588a;

import java.util.Locale;

/* renamed from: org.jsoup.a.b */
/* loaded from: classes.dex */
public final class C21200b {
    /* renamed from: a */
    public static String m2531a(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* renamed from: b */
    public static String m2529b(String str) {
        return m2531a(str).trim();
    }

    /* renamed from: a */
    public static String m2530a(String str, boolean z) {
        return z ? m2531a(str) : m2529b(str);
    }
}
