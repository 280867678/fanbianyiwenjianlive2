package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C3162R;
import com.google.android.material.datepicker.MaterialCalendar;

/* loaded from: classes.dex */
public class MonthsPagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: c */
    public final Context f22758c;
    @NonNull

    /* renamed from: d */
    public final CalendarConstraints f22759d;

    /* renamed from: e */
    public final DateSelector<?> f22760e;

    /* renamed from: f */
    public final MaterialCalendar.OnDayClickListener f22761f;

    /* renamed from: g */
    public final int f22762g;

    /* loaded from: classes.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f22764a;

        /* renamed from: b */
        public final MaterialCalendarGridView f22765b;

        public ViewHolder(@NonNull LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            this.f22764a = (TextView) linearLayout.findViewById(C3162R.C3166id.month_title);
            ViewCompat.m39628a((View) this.f22764a, true);
            this.f22765b = (MaterialCalendarGridView) linearLayout.findViewById(C3162R.C3166id.month_grid);
            if (!z) {
                this.f22764a.setVisibility(8);
            }
        }
    }

    public MonthsPagerAdapter(@NonNull Context context, DateSelector<?> dateSelector, @NonNull CalendarConstraints calendarConstraints, MaterialCalendar.OnDayClickListener onDayClickListener) {
        Month m = calendarConstraints.m21042m();
        Month b = calendarConstraints.m21049b();
        Month l = calendarConstraints.m21043l();
        if (m.compareTo(l) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (l.compareTo(b) <= 0) {
            int b2 = MonthAdapter.f22752a * MaterialCalendar.m20997b(context);
            int b3 = MaterialDatePicker.m20965g(context) ? MaterialCalendar.m20997b(context) : 0;
            this.f22758c = context;
            this.f22762g = b2 + b3;
            this.f22759d = calendarConstraints;
            this.f22760e = dateSelector;
            this.f22761f = onDayClickListener;
            m37434a(true);
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    @NonNull
    /* renamed from: f */
    public Month m20933f(int i) {
        return this.f22759d.m21042m().m20955b(i);
    }

    @NonNull
    /* renamed from: g */
    public CharSequence m20932g(int i) {
        return m20933f(i).m20952c(this.f22758c);
    }

    /* renamed from: a */
    public void mo8886b(@NonNull ViewHolder viewHolder, int i) {
        Month b = this.f22759d.m21042m().m20955b(i);
        viewHolder.f22764a.setText(b.m20952c(viewHolder.itemView.getContext()));
        final MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) viewHolder.f22765b.findViewById(C3162R.C3166id.month_grid);
        if (materialCalendarGridView.getAdapter2() == null || !b.equals(materialCalendarGridView.getAdapter2().f22753b)) {
            MonthAdapter monthAdapter = new MonthAdapter(b, this.f22760e, this.f22759d);
            materialCalendarGridView.setNumColumns(b.f22748d);
            materialCalendarGridView.setAdapter((ListAdapter) monthAdapter);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().m20943a(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.datepicker.MonthsPagerAdapter.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                if (materialCalendarGridView.getAdapter2().m20937e(i2)) {
                    MonthsPagerAdapter.this.f22761f.mo20987a(materialCalendarGridView.getAdapter2().getItem(i2).longValue());
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public ViewHolder mo8887b(@NonNull ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C3162R.C3168layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.m20965g(viewGroup.getContext())) {
            return new ViewHolder(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.f22762g));
        return new ViewHolder(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f22759d.m21044k();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public long mo20548a(int i) {
        return this.f22759d.m21042m().m20955b(i).m20949p();
    }

    /* renamed from: a */
    public int m20936a(@NonNull Month month) {
        return this.f22759d.m21042m().m20954b(month);
    }
}
