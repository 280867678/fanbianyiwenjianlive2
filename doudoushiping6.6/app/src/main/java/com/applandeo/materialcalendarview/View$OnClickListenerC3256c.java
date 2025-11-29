package com.applandeo.materialcalendarview;

import android.view.View;

/* renamed from: com.applandeo.materialcalendarview.c */
/* loaded from: classes2.dex */
final /* synthetic */ class View$OnClickListenerC3256c implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9734a;

    private View$OnClickListenerC3256c(CalendarView calendarView) {
        this.f9734a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61207a(CalendarView calendarView) {
        return new View$OnClickListenerC3256c(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CalendarView.m61290a(this.f9734a, view);
    }
}
