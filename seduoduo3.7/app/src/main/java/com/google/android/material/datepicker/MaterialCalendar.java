package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C3162R;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends PickerFragment<S> {
    @VisibleForTesting

    /* renamed from: ca */
    public static final Object f22692ca = "MONTHS_VIEW_GROUP_TAG";
    @VisibleForTesting

    /* renamed from: da */
    public static final Object f22693da = "NAVIGATION_PREV_TAG";
    @VisibleForTesting

    /* renamed from: ea */
    public static final Object f22694ea = "NAVIGATION_NEXT_TAG";
    @VisibleForTesting

    /* renamed from: fa */
    public static final Object f22695fa = "SELECTOR_TOGGLE_TAG";
    @StyleRes

    /* renamed from: ga */
    public int f22696ga;
    @Nullable

    /* renamed from: ha */
    public DateSelector<S> f22697ha;
    @Nullable

    /* renamed from: ia */
    public CalendarConstraints f22698ia;
    @Nullable

    /* renamed from: ja */
    public Month f22699ja;

    /* renamed from: ka */
    public CalendarSelector f22700ka;

    /* renamed from: la */
    public CalendarStyle f22701la;

    /* renamed from: ma */
    public RecyclerView f22702ma;

    /* renamed from: na */
    public RecyclerView f22703na;

    /* renamed from: oa */
    public View f22704oa;

    /* renamed from: pa */
    public View f22705pa;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum CalendarSelector {
        DAY,
        YEAR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnDayClickListener {
        /* renamed from: a */
        void mo20987a(long j);
    }

    @NonNull
    /* renamed from: Ja */
    public final RecyclerView.ItemDecoration m21010Ja() {
        return new RecyclerView.ItemDecoration() { // from class: com.google.android.material.datepicker.MaterialCalendar.4

            /* renamed from: a */
            public final Calendar f22708a = UtcDates.m20882f();

            /* renamed from: b */
            public final Calendar f22709b = UtcDates.m20882f();

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            /* renamed from: a */
            public void mo14724a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
                int i;
                if ((recyclerView.getAdapter() instanceof YearGridAdapter) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                    YearGridAdapter yearGridAdapter = (YearGridAdapter) recyclerView.getAdapter();
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                    for (Pair<Long, Long> pair : MaterialCalendar.this.f22697ha.mo20911e()) {
                        Long l = pair.f3516a;
                        if (!(l == null || pair.f3517b == null)) {
                            this.f22708a.setTimeInMillis(l.longValue());
                            this.f22709b.setTimeInMillis(pair.f3517b.longValue());
                            int g = yearGridAdapter.m20876g(this.f22708a.get(1));
                            int g2 = yearGridAdapter.m20876g(this.f22709b.get(1));
                            View c = gridLayoutManager.mo37339c(g);
                            View c2 = gridLayoutManager.mo37339c(g2);
                            int Y = g / gridLayoutManager.m37809Y();
                            int Y2 = g2 / gridLayoutManager.m37809Y();
                            int i2 = Y;
                            while (i2 <= Y2) {
                                View c3 = gridLayoutManager.mo37339c(gridLayoutManager.m37809Y() * i2);
                                if (c3 != null) {
                                    int top = c3.getTop() + MaterialCalendar.this.f22701la.f22669d.m21035b();
                                    int bottom = c3.getBottom() - MaterialCalendar.this.f22701la.f22669d.m21038a();
                                    int left = i2 == Y ? c.getLeft() + (c.getWidth() / 2) : 0;
                                    if (i2 == Y2) {
                                        i = c2.getLeft() + (c2.getWidth() / 2);
                                    } else {
                                        i = recyclerView.getWidth();
                                    }
                                    canvas.drawRect(left, top, i, bottom, MaterialCalendar.this.f22701la.f22673h);
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        };
    }

    @Nullable
    /* renamed from: Ka */
    public CalendarConstraints m21009Ka() {
        return this.f22698ia;
    }

    /* renamed from: La */
    public CalendarStyle m21008La() {
        return this.f22701la;
    }

    @Nullable
    /* renamed from: Ma */
    public Month m21007Ma() {
        return this.f22699ja;
    }

    @Nullable
    /* renamed from: Na */
    public DateSelector<S> m21006Na() {
        return this.f22697ha;
    }

    @NonNull
    /* renamed from: Oa */
    public LinearLayoutManager m21005Oa() {
        return (LinearLayoutManager) this.f22703na.getLayoutManager();
    }

    /* renamed from: Pa */
    public void m21004Pa() {
        CalendarSelector calendarSelector = this.f22700ka;
        if (calendarSelector == CalendarSelector.YEAR) {
            m21001a(CalendarSelector.DAY);
        } else if (calendarSelector == CalendarSelector.DAY) {
            m21001a(CalendarSelector.YEAR);
        }
    }

    @AbstractC0070Px
    /* renamed from: b */
    public static int m20997b(@NonNull Context context) {
        return context.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_calendar_day_height);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        if (bundle == null) {
            bundle = m38714j();
        }
        this.f22696ga = bundle.getInt("THEME_RES_ID_KEY");
        this.f22697ha = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f22698ia = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f22699ja = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    /* renamed from: d */
    public final void m20994d(final int i) {
        this.f22703na.post(new Runnable() { // from class: com.google.android.material.datepicker.MaterialCalendar.10
            @Override // java.lang.Runnable
            public void run() {
                MaterialCalendar.this.f22703na.m37490h(i);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: e */
    public void mo14763e(@NonNull Bundle bundle) {
        super.mo14763e(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f22696ga);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f22697ha);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f22698ia);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f22699ja);
    }

    @NonNull
    /* renamed from: a */
    public static <T> MaterialCalendar<T> m21002a(@NonNull DateSelector<T> dateSelector, @StyleRes int i, @NonNull CalendarConstraints calendarConstraints) {
        MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.m21043l());
        materialCalendar.m38703m(bundle);
        return materialCalendar;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    /* renamed from: a */
    public View mo9145a(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        final int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(m38707l(), this.f22696ga);
        this.f22701la = new CalendarStyle(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month m = this.f22698ia.m21042m();
        if (MaterialDatePicker.m20965g(contextThemeWrapper)) {
            i2 = C3162R.C3168layout.mtrl_calendar_vertical;
            i = 1;
        } else {
            i2 = C3162R.C3168layout.mtrl_calendar_horizontal;
            i = 0;
        }
        View inflate = cloneInContext.inflate(i2, viewGroup, false);
        GridView gridView = (GridView) inflate.findViewById(C3162R.C3166id.mtrl_calendar_days_of_week);
        ViewCompat.m39642a(gridView, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendar.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo19505a(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m39418a((Object) null);
            }
        });
        gridView.setAdapter((ListAdapter) new DaysOfWeekAdapter());
        gridView.setNumColumns(m.f22748d);
        gridView.setEnabled(false);
        this.f22703na = (RecyclerView) inflate.findViewById(C3162R.C3166id.mtrl_calendar_months);
        this.f22703na.setLayoutManager(new SmoothCalendarLayoutManager(m38707l(), i, false) { // from class: com.google.android.material.datepicker.MaterialCalendar.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            /* renamed from: a */
            public void mo20990a(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
                if (i == 0) {
                    iArr[0] = MaterialCalendar.this.f22703na.getWidth();
                    iArr[1] = MaterialCalendar.this.f22703na.getWidth();
                    return;
                }
                iArr[0] = MaterialCalendar.this.f22703na.getHeight();
                iArr[1] = MaterialCalendar.this.f22703na.getHeight();
            }
        });
        this.f22703na.setTag(f22692ca);
        MonthsPagerAdapter monthsPagerAdapter = new MonthsPagerAdapter(contextThemeWrapper, this.f22697ha, this.f22698ia, new OnDayClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.3
            @Override // com.google.android.material.datepicker.MaterialCalendar.OnDayClickListener
            /* renamed from: a */
            public void mo20987a(long j) {
                if (MaterialCalendar.this.f22698ia.m21052a().mo21013a(j)) {
                    MaterialCalendar.this.f22697ha.mo20913b(j);
                    Iterator<OnSelectionChangedListener<S>> it = MaterialCalendar.this.f22766ba.iterator();
                    while (it.hasNext()) {
                        it.next().mo20930a((S) MaterialCalendar.this.f22697ha.mo20908h());
                    }
                    MaterialCalendar.this.f22703na.getAdapter().m37425e();
                    if (MaterialCalendar.this.f22702ma != null) {
                        MaterialCalendar.this.f22702ma.getAdapter().m37425e();
                    }
                }
            }
        });
        this.f22703na.setAdapter(monthsPagerAdapter);
        int integer = contextThemeWrapper.getResources().getInteger(C3162R.integer.mtrl_calendar_year_selector_span);
        this.f22702ma = (RecyclerView) inflate.findViewById(C3162R.C3166id.mtrl_calendar_year_selector_frame);
        RecyclerView recyclerView = this.f22702ma;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f22702ma.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f22702ma.setAdapter(new YearGridAdapter(this));
            this.f22702ma.m37547a(m21010Ja());
        }
        if (inflate.findViewById(C3162R.C3166id.month_navigation_fragment_toggle) != null) {
            m21003a(inflate, monthsPagerAdapter);
        }
        if (!MaterialDatePicker.m20965g(contextThemeWrapper)) {
            new PagerSnapHelper().m37150a(this.f22703na);
        }
        this.f22703na.m37494g(monthsPagerAdapter.m20936a(this.f22699ja));
        return inflate;
    }

    /* renamed from: a */
    public void m20998a(Month month) {
        MonthsPagerAdapter monthsPagerAdapter = (MonthsPagerAdapter) this.f22703na.getAdapter();
        int a = monthsPagerAdapter.m20936a(month);
        int a2 = a - monthsPagerAdapter.m20936a(this.f22699ja);
        boolean z = true;
        boolean z2 = Math.abs(a2) > 3;
        if (a2 <= 0) {
            z = false;
        }
        this.f22699ja = month;
        if (z2 && z) {
            this.f22703na.m37494g(a - 3);
            m20994d(a);
        } else if (z2) {
            this.f22703na.m37494g(a + 3);
            m20994d(a);
        } else {
            m20994d(a);
        }
    }

    /* renamed from: a */
    public void m21001a(CalendarSelector calendarSelector) {
        this.f22700ka = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f22702ma.getLayoutManager().mo37068i(((YearGridAdapter) this.f22702ma.getAdapter()).m20876g(this.f22699ja.f22747c));
            this.f22704oa.setVisibility(0);
            this.f22705pa.setVisibility(8);
        } else if (calendarSelector == CalendarSelector.DAY) {
            this.f22704oa.setVisibility(8);
            this.f22705pa.setVisibility(0);
            m20998a(this.f22699ja);
        }
    }

    /* renamed from: a */
    public final void m21003a(@NonNull View view, @NonNull final MonthsPagerAdapter monthsPagerAdapter) {
        final MaterialButton materialButton = (MaterialButton) view.findViewById(C3162R.C3166id.month_navigation_fragment_toggle);
        materialButton.setTag(f22695fa);
        ViewCompat.m39642a(materialButton, new AccessibilityDelegateCompat() { // from class: com.google.android.material.datepicker.MaterialCalendar.5
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* renamed from: a */
            public void mo19505a(View view2, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                String str;
                super.mo19505a(view2, accessibilityNodeInfoCompat);
                if (MaterialCalendar.this.f22705pa.getVisibility() == 0) {
                    str = MaterialCalendar.this.m38759b(C3162R.string.mtrl_picker_toggle_to_year_selection);
                } else {
                    str = MaterialCalendar.this.m38759b(C3162R.string.mtrl_picker_toggle_to_day_selection);
                }
                accessibilityNodeInfoCompat.m39390e(str);
            }
        });
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(C3162R.C3166id.month_navigation_previous);
        materialButton2.setTag(f22693da);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(C3162R.C3166id.month_navigation_next);
        materialButton3.setTag(f22694ea);
        this.f22704oa = view.findViewById(C3162R.C3166id.mtrl_calendar_year_selector_frame);
        this.f22705pa = view.findViewById(C3162R.C3166id.mtrl_calendar_day_selector_frame);
        m21001a(CalendarSelector.DAY);
        materialButton.setText(this.f22699ja.m20952c(view.getContext()));
        this.f22703na.m37543a(new RecyclerView.OnScrollListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.6
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /* renamed from: a */
            public void mo20988a(@NonNull RecyclerView recyclerView, int i, int i2) {
                int i3;
                if (i < 0) {
                    i3 = MaterialCalendar.this.m21005Oa().m37719I();
                } else {
                    i3 = MaterialCalendar.this.m21005Oa().m37716L();
                }
                MaterialCalendar.this.f22699ja = monthsPagerAdapter.m20933f(i3);
                materialButton.setText(monthsPagerAdapter.m20932g(i3));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /* renamed from: a */
            public void mo20989a(@NonNull RecyclerView recyclerView, int i) {
                if (i == 0) {
                    CharSequence text = materialButton.getText();
                    if (Build.VERSION.SDK_INT >= 16) {
                        recyclerView.announceForAccessibility(text);
                    } else {
                        recyclerView.sendAccessibilityEvent(2048);
                    }
                }
            }
        });
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                MaterialCalendar.this.m21004Pa();
            }
        });
        materialButton3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int I = MaterialCalendar.this.m21005Oa().m37719I() + 1;
                if (I < MaterialCalendar.this.f22703na.getAdapter().mo8888b()) {
                    MaterialCalendar.this.m20998a(monthsPagerAdapter.m20933f(I));
                }
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.MaterialCalendar.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int L = MaterialCalendar.this.m21005Oa().m37716L() - 1;
                if (L >= 0) {
                    MaterialCalendar.this.m20998a(monthsPagerAdapter.m20933f(L));
                }
            }
        });
    }

    @Override // com.google.android.material.datepicker.PickerFragment
    /* renamed from: a */
    public boolean mo20928a(@NonNull OnSelectionChangedListener<S> onSelectionChangedListener) {
        return super.mo20928a(onSelectionChangedListener);
    }
}
