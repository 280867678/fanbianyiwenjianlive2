package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import p063c.p118i.p119a.p166b.C2555h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes.dex */
public class C4791j extends BaseAdapter {

    /* renamed from: a */
    static final int f18594a = C4800p.m9670k().getMaximum(4);

    /* renamed from: b */
    final C4789i f18595b;

    /* renamed from: c */
    final AbstractC4783d<?> f18596c;

    /* renamed from: d */
    private Collection<Long> f18597d;

    /* renamed from: e */
    C4782c f18598e;

    /* renamed from: f */
    final C4777a f18599f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4791j(C4789i c4789i, AbstractC4783d<?> abstractC4783d, C4777a c4777a) {
        this.f18595b = c4789i;
        this.f18596c = abstractC4783d;
        this.f18599f = c4777a;
        this.f18597d = abstractC4783d.m9734t();
    }

    /* renamed from: e */
    private void m9703e(Context context) {
        if (this.f18598e == null) {
            this.f18598e = new C4782c(context);
        }
    }

    /* renamed from: h */
    private boolean m9700h(long j) {
        Iterator<Long> it = this.f18596c.m9734t().iterator();
        while (it.hasNext()) {
            if (C4800p.m9680a(j) == C4800p.m9680a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m9697k(TextView textView, long j) {
        C4781b c4781b;
        if (textView == null) {
            return;
        }
        if (this.f18599f.m9755G().mo9726q(j)) {
            textView.setEnabled(true);
            if (m9700h(j)) {
                c4781b = this.f18598e.f18575b;
            } else {
                int i = (C4800p.m9672i().getTimeInMillis() > j ? 1 : (C4800p.m9672i().getTimeInMillis() == j ? 0 : -1));
                C4782c c4782c = this.f18598e;
                c4781b = i == 0 ? c4782c.f18576c : c4782c.f18574a;
            }
        } else {
            textView.setEnabled(false);
            c4781b = this.f18598e.f18580g;
        }
        c4781b.m9741d(textView);
    }

    /* renamed from: l */
    private void m9696l(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (C4789i.m9719D(j).equals(this.f18595b)) {
            m9697k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().m9707a(this.f18595b.m9715H(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m9707a(int i) {
        return m9706b() + (i - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m9706b() {
        return this.f18595b.m9717F();
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public Long getItem(int i) {
        if (i < this.f18595b.m9717F() || i > m9699i()) {
            return null;
        }
        return Long.valueOf(this.f18595b.m9716G(m9698j(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0081  */
    @Override // android.widget.Adapter
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        Long item;
        m9703e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2555h.f11105v, viewGroup, false);
        }
        int m9706b = i - m9706b();
        if (m9706b >= 0) {
            C4789i c4789i = this.f18595b;
            if (m9706b < c4789i.f18591e) {
                int i2 = m9706b + 1;
                textView.setTag(c4789i);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                long m9716G = this.f18595b.m9716G(i2);
                textView.setContentDescription(this.f18595b.f18589c == C4789i.m9718E().f18589c ? C4784e.m9732a(m9716G) : C4784e.m9729d(m9716G));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i);
                if (item != null) {
                    return textView;
                }
                m9697k(textView, item.longValue());
                return textView;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        item = getItem(i);
        if (item != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m9702f(int i) {
        return i % this.f18595b.f18590d == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m9701g(int i) {
        return (i + 1) % this.f18595b.f18590d == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f18595b.f18591e + m9706b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f18595b.f18590d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m9699i() {
        return (this.f18595b.m9717F() + this.f18595b.f18591e) - 1;
    }

    /* renamed from: j */
    int m9698j(int i) {
        return (i - this.f18595b.m9717F()) + 1;
    }

    /* renamed from: m */
    public void m9695m(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l : this.f18597d) {
            m9696l(materialCalendarGridView, l.longValue());
        }
        AbstractC4783d<?> abstractC4783d = this.f18596c;
        if (abstractC4783d != null) {
            for (Long l2 : abstractC4783d.m9734t()) {
                m9696l(materialCalendarGridView, l2.longValue());
            }
            this.f18597d = this.f18596c.m9734t();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean m9694n(int i) {
        return i >= m9706b() && i <= m9699i();
    }
}
