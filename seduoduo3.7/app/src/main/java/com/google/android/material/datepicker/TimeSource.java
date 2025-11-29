package com.google.android.material.datepicker;

import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class TimeSource {

    /* renamed from: a */
    public static final TimeSource f22781a = new TimeSource(null, null);
    @Nullable

    /* renamed from: b */
    public final Long f22782b;
    @Nullable

    /* renamed from: c */
    public final TimeZone f22783c;

    public TimeSource(@Nullable Long l, @Nullable TimeZone timeZone) {
        this.f22782b = l;
        this.f22783c = timeZone;
    }

    /* renamed from: b */
    public static TimeSource m20901b() {
        return f22781a;
    }

    /* renamed from: a */
    public Calendar m20903a() {
        return m20902a(this.f22783c);
    }

    /* renamed from: a */
    public Calendar m20902a(@Nullable TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f22782b;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
