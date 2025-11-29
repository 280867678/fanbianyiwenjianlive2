package com.applandeo.materialcalendarview.p096b;

import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.applandeo.materialcalendarview.C3232R;
import com.applandeo.materialcalendarview.C3277q;
import com.applandeo.materialcalendarview.adapters.CalendarPageAdapter;
import com.applandeo.materialcalendarview.p097c.C3258b;
import com.applandeo.materialcalendarview.p097c.C3260d;
import com.applandeo.materialcalendarview.p097c.C3261e;
import com.applandeo.materialcalendarview.p097c.C3263g;
import com.p042a.p043a.C2375o;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

/* renamed from: com.applandeo.materialcalendarview.b.a */
/* loaded from: classes2.dex */
public class C3245a implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    private CalendarPageAdapter f9724a;

    /* renamed from: b */
    private C3258b f9725b;

    /* renamed from: c */
    private int f9726c;

    public C3245a(CalendarPageAdapter calendarPageAdapter, C3258b bVar, int i) {
        this.f9724a = calendarPageAdapter;
        this.f9725b = bVar;
        this.f9726c = i < 0 ? 11 : i;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime((Date) adapterView.getItemAtPosition(i));
        if (this.f9725b.m61157s() != null) {
            m61218d(gregorianCalendar);
        }
        int a = this.f9725b.m61197a();
        if (a == 0) {
            this.f9724a.m61252b(new C3263g(view, gregorianCalendar));
        } else if (a == 1) {
            m61236a(view, gregorianCalendar);
        } else if (a == 2) {
            m61226b(view, gregorianCalendar);
        } else if (a == 3) {
            m61222c(view, gregorianCalendar);
        }
    }

    /* renamed from: a */
    private void m61236a(View view, Calendar calendar) {
        C3263g b = this.f9724a.m61253b();
        TextView textView = (TextView) view.findViewById(C3232R.C3235id.dayLabel);
        if (m61230a(b, calendar)) {
            m61221c(textView, calendar);
            m61231a(b);
        }
    }

    /* renamed from: b */
    private void m61226b(View view, Calendar calendar) {
        TextView textView = (TextView) view.findViewById(C3232R.C3235id.dayLabel);
        if (m61228a(calendar) && m61223b(calendar)) {
            C3263g gVar = new C3263g(textView, calendar);
            if (!this.f9724a.m61256a().contains(gVar)) {
                C3261e.m61139a(textView, this.f9725b);
            } else {
                m61231a(gVar);
            }
            this.f9724a.m61254a(gVar);
        }
    }

    /* renamed from: c */
    private void m61222c(View view, Calendar calendar) {
        TextView textView = (TextView) view.findViewById(C3232R.C3235id.dayLabel);
        if (m61228a(calendar) && m61223b(calendar)) {
            List<C3263g> a = this.f9724a.m61256a();
            if (a.size() > 1) {
                m61235a(textView, calendar);
            }
            if (a.size() == 1) {
                m61225b(textView, calendar);
            }
            if (a.isEmpty()) {
                m61221c(textView, calendar);
            }
        }
    }

    /* renamed from: a */
    private void m61235a(TextView textView, Calendar calendar) {
        C2375o.m67874a((Iterable) this.f9724a.m61256a()).m67855b(C3246b.m61216a(this));
        m61221c(textView, calendar);
    }

    /* renamed from: b */
    private void m61225b(TextView textView, Calendar calendar) {
        C2375o.m67874a((Iterable) C3260d.m61142c(this.f9724a.m61253b().m61134b(), calendar)).m67892a(C3247c.m61215a(this)).m67855b(C3248d.m61214a(this));
        C3261e.m61139a(textView, this.f9725b);
        this.f9724a.m61254a(new C3263g(textView, calendar));
        this.f9724a.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static /* synthetic */ boolean m61220c(C3245a aVar, Calendar calendar) {
        return !aVar.f9725b.m61155u().contains(calendar);
    }

    /* renamed from: c */
    private void m61221c(TextView textView, Calendar calendar) {
        C3261e.m61139a(textView, this.f9725b);
        this.f9724a.m61252b(new C3263g(textView, calendar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m61231a(C3263g gVar) {
        C3261e.m61138a(gVar.m61134b(), C3260d.m61148a(), (TextView) gVar.m61136a(), this.f9725b);
    }

    /* renamed from: a */
    private boolean m61228a(Calendar calendar) {
        return calendar.get(2) == this.f9726c && m61219c(calendar);
    }

    /* renamed from: b */
    private boolean m61223b(Calendar calendar) {
        return !this.f9725b.m61155u().contains(calendar);
    }

    /* renamed from: c */
    private boolean m61219c(Calendar calendar) {
        return (this.f9725b.m61169k() == null || !calendar.before(this.f9725b.m61169k())) && (this.f9725b.m61167l() == null || !calendar.after(this.f9725b.m61167l()));
    }

    /* renamed from: a */
    private boolean m61230a(C3263g gVar, Calendar calendar) {
        return gVar != null && !calendar.equals(gVar.m61134b()) && m61228a(calendar) && m61223b(calendar);
    }

    /* renamed from: d */
    private void m61218d(Calendar calendar) {
        if (this.f9725b.m61156t() == null) {
            m61217e(calendar);
        } else {
            C2375o.m67874a((Iterable) this.f9725b.m61156t()).m67892a(C3249e.m61212a(calendar)).m67820l().m67985a(C3250f.m61211a(this), RunnableC3251g.m61210a(this, calendar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m61217e(Calendar calendar) {
        m61229a(new C3277q(calendar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m61229a(C3277q qVar) {
        qVar.m61108a(this.f9725b.m61155u().contains(qVar.m61107b()) || !m61219c(qVar.m61107b()));
        this.f9725b.m61157s().onDayClick(qVar);
    }
}
