package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes.dex */
class C4761e {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m21228a(long j) {
        return m21229b(j, Locale.getDefault());
    }

    /* renamed from: b */
    static String m21229b(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C4777p.m21282b(locale).format(new Date(j)) : C4777p.m21286f(locale).format(new Date(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m21230c(Context context, long j) {
        return DateUtils.formatDateTime(context, j - TimeZone.getDefault().getOffset(j), 36);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static String m21231d(long j) {
        return m21232e(j, Locale.getDefault());
    }

    /* renamed from: e */
    static String m21232e(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C4777p.m21293m(locale).format(new Date(j)) : C4777p.m21286f(locale).format(new Date(j));
    }
}
