package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.util.Collection;

/* loaded from: classes.dex */
public class MonthAdapter extends BaseAdapter {

    /* renamed from: a */
    public static final int f22752a = UtcDates.m20882f().getMaximum(4);

    /* renamed from: b */
    public final Month f22753b;

    /* renamed from: c */
    public final DateSelector<?> f22754c;

    /* renamed from: d */
    public Collection<Long> f22755d;

    /* renamed from: e */
    public CalendarStyle f22756e;

    /* renamed from: f */
    public final CalendarConstraints f22757f;

    public MonthAdapter(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints) {
        this.f22753b = month;
        this.f22754c = dateSelector;
        this.f22757f = calendarConstraints;
        this.f22755d = dateSelector.mo20909g();
    }

    /* renamed from: a */
    public void m20943a(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l : this.f22755d) {
            m20942a(materialCalendarGridView, l.longValue());
        }
        DateSelector<?> dateSelector = this.f22754c;
        if (dateSelector != null) {
            for (Long l2 : dateSelector.mo20909g()) {
                m20942a(materialCalendarGridView, l2.longValue());
            }
            this.f22755d = this.f22754c.mo20909g();
        }
    }

    /* renamed from: b */
    public int m20941b() {
        return (this.f22753b.m20950k() + this.f22753b.f22749e) - 1;
    }

    /* renamed from: c */
    public boolean m20939c(int i) {
        return (i + 1) % this.f22753b.f22748d == 0;
    }

    /* renamed from: d */
    public int m20938d(int i) {
        return (i - this.f22753b.m20950k()) + 1;
    }

    /* renamed from: e */
    public boolean m20937e(int i) {
        return i >= m20948a() && i <= m20941b();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f22753b.f22749e + m20948a();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f22753b.f22748d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* renamed from: b */
    public boolean m20940b(int i) {
        return i % this.f22753b.f22748d == 0;
    }

    @Override // android.widget.Adapter
    @Nullable
    public Long getItem(int i) {
        if (i < this.f22753b.m20950k() || i > m20941b()) {
            return null;
        }
        return Long.valueOf(this.f22753b.m20958a(m20938d(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    @Override // android.widget.Adapter
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.TextView getView(int r6, @androidx.annotation.Nullable android.view.View r7, @androidx.annotation.NonNull android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.m20945a(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = com.google.android.material.C3162R.C3168layout.mtrl_calendar_day
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.m20948a()
            int r7 = r6 - r7
            if (r7 < 0) goto L75
            com.google.android.material.datepicker.Month r8 = r5.f22753b
            int r2 = r8.f22749e
            if (r7 < r2) goto L2d
            goto L75
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            com.google.android.material.datepicker.Month r8 = r5.f22753b
            long r7 = r8.m20958a(r7)
            com.google.android.material.datepicker.Month r3 = r5.f22753b
            int r3 = r3.f22747c
            com.google.android.material.datepicker.Month r4 = com.google.android.material.datepicker.Month.m20959a()
            int r4 = r4.f22747c
            if (r3 != r4) goto L67
            java.lang.String r7 = com.google.android.material.datepicker.DateStrings.m21018c(r7)
            r0.setContentDescription(r7)
            goto L6e
        L67:
            java.lang.String r7 = com.google.android.material.datepicker.DateStrings.m21014e(r7)
            r0.setContentDescription(r7)
        L6e:
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L7d
        L75:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
        L7d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L84
            return r0
        L84:
            long r6 = r6.longValue()
            r5.m20944a(r0, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.MonthAdapter.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    /* renamed from: a */
    public final void m20942a(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.m20953c(j).equals(this.f22753b)) {
            m20944a((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().m20947a(this.f22753b.m20951d(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    /* renamed from: a */
    public final void m20944a(@Nullable TextView textView, long j) {
        CalendarItemStyle calendarItemStyle;
        if (textView != null) {
            if (this.f22757f.m21052a().mo21013a(j)) {
                textView.setEnabled(true);
                if (m20946a(j)) {
                    calendarItemStyle = this.f22756e.f22667b;
                } else if (UtcDates.m20886d().getTimeInMillis() == j) {
                    calendarItemStyle = this.f22756e.f22668c;
                } else {
                    calendarItemStyle = this.f22756e.f22666a;
                }
            } else {
                textView.setEnabled(false);
                calendarItemStyle = this.f22756e.f22672g;
            }
            calendarItemStyle.m21036a(textView);
        }
    }

    /* renamed from: a */
    public final boolean m20946a(long j) {
        for (Long l : this.f22754c.mo20909g()) {
            if (UtcDates.m20898a(j) == UtcDates.m20898a(l.longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m20945a(Context context) {
        if (this.f22756e == null) {
            this.f22756e = new CalendarStyle(context);
        }
    }

    /* renamed from: a */
    public int m20948a() {
        return this.f22753b.m20950k();
    }

    /* renamed from: a */
    public int m20947a(int i) {
        return m20948a() + (i - 1);
    }
}
