package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C3162R;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public class YearGridAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: c */
    public final MaterialCalendar<?> f22785c;

    /* loaded from: classes.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f22787a;

        public ViewHolder(TextView textView) {
            super(textView);
            this.f22787a = textView;
        }
    }

    public YearGridAdapter(MaterialCalendar<?> materialCalendar) {
        this.f22785c = materialCalendar;
    }

    @NonNull
    /* renamed from: f */
    public final View.OnClickListener m20877f(final int i) {
        return new View.OnClickListener() { // from class: com.google.android.material.datepicker.YearGridAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YearGridAdapter.this.f22785c.m20998a(YearGridAdapter.this.f22785c.m21009Ka().m21050a(Month.m20957a(i, YearGridAdapter.this.f22785c.m21007Ma().f22746b)));
                YearGridAdapter.this.f22785c.m21001a(MaterialCalendar.CalendarSelector.DAY);
            }
        };
    }

    /* renamed from: g */
    public int m20876g(int i) {
        return i - this.f22785c.m21009Ka().m21042m().f22747c;
    }

    /* renamed from: h */
    public int m20875h(int i) {
        return this.f22785c.m21009Ka().m21042m().f22747c + i;
    }

    /* renamed from: a */
    public void mo8886b(@NonNull ViewHolder viewHolder, int i) {
        int h = m20875h(i);
        String string = viewHolder.f22787a.getContext().getString(C3162R.string.mtrl_picker_navigate_to_year_description);
        viewHolder.f22787a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(h)));
        viewHolder.f22787a.setContentDescription(String.format(string, Integer.valueOf(h)));
        CalendarStyle La = this.f22785c.m21008La();
        Calendar d = UtcDates.m20886d();
        CalendarItemStyle calendarItemStyle = d.get(1) == h ? La.f22671f : La.f22669d;
        for (Long l : this.f22785c.m21006Na().mo20909g()) {
            d.setTimeInMillis(l.longValue());
            if (d.get(1) == h) {
                calendarItemStyle = La.f22670e;
            }
        }
        calendarItemStyle.m21036a(viewHolder.f22787a);
        viewHolder.f22787a.setOnClickListener(m20877f(h));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public ViewHolder mo8887b(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C3162R.C3168layout.mtrl_calendar_year, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f22785c.m21009Ka().m21041n();
    }
}
