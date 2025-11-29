package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;
import p063c.p120j.p121a.p168b.C2579h;
import p063c.p120j.p121a.p168b.C2581j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes.dex */
public class C4874q extends RecyclerView.AbstractC0679h<C4876b> {

    /* renamed from: a */
    private final MaterialCalendar<?> f18788a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.q$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4875a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f18789a;

        View$OnClickListenerC4875a(int i) {
            this.f18789a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4874q.this.f18788a.m10701g0(C4874q.this.f18788a.m10709Y().m10666F(C4862i.m10630C(this.f18789a, C4874q.this.f18788a.m10707a0().f18761b)));
            C4874q.this.f18788a.m10700h0(MaterialCalendar.EnumC4842k.DAY);
        }
    }

    /* renamed from: com.google.android.material.datepicker.q$b */
    /* loaded from: classes.dex */
    public static class C4876b extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final TextView f18791a;

        C4876b(TextView textView) {
            super(textView);
            this.f18791a = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4874q(MaterialCalendar<?> materialCalendar) {
        this.f18788a = materialCalendar;
    }

    /* renamed from: b */
    private View.OnClickListener m10576b(int i) {
        return new View$OnClickListenerC4875a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m10575c(int i) {
        return i - this.f18788a.m10709Y().m10661K().f18762c;
    }

    /* renamed from: d */
    int m10574d(int i) {
        return this.f18788a.m10709Y().m10661K().f18762c + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: e */
    public void onBindViewHolder(C4876b c4876b, int i) {
        int m10574d = m10574d(i);
        String string = c4876b.f18791a.getContext().getString(C2581j.f11167y);
        c4876b.f18791a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(m10574d)));
        c4876b.f18791a.setContentDescription(String.format(string, Integer.valueOf(m10574d)));
        C4855c m10708Z = this.f18788a.m10708Z();
        Calendar m10582i = C4873p.m10582i();
        C4854b c4854b = m10582i.get(1) == m10574d ? m10708Z.f18752f : m10708Z.f18750d;
        for (Long l : this.f18788a.m10706b0().m10644t()) {
            m10582i.setTimeInMillis(l.longValue());
            if (m10582i.get(1) == m10574d) {
                c4854b = m10708Z.f18751e;
            }
        }
        c4854b.m10651d(c4876b.f18791a);
        c4876b.f18791a.setOnClickListener(m10576b(m10574d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: f */
    public C4876b mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4876b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2579h.f11107A, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f18788a.m10709Y().m10660L();
    }
}
