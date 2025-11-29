package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0231e;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11337e;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11339g;
import com.prolificinteractive.materialcalendarview.p314a.AbstractC11340h;
import com.prolificinteractive.materialcalendarview.p314a.C11333a;
import com.prolificinteractive.materialcalendarview.p314a.C11336d;
import com.prolificinteractive.materialcalendarview.p314a.C11338f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/* loaded from: classes4.dex */
public class MaterialCalendarView extends ViewGroup {

    /* renamed from: a */
    public static final int f38752a = -10;

    /* renamed from: b */
    public static final int f38753b = 0;

    /* renamed from: c */
    public static final int f38754c = 1;

    /* renamed from: d */
    public static final int f38755d = 2;

    /* renamed from: e */
    public static final int f38756e = 3;

    /* renamed from: f */
    public static final int f38757f = 0;

    /* renamed from: g */
    public static final int f38758g = 1;

    /* renamed from: h */
    public static final int f38759h = 2;

    /* renamed from: i */
    public static final int f38760i = 4;

    /* renamed from: j */
    public static final int f38761j = 4;

    /* renamed from: k */
    public static final int f38762k = 7;

    /* renamed from: l */
    public static final int f38763l = 0;

    /* renamed from: m */
    public static final int f38764m = 1;

    /* renamed from: n */
    public static final int f38765n = 44;

    /* renamed from: p */
    private static final int f38766p = 7;

    /* renamed from: q */
    private static final int f38767q = 6;

    /* renamed from: r */
    private static final int f38768r = 1;

    /* renamed from: s */
    private static final AbstractC11339g f38769s = new C11336d();

    /* renamed from: A */
    private LinearLayout f38770A;

    /* renamed from: B */
    private CalendarMode f38771B;

    /* renamed from: C */
    private boolean f38772C;

    /* renamed from: D */
    private final ArrayList<AbstractC11346f> f38773D;

    /* renamed from: E */
    private final View.OnClickListener f38774E;

    /* renamed from: F */
    private final ViewPager.OnPageChangeListener f38775F;

    /* renamed from: G */
    private CalendarDay f38776G;

    /* renamed from: H */
    private CalendarDay f38777H;

    /* renamed from: I */
    private AbstractC11354l f38778I;

    /* renamed from: J */
    private AbstractC11353k f38779J;

    /* renamed from: K */
    private AbstractC11355m f38780K;

    /* renamed from: L */
    private AbstractC11356n f38781L;

    /* renamed from: M */
    private int f38782M;

    /* renamed from: N */
    private int f38783N;

    /* renamed from: O */
    private Drawable f38784O;

    /* renamed from: P */
    private Drawable f38785P;

    /* renamed from: Q */
    private int f38786Q;

    /* renamed from: R */
    private int f38787R;

    /* renamed from: S */
    private int f38788S;

    /* renamed from: T */
    private boolean f38789T;

    /* renamed from: U */
    private int f38790U;

    /* renamed from: V */
    private boolean f38791V;

    /* renamed from: W */
    private C11324d f38792W;

    /* renamed from: o */
    CharSequence f38793o;

    /* renamed from: t */
    private final C11357o f38794t;

    /* renamed from: u */
    private final TextView f38795u;

    /* renamed from: v */
    private final DirectionButton f38796v;

    /* renamed from: w */
    private final DirectionButton f38797w;

    /* renamed from: x */
    private final CalendarPager f38798x;

    /* renamed from: y */
    private AbstractC11343c<?> f38799y;

    /* renamed from: z */
    private CalendarDay f38800z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC11322b {
    }

    @Retention(RetentionPolicy.SOURCE)
    @SuppressLint({"UniqueConstants"})
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC11323c {
    }

    /* renamed from: a */
    public static boolean m33908a(int i) {
        return (i & 1) != 0;
    }

    /* renamed from: b */
    public static boolean m33892b(int i) {
        return (i & 2) != 0;
    }

