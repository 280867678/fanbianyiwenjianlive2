package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import p063c.p118i.p119a.p166b.C2537h;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes.dex */
public class C4768j extends BaseAdapter {

    /* renamed from: a */
    static final int f18581a = C4777p.m21291k().getMaximum(4);

    /* renamed from: b */
    final C4766i f18582b;

    /* renamed from: c */
    final AbstractC4760d<?> f18583c;

    /* renamed from: d */
    private Collection<Long> f18584d;

    /* renamed from: e */
    C4759c f18585e;

    /* renamed from: f */
    final C4754a f18586f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4768j(C4766i c4766i, AbstractC4760d<?> abstractC4760d, C4754a c4754a) {
        this.f18582b = c4766i;
        this.f18583c = abstractC4760d;
        this.f18586f = c4754a;
        this.f18584d = abstractC4760d.mo17101t();
    }

    /* renamed from: e */
    private void m21253e(Context context) {
        if (this.f18585e == null) {
            this.f18585e = new C4759c(context);
        }
    }

    /* renamed from: h */
    private boolean m21254h(long j) {
        Iterator<Long> it = this.f18583c.mo17101t().iterator();
        while (it.hasNext()) {
            if (C4777p.m21281a(j) == C4777p.m21281a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m21255k(TextView textView, long j) {
        C4758b c4758b;
        if (textView == null) {
            return;
        }
        if (this.f18586f.mo17075G().mo17091q(j)) {
            textView.setEnabled(true);
            if (m21254h(j)) {
                c4758b = this.f18585e.f18562b;
            } else {
                int i = (C4777p.m21289i().getTimeInMillis() > j ? 1 : (C4777p.m21289i().getTimeInMillis() == j ? 0 : -1));
                C4759c c4759c = this.f18585e;
                c4758b = i == 0 ? c4759c.f18563c : c4759c.f18561a;
            }
        } else {
            textView.setEnabled(false);
            c4758b = this.f18585e.f18567g;
        }
        c4758b.mo17094d(textView);
    }

    /* renamed from: l */
    private void m21256l(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (C4766i.m21241D(j).equals(this.f18582b)) {
            m21255k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().mo17134a(this.f18582b.mo17119H(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo17134a(int i) {
        return mo17135b() + (i - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo17135b() {
        return this.f18582b.mo17117F();
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public Long getItem(int i) {
        if (i < this.f18582b.mo17117F() || i > mo17145i()) {
            return null;
        }
        return Long.valueOf(this.f18582b.mo17118G(mo17146j(i)));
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
        m21253e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C2537h.f11099v, viewGroup, false);
        }
        int mo17135b = i - mo17135b();
        if (mo17135b >= 0) {
            C4766i c4766i = this.f18582b;
            if (mo17135b < c4766i.f18578e) {
                int i2 = mo17135b + 1;
                textView.setTag(c4766i);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                long mo17118G = this.f18582b.mo17118G(i2);
                textView.setContentDescription(this.f18582b.f18576c == C4766i.m21242E().f18576c ? C4761e.m21228a(mo17118G) : C4761e.m21231d(mo17118G));
                textView.setVisibility(0);
                textView.setEnabled(true);
                item = getItem(i);
                if (item != null) {
                    return textView;
                }
                m21255k(textView, item.longValue());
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
    public boolean mo17138f(int i) {
        return i % this.f18582b.f18577d == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean mo17139g(int i) {
        return (i + 1) % this.f18582b.f18577d == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f18582b.f18578e + mo17135b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f18582b.f18577d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int mo17145i() {
        return (this.f18582b.mo17117F() + this.f18582b.f18578e) - 1;
    }

    /* renamed from: j */
    int mo17146j(int i) {
        return (i - this.f18582b.mo17117F()) + 1;
    }

    /* renamed from: m */
    public void mo17147m(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l : this.f18584d) {
            m21256l(materialCalendarGridView, l.longValue());
        }
        AbstractC4760d<?> abstractC4760d = this.f18583c;
        if (abstractC4760d != null) {
            for (Long l2 : abstractC4760d.mo17101t()) {
                m21256l(materialCalendarGridView, l2.longValue());
            }
            this.f18584d = this.f18583c.mo17101t();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public boolean mo17148n(int i) {
        return i >= mo17135b() && i <= mo17145i();
    }
}
