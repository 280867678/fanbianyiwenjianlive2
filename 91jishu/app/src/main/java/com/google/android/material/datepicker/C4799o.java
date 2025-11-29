package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.o */
/* loaded from: classes.dex */
class C4799o {

    /* renamed from: a */
    private static final C4799o f18611a = new C4799o(null, null);

    /* renamed from: b */
    private final Long f18612b;

    /* renamed from: c */
    private final TimeZone f18613c;

    private C4799o(Long l, TimeZone timeZone) {
        this.f18612b = l;
        this.f18613c = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C4799o m9681c() {
        return f18611a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Calendar m9683a() {
        return m9682b(this.f18613c);
    }

    /* renamed from: b */
    Calendar m9682b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f18612b;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
