package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.e */
/* loaded from: classes.dex */
class C4857e {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m10642a(long j) {
        return m10641b(j, Locale.getDefault());
    }

    /* renamed from: b */
    static String m10641b(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C4873p.m10589b(locale).format(new Date(j)) : C4873p.m10585f(locale).format(new Date(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static String m10640c(Context context, long j) {
        return DateUtils.formatDateTime(context, j - TimeZone.getDefault().getOffset(j), 36);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static String m10639d(long j) {
        return m10638e(j, Locale.getDefault());
    }

    /* renamed from: e */
    static String m10638e(long j, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? C4873p.m10578m(locale).format(new Date(j)) : C4873p.m10585f(locale).format(new Date(j));
    }
}
