package com.applandeo.materialcalendarview;

import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.p */
/* loaded from: classes2.dex */
public final /* synthetic */ class View$OnClickListenerC3276p implements View.OnClickListener {

    /* renamed from: a */
    private final CalendarView f9785a;

    private View$OnClickListenerC3276p(CalendarView calendarView) {
        this.f9785a = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61110a(CalendarView calendarView) {
        return new View$OnClickListenerC3276p(calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f9785a.m61295a();
    }
}
