package com.applandeo.materialcalendarview;

import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.f */
/* loaded from: classes2.dex */
public final /* synthetic */ class View$OnClickListenerC3266f implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9769a;

    private View$OnClickListenerC3266f(CalendarView calendarView) {
        this.f9769a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61131a(CalendarView calendarView) {
        return new View$OnClickListenerC3266f(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CalendarView.m61285b(this.f9769a, view);
    }
}
