package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.monter.scrollpiker.PickerView;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes2.dex */
public class DateTimePickerView extends PickerViewGroup {

    /* renamed from: E */
    private static final int f28450E = 1;

    /* renamed from: F */
    private static final int f28451F = 2;

    /* renamed from: G */
    private static final int f28452G = 4;

    /* renamed from: H */
    private static final int f28453H = 8;

    /* renamed from: I */
    private static final int f28454I = 16;

    /* renamed from: L */
    private static final int f28455L = 0;

    /* renamed from: M */
    private static final int f28456M = 1;

    /* renamed from: N */
    private static final int f28457N = 2;

    /* renamed from: O */
    private static final int f28458O = 3;

    /* renamed from: P */
    private static final int f28459P = 4;

    /* renamed from: Q */
    private static final int f28460Q = 5;

    /* renamed from: R */
    private static final int f28461R = 6;

    /* renamed from: a */
    public static final int f28462a = 0;

    /* renamed from: b */
    public static final int f28463b = 1;

    /* renamed from: c */
    public static final int f28464c = 2;

    /* renamed from: d */
    public static final int f28465d = 3;

    /* renamed from: f */
    public static final int f28466f = 1;

    /* renamed from: g */
    public static final int f28467g = 5;

    /* renamed from: h */
    public static final int f28468h = 10;

    /* renamed from: i */
    public static final int f28469i = 15;

    /* renamed from: j */
    public static final int f28470j = 20;

    /* renamed from: k */
    public static final int f28471k = 30;

    /* renamed from: A */
    private PickerView f28472A;

    /* renamed from: B */
    private PickerView f28473B;

    /* renamed from: C */
    private PickerView f28474C;

    /* renamed from: D */
    private int f28475D;

    /* renamed from: J */
    private int f28476J;

    /* renamed from: K */
    private AbstractC5074b f28477K;

    /* renamed from: e */
    protected int f28478e;

    /* renamed from: t */
    private Calendar f28479t;

    /* renamed from: u */
    private Calendar f28480u;

    /* renamed from: v */
    private Calendar f28481v;

    /* renamed from: w */
    private PickerView f28482w;

    /* renamed from: x */
    private PickerView f28483x;

    /* renamed from: y */
    private PickerView f28484y;

    /* renamed from: z */
    private PickerView f28485z;

