package com.prolificinteractive.materialcalendarview.p314a;

import com.prolificinteractive.materialcalendarview.CalendarDay;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.prolificinteractive.materialcalendarview.a.d */
/* loaded from: classes4.dex */
public class C11336d implements AbstractC11339g {

    /* renamed from: a */
    private final DateFormat f38847a;

    public C11336d() {
        this.f38847a = new SimpleDateFormat("LLLL yyyy", Locale.getDefault());
    }

    public C11336d(DateFormat dateFormat) {
        this.f38847a = dateFormat;
    }

    @Override // com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g
    /* renamed from: a */
    public CharSequence mo33825a(CalendarDay calendarDay) {
        return this.f38847a.format(calendarDay.m33940e());
    }
}
