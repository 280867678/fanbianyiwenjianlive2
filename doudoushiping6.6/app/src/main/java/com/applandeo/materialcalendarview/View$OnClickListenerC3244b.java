package com.applandeo.materialcalendarview;

import android.view.View;

/* renamed from: com.applandeo.materialcalendarview.b */
/* loaded from: classes2.dex */
final /* synthetic */ class View$OnClickListenerC3244b implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9723a;

    private View$OnClickListenerC3244b(CalendarView calendarView) {
        this.f9723a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61237a(CalendarView calendarView) {
        return new View$OnClickListenerC3244b(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CalendarView.m61285b(this.f9723a, view);
    }
}
