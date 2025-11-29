package com.prolificinteractive.materialcalendarview;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.prolificinteractive.materialcalendarview.CalendarPagerView;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11337e;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11340h;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.prolificinteractive.materialcalendarview.c */
/* loaded from: classes4.dex */
public abstract class AbstractC11343c<V extends CalendarPagerView> extends PagerAdapter {

    /* renamed from: a */
    protected final MaterialCalendarView f38860a;

    /* renamed from: b */
    boolean f38861b;

    /* renamed from: l */
    private AbstractC11345e f38871l;

    /* renamed from: e */
    private AbstractC11339g f38864e = null;

    /* renamed from: f */
    private Integer f38865f = null;

    /* renamed from: g */
    private Integer f38866g = null;

    /* renamed from: h */
    private Integer f38867h = null;

    /* renamed from: i */
    private int f38868i = 4;

    /* renamed from: j */
    private CalendarDay f38869j = null;

    /* renamed from: k */
    private CalendarDay f38870k = null;

    /* renamed from: m */
    private List<CalendarDay> f38872m = new ArrayList();

    /* renamed from: n */
    private AbstractC11340h f38873n = AbstractC11340h.f38850a;

    /* renamed from: o */
    private AbstractC11337e f38874o = AbstractC11337e.f38848a;

    /* renamed from: p */
    private AbstractC11337e f38875p = this.f38874o;

    /* renamed from: q */
    private List<AbstractC11346f> f38876q = new ArrayList();

    /* renamed from: r */
    private List<C11349h> f38877r = null;

    /* renamed from: s */
    private boolean f38878s = true;

    /* renamed from: d */
    private final CalendarDay f38863d = CalendarDay.m33953a();

    /* renamed from: c */
    private final ArrayDeque<V> f38862c = new ArrayDeque<>();

    /* renamed from: a */
    protected abstract int mo33774a(V v);

    /* renamed from: a */
    protected abstract V mo33776a(int i);

    /* renamed from: a */
    protected abstract AbstractC11345e mo33775a(CalendarDay calendarDay, CalendarDay calendarDay2);

    /* renamed from: a */
    protected abstract boolean mo33772a(Object obj);

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(@AbstractC0208af View view, @AbstractC0208af Object obj) {
        return view == obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC11343c(MaterialCalendarView materialCalendarView) {
        this.f38860a = materialCalendarView;
        this.f38862c.iterator();
        mo33812b(null, null);
    }

    /* renamed from: a */
    public void mo33816a(List<AbstractC11346f> list) {
        this.f38876q = list;
        mo33823a();
    }

    /* renamed from: a */
    public void mo33823a() {
        this.f38877r = new ArrayList();
        for (AbstractC11346f fVar : this.f38876q) {
            C11347g gVar = new C11347g();
            fVar.m33788a(gVar);
            if (gVar.m33782b()) {
                this.f38877r.add(new C11349h(fVar, gVar));
            }
        }
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setDayViewDecorators(this.f38877r);
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f38871l.mo33770a();
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public CharSequence getPageTitle(int i) {
        AbstractC11339g gVar = this.f38864e;
        return gVar == null ? "" : gVar.mo33825a(mo33802f(i));
    }

    /* renamed from: a */
    public AbstractC11343c<?> mo33817a(AbstractC11343c<?> cVar) {
        cVar.f38864e = this.f38864e;
        cVar.f38865f = this.f38865f;
        cVar.f38866g = this.f38866g;
        cVar.f38867h = this.f38867h;
        cVar.f38868i = this.f38868i;
        cVar.f38869j = this.f38869j;
        cVar.f38870k = this.f38870k;
        cVar.f38872m = this.f38872m;
        cVar.f38873n = this.f38873n;
        cVar.f38874o = this.f38874o;
        cVar.f38875p = this.f38875p;
        cVar.f38876q = this.f38876q;
        cVar.f38877r = this.f38877r;
        cVar.f38878s = this.f38878s;
        return cVar;
    }

    /* renamed from: a */
    public int mo33822a(CalendarDay calendarDay) {
        if (calendarDay == null) {
            return getCount() / 2;
        }
        CalendarDay calendarDay2 = this.f38869j;
        if (calendarDay2 != null && calendarDay.m33951a(calendarDay2)) {
            return 0;
        }
        CalendarDay calendarDay3 = this.f38870k;
        if (calendarDay3 == null || !calendarDay.m33945b(calendarDay3)) {
            return this.f38871l.mo33768a(calendarDay);
        }
        return getCount() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.support.p019v4.view.PagerAdapter
    public int getItemPosition(@AbstractC0208af Object obj) {
        int a;
        if (!mo33772a(obj)) {
            return -2;
        }
        CalendarPagerView calendarPagerView = (CalendarPagerView) obj;
        if (calendarPagerView.getFirstViewDay() != null && (a = mo33774a((AbstractC11343c<V>) calendarPagerView)) >= 0) {
            return a;
        }
        return -2;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    @AbstractC0208af
    public Object instantiateItem(@AbstractC0208af ViewGroup viewGroup, int i) {
        V a = mo33776a(i);
        a.setContentDescription(this.f38860a.getCalendarContentDescription());
        a.setAlpha(0.0f);
        a.setSelectionEnabled(this.f38878s);
        a.setWeekDayFormatter(this.f38873n);
        a.setDayFormatter(this.f38874o);
        a.setDayFormatterContentDescription(this.f38875p);
        Integer num = this.f38865f;
        if (num != null) {
            a.setSelectionColor(num.intValue());
        }
        Integer num2 = this.f38866g;
        if (num2 != null) {
            a.setDateTextAppearance(num2.intValue());
        }
        Integer num3 = this.f38867h;
        if (num3 != null) {
            a.setWeekDayTextAppearance(num3.intValue());
        }
        a.setShowOtherDates(this.f38868i);
        a.setMinimumDate(this.f38869j);
        a.setMaximumDate(this.f38870k);
        a.setSelectedDates(this.f38872m);
        viewGroup.addView(a);
        this.f38862c.add(a);
        a.setDayViewDecorators(this.f38877r);
        return a;
    }

    /* renamed from: a */
    public void mo33815a(boolean z) {
        this.f38861b = z;
    }

    /* renamed from: b */
    public boolean mo33814b() {
        return this.f38861b;
    }

    /* renamed from: b */
    public void mo33810b(boolean z) {
        this.f38878s = z;
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setSelectionEnabled(this.f38878s);
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(@AbstractC0208af ViewGroup viewGroup, int i, @AbstractC0208af Object obj) {
        CalendarPagerView calendarPagerView = (CalendarPagerView) obj;
        this.f38862c.remove(calendarPagerView);
        viewGroup.removeView(calendarPagerView);
    }

    /* renamed from: a */
    public void mo33819a(@AbstractC0208af AbstractC11339g gVar) {
        this.f38864e = gVar;
    }

    /* renamed from: b */
    public void mo33813b(int i) {
        this.f38865f = Integer.valueOf(i);
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setSelectionColor(i);
        }
    }

    /* renamed from: c */
    public void mo33808c(int i) {
        if (i != 0) {
            this.f38866g = Integer.valueOf(i);
            Iterator<V> it2 = this.f38862c.iterator();
            while (it2.hasNext()) {
                it2.next().setDateTextAppearance(i);
            }
        }
    }

    /* renamed from: d */
    public void mo33806d(int i) {
        this.f38868i = i;
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setShowOtherDates(i);
        }
    }

    /* renamed from: a */
    public void mo33818a(AbstractC11340h hVar) {
        this.f38873n = hVar;
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setWeekDayFormatter(hVar);
        }
    }

    /* renamed from: a */
    public void mo33820a(AbstractC11337e eVar) {
        AbstractC11337e eVar2 = this.f38875p;
        if (eVar2 == this.f38874o) {
            eVar2 = eVar;
        }
        this.f38875p = eVar2;
        this.f38874o = eVar;
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setDayFormatter(eVar);
        }
    }

    /* renamed from: b */
    public void mo33811b(AbstractC11337e eVar) {
        this.f38875p = eVar;
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setDayFormatterContentDescription(eVar);
        }
    }

