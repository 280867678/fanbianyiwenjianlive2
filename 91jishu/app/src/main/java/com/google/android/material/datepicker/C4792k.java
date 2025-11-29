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
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2555h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.k */
/* loaded from: classes.dex */
public class C4792k extends RecyclerView.AbstractC0679h<C4794b> {

    /* renamed from: a */
    private final Context f18600a;

    /* renamed from: b */
    private final C4777a f18601b;

    /* renamed from: c */
    private final AbstractC4783d<?> f18602c;

    /* renamed from: d */
    private final MaterialCalendar.AbstractC4770l f18603d;

    /* renamed from: e */
    private final int f18604e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.k$a */
    /* loaded from: classes.dex */
    public class C4793a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        final /* synthetic */ MaterialCalendarGridView f18605a;

        C4793a(MaterialCalendarGridView materialCalendarGridView) {
            this.f18605a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.f18605a.getAdapter2().m9694n(i)) {
                C4792k.this.f18603d.mo9786a(this.f18605a.getAdapter2().getItem(i).longValue());
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$b */
    /* loaded from: classes.dex */
    public static class C4794b extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final TextView f18607a;

        /* renamed from: b */
        final MaterialCalendarGridView f18608b;

        C4794b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C2553f.f11022G);
            this.f18607a = textView;
            C1150w.m21527o0(textView, true);
            this.f18608b = (MaterialCalendarGridView) linearLayout.findViewById(C2553f.f11018C);
            if (!z) {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4792k(Context context, AbstractC4783d<?> abstractC4783d, C4777a c4777a, MaterialCalendar.AbstractC4770l abstractC4770l) {
        C4789i m9751K = c4777a.m9751K();
        C4789i m9754H = c4777a.m9754H();
        C4789i m9752J = c4777a.m9752J();
        if (m9751K.compareTo(m9752J) <= 0) {
            if (m9752J.compareTo(m9754H) > 0) {
                throw new IllegalArgumentException("currentPage cannot be after lastPage");
            }
            int m9795X = C4791j.f18594a * MaterialCalendar.m9795X(context);
            int m9795X2 = MaterialDatePicker.m9766X(context) ? MaterialCalendar.m9795X(context) : 0;
            this.f18600a = context;
            this.f18604e = m9795X + m9795X2;
            this.f18601b = c4777a;
            this.f18602c = abstractC4783d;
            this.f18603d = abstractC4770l;
            setHasStableIds(true);
            return;
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4789i m9692b(int i) {
        return this.f18601b.m9751K().m9712K(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public CharSequence m9691c(int i) {
        return m9692b(i).m9714I(this.f18600a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m9690d(C4789i c4789i) {
        return this.f18601b.m9751K().m9711L(c4789i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: e */
    public void onBindViewHolder(C4794b c4794b, int i) {
        C4789i m9712K = this.f18601b.m9751K().m9712K(i);
        c4794b.f18607a.setText(m9712K.m9714I(c4794b.itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c4794b.f18608b.findViewById(C2553f.f11018C);
        if (materialCalendarGridView.getAdapter2() == null || !m9712K.equals(materialCalendarGridView.getAdapter2().f18595b)) {
            C4791j c4791j = new C4791j(m9712K, this.f18602c, this.f18601b);
            materialCalendarGridView.setNumColumns(m9712K.f18590d);
            materialCalendarGridView.setAdapter((ListAdapter) c4791j);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().m9695m(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new C4793a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: f */
    public C4794b mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C2555h.f11108y, viewGroup, false);
        if (MaterialDatePicker.m9766X(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.C0691p(-1, this.f18604e));
            return new C4794b(linearLayout, true);
        }
        return new C4794b(linearLayout, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f18601b.m9753I();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public long getItemId(int i) {
        return this.f18601b.m9751K().m9712K(i).m9713J();
    }
}
