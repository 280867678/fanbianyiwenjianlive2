package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import p063c.p120j.p121a.p168b.C2579h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes.dex */
public class C4864j extends BaseAdapter {

    /* renamed from: a */
    static final int f18767a = C4873p.m10580k().getMaximum(4);

    /* renamed from: b */
    final C4862i f18768b;

    /* renamed from: c */
    final AbstractC4856d<?> f18769c;

    /* renamed from: d */
    private Collection<Long> f18770d;

    /* renamed from: e */
    C4855c f18771e;

    /* renamed from: f */
    final C4850a f18772f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4864j(C4862i c4862i, AbstractC4856d<?> abstractC4856d, C4850a c4850a) {
        this.f18768b = c4862i;
        this.f18769c = abstractC4856d;
        this.f18772f = c4850a;
        this.f18770d = abstractC4856d.m10644t();
    }

    /* renamed from: e */
    private void m10613e(Context context) {
        if (this.f18771e == null) {
            this.f18771e = new C4855c(context);
        }
    }

    /* renamed from: h */
    private boolean m10610h(long j) {
        Iterator<Long> it = this.f18769c.m10644t().iterator();
        while (it.hasNext()) {
            if (C4873p.m10590a(j) == C4873p.m10590a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m10607k(TextView textView, long j) {
        C4854b c4854b;
        if (textView == null) {
            return;
        }
        if (this.f18772f.m10665G().mo10636q(j)) {
            textView.setEnabled(true);
            if (m10610h(j)) {
                c4854b = this.f18771e.f18748b;
            } else {
                int i = (C4873p.m10582i().getTimeInMillis() > j ? 1 : (C4873p.m10582i().getTimeInMillis() == j ? 0 : -1));
                C4855c c4855c = this.f18771e;
                c4854b = i == 0 ? c4855c.f18749c : c4855c.f18747a;
            }
        } else {
            textView.setEnabled(false);
            c4854b = this.f18771e.f18753g;
        }
        c4854b.m10651d(textView);
    }

    /* renamed from: l */
    private void m10606l(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (C4862i.m10629D(j).equals(this.f18768b)) {
            m10607k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().m10617a(this.f18768b.m10625H(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m10617a(int i) {
        return m10616b() + (i - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m10616b() {
        return this.f18768b.m10627F();
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public Long getItem(int i) {
        if (i < this.f18768b.m10627F() || i > m10609i()) {
            return null;
        }
        return Long.valueOf(this.f18768b.m10626G(m10608j(i)));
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
        m10613e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2579h.f11133v, viewGroup, false);
        }
        int m10616b = i - m10616b();
        if (m10616b >= 0) {
            C4862i c4862i = this.f18768b;
            if (m10616b < c4862i.f18764e) {
                int i2 = m10616b + 1;
                textView.setTag(c4862i);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                long m10626G = this.f18768b.m10626G(i2);
                textView.setContentDescription(this.f18768b.f18762c == C4862i.m10628E().f18762c ? C4857e.m10642a(m10626G) : C4857e.m10639d(m10626G));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i);
                if (item != null) {
                    return textView;
                }
                m10607k(textView, item.longValue());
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
    public boolean m10612f(int i) {
        return i % this.f18768b.f18763d == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m10611g(int i) {
        return (i + 1) % this.f18768b.f18763d == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f18768b.f18764e + m10616b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f18768b.f18763d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m10609i() {
        return (this.f18768b.m10627F() + this.f18768b.f18764e) - 1;
    }

    /* renamed from: j */
    int m10608j(int i) {
        return (i - this.f18768b.m10627F()) + 1;
    }

    /* renamed from: m */
    public void m10605m(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l : this.f18770d) {
            m10606l(materialCalendarGridView, l.longValue());
        }
        AbstractC4856d<?> abstractC4856d = this.f18769c;
        if (abstractC4856d != null) {
            for (Long l2 : abstractC4856d.m10644t()) {
                m10606l(materialCalendarGridView, l2.longValue());
            }
            this.f18770d = this.f18769c.m10644t();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean m10604n(int i) {
        return i >= m10616b() && i <= m10609i();
    }
}
