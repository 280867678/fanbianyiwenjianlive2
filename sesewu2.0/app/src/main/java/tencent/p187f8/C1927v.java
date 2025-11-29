package tencent.p187f8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;

import tencent.p458o0.C3607v;
import tencent.p458o0.ViewCompat;

/* compiled from: MonthsPagerAdapter.java */
/* renamed from: tencent.f8.v */
/* loaded from: classes.dex */
public class C1927v extends RecyclerView.AbstractC0158g<C1928a> {

    /* renamed from: a */
    public final Context f9130a;

    /* renamed from: b */
    public final CalendarConstraints f9131b;

    /* renamed from: c */
    public final DateSelector<?> f9132c;

    /* renamed from: d */
    public final MaterialCalendar.AbstractC1914f f9133d;

    /* renamed from: e */
    public final int f9134e;

    /* compiled from: MonthsPagerAdapter.java */
    /* renamed from: tencent.f8.v$a */
    /* loaded from: classes.dex */
    public static class C1928a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public final TextView f9135a;

        /* renamed from: b */
        public final MaterialCalendarGridView f9136b;

        public C1928a(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.f9135a = textView;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            new C3607v(R.id.tag_accessibility_heading, Boolean.class, 28).m6516e(textView, Boolean.TRUE);
            this.f9136b = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (!z) {
                textView.setVisibility(8);
            }
        }
    }

    public C1927v(Context context, DateSelector<?> dVar, CalendarConstraints aVar, MaterialCalendar.AbstractC1914f fVar) {
        Month sVar = aVar.f9039a;
        Month sVar2 = aVar.f9040b;
        Month sVar3 = aVar.f9042d;
        if (sVar.compareTo(sVar3) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (sVar3.compareTo(sVar2) <= 0) {
            int i = MonthAdapter.f9123f;
            int i2 = MaterialCalendar.f9073p0;
            int dimensionPixelSize = i * context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
            int dimensionPixelSize2 = MaterialDatePicker.m8631f1(context) ? context.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0;
            this.f9130a = context;
            this.f9134e = dimensionPixelSize + dimensionPixelSize2;
            this.f9131b = aVar;
            this.f9132c = dVar;
            this.f9133d = fVar;
            setHasStableIds(true);
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    /* renamed from: a */
    public Month m8612a(int i) {
        return this.f9131b.f9039a.m8620w(i);
    }

    /* renamed from: b */
    public int m8611b(Month sVar) {
        return this.f9131b.f9039a.m8619x(sVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f9131b.f9044f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public long getItemId(int i) {
        return this.f9131b.f9039a.m8620w(i).f9116a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C1928a aVar, int i) {
        C1928a aVar2 = aVar;
        Month w = this.f9131b.f9039a.m8620w(i);
        aVar2.f9135a.setText(w.m8621t(aVar2.itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) aVar2.f9136b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter2() == null || !w.equals(materialCalendarGridView.getAdapter2().f9124a)) {
            MonthAdapter tVar = new MonthAdapter(w, this.f9132c, this.f9131b);
            materialCalendarGridView.setNumColumns(w.f9119d);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.invalidate();
            MonthAdapter a = materialCalendarGridView.getAdapter2();
            for (Long l : a.f9126c) {
                a.m8613f(materialCalendarGridView, l.longValue());
            }
            DateSelector<?> dVar = a.f9125b;
            if (dVar != null) {
                for (Long l2 : dVar.m8641o()) {
                    a.m8613f(materialCalendarGridView, l2.longValue());
                }
                a.f9126c = a.f9125b.m8641o();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new MonthsPagerAdapter(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C1928a onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.m8631f1(viewGroup.getContext())) {
            return new C1928a(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C0174p(-1, this.f9134e));
        return new C1928a(linearLayout, true);
    }
}
