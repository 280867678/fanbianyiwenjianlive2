package com.prolificinteractive.materialcalendarview;

import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11337e;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11340h;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public abstract class CalendarPagerView extends ViewGroup implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: a */
    protected static final int f38724a = 7;

    /* renamed from: b */
    protected static final int f38725b = 6;

    /* renamed from: c */
    protected static final int f38726c = 1;

    /* renamed from: f */
    private static final Calendar f38727f = C11344d.m33797a();

    /* renamed from: e */
    protected boolean f38729e;

    /* renamed from: i */
    private MaterialCalendarView f38732i;

    /* renamed from: j */
    private CalendarDay f38733j;

    /* renamed from: m */
    private int f38736m;

    /* renamed from: g */
    private final ArrayList<WeekDayView> f38730g = new ArrayList<>();

    /* renamed from: h */
    private final ArrayList<C11349h> f38731h = new ArrayList<>();

    /* renamed from: d */
    protected int f38728d = 4;

    /* renamed from: k */
    private CalendarDay f38734k = null;

    /* renamed from: l */
    private CalendarDay f38735l = null;

    /* renamed from: n */
    private final Collection<DayView> f38737n = new ArrayList();

    /* renamed from: a */
    protected abstract boolean mo33828a(CalendarDay calendarDay);

    /* renamed from: b */
    protected abstract void mo33827b(Collection<DayView> collection, Calendar calendar);

    protected abstract int getRows();

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public CalendarPagerView(@AbstractC0208af MaterialCalendarView materialCalendarView, CalendarDay calendarDay, int i, boolean z) {
        super(materialCalendarView.getContext());
        this.f38732i = materialCalendarView;
        this.f38733j = calendarDay;
        this.f38736m = i;
        this.f38729e = z;
        setClipChildren(false);
        setClipToPadding(false);
        if (z) {
            m33933a(m33934a());
        }
        mo33827b(this.f38737n, m33934a());
    }

    /* renamed from: a */
    private void m33933a(Calendar calendar) {
        for (int i = 0; i < 7; i++) {
            WeekDayView weekDayView = new WeekDayView(getContext(), C11344d.m33790e(calendar));
            if (Build.VERSION.SDK_INT >= 16) {
                weekDayView.setImportantForAccessibility(2);
            }
            this.f38730g.add(weekDayView);
            addView(weekDayView);
            calendar.add(5, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m33932a(Collection<DayView> collection, Calendar calendar) {
        DayView dayView = new DayView(getContext(), CalendarDay.m33949a(calendar));
        dayView.setOnClickListener(this);
        dayView.setOnLongClickListener(this);
        collection.add(dayView);
        addView(dayView, new C11315a());
        calendar.add(5, 1);
    }

    /* renamed from: a */
    protected Calendar m33934a() {
        getFirstViewDay().m33942c(f38727f);
        f38727f.setFirstDayOfWeek(getFirstDayOfWeek());
        int firstDayOfWeek = getFirstDayOfWeek() - C11344d.m33790e(f38727f);
        boolean z = true;
        if (!MaterialCalendarView.m33908a(this.f38728d) ? firstDayOfWeek <= 0 : firstDayOfWeek < 0) {
            z = false;
        }
        if (z) {
            firstDayOfWeek -= 7;
        }
        f38727f.add(5, firstDayOfWeek);
        return f38727f;
    }

    protected int getFirstDayOfWeek() {
        return this.f38736m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDayViewDecorators(List<C11349h> list) {
        this.f38731h.clear();
        if (list != null) {
            this.f38731h.addAll(list);
        }
        m33930c();
    }

    public void setWeekDayTextAppearance(int i) {
        Iterator<WeekDayView> it2 = this.f38730g.iterator();
        while (it2.hasNext()) {
            it2.next().setTextAppearance(getContext(), i);
        }
    }

    public void setDateTextAppearance(int i) {
        for (DayView dayView : this.f38737n) {
            dayView.setTextAppearance(getContext(), i);
        }
    }

    public void setShowOtherDates(int i) {
        this.f38728d = i;
        m33931b();
    }

    public void setSelectionEnabled(boolean z) {
        for (DayView dayView : this.f38737n) {
            dayView.setOnClickListener(z ? this : null);
            dayView.setClickable(z);
        }
    }

    public void setSelectionColor(int i) {
        for (DayView dayView : this.f38737n) {
            dayView.m33927a(i);
        }
    }

    public void setWeekDayFormatter(AbstractC11340h hVar) {
        Iterator<WeekDayView> it2 = this.f38730g.iterator();
        while (it2.hasNext()) {
            it2.next().m33835a(hVar);
        }
    }

    public void setDayFormatter(AbstractC11337e eVar) {
        for (DayView dayView : this.f38737n) {
            dayView.m33920a(eVar);
        }
    }

    public void setDayFormatterContentDescription(AbstractC11337e eVar) {
        for (DayView dayView : this.f38737n) {
            dayView.m33915b(eVar);
        }
    }

    public void setMinimumDate(CalendarDay calendarDay) {
        this.f38734k = calendarDay;
        m33931b();
    }

    public void setMaximumDate(CalendarDay calendarDay) {
        this.f38735l = calendarDay;
        m33931b();
    }

    public void setSelectedDates(Collection<CalendarDay> collection) {
        for (DayView dayView : this.f38737n) {
            dayView.setChecked(collection != null && collection.contains(dayView.m33914c()));
        }
        postInvalidate();
    }

    /* renamed from: b */
    protected void m33931b() {
        for (DayView dayView : this.f38737n) {
            CalendarDay c = dayView.m33914c();
            dayView.m33923a(this.f38728d, c.m33950a(this.f38734k, this.f38735l), mo33828a(c));
        }
        postInvalidate();
    }

    /* renamed from: c */
    protected void m33930c() {
        C11347g gVar = new C11347g();
        for (DayView dayView : this.f38737n) {
            gVar.m33787a();
            Iterator<C11349h> it2 = this.f38731h.iterator();
            while (it2.hasNext()) {
                C11349h next = it2.next();
                if (next.f38885a.m33789a(dayView.m33914c())) {
                    next.f38886b.m33785a(gVar);
                }
            }
            dayView.m33919a(gVar);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof DayView) {
            this.f38732i.m33901a((DayView) view);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (!(view instanceof DayView)) {
            return false;
        }
        this.f38732i.m33888b((DayView) view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public C11315a generateDefaultLayoutParams() {
        return new C11315a();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (View.MeasureSpec.getMode(i2) == 0 || mode == 0) {
            throw new IllegalStateException("CalendarPagerView should never be left to decide it's size");
        }
        int i3 = size / 7;
        int rows = size2 / getRows();
        setMeasuredDimension(size, size2);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            getChildAt(i4).measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(rows, 1073741824));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int measuredWidth = childAt.getMeasuredWidth() + i5;
            int measuredHeight = childAt.getMeasuredHeight() + i6;
            childAt.layout(i5, i6, measuredWidth, measuredHeight);
            if (i7 % 7 == 6) {
                i6 = measuredHeight;
                i5 = 0;
            } else {
                i5 = measuredWidth;
            }
        }
    }

    /* renamed from: a */
    public C11315a generateLayoutParams(AttributeSet attributeSet) {
        return new C11315a();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C11315a;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C11315a();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@AbstractC0208af AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(CalendarPagerView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@AbstractC0208af AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(CalendarPagerView.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CalendarDay getFirstViewDay() {
        return this.f38733j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.prolificinteractive.materialcalendarview.CalendarPagerView$a */
    /* loaded from: classes4.dex */
    public static class C11315a extends ViewGroup.MarginLayoutParams {
        public C11315a() {
            super(-2, -2);
        }
    }
}
