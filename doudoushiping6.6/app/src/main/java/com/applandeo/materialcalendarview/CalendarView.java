package com.applandeo.materialcalendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.applandeo.materialcalendarview.adapters.CalendarPageAdapter;
import com.applandeo.materialcalendarview.exceptions.OutOfDateRangeException;
import com.applandeo.materialcalendarview.extensions.CalendarViewPager;
import com.applandeo.materialcalendarview.p096b.AbstractC3252h;
import com.applandeo.materialcalendarview.p096b.AbstractC3253i;
import com.applandeo.materialcalendarview.p097c.C3257a;
import com.applandeo.materialcalendarview.p097c.C3258b;
import com.applandeo.materialcalendarview.p097c.C3260d;
import com.p042a.p043a.C2375o;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class CalendarView extends LinearLayout {

    /* renamed from: a */
    public static final int f9682a = 0;

    /* renamed from: b */
    public static final int f9683b = 1;

    /* renamed from: c */
    public static final int f9684c = 2;

    /* renamed from: d */
    public static final int f9685d = 3;

    /* renamed from: e */
    private static final int f9686e = 1200;

    /* renamed from: f */
    private Context f9687f;

    /* renamed from: g */
    private CalendarPageAdapter f9688g;

    /* renamed from: h */
    private TextView f9689h;

    /* renamed from: i */
    private int f9690i;

    /* renamed from: j */
    private CalendarViewPager f9691j;

    /* renamed from: k */
    private C3258b f9692k;

    /* renamed from: l */
    private final View.OnClickListener f9693l;

    /* renamed from: m */
    private final View.OnClickListener f9694m;

    /* renamed from: n */
    private final ViewPager.OnPageChangeListener f9695n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ Calendar m61288a(Calendar calendar) {
        return calendar;
    }

    public CalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9693l = View$OnClickListenerC3244b.m61237a(this);
        this.f9694m = View$OnClickListenerC3256c.m61207a(this);
        this.f9695n = new ViewPager.OnPageChangeListener() { // from class: com.applandeo.materialcalendarview.CalendarView.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                Calendar calendar = (Calendar) CalendarView.this.f9692k.m61159q().clone();
                calendar.add(2, i);
                if (!CalendarView.this.m61287a(calendar, i)) {
                    CalendarView.this.m61283b(calendar, i);
                }
            }
        };
        m61293a(context, attributeSet);
        m61280e();
    }

    public CalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9693l = View$OnClickListenerC3264d.m61133a(this);
        this.f9694m = View$OnClickListenerC3265e.m61132a(this);
        this.f9695n = new ViewPager.OnPageChangeListener() { // from class: com.applandeo.materialcalendarview.CalendarView.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i22) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                Calendar calendar = (Calendar) CalendarView.this.f9692k.m61159q().clone();
                calendar.add(2, i2);
                if (!CalendarView.this.m61287a(calendar, i2)) {
                    CalendarView.this.m61283b(calendar, i2);
                }
            }
        };
        m61293a(context, attributeSet);
        m61280e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CalendarView(Context context, C3258b bVar) {
        super(context);
        this.f9693l = View$OnClickListenerC3266f.m61131a(this);
        this.f9694m = View$OnClickListenerC3267g.m61130a(this);
        this.f9695n = new ViewPager.OnPageChangeListener() { // from class: com.applandeo.materialcalendarview.CalendarView.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i22) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                Calendar calendar = (Calendar) CalendarView.this.f9692k.m61159q().clone();
                calendar.add(2, i2);
                if (!CalendarView.this.m61287a(calendar, i2)) {
                    CalendarView.this.m61283b(calendar, i2);
                }
            }
        };
        this.f9687f = context;
        this.f9692k = bVar;
        ((LayoutInflater) this.f9687f.getSystemService("layout_inflater")).inflate(C3232R.C3236layout.calendar_view, this);
        m61281d();
        m61286b();
        m61280e();
    }

    /* renamed from: a */
    private void m61293a(Context context, AttributeSet attributeSet) {
        this.f9687f = context;
        this.f9692k = new C3258b(context);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C3232R.C3236layout.calendar_view, this);
        m61281d();
        setAttributes(attributeSet);
        m61280e();
    }

    private void setAttributes(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3232R.styleable.CalendarView);
        try {
            m61292a(obtainStyledAttributes);
            m61286b();
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m61292a(TypedArray typedArray) {
        this.f9692k.m61191b(typedArray.getColor(C3232R.styleable.CalendarView_headerColor, 0));
        this.f9692k.m61186c(typedArray.getColor(C3232R.styleable.CalendarView_headerLabelColor, 0));
        this.f9692k.m61170j(typedArray.getColor(C3232R.styleable.CalendarView_abbreviationsBarColor, 0));
        this.f9692k.m61168k(typedArray.getColor(C3232R.styleable.CalendarView_abbreviationsLabelsColor, 0));
        this.f9692k.m61172i(typedArray.getColor(C3232R.styleable.CalendarView_pagesColor, 0));
        this.f9692k.m61166l(typedArray.getColor(C3232R.styleable.CalendarView_daysLabelsColor, 0));
        this.f9692k.m61162n(typedArray.getColor(C3232R.styleable.CalendarView_anotherMonthsDaysLabelsColor, 0));
        this.f9692k.m61180e(typedArray.getColor(C3232R.styleable.CalendarView_todayLabelColor, 0));
        this.f9692k.m61183d(typedArray.getColor(C3232R.styleable.CalendarView_selectionColor, 0));
        this.f9692k.m61164m(typedArray.getColor(C3232R.styleable.CalendarView_selectionLabelColor, 0));
        this.f9692k.m61174h(typedArray.getColor(C3232R.styleable.CalendarView_disabledDaysLabelsColor, 0));
        this.f9692k.m61196a(typedArray.getInt(C3232R.styleable.CalendarView_type, 0));
        if (typedArray.getBoolean(C3232R.styleable.CalendarView_datePicker, false)) {
            this.f9692k.m61196a(1);
        }
        this.f9692k.m61195a(typedArray.getDrawable(C3232R.styleable.CalendarView_previousButtonSrc));
        this.f9692k.m61190b(typedArray.getDrawable(C3232R.styleable.CalendarView_forwardButtonSrc));
    }

    /* renamed from: b */
    private void m61286b() {
        C3257a.m61204b(getRootView(), this.f9692k.m61184d());
        C3257a.m61202c(getRootView(), this.f9692k.m61181e());
        C3257a.m61201d(getRootView(), this.f9692k.m61152x());
        C3257a.m61206a(getRootView(), this.f9692k.m61151y());
        C3257a.m61200e(getRootView(), this.f9692k.m61153w());
        C3257a.m61205a(getRootView(), this.f9692k.m61179f());
        C3257a.m61203b(getRootView(), this.f9692k.m61177g());
        m61282c();
    }

    /* renamed from: c */
    private void m61282c() {
        if (this.f9692k.m61197a() == 0) {
            this.f9692k.m61176g(C3232R.C3236layout.calendar_view_day);
        } else {
            this.f9692k.m61176g(C3232R.C3236layout.calendar_view_picker_day);
        }
    }

    /* renamed from: d */
    private void m61281d() {
        this.f9692k.m61159q().set(2, -1200);
        ((ImageButton) findViewById(C3232R.C3235id.forwardButton)).setOnClickListener(this.f9693l);
        ((ImageButton) findViewById(C3232R.C3235id.previousButton)).setOnClickListener(this.f9694m);
        this.f9689h = (TextView) findViewById(C3232R.C3235id.currentDateLabel);
        this.f9691j = (CalendarViewPager) findViewById(C3232R.C3235id.calendarViewPager);
    }

    /* renamed from: e */
    private void m61280e() {
        this.f9688g = new CalendarPageAdapter(this.f9687f, this.f9692k);
        this.f9691j.setAdapter(this.f9688g);
        this.f9691j.addOnPageChangeListener(this.f9695n);
        this.f9691j.setCurrentItem(1200);
    }

    public void setOnPreviousPageChangeListener(AbstractC3252h hVar) {
        this.f9692k.setOnPreviousPageChangeListener(hVar);
    }

    public void setOnForwardPageChangeListener(AbstractC3252h hVar) {
        this.f9692k.setOnForwardPageChangeListener(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ void m61285b(CalendarView calendarView, View view) {
        CalendarViewPager calendarViewPager = calendarView.f9691j;
        calendarViewPager.setCurrentItem(calendarViewPager.getCurrentItem() + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m61290a(CalendarView calendarView, View view) {
        CalendarViewPager calendarViewPager = calendarView.f9691j;
        calendarViewPager.setCurrentItem(calendarViewPager.getCurrentItem() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m61287a(Calendar calendar, int i) {
        if (C3260d.m61145a(this.f9692k.m61169k(), calendar)) {
            this.f9691j.setCurrentItem(i + 1);
            return true;
        } else if (!C3260d.m61143b(this.f9692k.m61167l(), calendar)) {
            return false;
        } else {
            this.f9691j.setCurrentItem(i - 1);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m61283b(Calendar calendar, int i) {
        this.f9689h.setText(C3260d.m61147a(this.f9687f, calendar));
        m61294a(i);
    }

    /* renamed from: a */
    private void m61294a(int i) {
        if (i > this.f9690i && this.f9692k.m61160p() != null) {
            this.f9692k.m61160p().m61209a();
        }
        if (i < this.f9690i && this.f9692k.m61161o() != null) {
            this.f9692k.m61161o().m61209a();
        }
        this.f9690i = i;
    }

    public void setOnDayClickListener(AbstractC3253i iVar) {
        this.f9692k.setOnDayClickListener(iVar);
    }

    public void setDate(Calendar calendar) throws OutOfDateRangeException {
        if (this.f9692k.m61169k() != null && calendar.before(this.f9692k.m61169k())) {
            throw new OutOfDateRangeException("SET DATE EXCEEDS THE MINIMUM DATE");
        } else if (this.f9692k.m61167l() == null || !calendar.after(this.f9692k.m61167l())) {
            C3260d.m61146a(calendar);
            this.f9692k.m61158r().setTime(calendar.getTime());
            this.f9692k.m61159q().setTime(calendar.getTime());
            this.f9692k.m61159q().add(2, -1200);
            this.f9689h.setText(C3260d.m61147a(this.f9687f, calendar));
            this.f9691j.setCurrentItem(1200);
            this.f9688g.notifyDataSetChanged();
        } else {
            throw new OutOfDateRangeException("SET DATE EXCEEDS THE MAXIMUM DATE");
        }
    }

    public void setDate(Date date) throws OutOfDateRangeException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        setDate(calendar);
    }

    public void setEvents(List<C3277q> list) {
        if (this.f9692k.m61197a() == 0) {
            this.f9692k.m61193a(list);
            this.f9688g.notifyDataSetChanged();
        }
    }

    public List<Calendar> getSelectedDates() {
        return C2375o.m67874a((Iterable) this.f9688g.m61256a()).m67854b(C3268h.m61129a()).m67828g(C3269i.m61128a()).m67822j();
    }

    @Deprecated
    public Calendar getSelectedDate() {
        return getFirstSelectedDate();
    }

    public Calendar getFirstSelectedDate() {
        return (Calendar) C2375o.m67874a((Iterable) this.f9688g.m61256a()).m67854b(C3270j.m61127a()).m67820l().m67980b();
    }

    public Calendar getCurrentPageDate() {
        Calendar calendar = (Calendar) this.f9692k.m61159q().clone();
        calendar.set(5, 1);
        calendar.add(2, this.f9691j.getCurrentItem());
        return calendar;
    }

    public void setMinimumDate(Calendar calendar) {
        this.f9692k.m61189b(calendar);
    }

    public void setMaximumDate(Calendar calendar) {
        this.f9692k.m61185c(calendar);
    }

    /* renamed from: a */
    public void m61295a() {
        CalendarViewPager calendarViewPager = this.f9691j;
        calendarViewPager.setCurrentItem(calendarViewPager.getCurrentItem() - C3260d.m61141d(C3260d.m61148a(), getCurrentPageDate()), true);
    }

    public void setDisabledDays(List<Calendar> list) {
        this.f9692k.m61188b(list);
    }
}
