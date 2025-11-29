package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.o */
/* loaded from: classes.dex */
class C4872o {

    /* renamed from: a */
    private static final C4872o f18784a = new C4872o(null, null);

    /* renamed from: b */
    private final Long f18785b;

    /* renamed from: c */
    private final TimeZone f18786c;

    private C4872o(Long l, TimeZone timeZone) {
        this.f18785b = l;
        this.f18786c = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C4872o m10591c() {
        return f18784a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Calendar m10593a() {
        return m10592b(this.f18786c);
    }

    /* renamed from: b */
    Calendar m10592b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f18785b;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
