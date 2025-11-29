package com.applandeo.materialcalendarview;

import android.content.Context;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.app.AlertDialog;
import android.support.p022v7.widget.AppCompatButton;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applandeo.materialcalendarview.exceptions.OutOfDateRangeException;
import com.applandeo.materialcalendarview.p097c.C3258b;
import com.applandeo.materialcalendarview.p097c.C3260d;
import com.p042a.p043a.C2364j;
import java.util.Calendar;

/* renamed from: com.applandeo.materialcalendarview.k */
/* loaded from: classes2.dex */
public class C3271k {

    /* renamed from: a */
    private final Context f9774a;

    /* renamed from: b */
    private C3258b f9775b;

    /* renamed from: c */
    private AppCompatButton f9776c;

    /* renamed from: d */
    private AppCompatButton f9777d;

    /* renamed from: e */
    private AppCompatButton f9778e;

    public C3271k(Context context, C3258b bVar) {
        this.f9774a = context;
        this.f9775b = bVar;
    }

    /* renamed from: a */
    public C3271k m61125a() {
        View inflate = LayoutInflater.from(this.f9774a).inflate(C3232R.C3236layout.date_picker_dialog, (ViewGroup) null);
        if (this.f9775b.m61153w() != 0) {
            inflate.setBackgroundColor(this.f9775b.m61153w());
        }
        this.f9776c = (AppCompatButton) inflate.findViewById(C3232R.C3235id.negative_button);
        this.f9777d = (AppCompatButton) inflate.findViewById(C3232R.C3235id.positive_button);
        this.f9778e = (AppCompatButton) inflate.findViewById(C3232R.C3235id.today_button);
        m61117c();
        m61118b();
        boolean z = true;
        if (this.f9775b.m61197a() != 1) {
            z = false;
        }
        m61119a(z);
        this.f9775b.setOnSelectionAbilityListener(C3272l.m61116a(this));
        CalendarView calendarView = new CalendarView(this.f9774a, this.f9775b);
        ((FrameLayout) inflate.findViewById(C3232R.C3235id.calendarContainer)).addView(calendarView);
        C2364j.m67976b(this.f9775b.m61192b()).m67986a(C3273m.m61114a(calendarView));
        AlertDialog create = new AlertDialog.Builder(this.f9774a).create();
        create.setView(inflate);
        this.f9776c.setOnClickListener(View$OnClickListenerC3274n.m61112a(create));
        this.f9777d.setOnClickListener(View$OnClickListenerC3275o.m61111a(this, create, calendarView));
        this.f9778e.setOnClickListener(View$OnClickListenerC3276p.m61110a(calendarView));
        create.show();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m61122a(CalendarView calendarView, Calendar calendar) {
        try {
            calendarView.setDate(calendar);
        } catch (OutOfDateRangeException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m61121a(C3271k kVar, AlertDialog alertDialog, CalendarView calendarView, View view) {
        alertDialog.cancel();
        kVar.f9775b.m61187c().m61208a(calendarView.getSelectedDates());
    }

    /* renamed from: b */
    private void m61118b() {
        if (this.f9775b.m61171j() != 0) {
            this.f9776c.setTextColor(ContextCompat.getColor(this.f9774a, this.f9775b.m61171j()));
            this.f9778e.setTextColor(ContextCompat.getColor(this.f9774a, this.f9775b.m61171j()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m61119a(boolean z) {
        this.f9777d.setEnabled(z);
        if (this.f9775b.m61171j() != 0) {
            this.f9777d.setTextColor(ContextCompat.getColor(this.f9774a, z ? this.f9775b.m61171j() : C3232R.color.disabledDialogButtonColor));
        }
    }

    /* renamed from: c */
    private void m61117c() {
        if (C3260d.m61143b(this.f9775b.m61167l(), C3260d.m61148a()) || C3260d.m61145a(this.f9775b.m61169k(), C3260d.m61148a())) {
            this.f9778e.setVisibility(8);
        }
    }
}