    /* renamed from: com.monter.scrollpiker.DateTimePickerView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5074b {
        /* renamed from: a */
        void m12408a(Calendar calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m12469a(int i) {
        if (i == 6) {
            return (this.f28476J & 16) != 0;
        }
        switch (i) {
            case 1:
                return (this.f28476J & 1) != 0;
            case 2:
                return (this.f28476J & 2) != 0;
            case 3:
                return (this.f28476J & 4) != 0;
            case 4:
                return (this.f28476J & 8) != 0;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12458b(int i) {
        if (i != 5) {
            switch (i) {
                case 0:
                    this.f28476J |= 1;
                    return;
                case 1:
                    this.f28476J |= 2;
                    return;
                case 2:
                    if (this.f28478e == 2) {
                        this.f28476J |= 4;
                        return;
                    }
                    return;
                case 3:
                    this.f28476J |= 8;
                    return;
                default:
                    return;
            }
        } else {
            int i2 = this.f28478e;
            if (i2 == 1) {
                this.f28476J |= 4;
            } else if (i2 == 0) {
                this.f28476J |= 16;
            }
        }
    }

    /* renamed from: a */
    private void m12470a() {
        this.f28476J = 0;
    }

    public void setOnSelectedDateChangedListener(AbstractC5074b bVar) {
        this.f28477K = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m12459b() {
        AbstractC5074b bVar = this.f28477K;
        if (bVar != null) {
            bVar.m12408a(this.f28481v);
        }
        m12470a();
    }

    public DateTimePickerView(Context context) {
        this(context, null);
    }

    public DateTimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DateTimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28478e = 3;
        this.f28475D = 5;
        this.f28476J = 0;
        setStartDate(C5093f.m12350a());
        setSelectedDate(C5093f.m12345b());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5087R.styleable.DateTimePickerView);
        this.f28478e = obtainStyledAttributes.getInt(C5087R.styleable.DateTimePickerView_type, 3);
        this.f28475D = obtainStyledAttributes.getInt(C5087R.styleable.DateTimePickerView_minutesInterval, 5);
        obtainStyledAttributes.recycle();
        m12468a(context);
    }

    /* renamed from: a */
    private void m12468a(Context context) {
        removeAllViews();
        switch (this.f28478e) {
            case 0:
                this.f28482w = null;
                this.f28483x = null;
                this.f28484y = null;
                this.f28485z = new PickerView(context);
                this.f28472A = null;
                this.f28473B = null;
                this.f28474C = new PickerView(context);
                break;
            case 1:
                this.f28482w = null;
                this.f28483x = null;
                this.f28484y = null;
                this.f28485z = new PickerView(context);
                this.f28472A = new PickerView(context);
                this.f28473B = new PickerView(context);
                this.f28474C = null;
                break;
            case 2:
                this.f28482w = new PickerView(context);
                this.f28483x = new PickerView(context);
                this.f28484y = new PickerView(context);
                this.f28485z = null;
                this.f28472A = new PickerView(context);
                this.f28473B = new PickerView(context);
                this.f28474C = null;
                break;
            case 3:
                this.f28482w = new PickerView(context);
                this.f28483x = new PickerView(context);
                this.f28484y = new PickerView(context);
                this.f28485z = null;
                this.f28472A = null;
                this.f28473B = null;
                this.f28474C = null;
                break;
            default:
                this.f28482w = null;
                this.f28483x = null;
                this.f28484y = null;
                this.f28485z = null;
                this.f28472A = null;
                this.f28473B = null;
                this.f28474C = null;
                break;
        }
        m12454c();
    }

    /* renamed from: c */
    private void m12454c() {
        settlePickerView(this.f28482w);
        settlePickerView(this.f28483x);
        settlePickerView(this.f28484y);
        settlePickerView(this.f28485z);
        m12360a(this.f28472A, this.f28478e == 1);
        m12360a(this.f28473B, this.f28478e == 1);
        settlePickerView(this.f28474C);
        m12462a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.1
            @Override // java.lang.Runnable
            public void run() {
                DateTimePickerView.this.f28482w.setAdapter(new PickerView.AbstractC5083a<C5073a>() { // from class: com.monter.scrollpiker.DateTimePickerView.1.1
                    @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                    /* renamed from: a */
                    public int mo12354a() {
                        return (DateTimePickerView.this.f28480u == null || C5093f.m12347a(DateTimePickerView.this.f28479t, DateTimePickerView.this.f28480u) > 0) ? DateTimePickerView.this.f28482w.getMaxCount() : (DateTimePickerView.this.f28480u.get(1) - DateTimePickerView.this.f28479t.get(1)) + 1;
                    }

                    /* renamed from: a */
                    public C5073a mo12351b(int i) {
                        return new C5073a(0, DateTimePickerView.this.f28479t.get(1) + i);
                    }
                });
                DateTimePickerView.this.f28483x.setAdapter(new PickerView.AbstractC5083a<C5073a>() { // from class: com.monter.scrollpiker.DateTimePickerView.1.2
                    /* renamed from: d */
                    private int m12417d() {
                        if (!DateTimePickerView.this.m12442i()) {
                            return 0;
                        }
                        return DateTimePickerView.this.f28479t.get(2);
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                    /* renamed from: a */
                    public int mo12354a() {
                        if (DateTimePickerView.this.m12434m()) {
                            return (DateTimePickerView.this.f28480u.get(2) - m12417d()) + 1;
                        }
                        return 12 - m12417d();
                    }

                    /* renamed from: a */
                    public C5073a mo12351b(int i) {
                        return new C5073a(1, i + m12417d());
                    }
                });
                DateTimePickerView.this.f28484y.setAdapter(new PickerView.AbstractC5083a<C5073a>() { // from class: com.monter.scrollpiker.DateTimePickerView.1.3
                    /* renamed from: d */
                    private int m12415d() {
                        if (!DateTimePickerView.this.m12440j()) {
                            return 0;
                        }
                        return DateTimePickerView.this.f28479t.get(5) - 1;
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                    /* renamed from: a */
                    public int mo12354a() {
                        return DateTimePickerView.this.m12432n() ? DateTimePickerView.this.f28480u.get(5) - m12415d() : DateTimePickerView.this.f28481v.getActualMaximum(5) - m12415d();
                    }

                    /* renamed from: a */
                    public C5073a mo12351b(int i) {
                        return new C5073a(2, i + m12415d() + 1);
                    }
                });
            }
        }, this.f28482w, this.f28483x, this.f28484y);
        PickerView pickerView = this.f28485z;
        if (pickerView != null) {
            pickerView.setAdapter(new PickerView.AbstractC5083a<PickerView.AbstractC5086d>() { // from class: com.monter.scrollpiker.DateTimePickerView.3
                @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                /* renamed from: a */
                public int mo12354a() {
                    return DateTimePickerView.this.f28480u != null ? C5093f.m12343b(DateTimePickerView.this.f28479t, DateTimePickerView.this.f28480u) + 1 : DateTimePickerView.this.f28485z.getMaxCount();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                /* renamed from: b */
                public PickerView.AbstractC5086d mo12351b(int i) {
                    final Calendar calendar = (Calendar) DateTimePickerView.this.f28479t.clone();
                    calendar.add(6, i);
                    return new PickerView.AbstractC5086d() { // from class: com.monter.scrollpiker.DateTimePickerView.3.1
                        @Override // com.monter.scrollpiker.PickerView.AbstractC5086d
                        /* renamed from: a */
                        public String mo12362a() {
                            return C5093f.m12349a(calendar) ? "今天" : C5093f.m12344b(calendar);
                        }
                    };
                }
            });
        }
        PickerView pickerView2 = this.f28474C;
        if (pickerView2 != null) {
            pickerView2.setAdapter(new PickerView.AbstractC5083a<C5075c>() { // from class: com.monter.scrollpiker.DateTimePickerView.4

                /* renamed from: b */
                private int f28496b;

                {
                    this.f28496b = DateTimePickerView.this.m12448f();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                /* renamed from: b */
                public void mo12367b() {
                    this.f28496b = DateTimePickerView.this.m12448f();
                    super.mo12367b();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                /* renamed from: a */
                public int mo12354a() {
                    if (DateTimePickerView.this.m12430o()) {
                        return (C5093f.m12342b(DateTimePickerView.this.f28479t, DateTimePickerView.this.f28480u, DateTimePickerView.this.f28475D) - this.f28496b) + 1;
                    }
                    return ((60 / DateTimePickerView.this.f28475D) * 24) - this.f28496b;
                }

                /* renamed from: a */
                public C5075c mo12351b(int i) {
                    return new C5075c(DateTimePickerView.this, i + this.f28496b);
                }
            });
        }
        m12462a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.5
            @Override // java.lang.Runnable
            public void run() {
                DateTimePickerView.this.f28472A.setAdapter(new PickerView.AbstractC5083a<C5073a>() { // from class: com.monter.scrollpiker.DateTimePickerView.5.1
                    /* renamed from: d */
                    private int m12412d() {
                        if (!DateTimePickerView.this.m12438k()) {
                            return 0;
                        }
                        return DateTimePickerView.this.f28479t.get(11);
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                    /* renamed from: a */
                    public int mo12354a() {
                        if (DateTimePickerView.this.m12430o()) {
                            return (DateTimePickerView.this.f28480u.get(11) - m12412d()) + 1;
                        }
                        return 24 - m12412d();
                    }

                    /* renamed from: a */
                    public C5073a mo12351b(int i) {
                        return new C5073a(3, i + m12412d());
                    }
                });
                DateTimePickerView.this.f28473B.setAdapter(new PickerView.AbstractC5083a<C5073a>() { // from class: com.monter.scrollpiker.DateTimePickerView.5.2
                    /* renamed from: d */
                    private int m12410d() {
                        int i = 0;
                        if (!DateTimePickerView.this.m12436l()) {
                            return 0;
                        }
                        if (DateTimePickerView.this.f28479t.get(12) % DateTimePickerView.this.f28475D != 0) {
                            i = 1;
                        }
                        return (DateTimePickerView.this.f28479t.get(12) / DateTimePickerView.this.f28475D) + i;
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                    /* renamed from: a */
                    public int mo12354a() {
                        return DateTimePickerView.this.m12428p() ? ((DateTimePickerView.this.f28480u.get(12) / DateTimePickerView.this.f28475D) - m12410d()) + 1 : (60 / DateTimePickerView.this.f28475D) - m12410d();
                    }

                    /* renamed from: a */
                    public C5073a mo12351b(int i) {
                        return new C5073a(4, (i + m12410d()) * DateTimePickerView.this.f28475D);
                    }
                });
            }
        }, this.f28472A, this.f28473B);
        m12450e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.monter.scrollpiker.DateTimePickerView$a */
    /* loaded from: classes2.dex */
    public static class C5073a implements PickerView.AbstractC5086d {

        /* renamed from: a */
        protected int f28509a;

        /* renamed from: b */
        private int f28510b;

        C5073a(int i, int i2) {
            this.f28510b = i;
            this.f28509a = i2;
        }

        @Override // com.monter.scrollpiker.PickerView.AbstractC5086d
        /* renamed from: a */
        public String mo12362a() {
            switch (this.f28510b) {
                case 0:
                    return String.format(Locale.getDefault(), "%d", Integer.valueOf(this.f28509a));
                case 1:
                    return String.format(Locale.getDefault(), "%02d", Integer.valueOf(this.f28509a + 1));
                case 2:
                    return String.format(Locale.getDefault(), "%02d", Integer.valueOf(this.f28509a));
                case 3:
                    return String.format(Locale.getDefault(), "%02d点", Integer.valueOf(this.f28509a));
                case 4:
                    return String.format(Locale.getDefault(), "%02d分", Integer.valueOf(this.f28509a));
                default:
                    return "";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.monter.scrollpiker.DateTimePickerView$c */
    /* loaded from: classes2.dex */
    public static class C5075c extends C5073a {

        /* renamed from: b */
        private WeakReference<DateTimePickerView> f28511b;

        C5075c(DateTimePickerView dateTimePickerView, int i) {
            super(6, i);
            this.f28511b = new WeakReference<>(dateTimePickerView);
        }

        @Override // com.monter.scrollpiker.DateTimePickerView.C5073a, com.monter.scrollpiker.PickerView.AbstractC5086d
        /* renamed from: a */
        public String mo12362a() {
            if (this.f28511b.get() == null) {
                return "";
            }
            Calendar calendar = (Calendar) this.f28511b.get().f28481v.clone();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.add(12, this.f28511b.get().f28475D * this.f28509a);
            return C5093f.m12341c(calendar);
        }
    }

    public void setType(int i) {
        this.f28478e = i;
        m12468a(getContext());
    }

    public void setMinutesInterval(int i) {
        if (i != 1 && i != 5 && i != 10 && i != 15 && i != 20 && i != 30) {
            throw new RuntimeException("minutesInterval can only be (1, 5, 10, 15, 20, 30), invalid: " + i);
        } else if (this.f28475D != i) {
            this.f28475D = i;
            PickerView pickerView = this.f28474C;
            if (pickerView != null) {
                pickerView.m12399a();
            }
            PickerView pickerView2 = this.f28473B;
            if (pickerView2 != null) {
                pickerView2.m12399a();
            }
        }
    }

    public void setStartDate(Calendar calendar) {
        C5094g.m12336a(calendar, "startDate == null");
        this.f28479t = calendar;
        m12461a(this.f28479t);
        Calendar calendar2 = this.f28481v;
        if (calendar2 == null || C5093f.m12347a(this.f28479t, calendar2) > 0) {
            this.f28481v = (Calendar) this.f28479t.clone();
        }
        m12450e();
    }

    public void setEndDate(Calendar calendar) {
        C5094g.m12336a(calendar, "endDate == null");
        this.f28480u = calendar;
        if (C5093f.m12347a(this.f28479t, this.f28480u) > 0) {
            this.f28480u = (Calendar) this.f28479t.clone();
        }
        m12455b(this.f28480u);
        if (C5093f.m12347a(this.f28480u, this.f28481v) < 0) {
            this.f28481v = (Calendar) this.f28480u.clone();
        }
        m12450e();
    }

    public Calendar getSelectedDate() {
        return this.f28481v;
    }

    public void setSelectedDate(Calendar calendar) {
        C5094g.m12336a(calendar, "selectedDate == null");
        this.f28481v = calendar;
        m12461a(this.f28481v);
        if (C5093f.m12347a(this.f28479t, this.f28481v) > 0) {
            this.f28479t = (Calendar) this.f28481v.clone();
        }
        m12450e();
    }

    /* renamed from: a */
    private void m12461a(Calendar calendar) {
        m12460a(calendar, false);
    }

    /* renamed from: b */
    private void m12455b(Calendar calendar) {
        m12460a(calendar, true);
    }

    /* renamed from: a */
    private void m12460a(Calendar calendar, boolean z) {
        int i = calendar.get(12);
        int i2 = this.f28475D;
        int i3 = i % i2;
        if (i3 != 0) {
            int i4 = i - i3;
            if (z) {
                i2 = 0;
            }
            calendar.set(12, i4 + i2);
        }
    }

    public PickerView getYearPickerView() {
        return this.f28482w;
    }

    public PickerView getMonthPickerView() {
        return this.f28483x;
    }

    public PickerView getDayPickerView() {
        return this.f28484y;
    }

    public PickerView getDatePickerView() {
        return this.f28485z;
    }

    public PickerView getHourPickerView() {
        return this.f28472A;
    }

    public PickerView getMinutePickerView() {
        return this.f28473B;
    }

    public PickerView getTimePickerView() {
        return this.f28474C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m12464a(PickerView pickerView, int i) {
        C5073a aVar = (C5073a) pickerView.getAdapter().mo12351b(0);
        C5073a aVar2 = (C5073a) pickerView.getAdapter().m12366c();
        if (i <= aVar.f28509a) {
            return 0;
        }
        if (i >= aVar2.f28509a) {
            return pickerView.getAdapter().mo12354a() - 1;
        }
        int i2 = i - aVar.f28509a;
        return aVar.f28510b == 4 ? i2 / this.f28475D : i2;
    }

    /* renamed from: d */
    private void m12452d() {
        m12462a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.6
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int i2;
                DateTimePickerView.this.f28482w.setOnSelectedItemChangedListener(null);
                DateTimePickerView.this.f28483x.setOnSelectedItemChangedListener(null);
                DateTimePickerView.this.f28484y.setOnSelectedItemChangedListener(null);
                int i3 = DateTimePickerView.this.f28481v.get(1) - DateTimePickerView.this.f28479t.get(1);
                if (i3 == 0) {
                    i = DateTimePickerView.this.f28481v.get(2) - DateTimePickerView.this.f28479t.get(2);
                    i2 = i == 0 ? DateTimePickerView.this.f28481v.get(5) - DateTimePickerView.this.f28479t.get(5) : DateTimePickerView.this.f28481v.get(5) - 1;
                } else {
                    i = DateTimePickerView.this.f28481v.get(2);
                    i2 = DateTimePickerView.this.f28481v.get(5) - 1;
                }
                DateTimePickerView.this.f28482w.setSelectedItemPosition(i3);
                DateTimePickerView.this.f28483x.setSelectedItemPosition(i);
                DateTimePickerView.this.f28484y.setSelectedItemPosition(i2);
                DateTimePickerView.this.f28482w.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.6.1
                    @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                    /* renamed from: a */
                    public void mo12363a(PickerView pickerView, int i4, int i5) {
                        DateTimePickerView.this.f28481v.set(1, ((C5073a) pickerView.getAdapter().mo12351b(i5)).f28509a);
                        DateTimePickerView.this.m12458b(0);
                        DateTimePickerView.this.f28483x.m12399a();
                    }
                });
                DateTimePickerView.this.f28483x.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.6.2
                    @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                    /* renamed from: a */
                    public void mo12363a(PickerView pickerView, int i4, int i5) {
                        int a = DateTimePickerView.this.m12469a(1) ? DateTimePickerView.this.m12464a(pickerView, DateTimePickerView.this.f28481v.get(2)) : i5;
                        if (i5 != a) {
                            DateTimePickerView.this.f28483x.setSelectedItemPosition(a);
                            return;
                        }
                        C5073a aVar = (C5073a) pickerView.getAdapter().mo12351b(i5);
                        Calendar calendar = (Calendar) DateTimePickerView.this.f28481v.clone();
                        calendar.set(5, 1);
                        calendar.set(2, aVar.f28509a);
                        int actualMaximum = calendar.getActualMaximum(5);
                        if (actualMaximum < ((C5073a) DateTimePickerView.this.f28484y.getAdapter().mo12351b(DateTimePickerView.this.f28484y.getSelectedItemPosition())).f28509a) {
                            DateTimePickerView.this.f28481v.set(5, actualMaximum);
                        }
                        DateTimePickerView.this.f28481v.set(2, aVar.f28509a);
                        DateTimePickerView.this.m12458b(1);
                        DateTimePickerView.this.f28484y.m12399a();
                    }
                });
                DateTimePickerView.this.f28484y.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.6.3
                    @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                    /* renamed from: a */
                    public void mo12363a(PickerView pickerView, int i4, int i5) {
                        int a = DateTimePickerView.this.m12469a(2) ? DateTimePickerView.this.m12464a(pickerView, DateTimePickerView.this.f28481v.get(5)) : i5;
                        if (i5 != a) {
                            DateTimePickerView.this.f28484y.setSelectedItemPosition(a);
                            return;
                        }
                        DateTimePickerView.this.f28481v.set(5, ((C5073a) pickerView.getAdapter().mo12351b(i5)).f28509a);
                        DateTimePickerView.this.m12458b(2);
                        DateTimePickerView.this.m12444h();
                    }
                });
            }
        }, this.f28482w, this.f28483x, this.f28484y);
        PickerView pickerView = this.f28485z;
        if (pickerView != null) {
            pickerView.setOnSelectedItemChangedListener(null);
            this.f28485z.setSelectedItemPosition(C5093f.m12343b(this.f28479t, this.f28481v));
            this.f28485z.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.7
                @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                /* renamed from: a */
                public void mo12363a(PickerView pickerView2, int i, int i2) {
                    DateTimePickerView.this.f28481v.add(6, i2 - i);
                    DateTimePickerView.this.m12458b(5);
                    DateTimePickerView.this.m12444h();
                }
            });
        }
        PickerView pickerView2 = this.f28474C;
        if (pickerView2 != null) {
            pickerView2.setOnSelectedItemChangedListener(null);
            this.f28474C.setSelectedItemPosition(C5093f.m12342b(this.f28479t, this.f28481v, this.f28475D));
            this.f28474C.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.8
                @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                /* renamed from: a */
                public void mo12363a(PickerView pickerView3, int i, int i2) {
                    int g = DateTimePickerView.this.m12446g();
                    int a = DateTimePickerView.this.m12469a(6) ? DateTimePickerView.this.m12464a(pickerView3, g) : i2;
                    if (i2 != a) {
                        DateTimePickerView.this.f28474C.setSelectedItemPosition(a);
                        return;
                    }
                    DateTimePickerView.this.f28481v.add(12, (((C5075c) pickerView3.getAdapter().mo12351b(i2)).f28509a - g) * DateTimePickerView.this.f28475D);
                    DateTimePickerView.this.m12459b();
                }
            });
        }
        m12462a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.9
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int i2;
                DateTimePickerView.this.f28472A.setOnSelectedItemChangedListener(null);
                DateTimePickerView.this.f28473B.setOnSelectedItemChangedListener(null);
                if (DateTimePickerView.this.m12438k()) {
                    i2 = DateTimePickerView.this.f28481v.get(11) - DateTimePickerView.this.f28479t.get(11);
                    i = i2 == 0 ? (DateTimePickerView.this.f28481v.get(12) - DateTimePickerView.this.f28479t.get(12)) / DateTimePickerView.this.f28475D : DateTimePickerView.this.f28481v.get(12) / DateTimePickerView.this.f28475D;
                } else {
                    i2 = DateTimePickerView.this.f28481v.get(11);
                    i = DateTimePickerView.this.f28481v.get(12) / DateTimePickerView.this.f28475D;
                }
                DateTimePickerView.this.f28472A.setSelectedItemPosition(i2);
                DateTimePickerView.this.f28473B.setSelectedItemPosition(i);
                DateTimePickerView.this.f28472A.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.9.1
                    @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                    /* renamed from: a */
                    public void mo12363a(PickerView pickerView3, int i3, int i4) {
                        int a = DateTimePickerView.this.m12469a(3) ? DateTimePickerView.this.m12464a(pickerView3, DateTimePickerView.this.f28481v.get(11)) : i4;
                        if (i4 != a) {
                            DateTimePickerView.this.f28472A.setSelectedItemPosition(a);
                            return;
                        }
                        DateTimePickerView.this.f28481v.set(11, ((C5073a) pickerView3.getAdapter().mo12351b(i4)).f28509a);
                        DateTimePickerView.this.m12458b(3);
                        DateTimePickerView.this.f28473B.m12399a();
                    }
                });
                DateTimePickerView.this.f28473B.setOnSelectedItemChangedListener(new PickerView.AbstractC5085c() { // from class: com.monter.scrollpiker.DateTimePickerView.9.2
                    @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
                    /* renamed from: a */
                    public void mo12363a(PickerView pickerView3, int i3, int i4) {
                        int a = DateTimePickerView.this.m12469a(4) ? DateTimePickerView.this.m12464a(pickerView3, DateTimePickerView.this.f28481v.get(12)) : i4;
                        if (i4 != a) {
                            DateTimePickerView.this.f28473B.setSelectedItemPosition(a);
                            return;
                        }
                        DateTimePickerView.this.f28481v.set(12, ((C5073a) pickerView3.getAdapter().mo12351b(i4)).f28509a);
                        DateTimePickerView.this.m12459b();
                    }
                });
            }
        }, this.f28472A, this.f28473B);
    }

    /* renamed from: e */
    private void m12450e() {
        m12452d();
        PickerView pickerView = this.f28482w;
        if (pickerView != null) {
            pickerView.m12399a();
        }
        PickerView pickerView2 = this.f28485z;
        if (pickerView2 != null) {
            pickerView2.m12399a();
        }
        m12470a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int m12448f() {
        return C5093f.m12346a(this.f28479t, this.f28481v, this.f28475D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public int m12446g() {
        return C5093f.m12348a(this.f28481v, this.f28475D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m12444h() {
        PickerView pickerView = this.f28474C;
        if (pickerView != null) {
            pickerView.m12399a();
        } else {
            m12463a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.10
                @Override // java.lang.Runnable
                public void run() {
                    DateTimePickerView.this.f28472A.m12399a();
                }
            }, new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.2
                @Override // java.lang.Runnable
                public void run() {
                    DateTimePickerView.this.m12459b();
                }
            }, this.f28472A, this.f28473B);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m12442i() {
        return this.f28481v.get(1) == this.f28479t.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public boolean m12440j() {
        return this.f28481v.get(1) == this.f28479t.get(1) && this.f28481v.get(2) == this.f28479t.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public boolean m12438k() {
        return this.f28481v.get(1) == this.f28479t.get(1) && this.f28481v.get(6) == this.f28479t.get(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public boolean m12436l() {
        return this.f28481v.get(1) == this.f28479t.get(1) && this.f28481v.get(6) == this.f28479t.get(6) && this.f28481v.get(11) == this.f28479t.get(11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public boolean m12434m() {
        return this.f28480u != null && this.f28481v.get(1) == this.f28480u.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m12432n() {
        return this.f28480u != null && this.f28481v.get(1) == this.f28480u.get(1) && this.f28481v.get(2) == this.f28480u.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m12430o() {
        return this.f28480u != null && this.f28481v.get(1) == this.f28480u.get(1) && this.f28481v.get(6) == this.f28480u.get(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m12428p() {
        return this.f28480u != null && this.f28481v.get(1) == this.f28480u.get(1) && this.f28481v.get(6) == this.f28480u.get(6) && this.f28481v.get(11) == this.f28480u.get(11);
    }

    /* renamed from: a */
    private void m12462a(Runnable runnable, Object... objArr) {
        m12463a(runnable, (Runnable) null, objArr);
    }

    /* renamed from: a */
    private void m12463a(Runnable runnable, Runnable runnable2, Object... objArr) {
        int length = objArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            } else if (objArr[i] == null) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            if (runnable != null) {
                runnable.run();
            }
        } else if (runnable2 != null) {
            runnable2.run();
        }
    }
}
