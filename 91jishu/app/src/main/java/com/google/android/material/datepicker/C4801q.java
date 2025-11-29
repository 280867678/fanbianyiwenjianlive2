package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;
import p063c.p118i.p119a.p166b.C2555h;
import p063c.p118i.p119a.p166b.C2557j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes.dex */
public class C4801q extends RecyclerView.AbstractC0679h<C4803b> {

    /* renamed from: a */
    private final MaterialCalendar<?> f18615a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.q$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4802a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f18616a;

        View$OnClickListenerC4802a(int i) {
            this.f18616a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4801q.this.f18615a.m9791b0(C4801q.this.f18615a.m9799T().m9756F(C4789i.m9720C(this.f18616a, C4801q.this.f18615a.m9797V().f18588b)));
            C4801q.this.f18615a.m9790c0(MaterialCalendar.EnumC4769k.DAY);
        }
    }

    /* renamed from: com.google.android.material.datepicker.q$b */
    /* loaded from: classes.dex */
    public static class C4803b extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final TextView f18618a;

        C4803b(TextView textView) {
            super(textView);
            this.f18618a = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4801q(MaterialCalendar<?> materialCalendar) {
        this.f18615a = materialCalendar;
    }

    /* renamed from: b */
    private View.OnClickListener m9666b(int i) {
        return new View$OnClickListenerC4802a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m9665c(int i) {
        return i - this.f18615a.m9799T().m9751K().f18589c;
    }

    /* renamed from: d */
    int m9664d(int i) {
        return this.f18615a.m9799T().m9751K().f18589c + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: e */
    public void onBindViewHolder(C4803b c4803b, int i) {
        int m9664d = m9664d(i);
        String string = c4803b.f18618a.getContext().getString(C2557j.f11139y);
        c4803b.f18618a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(m9664d)));
        c4803b.f18618a.setContentDescription(String.format(string, Integer.valueOf(m9664d)));
        C4782c m9798U = this.f18615a.m9798U();
        Calendar m9672i = C4800p.m9672i();
        C4781b c4781b = m9672i.get(1) == m9664d ? m9798U.f18579f : m9798U.f18577d;
        for (Long l : this.f18615a.m9796W().m9734t()) {
            m9672i.setTimeInMillis(l.longValue());
            if (m9672i.get(1) == m9664d) {
                c4781b = m9798U.f18578e;
            }
        }
        c4781b.m9741d(c4803b.f18618a);
        c4803b.f18618a.setOnClickListener(m9666b(m9664d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: f */
    public C4803b mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4803b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2555h.f11079A, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f18615a.m9799T().m9750L();
    }
}
