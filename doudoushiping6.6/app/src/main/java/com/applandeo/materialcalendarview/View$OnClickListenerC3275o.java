package com.applandeo.materialcalendarview;

import android.support.p022v7.app.AlertDialog;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.o */
/* loaded from: classes2.dex */
public final /* synthetic */ class View$OnClickListenerC3275o implements View.OnClickListener {

    /* renamed from: a */
    private final C3271k f9782a;

    /* renamed from: b */
    private final AlertDialog f9783b;

    /* renamed from: c */
    private final CalendarView f9784c;

    private View$OnClickListenerC3275o(C3271k kVar, AlertDialog alertDialog, CalendarView calendarView) {
        this.f9782a = kVar;
        this.f9783b = alertDialog;
        this.f9784c = calendarView;
    }

    /* renamed from: a */
    public static View.OnClickListener m61111a(C3271k kVar, AlertDialog alertDialog, CalendarView calendarView) {
        return new View$OnClickListenerC3275o(kVar, alertDialog, calendarView);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C3271k.m61121a(this.f9782a, this.f9783b, this.f9784c, view);
    }
}
