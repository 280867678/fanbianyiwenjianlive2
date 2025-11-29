package com.prolificinteractive.materialcalendarview;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.util.SparseArrayCompat;

/* renamed from: com.prolificinteractive.materialcalendarview.j */
/* loaded from: classes4.dex */
class C11351j extends AbstractC11343c<MonthView> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C11351j(MaterialCalendarView materialCalendarView) {
        super(materialCalendarView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public MonthView mo33776a(int i) {
        return new MonthView(this.f38860a, mo33802f(i), this.f38860a.getFirstDayOfWeek(), this.f38861b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo33774a(MonthView monthView) {
        return mo33807d().mo33768a(monthView.m33837e());
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC11343c
    /* renamed from: a */
    protected boolean mo33772a(Object obj) {
        return obj instanceof MonthView;
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC11343c
    /* renamed from: a */
    protected AbstractC11345e mo33775a(CalendarDay calendarDay, CalendarDay calendarDay2) {
        return new C11352a(calendarDay, calendarDay2);
    }

    /* renamed from: com.prolificinteractive.materialcalendarview.j$a */
    /* loaded from: classes4.dex */
    public static class C11352a implements AbstractC11345e {

        /* renamed from: a */
        private final CalendarDay f38887a;

        /* renamed from: b */
        private final int f38888b;

        /* renamed from: c */
        private SparseArrayCompat<CalendarDay> f38889c = new SparseArrayCompat<>();

        public C11352a(@AbstractC0208af CalendarDay calendarDay, @AbstractC0208af CalendarDay calendarDay2) {
            this.f38887a = CalendarDay.m33952a(calendarDay.m33947b(), calendarDay.m33943c(), 1);
            this.f38888b = mo33768a(CalendarDay.m33952a(calendarDay2.m33947b(), calendarDay2.m33943c(), 1)) + 1;
        }

        @Override // com.prolificinteractive.materialcalendarview.AbstractC11345e
        /* renamed from: a */
        public int mo33770a() {
            return this.f38888b;
        }

        @Override // com.prolificinteractive.materialcalendarview.AbstractC11345e
        /* renamed from: a */
        public int mo33768a(CalendarDay calendarDay) {
            return ((calendarDay.m33947b() - this.f38887a.m33947b()) * 12) + (calendarDay.m33943c() - this.f38887a.m33943c());
        }

        @Override // com.prolificinteractive.materialcalendarview.AbstractC11345e
        /* renamed from: a */
        public CalendarDay mo33769a(int i) {
            CalendarDay calendarDay = this.f38889c.get(i);
            if (calendarDay != null) {
                return calendarDay;
            }
            int b = this.f38887a.m33947b() + (i / 12);
            int c = this.f38887a.m33943c() + (i % 12);
            if (c >= 12) {
                b++;
                c -= 12;
            }
            CalendarDay a = CalendarDay.m33952a(b, c, 1);
            this.f38889c.put(i, a);
            return a;
        }
    }
}
