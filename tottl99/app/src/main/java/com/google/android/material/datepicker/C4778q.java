package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.Calendar;
import java.util.Locale;
import p063c.p118i.p119a.p166b.C2537h;
import p063c.p118i.p119a.p166b.C2539j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.q */
/* loaded from: classes.dex */
public class C4778q extends RecyclerView.AbstractC0662h<C4780b> {

    /* renamed from: a */
    private final MaterialCalendar<?> f18602a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.q$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4779a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f18603a;

        View$OnClickListenerC4779a(int i) {
            this.f18603a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4778q.this.f18602a.mo17050b0(C4778q.this.f18602a.mo17045T().mo17074F(C4766i.m21240C(this.f18603a, C4778q.this.f18602a.mo17047V().f18575b)));
            C4778q.this.f18602a.mo17051c0(MaterialCalendar.EnumC4746k.DAY);
        }
    }

    /* renamed from: com.google.android.material.datepicker.q$b */
    /* loaded from: classes.dex */
    public static class C4780b extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        final TextView f18605a;

        C4780b(TextView textView) {
            super(textView);
            this.f18605a = textView;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4778q(MaterialCalendar<?> materialCalendar) {
        this.f18602a = materialCalendar;
    }

    /* renamed from: b */
    private View.OnClickListener m21295b(int i) {
        return new View$OnClickListenerC4779a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo17158c(int i) {
        return i - this.f18602a.mo17045T().mo17079K().f18576c;
    }

    /* renamed from: d */
    int mo17159d(int i) {
        return this.f18602a.mo17045T().mo17079K().f18576c + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: e */
    public void onBindViewHolder(C4780b c4780b, int i) {
        int mo17159d = mo17159d(i);
        String string = c4780b.f18605a.getContext().getString(C2539j.f11133y);
        c4780b.f18605a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(mo17159d)));
        c4780b.f18605a.setContentDescription(String.format(string, Integer.valueOf(mo17159d)));
        C4759c mo17046U = this.f18602a.mo17046U();
        Calendar m21289i = C4777p.m21289i();
        C4758b c4758b = m21289i.get(1) == mo17159d ? mo17046U.f18566f : mo17046U.f18564d;
        for (Long l : this.f18602a.mo17048W().mo17101t()) {
            m21289i.setTimeInMillis(l.longValue());
            if (m21289i.get(1) == mo17159d) {
                c4758b = mo17046U.f18565e;
            }
        }
        c4758b.mo17094d(c4780b.f18605a);
        c4780b.f18605a.setOnClickListener(m21295b(mo17159d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: f */
    public C4780b mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4780b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2537h.f11073A, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return this.f18602a.mo17045T().mo17080L();
    }
}
