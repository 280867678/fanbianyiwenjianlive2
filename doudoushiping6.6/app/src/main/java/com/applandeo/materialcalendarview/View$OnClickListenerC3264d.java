package com.applandeo.materialcalendarview;

import android.view.View;

/* renamed from: com.applandeo.materialcalendarview.d */
/* loaded from: classes2.dex */
final /* synthetic */ class View$OnClickListenerC3264d implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9767a;

    private View$OnClickListenerC3264d(CalendarView calendarView) {
        this.f9767a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61133a(CalendarView calendarView) {
        return new View$OnClickListenerC3264d(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CalendarView.m61285b(this.f9767a, view);
    }
}
