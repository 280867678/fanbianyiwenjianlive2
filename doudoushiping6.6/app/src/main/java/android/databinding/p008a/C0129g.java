package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0180m;
import android.databinding.AbstractC0181n;
import android.databinding.AbstractC0182o;
import android.support.annotation.RestrictTo;
import android.widget.CalendarView;

@AbstractC0182o(m72272a = {@AbstractC0181n(m72276a = CalendarView.class, m72275b = "android:date")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.g */
/* loaded from: classes3.dex */
public class C0129g {
    @AbstractC0170d(m72314a = {"android:date"})
    /* renamed from: a */
    public static void m72352a(CalendarView calendarView, long j) {
        if (calendarView.getDate() != j) {
            calendarView.setDate(j);
        }
    }

    @AbstractC0170d(m72314a = {"android:onSelectedDayChange", "android:dateAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72351a(CalendarView calendarView, final CalendarView.OnDateChangeListener onDateChangeListener, final AbstractC0180m mVar) {
        if (mVar == null) {
            calendarView.setOnDateChangeListener(onDateChangeListener);
        } else {
            calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() { // from class: android.databinding.a.g.1
                @Override // android.widget.CalendarView.OnDateChangeListener
                public void onSelectedDayChange(CalendarView calendarView2, int i, int i2, int i3) {
                    CalendarView.OnDateChangeListener onDateChangeListener2 = onDateChangeListener;
                    if (onDateChangeListener2 != null) {
                        onDateChangeListener2.onSelectedDayChange(calendarView2, i, i2, i3);
                    }
                    mVar.m72277a();
                }
            });
        }
    }
}
