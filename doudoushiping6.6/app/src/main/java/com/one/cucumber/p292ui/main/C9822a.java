package com.one.cucumber.p292ui.main;

import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.one.cucumber.ui.main.a */
/* loaded from: classes4.dex */
public class C9822a implements AbstractC11339g {

    /* renamed from: a */
    private final DateFormat f32829a = new SimpleDateFormat("yyyy 年 MMMM", Locale.getDefault());

    @Override // com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g
    /* renamed from: a */
    public CharSequence mo33825a(CalendarDay calendarDay) {
        return this.f32829a.format(calendarDay.m33940e());
    }
}
