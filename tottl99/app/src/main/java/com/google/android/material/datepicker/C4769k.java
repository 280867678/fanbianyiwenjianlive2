package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2537h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.k */
/* loaded from: classes.dex */
public class C4769k extends RecyclerView.AbstractC0662h<C4771b> {

    /* renamed from: a */
    private final Context f18587a;

    /* renamed from: b */
    private final C4754a f18588b;

    /* renamed from: c */
    private final AbstractC4760d<?> f18589c;

    /* renamed from: d */
    private final MaterialCalendar.AbstractC4747l f18590d;

    /* renamed from: e */
    private final int f18591e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.k$a */
    /* loaded from: classes.dex */
    public class C4770a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        final /* synthetic */ MaterialCalendarGridView f18592a;

        C4770a(MaterialCalendarGridView materialCalendarGridView) {
            this.f18592a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.f18592a.getAdapter2().mo17148n(i)) {
                C4769k.this.f18590d.mo17054a(this.f18592a.getAdapter2().getItem(i).longValue());
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$b */
    /* loaded from: classes.dex */
    public static class C4771b extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        final TextView f18594a;

        /* renamed from: b */
        final MaterialCalendarGridView f18595b;

        C4771b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C2535f.f11016G);
            this.f18594a = textView;
            C1132w.m6321o0(textView, true);
            this.f18595b = (MaterialCalendarGridView) linearLayout.findViewById(C2535f.f11012C);
            if (!z) {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4769k(Context context, AbstractC4760d<?> abstractC4760d, C4754a c4754a, MaterialCalendar.AbstractC4747l abstractC4747l) {
        C4766i mo17079K = c4754a.mo17079K();
        C4766i mo17076H = c4754a.mo17076H();
        C4766i mo17078J = c4754a.mo17078J();
        if (mo17079K.compareTo(mo17078J) <= 0) {
            if (mo17078J.compareTo(mo17076H) > 0) {
                throw new IllegalArgumentException("currentPage cannot be after lastPage");
            }
            int m21151X = C4768j.f18581a * MaterialCalendar.m21151X(context);
            int m21151X2 = MaterialDatePicker.m21189X(context) ? MaterialCalendar.m21151X(context) : 0;
            this.f18587a = context;
            this.f18591e = m21151X + m21151X2;
            this.f18588b = c4754a;
            this.f18589c = abstractC4760d;
            this.f18590d = abstractC4747l;
            setHasStableIds(true);
            return;
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4766i mo17149b(int i) {
        return this.f18588b.mo17079K().mo17122K(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public CharSequence mo17150c(int i) {
        return mo17149b(i).mo17120I(this.f18587a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int mo17151d(C4766i c4766i) {
        return this.f18588b.mo17079K().mo17123L(c4766i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: e */
    public void onBindViewHolder(C4771b c4771b, int i) {
        C4766i mo17122K = this.f18588b.mo17079K().mo17122K(i);
        c4771b.f18594a.setText(mo17122K.mo17120I(c4771b.itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c4771b.f18595b.findViewById(C2535f.f11012C);
        if (materialCalendarGridView.getAdapter2() == null || !mo17122K.equals(materialCalendarGridView.getAdapter2().f18582b)) {
            C4768j c4768j = new C4768j(mo17122K, this.f18589c, this.f18588b);
            materialCalendarGridView.setNumColumns(mo17122K.f18577d);
            materialCalendarGridView.setAdapter((ListAdapter) c4768j);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().mo17147m(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new C4770a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: f */
    public C4771b mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C2537h.f11102y, viewGroup, false);
        if (MaterialDatePicker.m21189X(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.C0674p(-1, this.f18591e));
            return new C4771b(linearLayout, true);
        }
        return new C4771b(linearLayout, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return this.f18588b.mo17077I();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public long getItemId(int i) {
        return this.f18588b.mo17079K().mo17122K(i).mo17121J();
    }
}
