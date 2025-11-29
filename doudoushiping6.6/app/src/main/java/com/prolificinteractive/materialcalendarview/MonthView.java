package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.support.annotation.AbstractC0208af;
import java.util.Calendar;
import java.util.Collection;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes4.dex */
public class MonthView extends CalendarPagerView {
    public MonthView(@AbstractC0208af MaterialCalendarView materialCalendarView, CalendarDay calendarDay, int i, boolean z) {
        super(materialCalendarView, calendarDay, i, z);
    }

    @Override // com.prolificinteractive.materialcalendarview.CalendarPagerView
    /* renamed from: b */
    protected void mo33827b(Collection<DayView> collection, Calendar calendar) {
        for (int i = 0; i < 6; i++) {
            for (int i2 = 0; i2 < 7; i2++) {
                m33932a(collection, calendar);
            }
        }
    }

    /* renamed from: e */
    public CalendarDay m33837e() {
        return getFirstViewDay();
    }

    @Override // com.prolificinteractive.materialcalendarview.CalendarPagerView
    /* renamed from: a */
    protected boolean mo33828a(CalendarDay calendarDay) {
        return calendarDay.m33943c() == getFirstViewDay().m33943c();
    }

    @Override // com.prolificinteractive.materialcalendarview.CalendarPagerView
    protected int getRows() {
        return this.f38729e ? 7 : 6;
    }
}