    /* renamed from: c */
    public int mo33809c() {
        return this.f38868i;
    }

    /* renamed from: e */
    public void mo33804e(int i) {
        if (i != 0) {
            this.f38867h = Integer.valueOf(i);
            Iterator<V> it2 = this.f38862c.iterator();
            while (it2.hasNext()) {
                it2.next().setWeekDayTextAppearance(i);
            }
        }
    }

    /* renamed from: b */
    public void mo33812b(CalendarDay calendarDay, CalendarDay calendarDay2) {
        this.f38869j = calendarDay;
        this.f38870k = calendarDay2;
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            V next = it2.next();
            next.setMinimumDate(calendarDay);
            next.setMaximumDate(calendarDay2);
        }
        if (calendarDay == null) {
            calendarDay = CalendarDay.m33952a(this.f38863d.m33947b() - 200, this.f38863d.m33943c(), this.f38863d.m33941d());
        }
        if (calendarDay2 == null) {
            calendarDay2 = CalendarDay.m33952a(this.f38863d.m33947b() + 200, this.f38863d.m33943c(), this.f38863d.m33941d());
        }
        this.f38871l = mo33775a(calendarDay, calendarDay2);
        notifyDataSetChanged();
        m33799i();
    }

    /* renamed from: d */
    public AbstractC11345e mo33807d() {
        return this.f38871l;
    }

    /* renamed from: e */
    public void mo33805e() {
        this.f38872m.clear();
        m33799i();
    }

    /* renamed from: a */
    public void mo33821a(CalendarDay calendarDay, boolean z) {
        if (z) {
            if (!this.f38872m.contains(calendarDay)) {
                this.f38872m.add(calendarDay);
                m33799i();
            }
        } else if (this.f38872m.contains(calendarDay)) {
            this.f38872m.remove(calendarDay);
            m33799i();
        }
    }

    /* renamed from: i */
    private void m33799i() {
        m33798j();
        Iterator<V> it2 = this.f38862c.iterator();
        while (it2.hasNext()) {
            it2.next().setSelectedDates(this.f38872m);
        }
    }

    /* renamed from: j */
    private void m33798j() {
        CalendarDay calendarDay;
        int i = 0;
        while (i < this.f38872m.size()) {
            CalendarDay calendarDay2 = this.f38872m.get(i);
            CalendarDay calendarDay3 = this.f38869j;
            if ((calendarDay3 != null && calendarDay3.m33945b(calendarDay2)) || ((calendarDay = this.f38870k) != null && calendarDay.m33951a(calendarDay2))) {
                this.f38872m.remove(i);
                this.f38860a.m33891b(calendarDay2);
                i--;
            }
            i++;
        }
    }

    /* renamed from: f */
    public CalendarDay mo33802f(int i) {
        return this.f38871l.mo33769a(i);
    }

    @AbstractC0208af
    /* renamed from: f */
    public List<CalendarDay> mo33803f() {
        return Collections.unmodifiableList(this.f38872m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public int m33801g() {
        Integer num = this.f38866g;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public int m33800h() {
        Integer num = this.f38867h;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
