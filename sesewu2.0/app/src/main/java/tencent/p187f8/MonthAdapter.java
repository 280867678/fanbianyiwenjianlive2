package tencent.p187f8;

import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: tencent.f8.t */
/* loaded from: classes.dex */
public class MonthAdapter extends BaseAdapter {

    /* renamed from: f */
    public static final int f9123f = UtcDates.m8650e().getMaximum(4);

    /* renamed from: a */
    public final Month f9124a;

    /* renamed from: b */
    public final DateSelector<?> f9125b;

    /* renamed from: c */
    public Collection<Long> f9126c;

    /* renamed from: d */
    public CalendarStyle f9127d;

    /* renamed from: e */
    public final CalendarConstraints f9128e;

    public MonthAdapter(Month sVar, DateSelector<?> dVar, CalendarConstraints aVar) {
        this.f9124a = sVar;
        this.f9125b = dVar;
        this.f9128e = aVar;
        this.f9126c = dVar.m8641o();
    }

    /* renamed from: a */
    public int m8618a(int i) {
        return m8617b() + (i - 1);
    }

    /* renamed from: b */
    public int m8617b() {
        return this.f9124a.m8622n();
    }

    /* renamed from: c */
    public Long getItem(int i) {
        if (i < this.f9124a.m8622n() || i > m8615d()) {
            return null;
        }
        Month sVar = this.f9124a;
        Calendar b = UtcDates.m8653b(sVar.f9116a);
        b.set(5, (i - sVar.m8622n()) + 1);
        return Long.valueOf(b.getTimeInMillis());
    }

    /* renamed from: d */
    public int m8615d() {
        return (this.f9124a.m8622n() + this.f9124a.f9120e) - 1;
    }

    /* renamed from: e */
    public final void m8614e(TextView textView, long j) {
        CalendarItemStyle bVar;
        if (textView != null) {
            boolean z = false;
            if (this.f9128e.f9041c.mo8637j(j)) {
                textView.setEnabled(true);
                Iterator<Long> it = this.f9125b.m8641o().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (UtcDates.m8654a(j) == UtcDates.m8654a(it.next().longValue())) {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    bVar = this.f9127d.f9060b;
                } else if (UtcDates.m8651d().getTimeInMillis() == j) {
                    bVar = this.f9127d.f9061c;
                } else {
                    bVar = this.f9127d.f9059a;
                }
            } else {
                textView.setEnabled(false);
                bVar = this.f9127d.f9065g;
            }
            bVar.m8647b(textView);
        }
    }

    /* renamed from: f */
    public final void m8613f(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.m8623k(j).equals(this.f9124a)) {
            Calendar b = UtcDates.m8653b(this.f9124a.f9116a);
            b.setTimeInMillis(j);
            m8614e((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().m8618a(b.get(5)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return m8617b() + this.f9124a.f9120e;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f9124a.f9119d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e1  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r9, android.view.View r10, android.view.ViewGroup r11) {
        /*
            r8 = this;
            android.content.Context r0 = r11.getContext()
            tencent.f8.c r1 = r8.f9127d
            if (r1 != 0) goto Lf
            tencent.f8.c r1 = new tencent.f8.c
            r1.<init>(r0)
            r8.f9127d = r1
        Lf:
            r0 = r10
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r10 != 0) goto L27
            android.content.Context r10 = r11.getContext()
            android.view.LayoutInflater r10 = android.view.LayoutInflater.from(r10)
            r0 = 2131558618(0x7f0d00da, float:1.8742557E38)
            android.view.View r10 = r10.inflate(r0, r11, r1)
            r0 = r10
            android.widget.TextView r0 = (android.widget.TextView) r0
        L27:
            int r10 = r8.m8617b()
            int r10 = r9 - r10
            if (r10 < 0) goto Ld2
            tencent.f8.s r11 = r8.f9124a
            int r2 = r11.f9120e
            if (r10 < r2) goto L37
            goto Ld2
        L37:
            r2 = 1
            int r10 = r10 + r2
            r0.setTag(r11)
            android.content.res.Resources r11 = r0.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            java.util.Locale r11 = r11.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r11 = java.lang.String.format(r11, r4, r3)
            r0.setText(r11)
            tencent.f8.s r11 = r8.f9124a
            java.util.Calendar r11 = r11.f9116a
            java.util.Calendar r11 = tencent.p187f8.UtcDates.m8653b(r11)
            r3 = 5
            r11.set(r3, r10)
            long r10 = r11.getTimeInMillis()
            tencent.f8.s r4 = r8.f9124a
            int r4 = r4.f9118c
            java.util.Calendar r5 = tencent.p187f8.UtcDates.m8651d()
            r5.set(r3, r2)
            java.util.Calendar r5 = tencent.p187f8.UtcDates.m8653b(r5)
            r6 = 2
            r5.get(r6)
            int r6 = r5.get(r2)
            r7 = 7
            r5.getMaximum(r7)
            r5.getActualMaximum(r3)
            r5.getTimeInMillis()
            java.lang.String r3 = "UTC"
            if (r4 != r6) goto Lac
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.util.concurrent.atomic.AtomicReference<tencent.f8.z> r5 = tencent.p187f8.UtcDates.f9051a
            java.lang.String r5 = "MMMEd"
            android.icu.text.DateFormat r4 = android.icu.text.DateFormat.getInstanceForSkeleton(r5, r4)
            android.icu.util.TimeZone r3 = android.icu.util.TimeZone.getTimeZone(r3)
            r4.setTimeZone(r3)
            java.util.Date r3 = new java.util.Date
            r3.<init>(r10)
            java.lang.String r10 = r4.format(r3)
            r0.setContentDescription(r10)
            goto Lcb
        Lac:
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.util.concurrent.atomic.AtomicReference<tencent.f8.z> r5 = tencent.p187f8.UtcDates.f9051a
            java.lang.String r5 = "yMMMEd"
            android.icu.text.DateFormat r4 = android.icu.text.DateFormat.getInstanceForSkeleton(r5, r4)
            android.icu.util.TimeZone r3 = android.icu.util.TimeZone.getTimeZone(r3)
            r4.setTimeZone(r3)
            java.util.Date r3 = new java.util.Date
            r3.<init>(r10)
            java.lang.String r10 = r4.format(r3)
            r0.setContentDescription(r10)
        Lcb:
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto Lda
        Ld2:
            r10 = 8
            r0.setVisibility(r10)
            r0.setEnabled(r1)
        Lda:
            java.lang.Long r9 = r8.getItem(r9)
            if (r9 != 0) goto Le1
            goto Le8
        Le1:
            long r9 = r9.longValue()
            r8.m8614e(r0, r9)
        Le8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p187f8.MonthAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