    /* renamed from: c */
    public static boolean m33884c(int i) {
        return (i & 4) != 0;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public MaterialCalendarView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Finally extract failed */
    public MaterialCalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f38773D = new ArrayList<>();
        this.f38774E = new View.OnClickListener() { // from class: com.prolificinteractive.materialcalendarview.MaterialCalendarView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view == MaterialCalendarView.this.f38797w) {
                    MaterialCalendarView.this.f38798x.setCurrentItem(MaterialCalendarView.this.f38798x.getCurrentItem() + 1, true);
                } else if (view == MaterialCalendarView.this.f38796v) {
                    MaterialCalendarView.this.f38798x.setCurrentItem(MaterialCalendarView.this.f38798x.getCurrentItem() - 1, true);
                }
            }
        };
        this.f38775F = new ViewPager.OnPageChangeListener() { // from class: com.prolificinteractive.materialcalendarview.MaterialCalendarView.2
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MaterialCalendarView.this.f38794t.m33754b(MaterialCalendarView.this.f38800z);
                MaterialCalendarView materialCalendarView = MaterialCalendarView.this;
                materialCalendarView.f38800z = materialCalendarView.f38799y.mo33802f(i);
                MaterialCalendarView.this.m33864p();
                MaterialCalendarView materialCalendarView2 = MaterialCalendarView.this;
                materialCalendarView2.m33904a(materialCalendarView2.f38800z);
            }
        };
        this.f38776G = null;
        this.f38777H = null;
        this.f38782M = 0;
        this.f38783N = -16777216;
        this.f38786Q = -10;
        this.f38787R = -10;
        this.f38788S = 1;
        this.f38789T = true;
        if (Build.VERSION.SDK_INT >= 19) {
            setClipToPadding(false);
            setClipChildren(false);
        } else {
            setClipChildren(true);
            setClipToPadding(true);
        }
        this.f38796v = new DirectionButton(getContext());
        this.f38796v.setContentDescription(getContext().getString(C11326R.string.previous));
        this.f38795u = new AppCompatTextView(getContext());
        this.f38797w = new DirectionButton(getContext());
        this.f38797w.setContentDescription(getContext().getString(C11326R.string.next));
        this.f38798x = new CalendarPager(getContext());
        this.f38796v.setOnClickListener(this.f38774E);
        this.f38797w.setOnClickListener(this.f38774E);
        this.f38794t = new C11357o(this.f38795u);
        this.f38794t.m33758a(f38769s);
        this.f38798x.setOnPageChangeListener(this.f38775F);
        this.f38798x.setPageTransformer(false, new ViewPager.PageTransformer() { // from class: com.prolificinteractive.materialcalendarview.MaterialCalendarView.3
            @Override // android.support.p019v4.view.ViewPager.PageTransformer
            public void transformPage(View view, float f) {
                view.setAlpha((float) Math.sqrt(1.0f - Math.abs(f)));
            }
        });
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C11326R.styleable.MaterialCalendarView, 0, 0);
        try {
            try {
                int integer = obtainStyledAttributes.getInteger(C11326R.styleable.MaterialCalendarView_mcv_calendarMode, 0);
                this.f38790U = obtainStyledAttributes.getInteger(C11326R.styleable.MaterialCalendarView_mcv_firstDayOfWeek, -1);
                this.f38794t.m33762a(obtainStyledAttributes.getInteger(C11326R.styleable.MaterialCalendarView_mcv_titleAnimationOrientation, 0));
                if (this.f38790U < 0) {
                    this.f38790U = Calendar.getInstance().getFirstDayOfWeek();
                }
                this.f38791V = obtainStyledAttributes.getBoolean(C11326R.styleable.MaterialCalendarView_mcv_showWeekDays, true);
                m33866n().m33853a(this.f38790U).m33851a(CalendarMode.values()[integer]).m33847a(this.f38791V).m33854a();
                int layoutDimension = obtainStyledAttributes.getLayoutDimension(C11326R.styleable.MaterialCalendarView_mcv_tileSize, -10);
                if (layoutDimension > -10) {
                    setTileSize(layoutDimension);
                }
                int layoutDimension2 = obtainStyledAttributes.getLayoutDimension(C11326R.styleable.MaterialCalendarView_mcv_tileWidth, -10);
                if (layoutDimension2 > -10) {
                    setTileWidth(layoutDimension2);
                }
                int layoutDimension3 = obtainStyledAttributes.getLayoutDimension(C11326R.styleable.MaterialCalendarView_mcv_tileHeight, -10);
                if (layoutDimension3 > -10) {
                    setTileHeight(layoutDimension3);
                }
                setArrowColor(obtainStyledAttributes.getColor(C11326R.styleable.MaterialCalendarView_mcv_arrowColor, -16777216));
                Drawable drawable = obtainStyledAttributes.getDrawable(C11326R.styleable.MaterialCalendarView_mcv_leftArrowMask);
                setLeftArrowMask(drawable == null ? getResources().getDrawable(C11326R.C11328drawable.mcv_action_previous) : drawable);
                Drawable drawable2 = obtainStyledAttributes.getDrawable(C11326R.styleable.MaterialCalendarView_mcv_rightArrowMask);
                setRightArrowMask(drawable2 == null ? getResources().getDrawable(C11326R.C11328drawable.mcv_action_next) : drawable2);
                setSelectionColor(obtainStyledAttributes.getColor(C11326R.styleable.MaterialCalendarView_mcv_selectionColor, m33906a(context)));
                CharSequence[] textArray = obtainStyledAttributes.getTextArray(C11326R.styleable.MaterialCalendarView_mcv_weekDayLabels);
                if (textArray != null) {
                    setWeekDayFormatter(new C11333a(textArray));
                }
                CharSequence[] textArray2 = obtainStyledAttributes.getTextArray(C11326R.styleable.MaterialCalendarView_mcv_monthLabels);
                if (textArray2 != null) {
                    setTitleFormatter(new C11338f(textArray2));
                }
                setHeaderTextAppearance(obtainStyledAttributes.getResourceId(C11326R.styleable.MaterialCalendarView_mcv_headerTextAppearance, C11326R.style.TextAppearance_MaterialCalendarWidget_Header));
                setWeekDayTextAppearance(obtainStyledAttributes.getResourceId(C11326R.styleable.MaterialCalendarView_mcv_weekDayTextAppearance, C11326R.style.TextAppearance_MaterialCalendarWidget_WeekDay));
                setDateTextAppearance(obtainStyledAttributes.getResourceId(C11326R.styleable.MaterialCalendarView_mcv_dateTextAppearance, C11326R.style.TextAppearance_MaterialCalendarWidget_Date));
                setShowOtherDates(obtainStyledAttributes.getInteger(C11326R.styleable.MaterialCalendarView_mcv_showOtherDates, 4));
                setAllowClickDaysOutsideCurrentMonth(obtainStyledAttributes.getBoolean(C11326R.styleable.MaterialCalendarView_mcv_allowClickDaysOutsideCurrentMonth, true));
            } catch (Exception e) {
                e.printStackTrace();
            }
            obtainStyledAttributes.recycle();
            this.f38799y.mo33819a(f38769s);
            m33865o();
            this.f38800z = CalendarDay.m33953a();
            setCurrentDate(this.f38800z);
            if (isInEditMode()) {
                removeView(this.f38798x);
                MonthView monthView = new MonthView(this, this.f38800z, getFirstDayOfWeek(), true);
                monthView.setSelectionColor(getSelectionColor());
                monthView.setDateTextAppearance(this.f38799y.m33801g());
                monthView.setWeekDayTextAppearance(this.f38799y.m33800h());
                monthView.setShowOtherDates(getShowOtherDates());
                addView(monthView, new C11321a(this.f38771B.visibleWeeksCount + 1));
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: o */
    private void m33865o() {
        this.f38770A = new LinearLayout(getContext());
        this.f38770A.setOrientation(0);
        this.f38770A.setClipChildren(false);
        this.f38770A.setClipToPadding(false);
        addView(this.f38770A, new C11321a(1));
        this.f38796v.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f38770A.addView(this.f38796v, new LinearLayout.LayoutParams(0, -1, 1.0f));
        this.f38795u.setGravity(17);
        this.f38770A.addView(this.f38795u, new LinearLayout.LayoutParams(0, -1, 5.0f));
        this.f38797w.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f38770A.addView(this.f38797w, new LinearLayout.LayoutParams(0, -1, 1.0f));
        this.f38798x.setId(C11326R.C11329id.mcv_pager);
        this.f38798x.setOffscreenPageLimit(1);
        addView(this.f38798x, new C11321a(this.f38791V ? this.f38771B.visibleWeeksCount + 1 : this.f38771B.visibleWeeksCount));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m33864p() {
        this.f38794t.m33759a(this.f38800z);
        this.f38796v.setEnabled(m33881d());
        this.f38797w.setEnabled(m33885c());
    }

    public void setSelectionMode(int i) {
        int i2 = this.f38788S;
        this.f38788S = i;
        boolean z = false;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    this.f38788S = 0;
                    if (i2 != 0) {
                        m33878e();
                    }
                } else {
                    m33878e();
                }
            }
        } else if ((i2 == 2 || i2 == 3) && !getSelectedDates().isEmpty()) {
            setSelectedDate(getSelectedDate());
        }
        AbstractC11343c<?> cVar = this.f38799y;
        if (this.f38788S != 0) {
            z = true;
        }
        cVar.mo33810b(z);
    }

    /* renamed from: a */
    public void m33909a() {
        if (m33881d()) {
            CalendarPager calendarPager = this.f38798x;
            calendarPager.setCurrentItem(calendarPager.getCurrentItem() - 1, true);
        }
    }

    /* renamed from: b */
    public void m33893b() {
        if (m33885c()) {
            CalendarPager calendarPager = this.f38798x;
            calendarPager.setCurrentItem(calendarPager.getCurrentItem() + 1, true);
        }
    }

    public int getSelectionMode() {
        return this.f38788S;
    }

    @Deprecated
    public int getTileSize() {
        return Math.max(this.f38786Q, this.f38787R);
    }

    public void setTileSize(int i) {
        this.f38787R = i;
        this.f38786Q = i;
        requestLayout();
    }

    public void setTileSizeDp(int i) {
        setTileSize(m33880d(i));
    }

    public int getTileHeight() {
        return this.f38786Q;
    }

    public void setTileHeight(int i) {
        this.f38786Q = i;
        requestLayout();
    }

    public void setTileHeightDp(int i) {
        setTileHeight(m33880d(i));
    }

    public int getTileWidth() {
        return this.f38787R;
    }

    public void setTileWidth(int i) {
        this.f38787R = i;
        requestLayout();
    }

    public void setTileWidthDp(int i) {
        setTileWidth(m33880d(i));
    }

    /* renamed from: d */
    private int m33880d(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public boolean m33885c() {
        return this.f38798x.getCurrentItem() < this.f38799y.getCount() - 1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f38798x.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: d */
    public boolean m33881d() {
        return this.f38798x.getCurrentItem() > 0;
    }

    public int getSelectionColor() {
        return this.f38782M;
    }

    public void setSelectionColor(int i) {
        if (i == 0) {
            if (isInEditMode()) {
                i = -7829368;
            } else {
                return;
            }
        }
        this.f38782M = i;
        this.f38799y.mo33813b(i);
        invalidate();
    }

    public int getArrowColor() {
        return this.f38783N;
    }

    public void setArrowColor(int i) {
        if (i != 0) {
            this.f38783N = i;
            this.f38796v.m33911a(i);
            this.f38797w.m33911a(i);
            invalidate();
        }
    }

    public void setContentDescriptionArrowPast(CharSequence charSequence) {
        this.f38796v.setContentDescription(charSequence);
    }

    public void setContentDescriptionArrowFuture(CharSequence charSequence) {
        this.f38797w.setContentDescription(charSequence);
    }

    public void setContentDescriptionCalendar(CharSequence charSequence) {
        this.f38793o = charSequence;
    }

    public CharSequence getCalendarContentDescription() {
        CharSequence charSequence = this.f38793o;
        return charSequence != null ? charSequence : getContext().getString(C11326R.string.calendar);
    }

    public void setDayFormatterContentDescription(AbstractC11337e eVar) {
        this.f38799y.mo33811b(eVar);
    }

    public Drawable getLeftArrowMask() {
        return this.f38784O;
    }

    public void setLeftArrowMask(Drawable drawable) {
        this.f38784O = drawable;
        this.f38796v.setImageDrawable(drawable);
    }

    public Drawable getRightArrowMask() {
        return this.f38785P;
    }

    public void setRightArrowMask(Drawable drawable) {
        this.f38785P = drawable;
        this.f38797w.setImageDrawable(drawable);
    }

    public void setHeaderTextAppearance(int i) {
        this.f38795u.setTextAppearance(getContext(), i);
    }

    public void setDateTextAppearance(int i) {
        this.f38799y.mo33808c(i);
    }

    public void setWeekDayTextAppearance(int i) {
        this.f38799y.mo33804e(i);
    }

    public CalendarDay getSelectedDate() {
        List<CalendarDay> f = this.f38799y.mo33803f();
        if (f.isEmpty()) {
            return null;
        }
        return f.get(f.size() - 1);
    }

    @AbstractC0208af
    public List<CalendarDay> getSelectedDates() {
        return this.f38799y.mo33803f();
    }

    /* renamed from: e */
    public void m33878e() {
        List<CalendarDay> selectedDates = getSelectedDates();
        this.f38799y.mo33805e();
        for (CalendarDay calendarDay : selectedDates) {
            m33902a(calendarDay, false);
        }
    }

    public void setSelectedDate(@AbstractC0209ag Calendar calendar) {
        setSelectedDate(CalendarDay.m33949a(calendar));
    }

    public void setSelectedDate(@AbstractC0209ag Date date) {
        setSelectedDate(CalendarDay.m33948a(date));
    }

    public void setSelectedDate(@AbstractC0209ag CalendarDay calendarDay) {
        m33878e();
        if (calendarDay != null) {
            setDateSelected(calendarDay, true);
        }
    }

    public void setDateSelected(@AbstractC0209ag Calendar calendar, boolean z) {
        setDateSelected(CalendarDay.m33949a(calendar), z);
    }

    public void setDateSelected(@AbstractC0209ag Date date, boolean z) {
        setDateSelected(CalendarDay.m33948a(date), z);
    }

    public void setDateSelected(@AbstractC0209ag CalendarDay calendarDay, boolean z) {
        if (calendarDay != null) {
            this.f38799y.mo33821a(calendarDay, z);
        }
    }

    public void setCurrentDate(@AbstractC0209ag Calendar calendar) {
        setCurrentDate(CalendarDay.m33949a(calendar));
    }

    public void setCurrentDate(@AbstractC0209ag Date date) {
        setCurrentDate(CalendarDay.m33948a(date));
    }

    public CalendarDay getCurrentDate() {
        return this.f38799y.mo33802f(this.f38798x.getCurrentItem());
    }

    public void setCurrentDate(@AbstractC0209ag CalendarDay calendarDay) {
        setCurrentDate(calendarDay, true);
    }

    public void setCurrentDate(@AbstractC0209ag CalendarDay calendarDay, boolean z) {
        if (calendarDay != null) {
            this.f38798x.setCurrentItem(this.f38799y.mo33822a(calendarDay), z);
            m33864p();
        }
    }

    public CalendarDay getMinimumDate() {
        return this.f38776G;
    }

    public CalendarDay getMaximumDate() {
        return this.f38777H;
    }

    public void setShowOtherDates(int i) {
        this.f38799y.mo33806d(i);
    }

    public void setAllowClickDaysOutsideCurrentMonth(boolean z) {
        this.f38789T = z;
    }

    public void setWeekDayFormatter(AbstractC11340h hVar) {
        AbstractC11343c<?> cVar = this.f38799y;
        if (hVar == null) {
            hVar = AbstractC11340h.f38850a;
        }
        cVar.mo33818a(hVar);
    }

    public void setDayFormatter(AbstractC11337e eVar) {
        AbstractC11343c<?> cVar = this.f38799y;
        if (eVar == null) {
            eVar = AbstractC11337e.f38848a;
        }
        cVar.mo33820a(eVar);
    }

    public void setWeekDayLabels(CharSequence[] charSequenceArr) {
        setWeekDayFormatter(new C11333a(charSequenceArr));
    }

    public void setWeekDayLabels(@AbstractC0231e int i) {
        setWeekDayLabels(getResources().getTextArray(i));
    }

    public int getShowOtherDates() {
        return this.f38799y.mo33809c();
    }

    /* renamed from: f */
    public boolean m33876f() {
        return this.f38789T;
    }

    /* renamed from: g */
    public boolean m33874g() {
        return this.f38791V;
    }

    public void setTitleFormatter(AbstractC11339g gVar) {
        if (gVar == null) {
            gVar = f38769s;
        }
        this.f38794t.m33758a(gVar);
        this.f38799y.mo33819a(gVar);
        m33864p();
    }

    public void setTitleMonths(CharSequence[] charSequenceArr) {
        setTitleFormatter(new C11338f(charSequenceArr));
    }

    public void setTitleMonths(@AbstractC0231e int i) {
        setTitleMonths(getResources().getTextArray(i));
    }

    public void setTitleAnimationOrientation(int i) {
        this.f38794t.m33762a(i);
    }

    public int getTitleAnimationOrientation() {
        return this.f38794t.m33755b();
    }

    public void setTopbarVisible(boolean z) {
        this.f38770A.setVisibility(z ? 0 : 8);
        requestLayout();
    }

    public boolean getTopbarVisible() {
        return this.f38770A.getVisibility() == 0;
    }

    public CalendarMode getCalendarMode() {
        return this.f38771B;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f38805a = getSelectionColor();
        savedState.f38806b = this.f38799y.m33801g();
        savedState.f38807c = this.f38799y.m33800h();
        savedState.f38808d = getShowOtherDates();
        savedState.f38809e = m33876f();
        savedState.f38810f = getMinimumDate();
        savedState.f38811g = getMaximumDate();
        savedState.f38812h = getSelectedDates();
        savedState.f38813i = getFirstDayOfWeek();
        savedState.f38814j = getTitleAnimationOrientation();
        savedState.f38818n = getSelectionMode();
        savedState.f38815k = getTileWidth();
        savedState.f38816l = getTileHeight();
        savedState.f38817m = getTopbarVisible();
        savedState.f38820p = this.f38771B;
        savedState.f38819o = this.f38772C;
        savedState.f38821q = this.f38800z;
        savedState.f38822r = this.f38792W.f38829f;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m33866n().m33853a(savedState.f38813i).m33851a(savedState.f38820p).m33852a(savedState.f38810f).m33846b(savedState.f38811g).m33842b(savedState.f38822r).m33847a(savedState.f38823s).m33854a();
        setSelectionColor(savedState.f38805a);
        setDateTextAppearance(savedState.f38806b);
        setWeekDayTextAppearance(savedState.f38807c);
        setShowOtherDates(savedState.f38808d);
        setAllowClickDaysOutsideCurrentMonth(savedState.f38809e);
        m33878e();
        for (CalendarDay calendarDay : savedState.f38812h) {
            setDateSelected(calendarDay, true);
        }
        setTitleAnimationOrientation(savedState.f38814j);
        setTileWidth(savedState.f38815k);
        setTileHeight(savedState.f38816l);
        setTopbarVisible(savedState.f38817m);
        setSelectionMode(savedState.f38818n);
        setDynamicHeightEnabled(savedState.f38819o);
        setCurrentDate(savedState.f38821q);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(@AbstractC0208af SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(@AbstractC0208af SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    /* renamed from: c */
    private void m33883c(CalendarDay calendarDay, CalendarDay calendarDay2) {
        CalendarDay calendarDay3 = this.f38800z;
        this.f38799y.mo33812b(calendarDay, calendarDay2);
        this.f38800z = calendarDay3;
        if (calendarDay != null) {
            if (!calendarDay.m33945b(this.f38800z)) {
                calendarDay = this.f38800z;
            }
            this.f38800z = calendarDay;
        }
        this.f38798x.setCurrentItem(this.f38799y.mo33822a(calendarDay3), false);
        m33864p();
    }

    /* loaded from: classes4.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.prolificinteractive.materialcalendarview.MaterialCalendarView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f38805a;

        /* renamed from: b */
        int f38806b;

        /* renamed from: c */
        int f38807c;

        /* renamed from: d */
        int f38808d;

        /* renamed from: e */
        boolean f38809e;

        /* renamed from: f */
        CalendarDay f38810f;

        /* renamed from: g */
        CalendarDay f38811g;

        /* renamed from: h */
        List<CalendarDay> f38812h;

        /* renamed from: i */
        int f38813i;

        /* renamed from: j */
        int f38814j;

        /* renamed from: k */
        int f38815k;

        /* renamed from: l */
        int f38816l;

        /* renamed from: m */
        boolean f38817m;

        /* renamed from: n */
        int f38818n;

        /* renamed from: o */
        boolean f38819o;

        /* renamed from: p */
        CalendarMode f38820p;

        /* renamed from: q */
        CalendarDay f38821q;

        /* renamed from: r */
        boolean f38822r;

        /* renamed from: s */
        boolean f38823s;

        SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f38805a = 0;
            this.f38806b = 0;
            this.f38807c = 0;
            this.f38808d = 4;
            this.f38809e = true;
            this.f38810f = null;
            this.f38811g = null;
            this.f38812h = new ArrayList();
            this.f38813i = 1;
            this.f38814j = 0;
            this.f38815k = -1;
            this.f38816l = -1;
            this.f38817m = true;
            this.f38818n = 1;
            this.f38819o = false;
            this.f38820p = CalendarMode.MONTHS;
            this.f38821q = null;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@AbstractC0208af Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f38805a);
            parcel.writeInt(this.f38806b);
            parcel.writeInt(this.f38807c);
            parcel.writeInt(this.f38808d);
            parcel.writeByte(this.f38809e ? (byte) 1 : (byte) 0);
            parcel.writeParcelable(this.f38810f, 0);
            parcel.writeParcelable(this.f38811g, 0);
            parcel.writeTypedList(this.f38812h);
            parcel.writeInt(this.f38813i);
            parcel.writeInt(this.f38814j);
            parcel.writeInt(this.f38815k);
            parcel.writeInt(this.f38816l);
            parcel.writeInt(this.f38817m ? 1 : 0);
            parcel.writeInt(this.f38818n);
            parcel.writeInt(this.f38819o ? 1 : 0);
            parcel.writeInt(this.f38820p == CalendarMode.WEEKS ? 1 : 0);
            parcel.writeParcelable(this.f38821q, 0);
            parcel.writeByte(this.f38822r ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f38823s ? (byte) 1 : (byte) 0);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            boolean z = false;
            this.f38805a = 0;
            this.f38806b = 0;
            this.f38807c = 0;
            this.f38808d = 4;
            this.f38809e = true;
            this.f38810f = null;
            this.f38811g = null;
            this.f38812h = new ArrayList();
            this.f38813i = 1;
            this.f38814j = 0;
            this.f38815k = -1;
            this.f38816l = -1;
            this.f38817m = true;
            this.f38818n = 1;
            this.f38819o = false;
            this.f38820p = CalendarMode.MONTHS;
            this.f38821q = null;
            this.f38805a = parcel.readInt();
            this.f38806b = parcel.readInt();
            this.f38807c = parcel.readInt();
            this.f38808d = parcel.readInt();
            this.f38809e = parcel.readByte() != 0;
            ClassLoader classLoader = CalendarDay.class.getClassLoader();
            this.f38810f = (CalendarDay) parcel.readParcelable(classLoader);
            this.f38811g = (CalendarDay) parcel.readParcelable(classLoader);
            parcel.readTypedList(this.f38812h, CalendarDay.CREATOR);
            this.f38813i = parcel.readInt();
            this.f38814j = parcel.readInt();
            this.f38815k = parcel.readInt();
            this.f38816l = parcel.readInt();
            this.f38817m = parcel.readInt() == 1;
            this.f38818n = parcel.readInt();
            this.f38819o = parcel.readInt() == 1;
            this.f38820p = parcel.readInt() == 1 ? CalendarMode.WEEKS : CalendarMode.MONTHS;
            this.f38821q = (CalendarDay) parcel.readParcelable(classLoader);
            this.f38822r = parcel.readByte() != 0;
            this.f38823s = parcel.readByte() != 0 ? true : z;
        }
    }

    /* renamed from: a */
    private static int m33906a(Context context) {
        int identifier = Build.VERSION.SDK_INT >= 21 ? 16843829 : context.getResources().getIdentifier("colorAccent", "attr", context.getPackageName());
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(identifier, typedValue, true);
        return typedValue.data;
    }

    public int getFirstDayOfWeek() {
        return this.f38790U;
    }

    public void setDynamicHeightEnabled(boolean z) {
        this.f38772C = z;
    }

    /* renamed from: h */
    public boolean m33872h() {
        return this.f38772C;
    }

    /* renamed from: a */
    public void m33895a(Collection<? extends AbstractC11346f> collection) {
        if (collection != null) {
            this.f38773D.addAll(collection);
            this.f38799y.mo33816a((List<AbstractC11346f>) this.f38773D);
        }
    }

    /* renamed from: a */
    public void m33894a(AbstractC11346f... fVarArr) {
        m33895a(Arrays.asList(fVarArr));
    }

    /* renamed from: a */
    public void m33896a(AbstractC11346f fVar) {
        if (fVar != null) {
            this.f38773D.add(fVar);
            this.f38799y.mo33816a((List<AbstractC11346f>) this.f38773D);
        }
    }

    /* renamed from: i */
    public void m33871i() {
        this.f38773D.clear();
        this.f38799y.mo33816a((List<AbstractC11346f>) this.f38773D);
    }

    /* renamed from: b */
    public void m33886b(AbstractC11346f fVar) {
        this.f38773D.remove(fVar);
        this.f38799y.mo33816a((List<AbstractC11346f>) this.f38773D);
    }

    /* renamed from: j */
    public void m33870j() {
        this.f38799y.mo33823a();
    }

    public void setOnDateChangedListener(AbstractC11354l lVar) {
        this.f38778I = lVar;
    }

    public void setOnDateLongClickListener(AbstractC11353k kVar) {
        this.f38779J = kVar;
    }

    public void setOnMonthChangedListener(AbstractC11355m mVar) {
        this.f38780K = mVar;
    }

    public void setOnRangeSelectedListener(AbstractC11356n nVar) {
        this.f38781L = nVar;
    }

    public void setOnTitleClickListener(View.OnClickListener onClickListener) {
        this.f38795u.setOnClickListener(onClickListener);
    }

    /* renamed from: a */
    protected void m33902a(CalendarDay calendarDay, boolean z) {
        AbstractC11354l lVar = this.f38778I;
        if (lVar != null) {
            lVar.m33766a(this, calendarDay, z);
        }
    }

    /* renamed from: a */
    protected void m33903a(CalendarDay calendarDay, CalendarDay calendarDay2) {
        AbstractC11356n nVar = this.f38781L;
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(calendarDay.m33940e());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(calendarDay2.m33940e());
        while (true) {
            if (!calendar.before(calendar2) && !calendar.equals(calendar2)) {
                break;
            }
            CalendarDay a = CalendarDay.m33949a(calendar);
            this.f38799y.mo33821a(a, true);
            arrayList.add(a);
            calendar.add(5, 1);
        }
        if (nVar != null) {
            nVar.m33764a(this, arrayList);
        }
    }

    /* renamed from: a */
    protected void m33904a(CalendarDay calendarDay) {
        AbstractC11355m mVar = this.f38780K;
        if (mVar != null) {
            mVar.m33765a(this, calendarDay);
        }
    }

    /* renamed from: b */
    protected void m33889b(@AbstractC0208af CalendarDay calendarDay, boolean z) {
        int i = this.f38788S;
        if (i == 2) {
            this.f38799y.mo33821a(calendarDay, z);
            m33902a(calendarDay, z);
        } else if (i != 3) {
            this.f38799y.mo33805e();
            this.f38799y.mo33821a(calendarDay, true);
            m33902a(calendarDay, true);
        } else {
            List<CalendarDay> f = this.f38799y.mo33803f();
            if (f.size() == 0) {
                this.f38799y.mo33821a(calendarDay, z);
                m33902a(calendarDay, z);
            } else if (f.size() == 1) {
                CalendarDay calendarDay2 = f.get(0);
                this.f38799y.mo33821a(calendarDay, z);
                if (calendarDay2.equals(calendarDay)) {
                    m33902a(calendarDay, z);
                } else if (calendarDay2.m33945b(calendarDay)) {
                    m33903a(calendarDay, calendarDay2);
                } else {
                    m33903a(calendarDay2, calendarDay);
                }
            } else {
                this.f38799y.mo33805e();
                this.f38799y.mo33821a(calendarDay, z);
                m33902a(calendarDay, z);
            }
        }
    }

    /* renamed from: b */
    public void m33890b(CalendarDay calendarDay, CalendarDay calendarDay2) {
        m33878e();
        if (calendarDay != null && calendarDay2 != null) {
            if (calendarDay.m33945b(calendarDay2)) {
                m33903a(calendarDay2, calendarDay);
            } else {
                m33903a(calendarDay, calendarDay2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m33901a(DayView dayView) {
        CalendarDay currentDate = getCurrentDate();
        CalendarDay c = dayView.m33914c();
        int c2 = currentDate.m33943c();
        int c3 = c.m33943c();
        if (this.f38771B == CalendarMode.MONTHS && this.f38789T && c2 != c3) {
            if (currentDate.m33945b(c)) {
                m33909a();
            } else if (currentDate.m33951a(c)) {
                m33893b();
            }
        }
        m33889b(dayView.m33914c(), !dayView.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m33888b(DayView dayView) {
        AbstractC11353k kVar = this.f38779J;
        if (kVar != null) {
            kVar.m33767a(this, dayView.m33914c());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m33891b(CalendarDay calendarDay) {
        m33902a(calendarDay, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public C11321a generateDefaultLayoutParams() {
        return new C11321a(1);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int weekCountBasedOnMode = getWeekCountBasedOnMode();
        if (getTopbarVisible()) {
            weekCountBasedOnMode++;
        }
        int i4 = paddingLeft / 7;
        int i5 = paddingTop / weekCountBasedOnMode;
        int i6 = -1;
        if (this.f38787R == -10 && this.f38786Q == -10) {
            if (mode == 1073741824 || mode == Integer.MIN_VALUE) {
                if (mode2 == 1073741824) {
                    i4 = Math.min(i4, i5);
                }
                i6 = i4;
            } else if (mode2 == 1073741824 || mode2 == Integer.MIN_VALUE) {
                i6 = i5;
            }
            i4 = -1;
            i3 = -1;
        } else {
            int i7 = this.f38787R;
            if (i7 > 0) {
                i4 = i7;
            }
            i3 = this.f38786Q;
            if (i3 <= 0) {
                i3 = i5;
            }
        }
        if (i6 > 0) {
            i3 = i6;
        } else if (i6 <= 0) {
            if (i4 <= 0) {
                i4 = m33880d(44);
            }
            i6 = i4;
            if (i3 <= 0) {
                i3 = m33880d(44);
            }
        } else {
            i6 = i4;
        }
        int i8 = i6 * 7;
        setMeasuredDimension(m33907a(getPaddingLeft() + getPaddingRight() + i8, i), m33907a((weekCountBasedOnMode * i3) + getPaddingTop() + getPaddingBottom(), i2));
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(((C11321a) childAt.getLayoutParams()).height * i3, 1073741824));
        }
    }

    private int getWeekCountBasedOnMode() {
        AbstractC11343c<?> cVar;
        CalendarPager calendarPager;
        int i = this.f38771B.visibleWeeksCount;
        if (this.f38771B.equals(CalendarMode.MONTHS) && this.f38772C && (cVar = this.f38799y) != null && (calendarPager = this.f38798x) != null) {
            Calendar calendar = (Calendar) cVar.mo33802f(calendarPager.getCurrentItem()).m33939f().clone();
            calendar.set(5, calendar.getActualMaximum(5));
            calendar.setFirstDayOfWeek(getFirstDayOfWeek());
            calendar.setMinimalDaysInFirstWeek(1);
            i = calendar.get(4);
        }
        return this.f38791V ? i + 1 : i;
    }

    /* renamed from: a */
    private static int m33907a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i : size;
        }
        return Math.min(i, size);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = ((i3 - i) - paddingLeft) - getPaddingRight();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int i6 = ((paddingRight - measuredWidth) / 2) + paddingLeft;
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                childAt.layout(i6, paddingTop, measuredWidth + i6, measuredHeight);
                paddingTop = measuredHeight;
            }
        }
    }

    /* renamed from: a */
    public C11321a generateLayoutParams(AttributeSet attributeSet) {
        return new C11321a(1);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C11321a;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C11321a(1);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@AbstractC0208af AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(MaterialCalendarView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@AbstractC0208af AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(MaterialCalendarView.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$a */
    /* loaded from: classes4.dex */
    public static class C11321a extends ViewGroup.MarginLayoutParams {
        public C11321a(int i) {
            super(-1, i);
        }
    }

    public void setPagingEnabled(boolean z) {
        this.f38798x.m33935a(z);
        m33864p();
    }

    /* renamed from: l */
    public boolean m33868l() {
        return this.f38798x.m33936a();
    }

    /* renamed from: m */
    public C11324d m33867m() {
        return this.f38792W;
    }

    /* renamed from: n */
    public C11325e m33866n() {
        return new C11325e();
    }

    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$d */
    /* loaded from: classes4.dex */
    public class C11324d {

        /* renamed from: b */
        private final CalendarMode f38825b;

        /* renamed from: c */
        private final int f38826c;

        /* renamed from: d */
        private final CalendarDay f38827d;

        /* renamed from: e */
        private final CalendarDay f38828e;

        /* renamed from: f */
        private final boolean f38829f;

        /* renamed from: g */
        private final boolean f38830g;

        private C11324d(C11325e eVar) {
            this.f38825b = eVar.f38832b;
            this.f38826c = eVar.f38833c;
            this.f38827d = eVar.f38835e;
            this.f38828e = eVar.f38836f;
            this.f38829f = eVar.f38834d;
            this.f38830g = eVar.f38837g;
        }

        /* renamed from: a */
        public C11325e m33861a() {
            return new C11325e(this);
        }
    }

    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$e */
    /* loaded from: classes4.dex */
    public class C11325e {

        /* renamed from: b */
        private CalendarMode f38832b;

        /* renamed from: c */
        private int f38833c;

        /* renamed from: d */
        private boolean f38834d;

        /* renamed from: e */
        private CalendarDay f38835e;

        /* renamed from: f */
        private CalendarDay f38836f;

        /* renamed from: g */
        private boolean f38837g;

        public C11325e() {
            this.f38832b = CalendarMode.MONTHS;
            this.f38833c = Calendar.getInstance().getFirstDayOfWeek();
            this.f38834d = false;
            this.f38835e = null;
            this.f38836f = null;
        }

        private C11325e(C11324d dVar) {
            this.f38832b = CalendarMode.MONTHS;
            this.f38833c = Calendar.getInstance().getFirstDayOfWeek();
            this.f38834d = false;
            this.f38835e = null;
            this.f38836f = null;
            this.f38832b = dVar.f38825b;
            this.f38833c = dVar.f38826c;
            this.f38835e = dVar.f38827d;
            this.f38836f = dVar.f38828e;
            this.f38834d = dVar.f38829f;
            this.f38837g = dVar.f38830g;
        }

        /* renamed from: a */
        public C11325e m33853a(int i) {
            this.f38833c = i;
            return this;
        }

        /* renamed from: a */
        public C11325e m33851a(CalendarMode calendarMode) {
            this.f38832b = calendarMode;
            return this;
        }

        /* renamed from: a */
        public C11325e m33849a(@AbstractC0209ag Calendar calendar) {
            m33852a(CalendarDay.m33949a(calendar));
            return this;
        }

        /* renamed from: a */
        public C11325e m33848a(@AbstractC0209ag Date date) {
            m33852a(CalendarDay.m33948a(date));
            return this;
        }

        /* renamed from: a */
        public C11325e m33852a(@AbstractC0209ag CalendarDay calendarDay) {
            this.f38835e = calendarDay;
            return this;
        }

        /* renamed from: b */
        public C11325e m33844b(@AbstractC0209ag Calendar calendar) {
            m33846b(CalendarDay.m33949a(calendar));
            return this;
        }

        /* renamed from: b */
        public C11325e m33843b(@AbstractC0209ag Date date) {
            m33846b(CalendarDay.m33948a(date));
            return this;
        }

        /* renamed from: b */
        public C11325e m33846b(@AbstractC0209ag CalendarDay calendarDay) {
            this.f38836f = calendarDay;
            return this;
        }

        /* renamed from: a */
        public C11325e m33847a(boolean z) {
            this.f38837g = z;
            return this;
        }

        /* renamed from: b */
        public C11325e m33842b(boolean z) {
            this.f38834d = z;
            return this;
        }

        /* renamed from: a */
        public void m33854a() {
            MaterialCalendarView materialCalendarView = MaterialCalendarView.this;
            materialCalendarView.m33900a(new C11324d(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        if (r3.m33951a(r4) == false) goto L32;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m33900a(com.prolificinteractive.materialcalendarview.MaterialCalendarView.C11324d r8) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.prolificinteractive.materialcalendarview.MaterialCalendarView.m33900a(com.prolificinteractive.materialcalendarview.MaterialCalendarView$d):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$4 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C113194 {

        /* renamed from: a */
        static final /* synthetic */ int[] f38804a = new int[CalendarMode.values().length];

        static {
            try {
                f38804a[CalendarMode.MONTHS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38804a[CalendarMode.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
