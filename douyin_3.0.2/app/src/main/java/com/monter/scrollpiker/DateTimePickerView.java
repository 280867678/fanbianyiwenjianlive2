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
    private static final int f26254E = 1;

    /* renamed from: F */
    private static final int f26255F = 2;

    /* renamed from: G */
    private static final int f26256G = 4;

    /* renamed from: H */
    private static final int f26257H = 8;

    /* renamed from: I */
    private static final int f26258I = 16;

    /* renamed from: L */
    private static final int f26259L = 0;

    /* renamed from: M */
    private static final int f26260M = 1;

    /* renamed from: N */
    private static final int f26261N = 2;

    /* renamed from: O */
    private static final int f26262O = 3;

    /* renamed from: P */
    private static final int f26263P = 4;

    /* renamed from: Q */
    private static final int f26264Q = 5;

    /* renamed from: R */
    private static final int f26265R = 6;

    /* renamed from: a */
    public static final int f26266a = 0;

    /* renamed from: b */
    public static final int f26267b = 1;

    /* renamed from: c */
    public static final int f26268c = 2;

    /* renamed from: d */
    public static final int f26269d = 3;

    /* renamed from: f */
    public static final int f26270f = 1;

    /* renamed from: g */
    public static final int f26271g = 5;

    /* renamed from: h */
    public static final int f26272h = 10;

    /* renamed from: i */
    public static final int f26273i = 15;

    /* renamed from: j */
    public static final int f26274j = 20;

    /* renamed from: k */
    public static final int f26275k = 30;

    /* renamed from: A */
    private PickerView f26276A;

    /* renamed from: B */
    private PickerView f26277B;

    /* renamed from: C */
    private PickerView f26278C;

    /* renamed from: D */
    private int f26279D;

    /* renamed from: J */
    private int f26280J;

    /* renamed from: K */
    private AbstractC4685b f26281K;

    /* renamed from: e */
    protected int f26282e;

    /* renamed from: t */
    private Calendar f26283t;

    /* renamed from: u */
    private Calendar f26284u;

    /* renamed from: v */
    private Calendar f26285v;

    /* renamed from: w */
    private PickerView f26286w;

    /* renamed from: x */
    private PickerView f26287x;

    /* renamed from: y */
    private PickerView f26288y;

    /* renamed from: z */
    private PickerView f26289z;

    /* renamed from: com.monter.scrollpiker.DateTimePickerView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4685b {
        /* renamed from: a */
        void m9998a(Calendar calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m10059a(int i) {
        if (i == 6) {
            return (this.f26280J & 16) != 0;
        }
        switch (i) {
            case 1:
                return (this.f26280J & 1) != 0;
            case 2:
                return (this.f26280J & 2) != 0;
            case 3:
                return (this.f26280J & 4) != 0;
            case 4:
                return (this.f26280J & 8) != 0;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10048b(int i) {
        if (i != 5) {
            switch (i) {
                case 0:
                    this.f26280J |= 1;
                    return;
                case 1:
                    this.f26280J |= 2;
                    return;
                case 2:
                    if (this.f26282e == 2) {
                        this.f26280J |= 4;
                        return;
                    }
                    return;
                case 3:
                    this.f26280J |= 8;
                    return;
                default:
                    return;
            }
        } else {
            int i2 = this.f26282e;
            if (i2 == 1) {
                this.f26280J |= 4;
            } else if (i2 == 0) {
                this.f26280J |= 16;
            }
        }
    }

    /* renamed from: a */
    private void m10060a() {
        this.f26280J = 0;
    }

    public void setOnSelectedDateChangedListener(AbstractC4685b bVar) {
        this.f26281K = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10049b() {
        AbstractC4685b bVar = this.f26281K;
        if (bVar != null) {
            bVar.m9998a(this.f26285v);
        }
        m10060a();
    }

    public DateTimePickerView(Context context) {
        this(context, null);
    }

    public DateTimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DateTimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26282e = 3;
        this.f26279D = 5;
        this.f26280J = 0;
        setStartDate(C4704f.m9940a());
        setSelectedDate(C4704f.m9935b());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4698R.styleable.DateTimePickerView);
        this.f26282e = obtainStyledAttributes.getInt(C4698R.styleable.DateTimePickerView_type, 3);
        this.f26279D = obtainStyledAttributes.getInt(C4698R.styleable.DateTimePickerView_minutesInterval, 5);
        obtainStyledAttributes.recycle();
        m10058a(context);
    }

    /* renamed from: a */
    private void m10058a(Context context) {
        removeAllViews();
        switch (this.f26282e) {
            case 0:
                this.f26286w = null;
                this.f26287x = null;
                this.f26288y = null;
                this.f26289z = new PickerView(context);
                this.f26276A = null;
                this.f26277B = null;
                this.f26278C = new PickerView(context);
                break;
            case 1:
                this.f26286w = null;
                this.f26287x = null;
                this.f26288y = null;
                this.f26289z = new PickerView(context);
                this.f26276A = new PickerView(context);
                this.f26277B = new PickerView(context);
                this.f26278C = null;
                break;
            case 2:
                this.f26286w = new PickerView(context);
                this.f26287x = new PickerView(context);
                this.f26288y = new PickerView(context);
                this.f26289z = null;
                this.f26276A = new PickerView(context);
                this.f26277B = new PickerView(context);
                this.f26278C = null;
                break;
            case 3:
                this.f26286w = new PickerView(context);
                this.f26287x = new PickerView(context);
                this.f26288y = new PickerView(context);
                this.f26289z = null;
                this.f26276A = null;
                this.f26277B = null;
                this.f26278C = null;
                break;
            default:
                this.f26286w = null;
                this.f26287x = null;
                this.f26288y = null;
                this.f26289z = null;
                this.f26276A = null;
                this.f26277B = null;
                this.f26278C = null;
                break;
        }
        m10044c();
    }

    /* renamed from: c */
    private void m10044c() {
        settlePickerView(this.f26286w);
        settlePickerView(this.f26287x);
        settlePickerView(this.f26288y);
        settlePickerView(this.f26289z);
        m9950a(this.f26276A, this.f26282e == 1);
        m9950a(this.f26277B, this.f26282e == 1);
        settlePickerView(this.f26278C);
        m10052a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.1
            @Override // java.lang.Runnable
            public void run() {
                DateTimePickerView.this.f26286w.setAdapter(new PickerView.AbstractC4694a<C4684a>() { // from class: com.monter.scrollpiker.DateTimePickerView.1.1
                    @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                    /* renamed from: a */
                    public int mo9944a() {
                        return (DateTimePickerView.this.f26284u == null || C4704f.m9937a(DateTimePickerView.this.f26283t, DateTimePickerView.this.f26284u) > 0) ? DateTimePickerView.this.f26286w.getMaxCount() : (DateTimePickerView.this.f26284u.get(1) - DateTimePickerView.this.f26283t.get(1)) + 1;
                    }

                    /* renamed from: a */
                    public C4684a mo9941b(int i) {
                        return new C4684a(0, DateTimePickerView.this.f26283t.get(1) + i);
                    }
                });
                DateTimePickerView.this.f26287x.setAdapter(new PickerView.AbstractC4694a<C4684a>() { // from class: com.monter.scrollpiker.DateTimePickerView.1.2
                    /* renamed from: d */
                    private int m10007d() {
                        if (!DateTimePickerView.this.m10032i()) {
                            return 0;
                        }
                        return DateTimePickerView.this.f26283t.get(2);
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                    /* renamed from: a */
                    public int mo9944a() {
                        if (DateTimePickerView.this.m10024m()) {
                            return (DateTimePickerView.this.f26284u.get(2) - m10007d()) + 1;
                        }
                        return 12 - m10007d();
                    }

                    /* renamed from: a */
                    public C4684a mo9941b(int i) {
                        return new C4684a(1, i + m10007d());
                    }
                });
                DateTimePickerView.this.f26288y.setAdapter(new PickerView.AbstractC4694a<C4684a>() { // from class: com.monter.scrollpiker.DateTimePickerView.1.3
                    /* renamed from: d */
                    private int m10005d() {
                        if (!DateTimePickerView.this.m10030j()) {
                            return 0;
                        }
                        return DateTimePickerView.this.f26283t.get(5) - 1;
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                    /* renamed from: a */
                    public int mo9944a() {
                        return DateTimePickerView.this.m10022n() ? DateTimePickerView.this.f26284u.get(5) - m10005d() : DateTimePickerView.this.f26285v.getActualMaximum(5) - m10005d();
                    }

                    /* renamed from: a */
                    public C4684a mo9941b(int i) {
                        return new C4684a(2, i + m10005d() + 1);
                    }
                });
            }
        }, this.f26286w, this.f26287x, this.f26288y);
        PickerView pickerView = this.f26289z;
        if (pickerView != null) {
            pickerView.setAdapter(new PickerView.AbstractC4694a<PickerView.AbstractC4697d>() { // from class: com.monter.scrollpiker.DateTimePickerView.3
                @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                /* renamed from: a */
                public int mo9944a() {
                    return DateTimePickerView.this.f26284u != null ? C4704f.m9933b(DateTimePickerView.this.f26283t, DateTimePickerView.this.f26284u) + 1 : DateTimePickerView.this.f26289z.getMaxCount();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                /* renamed from: b */
                public PickerView.AbstractC4697d mo9941b(int i) {
                    final Calendar calendar = (Calendar) DateTimePickerView.this.f26283t.clone();
                    calendar.add(6, i);
                    return new PickerView.AbstractC4697d() { // from class: com.monter.scrollpiker.DateTimePickerView.3.1
                        @Override // com.monter.scrollpiker.PickerView.AbstractC4697d
                        /* renamed from: a */
                        public String mo9952a() {
                            return C4704f.m9939a(calendar) ? "今天" : C4704f.m9934b(calendar);
                        }
                    };
                }
            });
        }
        PickerView pickerView2 = this.f26278C;
        if (pickerView2 != null) {
            pickerView2.setAdapter(new PickerView.AbstractC4694a<C4686c>() { // from class: com.monter.scrollpiker.DateTimePickerView.4

                /* renamed from: b */
                private int f26300b;

                {
                    this.f26300b = DateTimePickerView.this.m10038f();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                /* renamed from: b */
                public void mo9957b() {
                    this.f26300b = DateTimePickerView.this.m10038f();
                    super.mo9957b();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                /* renamed from: a */
                public int mo9944a() {
                    if (DateTimePickerView.this.m10020o()) {
                        return (C4704f.m9932b(DateTimePickerView.this.f26283t, DateTimePickerView.this.f26284u, DateTimePickerView.this.f26279D) - this.f26300b) + 1;
                    }
                    return ((60 / DateTimePickerView.this.f26279D) * 24) - this.f26300b;
                }

                /* renamed from: a */
                public C4686c mo9941b(int i) {
                    return new C4686c(DateTimePickerView.this, i + this.f26300b);
                }
            });
        }
        m10052a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.5
            @Override // java.lang.Runnable
            public void run() {
                DateTimePickerView.this.f26276A.setAdapter(new PickerView.AbstractC4694a<C4684a>() { // from class: com.monter.scrollpiker.DateTimePickerView.5.1
                    /* renamed from: d */
                    private int m10002d() {
                        if (!DateTimePickerView.this.m10028k()) {
                            return 0;
                        }
                        return DateTimePickerView.this.f26283t.get(11);
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                    /* renamed from: a */
                    public int mo9944a() {
                        if (DateTimePickerView.this.m10020o()) {
                            return (DateTimePickerView.this.f26284u.get(11) - m10002d()) + 1;
                        }
                        return 24 - m10002d();
                    }

                    /* renamed from: a */
                    public C4684a mo9941b(int i) {
                        return new C4684a(3, i + m10002d());
                    }
                });
                DateTimePickerView.this.f26277B.setAdapter(new PickerView.AbstractC4694a<C4684a>() { // from class: com.monter.scrollpiker.DateTimePickerView.5.2
                    /* renamed from: d */
                    private int m10000d() {
                        int i = 0;
                        if (!DateTimePickerView.this.m10026l()) {
                            return 0;
                        }
                        if (DateTimePickerView.this.f26283t.get(12) % DateTimePickerView.this.f26279D != 0) {
                            i = 1;
                        }
                        return (DateTimePickerView.this.f26283t.get(12) / DateTimePickerView.this.f26279D) + i;
                    }

                    @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                    /* renamed from: a */
                    public int mo9944a() {
                        return DateTimePickerView.this.m10018p() ? ((DateTimePickerView.this.f26284u.get(12) / DateTimePickerView.this.f26279D) - m10000d()) + 1 : (60 / DateTimePickerView.this.f26279D) - m10000d();
                    }

                    /* renamed from: a */
                    public C4684a mo9941b(int i) {
                        return new C4684a(4, (i + m10000d()) * DateTimePickerView.this.f26279D);
                    }
                });
            }
        }, this.f26276A, this.f26277B);
        m10040e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.monter.scrollpiker.DateTimePickerView$a */
    /* loaded from: classes2.dex */
    public static class C4684a implements PickerView.AbstractC4697d {

        /* renamed from: a */
        protected int f26313a;

        /* renamed from: b */
        private int f26314b;

        C4684a(int i, int i2) {
            this.f26314b = i;
            this.f26313a = i2;
        }

        @Override // com.monter.scrollpiker.PickerView.AbstractC4697d
        /* renamed from: a */
        public String mo9952a() {
            switch (this.f26314b) {
                case 0:
                    return String.format(Locale.getDefault(), "%d", Integer.valueOf(this.f26313a));
                case 1:
                    return String.format(Locale.getDefault(), "%02d", Integer.valueOf(this.f26313a + 1));
                case 2:
                    return String.format(Locale.getDefault(), "%02d", Integer.valueOf(this.f26313a));
                case 3:
                    return String.format(Locale.getDefault(), "%02d点", Integer.valueOf(this.f26313a));
                case 4:
                    return String.format(Locale.getDefault(), "%02d分", Integer.valueOf(this.f26313a));
                default:
                    return "";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.monter.scrollpiker.DateTimePickerView$c */
    /* loaded from: classes2.dex */
    public static class C4686c extends C4684a {

        /* renamed from: b */
        private WeakReference<DateTimePickerView> f26315b;

        C4686c(DateTimePickerView dateTimePickerView, int i) {
            super(6, i);
            this.f26315b = new WeakReference<>(dateTimePickerView);
        }

        @Override // com.monter.scrollpiker.DateTimePickerView.C4684a, com.monter.scrollpiker.PickerView.AbstractC4697d
        /* renamed from: a */
        public String mo9952a() {
            if (this.f26315b.get() == null) {
                return "";
            }
            Calendar calendar = (Calendar) this.f26315b.get().f26285v.clone();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.add(12, this.f26315b.get().f26279D * this.f26313a);
            return C4704f.m9931c(calendar);
        }
    }

    public void setType(int i) {
        this.f26282e = i;
        m10058a(getContext());
    }

    public void setMinutesInterval(int i) {
        if (i != 1 && i != 5 && i != 10 && i != 15 && i != 20 && i != 30) {
            throw new RuntimeException("minutesInterval can only be (1, 5, 10, 15, 20, 30), invalid: " + i);
        } else if (this.f26279D != i) {
            this.f26279D = i;
            PickerView pickerView = this.f26278C;
            if (pickerView != null) {
                pickerView.m9989a();
            }
            PickerView pickerView2 = this.f26277B;
            if (pickerView2 != null) {
                pickerView2.m9989a();
            }
        }
    }

    public void setStartDate(Calendar calendar) {
        C4705g.m9926a(calendar, "startDate == null");
        this.f26283t = calendar;
        m10051a(this.f26283t);
        Calendar calendar2 = this.f26285v;
        if (calendar2 == null || C4704f.m9937a(this.f26283t, calendar2) > 0) {
            this.f26285v = (Calendar) this.f26283t.clone();
        }
        m10040e();
    }

    public void setEndDate(Calendar calendar) {
        C4705g.m9926a(calendar, "endDate == null");
        this.f26284u = calendar;
        if (C4704f.m9937a(this.f26283t, this.f26284u) > 0) {
            this.f26284u = (Calendar) this.f26283t.clone();
        }
        m10045b(this.f26284u);
        if (C4704f.m9937a(this.f26284u, this.f26285v) < 0) {
            this.f26285v = (Calendar) this.f26284u.clone();
        }
        m10040e();
    }

    public Calendar getSelectedDate() {
        return this.f26285v;
    }

    public void setSelectedDate(Calendar calendar) {
        C4705g.m9926a(calendar, "selectedDate == null");
        this.f26285v = calendar;
        m10051a(this.f26285v);
        if (C4704f.m9937a(this.f26283t, this.f26285v) > 0) {
            this.f26283t = (Calendar) this.f26285v.clone();
        }
        m10040e();
    }

    /* renamed from: a */
    private void m10051a(Calendar calendar) {
        m10050a(calendar, false);
    }

    /* renamed from: b */
    private void m10045b(Calendar calendar) {
        m10050a(calendar, true);
    }

    /* renamed from: a */
    private void m10050a(Calendar calendar, boolean z) {
        int i = calendar.get(12);
        int i2 = this.f26279D;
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
        return this.f26286w;
    }

    public PickerView getMonthPickerView() {
        return this.f26287x;
    }

    public PickerView getDayPickerView() {
        return this.f26288y;
    }

    public PickerView getDatePickerView() {
        return this.f26289z;
    }

    public PickerView getHourPickerView() {
        return this.f26276A;
    }

    public PickerView getMinutePickerView() {
        return this.f26277B;
    }

    public PickerView getTimePickerView() {
        return this.f26278C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m10054a(PickerView pickerView, int i) {
        C4684a aVar = (C4684a) pickerView.getAdapter().mo9941b(0);
        C4684a aVar2 = (C4684a) pickerView.getAdapter().m9956c();
        if (i <= aVar.f26313a) {
            return 0;
        }
        if (i >= aVar2.f26313a) {
            return pickerView.getAdapter().mo9944a() - 1;
        }
        int i2 = i - aVar.f26313a;
        return aVar.f26314b == 4 ? i2 / this.f26279D : i2;
    }

    /* renamed from: d */
    private void m10042d() {
        m10052a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.6
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int i2;
                DateTimePickerView.this.f26286w.setOnSelectedItemChangedListener(null);
                DateTimePickerView.this.f26287x.setOnSelectedItemChangedListener(null);
                DateTimePickerView.this.f26288y.setOnSelectedItemChangedListener(null);
                int i3 = DateTimePickerView.this.f26285v.get(1) - DateTimePickerView.this.f26283t.get(1);
                if (i3 == 0) {
                    i = DateTimePickerView.this.f26285v.get(2) - DateTimePickerView.this.f26283t.get(2);
                    i2 = i == 0 ? DateTimePickerView.this.f26285v.get(5) - DateTimePickerView.this.f26283t.get(5) : DateTimePickerView.this.f26285v.get(5) - 1;
                } else {
                    i = DateTimePickerView.this.f26285v.get(2);
                    i2 = DateTimePickerView.this.f26285v.get(5) - 1;
                }
                DateTimePickerView.this.f26286w.setSelectedItemPosition(i3);
                DateTimePickerView.this.f26287x.setSelectedItemPosition(i);
                DateTimePickerView.this.f26288y.setSelectedItemPosition(i2);
                DateTimePickerView.this.f26286w.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.6.1
                    @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                    /* renamed from: a */
                    public void mo9953a(PickerView pickerView, int i4, int i5) {
                        DateTimePickerView.this.f26285v.set(1, ((C4684a) pickerView.getAdapter().mo9941b(i5)).f26313a);
                        DateTimePickerView.this.m10048b(0);
                        DateTimePickerView.this.f26287x.m9989a();
                    }
                });
                DateTimePickerView.this.f26287x.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.6.2
                    @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                    /* renamed from: a */
                    public void mo9953a(PickerView pickerView, int i4, int i5) {
                        int a = DateTimePickerView.this.m10059a(1) ? DateTimePickerView.this.m10054a(pickerView, DateTimePickerView.this.f26285v.get(2)) : i5;
                        if (i5 != a) {
                            DateTimePickerView.this.f26287x.setSelectedItemPosition(a);
                            return;
                        }
                        C4684a aVar = (C4684a) pickerView.getAdapter().mo9941b(i5);
                        Calendar calendar = (Calendar) DateTimePickerView.this.f26285v.clone();
                        calendar.set(5, 1);
                        calendar.set(2, aVar.f26313a);
                        int actualMaximum = calendar.getActualMaximum(5);
                        if (actualMaximum < ((C4684a) DateTimePickerView.this.f26288y.getAdapter().mo9941b(DateTimePickerView.this.f26288y.getSelectedItemPosition())).f26313a) {
                            DateTimePickerView.this.f26285v.set(5, actualMaximum);
                        }
                        DateTimePickerView.this.f26285v.set(2, aVar.f26313a);
                        DateTimePickerView.this.m10048b(1);
                        DateTimePickerView.this.f26288y.m9989a();
                    }
                });
                DateTimePickerView.this.f26288y.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.6.3
                    @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                    /* renamed from: a */
                    public void mo9953a(PickerView pickerView, int i4, int i5) {
                        int a = DateTimePickerView.this.m10059a(2) ? DateTimePickerView.this.m10054a(pickerView, DateTimePickerView.this.f26285v.get(5)) : i5;
                        if (i5 != a) {
                            DateTimePickerView.this.f26288y.setSelectedItemPosition(a);
                            return;
                        }
                        DateTimePickerView.this.f26285v.set(5, ((C4684a) pickerView.getAdapter().mo9941b(i5)).f26313a);
                        DateTimePickerView.this.m10048b(2);
                        DateTimePickerView.this.m10034h();
                    }
                });
            }
        }, this.f26286w, this.f26287x, this.f26288y);
        PickerView pickerView = this.f26289z;
        if (pickerView != null) {
            pickerView.setOnSelectedItemChangedListener(null);
            this.f26289z.setSelectedItemPosition(C4704f.m9933b(this.f26283t, this.f26285v));
            this.f26289z.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.7
                @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                /* renamed from: a */
                public void mo9953a(PickerView pickerView2, int i, int i2) {
                    DateTimePickerView.this.f26285v.add(6, i2 - i);
                    DateTimePickerView.this.m10048b(5);
                    DateTimePickerView.this.m10034h();
                }
            });
        }
        PickerView pickerView2 = this.f26278C;
        if (pickerView2 != null) {
            pickerView2.setOnSelectedItemChangedListener(null);
            this.f26278C.setSelectedItemPosition(C4704f.m9932b(this.f26283t, this.f26285v, this.f26279D));
            this.f26278C.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.8
                @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                /* renamed from: a */
                public void mo9953a(PickerView pickerView3, int i, int i2) {
                    int g = DateTimePickerView.this.m10036g();
                    int a = DateTimePickerView.this.m10059a(6) ? DateTimePickerView.this.m10054a(pickerView3, g) : i2;
                    if (i2 != a) {
                        DateTimePickerView.this.f26278C.setSelectedItemPosition(a);
                        return;
                    }
                    DateTimePickerView.this.f26285v.add(12, (((C4686c) pickerView3.getAdapter().mo9941b(i2)).f26313a - g) * DateTimePickerView.this.f26279D);
                    DateTimePickerView.this.m10049b();
                }
            });
        }
        m10052a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.9
            @Override // java.lang.Runnable
            public void run() {
                int i;
                int i2;
                DateTimePickerView.this.f26276A.setOnSelectedItemChangedListener(null);
                DateTimePickerView.this.f26277B.setOnSelectedItemChangedListener(null);
                if (DateTimePickerView.this.m10028k()) {
                    i2 = DateTimePickerView.this.f26285v.get(11) - DateTimePickerView.this.f26283t.get(11);
                    i = i2 == 0 ? (DateTimePickerView.this.f26285v.get(12) - DateTimePickerView.this.f26283t.get(12)) / DateTimePickerView.this.f26279D : DateTimePickerView.this.f26285v.get(12) / DateTimePickerView.this.f26279D;
                } else {
                    i2 = DateTimePickerView.this.f26285v.get(11);
                    i = DateTimePickerView.this.f26285v.get(12) / DateTimePickerView.this.f26279D;
                }
                DateTimePickerView.this.f26276A.setSelectedItemPosition(i2);
                DateTimePickerView.this.f26277B.setSelectedItemPosition(i);
                DateTimePickerView.this.f26276A.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.9.1
                    @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                    /* renamed from: a */
                    public void mo9953a(PickerView pickerView3, int i3, int i4) {
                        int a = DateTimePickerView.this.m10059a(3) ? DateTimePickerView.this.m10054a(pickerView3, DateTimePickerView.this.f26285v.get(11)) : i4;
                        if (i4 != a) {
                            DateTimePickerView.this.f26276A.setSelectedItemPosition(a);
                            return;
                        }
                        DateTimePickerView.this.f26285v.set(11, ((C4684a) pickerView3.getAdapter().mo9941b(i4)).f26313a);
                        DateTimePickerView.this.m10048b(3);
                        DateTimePickerView.this.f26277B.m9989a();
                    }
                });
                DateTimePickerView.this.f26277B.setOnSelectedItemChangedListener(new PickerView.AbstractC4696c() { // from class: com.monter.scrollpiker.DateTimePickerView.9.2
                    @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
                    /* renamed from: a */
                    public void mo9953a(PickerView pickerView3, int i3, int i4) {
                        int a = DateTimePickerView.this.m10059a(4) ? DateTimePickerView.this.m10054a(pickerView3, DateTimePickerView.this.f26285v.get(12)) : i4;
                        if (i4 != a) {
                            DateTimePickerView.this.f26277B.setSelectedItemPosition(a);
                            return;
                        }
                        DateTimePickerView.this.f26285v.set(12, ((C4684a) pickerView3.getAdapter().mo9941b(i4)).f26313a);
                        DateTimePickerView.this.m10049b();
                    }
                });
            }
        }, this.f26276A, this.f26277B);
    }

    /* renamed from: e */
    private void m10040e() {
        m10042d();
        PickerView pickerView = this.f26286w;
        if (pickerView != null) {
            pickerView.m9989a();
        }
        PickerView pickerView2 = this.f26289z;
        if (pickerView2 != null) {
            pickerView2.m9989a();
        }
        m10060a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int m10038f() {
        return C4704f.m9936a(this.f26283t, this.f26285v, this.f26279D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public int m10036g() {
        return C4704f.m9938a(this.f26285v, this.f26279D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m10034h() {
        PickerView pickerView = this.f26278C;
        if (pickerView != null) {
            pickerView.m9989a();
        } else {
            m10053a(new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.10
                @Override // java.lang.Runnable
                public void run() {
                    DateTimePickerView.this.f26276A.m9989a();
                }
            }, new Runnable() { // from class: com.monter.scrollpiker.DateTimePickerView.2
                @Override // java.lang.Runnable
                public void run() {
                    DateTimePickerView.this.m10049b();
                }
            }, this.f26276A, this.f26277B);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m10032i() {
        return this.f26285v.get(1) == this.f26283t.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public boolean m10030j() {
        return this.f26285v.get(1) == this.f26283t.get(1) && this.f26285v.get(2) == this.f26283t.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public boolean m10028k() {
        return this.f26285v.get(1) == this.f26283t.get(1) && this.f26285v.get(6) == this.f26283t.get(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public boolean m10026l() {
        return this.f26285v.get(1) == this.f26283t.get(1) && this.f26285v.get(6) == this.f26283t.get(6) && this.f26285v.get(11) == this.f26283t.get(11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public boolean m10024m() {
        return this.f26284u != null && this.f26285v.get(1) == this.f26284u.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public boolean m10022n() {
        return this.f26284u != null && this.f26285v.get(1) == this.f26284u.get(1) && this.f26285v.get(2) == this.f26284u.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m10020o() {
        return this.f26284u != null && this.f26285v.get(1) == this.f26284u.get(1) && this.f26285v.get(6) == this.f26284u.get(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m10018p() {
        return this.f26284u != null && this.f26285v.get(1) == this.f26284u.get(1) && this.f26285v.get(6) == this.f26284u.get(6) && this.f26285v.get(11) == this.f26284u.get(11);
    }

    /* renamed from: a */
    private void m10052a(Runnable runnable, Object... objArr) {
        m10053a(runnable, (Runnable) null, objArr);
    }

    /* renamed from: a */
    private void m10053a(Runnable runnable, Runnable runnable2, Object... objArr) {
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
