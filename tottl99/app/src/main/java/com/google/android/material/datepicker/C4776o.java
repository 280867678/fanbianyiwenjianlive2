package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.google.android.material.datepicker.o */
/* loaded from: classes.dex */
class C4776o {

    /* renamed from: a */
    private static final C4776o f18598a = new C4776o(null, null);

    /* renamed from: b */
    private final Long f18599b;

    /* renamed from: c */
    private final TimeZone f18600c;

    private C4776o(Long l, TimeZone timeZone) {
        this.f18599b = l;
        this.f18600c = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C4776o m21278c() {
        return f18598a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Calendar mo17156a() {
        return mo17157b(this.f18600c);
    }

    /* renamed from: b */
    Calendar mo17157b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.f18599b;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
