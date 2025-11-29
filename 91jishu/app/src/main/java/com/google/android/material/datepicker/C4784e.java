package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes.dex */
class C4784e {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m9732a(long j) {
        return m9731b(j, Locale.getDefault());
    }

    /* renamed from: b */
    static String m9731b(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C4800p.m9679b(locale).format(new Date(j)) : C4800p.m9675f(locale).format(new Date(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m9730c(Context context, long j) {
        return DateUtils.formatDateTime(context, j - TimeZone.getDefault().getOffset(j), 36);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static String m9729d(long j) {
        return m9728e(j, Locale.getDefault());
    }

    /* renamed from: e */
    static String m9728e(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C4800p.m9668m(locale).format(new Date(j)) : C4800p.m9675f(locale).format(new Date(j));
    }
}
