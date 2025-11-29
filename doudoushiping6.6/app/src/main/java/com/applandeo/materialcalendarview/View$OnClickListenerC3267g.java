package com.applandeo.materialcalendarview;

import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.g */
/* loaded from: classes2.dex */
public final /* synthetic */ class View$OnClickListenerC3267g implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9770a;

    private View$OnClickListenerC3267g(CalendarView calendarView) {
        this.f9770a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61130a(CalendarView calendarView) {
        return new View$OnClickListenerC3267g(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CalendarView.m61290a(this.f9770a, view);
    }
}
