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
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2579h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.k */
/* loaded from: classes.dex */
public class C4865k extends RecyclerView.AbstractC0679h<C4867b> {

    /* renamed from: a */
    private final Context f18773a;

    /* renamed from: b */
    private final C4850a f18774b;

    /* renamed from: c */
    private final AbstractC4856d<?> f18775c;

    /* renamed from: d */
    private final MaterialCalendar.AbstractC4843l f18776d;

    /* renamed from: e */
    private final int f18777e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.k$a */
    /* loaded from: classes.dex */
    public class C4866a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        final /* synthetic */ MaterialCalendarGridView f18778a;

        C4866a(MaterialCalendarGridView materialCalendarGridView) {
            this.f18778a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.f18778a.getAdapter2().m10604n(i)) {
                C4865k.this.f18776d.mo10696a(this.f18778a.getAdapter2().getItem(i).longValue());
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.k$b */
    /* loaded from: classes.dex */
    public static class C4867b extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final TextView f18780a;

        /* renamed from: b */
        final MaterialCalendarGridView f18781b;

        C4867b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C2577f.f11050G);
            this.f18780a = textView;
            C1158w.m22572o0(textView, true);
            this.f18781b = (MaterialCalendarGridView) linearLayout.findViewById(C2577f.f11046C);
            if (!z) {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4865k(Context context, AbstractC4856d<?> abstractC4856d, C4850a c4850a, MaterialCalendar.AbstractC4843l abstractC4843l) {
        C4862i m10661K = c4850a.m10661K();
        C4862i m10664H = c4850a.m10664H();
        C4862i m10662J = c4850a.m10662J();
        if (m10661K.compareTo(m10662J) <= 0) {
            if (m10662J.compareTo(m10664H) > 0) {
                throw new IllegalArgumentException("currentPage cannot be after lastPage");
            }
            int m10705c0 = C4864j.f18767a * MaterialCalendar.m10705c0(context);
            int m10705c02 = MaterialDatePicker.m10676c0(context) ? MaterialCalendar.m10705c0(context) : 0;
            this.f18773a = context;
            this.f18777e = m10705c0 + m10705c02;
            this.f18774b = c4850a;
            this.f18775c = abstractC4856d;
            this.f18776d = abstractC4843l;
            setHasStableIds(true);
            return;
        }
        throw new IllegalArgumentException("firstPage cannot be after currentPage");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4862i m10602b(int i) {
        return this.f18774b.m10661K().m10622K(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public CharSequence m10601c(int i) {
        return m10602b(i).m10624I(this.f18773a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m10600d(C4862i c4862i) {
        return this.f18774b.m10661K().m10621L(c4862i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: e */
    public void onBindViewHolder(C4867b c4867b, int i) {
        C4862i m10622K = this.f18774b.m10661K().m10622K(i);
        c4867b.f18780a.setText(m10622K.m10624I(c4867b.itemView.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c4867b.f18781b.findViewById(C2577f.f11046C);
        if (materialCalendarGridView.getAdapter2() == null || !m10622K.equals(materialCalendarGridView.getAdapter2().f18768b)) {
            C4864j c4864j = new C4864j(m10622K, this.f18775c, this.f18774b);
            materialCalendarGridView.setNumColumns(m10622K.f18763d);
            materialCalendarGridView.setAdapter((ListAdapter) c4864j);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().m10605m(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new C4866a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: f */
    public C4867b mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C2579h.f11136y, viewGroup, false);
        if (MaterialDatePicker.m10676c0(viewGroup.getContext())) {
            linearLayout.setLayoutParams(new RecyclerView.C0691p(-1, this.f18777e));
            return new C4867b(linearLayout, true);
        }
        return new C4867b(linearLayout, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f18774b.m10663I();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public long getItemId(int i) {
        return this.f18774b.m10661K().m10622K(i).m10623J();
    }
}
