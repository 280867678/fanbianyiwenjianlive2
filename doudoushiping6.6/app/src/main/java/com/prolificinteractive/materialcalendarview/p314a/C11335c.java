package com.prolificinteractive.materialcalendarview.p314a;

import android.support.annotation.AbstractC0208af;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.prolificinteractive.materialcalendarview.a.c */
/* loaded from: classes4.dex */
public class C11335c implements AbstractC11337e {

    /* renamed from: b */
    private final DateFormat f38846b;

    public C11335c() {
        this.f38846b = new SimpleDateFormat("d", Locale.getDefault());
    }

    public C11335c(@AbstractC0208af DateFormat dateFormat) {
        this.f38846b = dateFormat;
    }

    @Override // com.prolificinteractive.materialcalendarview.p314a.AbstractC11337e
    @AbstractC0208af
    /* renamed from: a */
    public String mo33826a(@AbstractC0208af CalendarDay calendarDay) {
        return this.f38846b.format(calendarDay.m33940e());
    }
}
