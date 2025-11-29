package com.applandeo.materialcalendarview;

import com.p042a.p043a.p044a.AbstractC2111d;
import java.util.Calendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.m */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3273m implements AbstractC2111d {

    /* renamed from: a */
    private final CalendarView f9780a;

    private C3273m(CalendarView calendarView) {
        this.f9780a = calendarView;
    }

    /* renamed from: a */
    public static AbstractC2111d m61114a(CalendarView calendarView) {
        return new C3273m(calendarView);
    }

    @Override // com.p042a.p043a.p044a.AbstractC2111d
    /* renamed from: a */
    public void mo61113a(Object obj) {
        C3271k.m61122a(this.f9780a, (Calendar) obj);
    }
}
