package com.applandeo.materialcalendarview;

import android.view.View;

/* renamed from: com.applandeo.materialcalendarview.e */
/* loaded from: classes2.dex */
final /* synthetic */ class View$OnClickListenerC3265e implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9768a;

    private View$OnClickListenerC3265e(CalendarView calendarView) {
        this.f9768a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61132a(CalendarView calendarView) {
        return new View$OnClickListenerC3265e(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CalendarView.m61290a(this.f9768a, view);
    }
}
