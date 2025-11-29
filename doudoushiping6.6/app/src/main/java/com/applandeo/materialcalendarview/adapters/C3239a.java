package com.applandeo.materialcalendarview.adapters;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applandeo.materialcalendarview.C3232R;
import com.applandeo.materialcalendarview.C3277q;
import com.applandeo.materialcalendarview.p097c.C3258b;
import com.applandeo.materialcalendarview.p097c.C3260d;
import com.applandeo.materialcalendarview.p097c.C3261e;
import com.applandeo.materialcalendarview.p097c.C3262f;
import com.applandeo.materialcalendarview.p097c.C3263g;
import com.p042a.p043a.C2375o;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.applandeo.materialcalendarview.adapters.a */
/* loaded from: classes2.dex */
public class C3239a extends ArrayAdapter<Date> {

    /* renamed from: a */
    private CalendarPageAdapter f9712a;

    /* renamed from: b */
    private LayoutInflater f9713b;

    /* renamed from: c */
    private int f9714c;

    /* renamed from: d */
    private Calendar f9715d = C3260d.m61148a();

    /* renamed from: e */
    private C3258b f9716e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3239a(CalendarPageAdapter calendarPageAdapter, Context context, C3258b bVar, ArrayList<Date> arrayList, int i) {
        super(context, bVar.m61163n(), arrayList);
        this.f9712a = calendarPageAdapter;
        this.f9716e = bVar;
        this.f9714c = i < 0 ? 11 : i;
        this.f9713b = LayoutInflater.from(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @AbstractC0208af
    public View getView(int i, View view, @AbstractC0208af ViewGroup viewGroup) {
        if (view == null) {
            view = this.f9713b.inflate(this.f9716e.m61163n(), viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(C3232R.C3235id.dayLabel);
        ImageView imageView = (ImageView) view.findViewById(C3232R.C3235id.dayIcon);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(getItem(i));
        if (imageView != null) {
            m61250a(imageView, gregorianCalendar);
        }
        m61248a(textView, gregorianCalendar);
        textView.setText(String.valueOf(gregorianCalendar.get(5)));
        return view;
    }

    /* renamed from: a */
    private void m61248a(TextView textView, Calendar calendar) {
        if (!m61243b(calendar)) {
            C3261e.m61140a(textView, this.f9716e.m61198B(), 0, C3232R.C3234drawable.background_transparent);
        } else if (m61246a(calendar)) {
            C2375o.m67874a((Iterable) this.f9712a.m61256a()).m67892a(C3240b.m61241a(calendar)).m67820l().m67986a(C3241c.m61240a(textView));
            C3261e.m61139a(textView, this.f9716e);
        } else if (!m61242c(calendar)) {
            C3261e.m61140a(textView, this.f9716e.m61154v(), 0, C3232R.C3234drawable.background_transparent);
        } else {
            C3261e.m61138a(calendar, this.f9715d, textView, this.f9716e);
        }
    }

    /* renamed from: a */
    private boolean m61246a(Calendar calendar) {
        return this.f9716e.m61197a() != 0 && calendar.get(2) == this.f9714c && this.f9712a.m61256a().contains(new C3263g(calendar));
    }

    /* renamed from: b */
    private boolean m61243b(Calendar calendar) {
        return calendar.get(2) == this.f9714c && (this.f9716e.m61169k() == null || !calendar.before(this.f9716e.m61169k())) && (this.f9716e.m61167l() == null || !calendar.after(this.f9716e.m61167l()));
    }

    /* renamed from: c */
    private boolean m61242c(Calendar calendar) {
        return !this.f9716e.m61155u().contains(calendar);
    }

    /* renamed from: a */
    private void m61250a(ImageView imageView, Calendar calendar) {
        if (this.f9716e.m61156t() == null || this.f9716e.m61197a() != 0) {
            imageView.setVisibility(8);
        } else {
            C2375o.m67874a((Iterable) this.f9716e.m61156t()).m67892a(C3242d.m61239a(calendar)).m67820l().m67978b(C3243e.m61238a(this, imageView, calendar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m61247a(C3239a aVar, ImageView imageView, Calendar calendar, C3277q qVar) {
        C3262f.m61137a(imageView, qVar.m61109a());
        if (!aVar.m61243b(calendar) || !aVar.m61242c(calendar)) {
            imageView.setAlpha(0.12f);
        }
    }
}
