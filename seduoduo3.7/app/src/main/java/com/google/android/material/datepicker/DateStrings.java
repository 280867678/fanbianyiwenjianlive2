package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class DateStrings {
    /* renamed from: a */
    public static String m21023a(Context context, long j) {
        return DateUtils.formatDateTime(context, j - TimeZone.getDefault().getOffset(j), 36);
    }

    /* renamed from: b */
    public static String m21020b(long j) {
        return m21024a(j, Locale.getDefault());
    }

    /* renamed from: c */
    public static String m21017c(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return UtcDates.m20881f(locale).format(new Date(j));
        }
        return UtcDates.m20885d(locale).format(new Date(j));
    }

    /* renamed from: d */
    public static String m21016d(long j) {
        return m21017c(j, Locale.getDefault());
    }

    /* renamed from: e */
    public static String m21014e(long j) {
        return m21015d(j, Locale.getDefault());
    }

    /* renamed from: b */
    public static String m21019b(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return UtcDates.m20889b(locale).format(new Date(j));
        }
        return UtcDates.m20887c(locale).format(new Date(j));
    }

    /* renamed from: d */
    public static String m21015d(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return UtcDates.m20880g(locale).format(new Date(j));
        }
        return UtcDates.m20887c(locale).format(new Date(j));
    }

    /* renamed from: a */
    public static String m21024a(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return UtcDates.m20892a(locale).format(new Date(j));
        }
        return UtcDates.m20883e(locale).format(new Date(j));
    }

    /* renamed from: c */
    public static String m21018c(long j) {
        return m21019b(j, Locale.getDefault());
    }

    /* renamed from: a */
    public static String m21026a(long j) {
        return m21025a(j, (SimpleDateFormat) null);
    }

    /* renamed from: a */
    public static String m21025a(long j, @Nullable SimpleDateFormat simpleDateFormat) {
        Calendar d = UtcDates.m20886d();
        Calendar f = UtcDates.m20882f();
        f.setTimeInMillis(j);
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j));
        }
        if (d.get(1) == f.get(1)) {
            return m21020b(j);
        }
        return m21016d(j);
    }

    /* renamed from: a */
    public static Pair<String, String> m21022a(@Nullable Long l, @Nullable Long l2) {
        return m21021a(l, l2, null);
    }

    /* renamed from: a */
    public static Pair<String, String> m21021a(@Nullable Long l, @Nullable Long l2, @Nullable SimpleDateFormat simpleDateFormat) {
        if (l == null && l2 == null) {
            return Pair.m39789a(null, null);
        }
        if (l == null) {
            return Pair.m39789a(null, m21025a(l2.longValue(), simpleDateFormat));
        }
        if (l2 == null) {
            return Pair.m39789a(m21025a(l.longValue(), simpleDateFormat), null);
        }
        Calendar d = UtcDates.m20886d();
        Calendar f = UtcDates.m20882f();
        f.setTimeInMillis(l.longValue());
        Calendar f2 = UtcDates.m20882f();
        f2.setTimeInMillis(l2.longValue());
        if (simpleDateFormat != null) {
            return Pair.m39789a(simpleDateFormat.format(new Date(l.longValue())), simpleDateFormat.format(new Date(l2.longValue())));
        } else if (f.get(1) != f2.get(1)) {
            return Pair.m39789a(m21017c(l.longValue(), Locale.getDefault()), m21017c(l2.longValue(), Locale.getDefault()));
        } else {
            if (f.get(1) == d.get(1)) {
                return Pair.m39789a(m21024a(l.longValue(), Locale.getDefault()), m21024a(l2.longValue(), Locale.getDefault()));
            }
            return Pair.m39789a(m21024a(l.longValue(), Locale.getDefault()), m21017c(l2.longValue(), Locale.getDefault()));
        }
    }
}
