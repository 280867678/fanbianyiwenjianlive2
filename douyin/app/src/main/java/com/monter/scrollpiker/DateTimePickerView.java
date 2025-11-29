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
    public static final int K0 = 0;
    public static final int L0 = 1;
    public static final int M0 = 2;
    public static final int N0 = 3;
    public static final int O0 = 1;
    public static final int P0 = 5;
    public static final int Q0 = 10;
    public static final int R0 = 15;
    public static final int S0 = 20;
    public static final int T0 = 30;
    private static final int U0 = 1;
    private static final int V0 = 2;
    private static final int W0 = 4;
    private static final int X0 = 8;
    private static final int Y0 = 16;
    private static final int Z0 = 0;
    private static final int a1 = 1;
    private static final int b1 = 2;
    private static final int c1 = 3;
    private static final int d1 = 4;
    private static final int e1 = 5;
    private static final int f1 = 6;
    private PickerView A0;
    private PickerView B0;
    private PickerView C0;
    private PickerView D0;
    private PickerView E0;
    private PickerView F0;
    private PickerView G0;
    private int H0;
    private int I0;
    private l J0;
    protected int w0;
    private Calendar x0;
    private Calendar y0;
    private Calendar z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: com.monter.scrollpiker.DateTimePickerView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0283a extends PickerView.e<k> {
            C0283a() {
            }

            @Override // com.monter.scrollpiker.PickerView.e
            public int a() {
                return (DateTimePickerView.this.y0 == null || com.monter.scrollpiker.f.a(DateTimePickerView.this.x0, DateTimePickerView.this.y0) > 0) ? DateTimePickerView.this.A0.getMaxCount() : (DateTimePickerView.this.y0.get(1) - DateTimePickerView.this.x0.get(1)) + 1;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.monter.scrollpiker.PickerView.e
            public k a(int i) {
                return new k(0, DateTimePickerView.this.x0.get(1) + i);
            }
        }

        /* loaded from: classes2.dex */
        class b extends PickerView.e<k> {
            b() {
            }

            private int d() {
                if (!DateTimePickerView.this.l()) {
                    return 0;
                }
                return DateTimePickerView.this.x0.get(2);
            }

            @Override // com.monter.scrollpiker.PickerView.e
            public int a() {
                if (DateTimePickerView.this.h()) {
                    return (DateTimePickerView.this.y0.get(2) - d()) + 1;
                }
                return 12 - d();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.monter.scrollpiker.PickerView.e
            public k a(int i) {
                return new k(1, i + d());
            }
        }

        /* loaded from: classes2.dex */
        class c extends PickerView.e<k> {
            c() {
            }

            private int d() {
                if (!DateTimePickerView.this.m()) {
                    return 0;
                }
                return DateTimePickerView.this.x0.get(5) - 1;
            }

            @Override // com.monter.scrollpiker.PickerView.e
            public int a() {
                int actualMaximum;
                int d2;
                if (DateTimePickerView.this.i()) {
                    actualMaximum = DateTimePickerView.this.y0.get(5);
                    d2 = d();
                } else {
                    actualMaximum = DateTimePickerView.this.z0.getActualMaximum(5);
                    d2 = d();
                }
                return actualMaximum - d2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.monter.scrollpiker.PickerView.e
            public k a(int i) {
                return new k(2, i + d() + 1);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DateTimePickerView.this.A0.setAdapter(new C0283a());
            DateTimePickerView.this.B0.setAdapter(new b());
            DateTimePickerView.this.C0.setAdapter(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DateTimePickerView.this.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends PickerView.e<m> {

        /* renamed from: b  reason: collision with root package name */
        private int f8183b;

        d() {
            this.f8183b = DateTimePickerView.this.b();
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public void c() {
            this.f8183b = DateTimePickerView.this.b();
            super.c();
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public int a() {
            if (DateTimePickerView.this.f()) {
                return (com.monter.scrollpiker.f.a(DateTimePickerView.this.x0, DateTimePickerView.this.y0, DateTimePickerView.this.H0) - this.f8183b) + 1;
            }
            return ((60 / DateTimePickerView.this.H0) * 24) - this.f8183b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.monter.scrollpiker.PickerView.e
        public m a(int i) {
            return new m(DateTimePickerView.this, i + this.f8183b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* loaded from: classes2.dex */
        class a extends PickerView.e<k> {
            a() {
            }

            private int d() {
                if (!DateTimePickerView.this.j()) {
                    return 0;
                }
                return DateTimePickerView.this.x0.get(11);
            }

            @Override // com.monter.scrollpiker.PickerView.e
            public int a() {
                if (DateTimePickerView.this.f()) {
                    return (DateTimePickerView.this.y0.get(11) - d()) + 1;
                }
                return 24 - d();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.monter.scrollpiker.PickerView.e
            public k a(int i) {
                return new k(3, i + d());
            }
        }

        /* loaded from: classes2.dex */
        class b extends PickerView.e<k> {
            b() {
            }

            private int d() {
                int i = 0;
                if (!DateTimePickerView.this.k()) {
                    return 0;
                }
                if (DateTimePickerView.this.x0.get(12) % DateTimePickerView.this.H0 != 0) {
                    i = 1;
                }
                return (DateTimePickerView.this.x0.get(12) / DateTimePickerView.this.H0) + i;
            }

            @Override // com.monter.scrollpiker.PickerView.e
            public int a() {
                return DateTimePickerView.this.g() ? ((DateTimePickerView.this.y0.get(12) / DateTimePickerView.this.H0) - d()) + 1 : (60 / DateTimePickerView.this.H0) - d();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.monter.scrollpiker.PickerView.e
            public k a(int i) {
                return new k(4, (i + d()) * DateTimePickerView.this.H0);
            }
        }

        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DateTimePickerView.this.E0.setAdapter(new a());
            DateTimePickerView.this.F0.setAdapter(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f implements Runnable {

        /* loaded from: classes2.dex */
        class a implements PickerView.g {
            a() {
            }

            @Override // com.monter.scrollpiker.PickerView.g
            public void a(PickerView pickerView, int i, int i2) {
                DateTimePickerView.this.z0.set(1, ((k) pickerView.getAdapter().a(i2)).f8195b);
                DateTimePickerView.this.a(0);
                DateTimePickerView.this.B0.a();
            }
        }

        /* loaded from: classes2.dex */
        class b implements PickerView.g {
            b() {
            }

            @Override // com.monter.scrollpiker.PickerView.g
            public void a(PickerView pickerView, int i, int i2) {
                int i3;
                if (DateTimePickerView.this.b(1)) {
                    DateTimePickerView dateTimePickerView = DateTimePickerView.this;
                    i3 = dateTimePickerView.a(pickerView, dateTimePickerView.z0.get(2));
                } else {
                    i3 = i2;
                }
                if (i2 != i3) {
                    DateTimePickerView.this.B0.setSelectedItemPosition(i3);
                    return;
                }
                k kVar = (k) pickerView.getAdapter().a(i2);
                Calendar calendar = (Calendar) DateTimePickerView.this.z0.clone();
                calendar.set(5, 1);
                calendar.set(2, kVar.f8195b);
                int actualMaximum = calendar.getActualMaximum(5);
                if (actualMaximum < ((k) DateTimePickerView.this.C0.getAdapter().a(DateTimePickerView.this.C0.getSelectedItemPosition())).f8195b) {
                    DateTimePickerView.this.z0.set(5, actualMaximum);
                }
                DateTimePickerView.this.z0.set(2, kVar.f8195b);
                DateTimePickerView.this.a(1);
                DateTimePickerView.this.C0.a();
            }
        }

        /* loaded from: classes2.dex */
        class c implements PickerView.g {
            c() {
            }

            @Override // com.monter.scrollpiker.PickerView.g
            public void a(PickerView pickerView, int i, int i2) {
                int i3;
                if (DateTimePickerView.this.b(2)) {
                    DateTimePickerView dateTimePickerView = DateTimePickerView.this;
                    i3 = dateTimePickerView.a(pickerView, dateTimePickerView.z0.get(5));
                } else {
                    i3 = i2;
                }
                if (i2 != i3) {
                    DateTimePickerView.this.C0.setSelectedItemPosition(i3);
                    return;
                }
                DateTimePickerView.this.z0.set(5, ((k) pickerView.getAdapter().a(i2)).f8195b);
                DateTimePickerView.this.a(2);
                DateTimePickerView.this.c();
            }
        }

        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            DateTimePickerView.this.A0.setOnSelectedItemChangedListener(null);
            DateTimePickerView.this.B0.setOnSelectedItemChangedListener(null);
            DateTimePickerView.this.C0.setOnSelectedItemChangedListener(null);
            int i4 = DateTimePickerView.this.z0.get(1) - DateTimePickerView.this.x0.get(1);
            if (i4 == 0) {
                i = DateTimePickerView.this.z0.get(2) - DateTimePickerView.this.x0.get(2);
                if (i == 0) {
                    i2 = DateTimePickerView.this.z0.get(5) - DateTimePickerView.this.x0.get(5);
                    DateTimePickerView.this.A0.setSelectedItemPosition(i4);
                    DateTimePickerView.this.B0.setSelectedItemPosition(i);
                    DateTimePickerView.this.C0.setSelectedItemPosition(i2);
                    DateTimePickerView.this.A0.setOnSelectedItemChangedListener(new a());
                    DateTimePickerView.this.B0.setOnSelectedItemChangedListener(new b());
                    DateTimePickerView.this.C0.setOnSelectedItemChangedListener(new c());
                }
                i3 = DateTimePickerView.this.z0.get(5);
            } else {
                i = DateTimePickerView.this.z0.get(2);
                i3 = DateTimePickerView.this.z0.get(5);
            }
            i2 = i3 - 1;
            DateTimePickerView.this.A0.setSelectedItemPosition(i4);
            DateTimePickerView.this.B0.setSelectedItemPosition(i);
            DateTimePickerView.this.C0.setSelectedItemPosition(i2);
            DateTimePickerView.this.A0.setOnSelectedItemChangedListener(new a());
            DateTimePickerView.this.B0.setOnSelectedItemChangedListener(new b());
            DateTimePickerView.this.C0.setOnSelectedItemChangedListener(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g implements PickerView.g {
        g() {
        }

        @Override // com.monter.scrollpiker.PickerView.g
        public void a(PickerView pickerView, int i, int i2) {
            DateTimePickerView.this.z0.add(6, i2 - i);
            DateTimePickerView.this.a(5);
            DateTimePickerView.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements PickerView.g {
        h() {
        }

        @Override // com.monter.scrollpiker.PickerView.g
        public void a(PickerView pickerView, int i, int i2) {
            int a2 = DateTimePickerView.this.a();
            int a3 = DateTimePickerView.this.b(6) ? DateTimePickerView.this.a(pickerView, a2) : i2;
            if (i2 != a3) {
                DateTimePickerView.this.G0.setSelectedItemPosition(a3);
                return;
            }
            DateTimePickerView.this.z0.add(12, (((m) pickerView.getAdapter().a(i2)).f8195b - a2) * DateTimePickerView.this.H0);
            DateTimePickerView.this.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class i implements Runnable {

        /* loaded from: classes2.dex */
        class a implements PickerView.g {
            a() {
            }

            @Override // com.monter.scrollpiker.PickerView.g
            public void a(PickerView pickerView, int i, int i2) {
                int i3;
                if (DateTimePickerView.this.b(3)) {
                    DateTimePickerView dateTimePickerView = DateTimePickerView.this;
                    i3 = dateTimePickerView.a(pickerView, dateTimePickerView.z0.get(11));
                } else {
                    i3 = i2;
                }
                if (i2 != i3) {
                    DateTimePickerView.this.E0.setSelectedItemPosition(i3);
                    return;
                }
                DateTimePickerView.this.z0.set(11, ((k) pickerView.getAdapter().a(i2)).f8195b);
                DateTimePickerView.this.a(3);
                DateTimePickerView.this.F0.a();
            }
        }

        /* loaded from: classes2.dex */
        class b implements PickerView.g {
            b() {
            }

            @Override // com.monter.scrollpiker.PickerView.g
            public void a(PickerView pickerView, int i, int i2) {
                int i3;
                if (DateTimePickerView.this.b(4)) {
                    DateTimePickerView dateTimePickerView = DateTimePickerView.this;
                    i3 = dateTimePickerView.a(pickerView, dateTimePickerView.z0.get(12));
                } else {
                    i3 = i2;
                }
                if (i2 != i3) {
                    DateTimePickerView.this.F0.setSelectedItemPosition(i3);
                    return;
                }
                DateTimePickerView.this.z0.set(12, ((k) pickerView.getAdapter().a(i2)).f8195b);
                DateTimePickerView.this.n();
            }
        }

        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            DateTimePickerView.this.E0.setOnSelectedItemChangedListener(null);
            DateTimePickerView.this.F0.setOnSelectedItemChangedListener(null);
            if (DateTimePickerView.this.j()) {
                i2 = DateTimePickerView.this.z0.get(11) - DateTimePickerView.this.x0.get(11);
                i = i2 == 0 ? (DateTimePickerView.this.z0.get(12) - DateTimePickerView.this.x0.get(12)) / DateTimePickerView.this.H0 : DateTimePickerView.this.z0.get(12) / DateTimePickerView.this.H0;
            } else {
                i2 = DateTimePickerView.this.z0.get(11);
                i = DateTimePickerView.this.z0.get(12) / DateTimePickerView.this.H0;
            }
            DateTimePickerView.this.E0.setSelectedItemPosition(i2);
            DateTimePickerView.this.F0.setSelectedItemPosition(i);
            DateTimePickerView.this.E0.setOnSelectedItemChangedListener(new a());
            DateTimePickerView.this.F0.setOnSelectedItemChangedListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DateTimePickerView.this.E0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class k implements PickerView.h {

        /* renamed from: a  reason: collision with root package name */
        private int f8194a;

        /* renamed from: b  reason: collision with root package name */
        protected int f8195b;

        k(int i, int i2) {
            this.f8194a = i;
            this.f8195b = i2;
        }

        @Override // com.monter.scrollpiker.PickerView.h
        public String a() {
            int i = this.f8194a;
            return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : String.format(Locale.getDefault(), "%02d分", Integer.valueOf(this.f8195b)) : String.format(Locale.getDefault(), "%02d点", Integer.valueOf(this.f8195b)) : String.format(Locale.getDefault(), "%02d", Integer.valueOf(this.f8195b)) : String.format(Locale.getDefault(), "%02d", Integer.valueOf(this.f8195b + 1)) : String.format(Locale.getDefault(), "%d", Integer.valueOf(this.f8195b));
        }
    }

    /* loaded from: classes2.dex */
    public interface l {
        void a(Calendar calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class m extends k {

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<DateTimePickerView> f8196c;

        m(DateTimePickerView dateTimePickerView, int i) {
            super(6, i);
            this.f8196c = new WeakReference<>(dateTimePickerView);
        }

        @Override // com.monter.scrollpiker.DateTimePickerView.k, com.monter.scrollpiker.PickerView.h
        public String a() {
            if (this.f8196c.get() == null) {
                return "";
            }
            Calendar calendar = (Calendar) this.f8196c.get().z0.clone();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.add(12, this.f8196c.get().H0 * this.f8195b);
            return com.monter.scrollpiker.f.c(calendar);
        }
    }

    public DateTimePickerView(Context context) {
        this(context, null);
    }

    public PickerView getDatePickerView() {
        return this.D0;
    }

    public PickerView getDayPickerView() {
        return this.C0;
    }

    public PickerView getHourPickerView() {
        return this.E0;
    }

    public PickerView getMinutePickerView() {
        return this.F0;
    }

    public PickerView getMonthPickerView() {
        return this.B0;
    }

    public Calendar getSelectedDate() {
        return this.z0;
    }

    public PickerView getTimePickerView() {
        return this.G0;
    }

    public PickerView getYearPickerView() {
        return this.A0;
    }

    public void setEndDate(Calendar calendar) {
        com.monter.scrollpiker.g.a(calendar, "endDate == null");
        this.y0 = calendar;
        if (com.monter.scrollpiker.f.a(this.x0, this.y0) > 0) {
            this.y0 = (Calendar) this.x0.clone();
        }
        b(this.y0);
        if (com.monter.scrollpiker.f.a(this.y0, this.z0) < 0) {
            this.z0 = (Calendar) this.y0.clone();
        }
        o();
    }

    public void setMinutesInterval(int i2) {
        if (i2 != 1 && i2 != 5 && i2 != 10 && i2 != 15 && i2 != 20 && i2 != 30) {
            throw new RuntimeException("minutesInterval can only be (1, 5, 10, 15, 20, 30), invalid: " + i2);
        } else if (this.H0 != i2) {
            this.H0 = i2;
            PickerView pickerView = this.G0;
            if (pickerView != null) {
                pickerView.a();
            }
            PickerView pickerView2 = this.F0;
            if (pickerView2 != null) {
                pickerView2.a();
            }
        }
    }

    public void setOnSelectedDateChangedListener(l lVar) {
        this.J0 = lVar;
    }

    public void setSelectedDate(Calendar calendar) {
        com.monter.scrollpiker.g.a(calendar, "selectedDate == null");
        this.z0 = calendar;
        a(this.z0);
        if (com.monter.scrollpiker.f.a(this.x0, this.z0) > 0) {
            this.x0 = (Calendar) this.z0.clone();
        }
        o();
    }

    public void setStartDate(Calendar calendar) {
        com.monter.scrollpiker.g.a(calendar, "startDate == null");
        this.x0 = calendar;
        a(this.x0);
        Calendar calendar2 = this.z0;
        if (calendar2 == null || com.monter.scrollpiker.f.a(this.x0, calendar2) > 0) {
            this.z0 = (Calendar) this.x0.clone();
        }
        o();
    }

    public void setType(int i2) {
        this.w0 = i2;
        a(getContext());
    }

    public DateTimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        PickerView pickerView = this.G0;
        if (pickerView != null) {
            pickerView.a();
        } else {
            a(new j(), new b(), this.E0, this.F0);
        }
    }

    private void d() {
        this.I0 = 0;
    }

    private void e() {
        settlePickerView(this.A0);
        settlePickerView(this.B0);
        settlePickerView(this.C0);
        settlePickerView(this.D0);
        b(this.E0, this.w0 == 1);
        b(this.F0, this.w0 == 1);
        settlePickerView(this.G0);
        a(new a(), this.A0, this.B0, this.C0);
        PickerView pickerView = this.D0;
        if (pickerView != null) {
            pickerView.setAdapter(new c());
        }
        PickerView pickerView2 = this.G0;
        if (pickerView2 != null) {
            pickerView2.setAdapter(new d());
        }
        a(new e(), this.E0, this.F0);
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return this.y0 != null && this.z0.get(1) == this.y0.get(1) && this.z0.get(6) == this.y0.get(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.y0 != null && this.z0.get(1) == this.y0.get(1) && this.z0.get(6) == this.y0.get(6) && this.z0.get(11) == this.y0.get(11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        return this.y0 != null && this.z0.get(1) == this.y0.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        return this.y0 != null && this.z0.get(1) == this.y0.get(1) && this.z0.get(2) == this.y0.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        return this.z0.get(1) == this.x0.get(1) && this.z0.get(6) == this.x0.get(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        return this.z0.get(1) == this.x0.get(1) && this.z0.get(6) == this.x0.get(6) && this.z0.get(11) == this.x0.get(11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        return this.z0.get(1) == this.x0.get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m() {
        return this.z0.get(1) == this.x0.get(1) && this.z0.get(2) == this.x0.get(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        l lVar = this.J0;
        if (lVar != null) {
            lVar.a(this.z0);
        }
        d();
    }

    private void o() {
        p();
        PickerView pickerView = this.A0;
        if (pickerView != null) {
            pickerView.a();
        }
        PickerView pickerView2 = this.D0;
        if (pickerView2 != null) {
            pickerView2.a();
        }
        d();
    }

    private void p() {
        a(new f(), this.A0, this.B0, this.C0);
        PickerView pickerView = this.D0;
        if (pickerView != null) {
            pickerView.setOnSelectedItemChangedListener(null);
            this.D0.setSelectedItemPosition(com.monter.scrollpiker.f.b(this.x0, this.z0));
            this.D0.setOnSelectedItemChangedListener(new g());
        }
        PickerView pickerView2 = this.G0;
        if (pickerView2 != null) {
            pickerView2.setOnSelectedItemChangedListener(null);
            this.G0.setSelectedItemPosition(com.monter.scrollpiker.f.a(this.x0, this.z0, this.H0));
            this.G0.setOnSelectedItemChangedListener(new h());
        }
        a(new i(), this.E0, this.F0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends PickerView.e<PickerView.h> {

        /* loaded from: classes2.dex */
        class a implements PickerView.h {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Calendar f8181a;

            a(Calendar calendar) {
                this.f8181a = calendar;
            }

            @Override // com.monter.scrollpiker.PickerView.h
            public String a() {
                return com.monter.scrollpiker.f.b(this.f8181a) ? "今天" : com.monter.scrollpiker.f.a(this.f8181a);
            }
        }

        c() {
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public int a() {
            return DateTimePickerView.this.y0 != null ? com.monter.scrollpiker.f.b(DateTimePickerView.this.x0, DateTimePickerView.this.y0) + 1 : DateTimePickerView.this.D0.getMaxCount();
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public PickerView.h a(int i) {
            Calendar calendar = (Calendar) DateTimePickerView.this.x0.clone();
            calendar.add(6, i);
            return new a(calendar);
        }
    }

    public DateTimePickerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.w0 = 3;
        this.H0 = 5;
        this.I0 = 0;
        setStartDate(com.monter.scrollpiker.f.a());
        setSelectedDate(com.monter.scrollpiker.f.b());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DateTimePickerView);
        this.w0 = obtainStyledAttributes.getInt(R.styleable.DateTimePickerView_type, 3);
        this.H0 = obtainStyledAttributes.getInt(R.styleable.DateTimePickerView_minutesInterval, 5);
        obtainStyledAttributes.recycle();
        a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 == 6 && (this.I0 & 16) != 0 : (this.I0 & 8) != 0 : (this.I0 & 4) != 0 : (this.I0 & 2) != 0 : (this.I0 & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        if (i2 == 0) {
            this.I0 |= 1;
        } else if (i2 == 1) {
            this.I0 |= 2;
        } else if (i2 != 2) {
            if (i2 == 3) {
                this.I0 |= 8;
            } else if (i2 == 5) {
                int i3 = this.w0;
                if (i3 == 1) {
                    this.I0 |= 4;
                } else if (i3 == 0) {
                    this.I0 |= 16;
                }
            }
        } else if (this.w0 == 2) {
            this.I0 |= 4;
        }
    }

    private void b(Calendar calendar) {
        a(calendar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        return com.monter.scrollpiker.f.b(this.x0, this.z0, this.H0);
    }

    private void a(Context context) {
        removeAllViews();
        int i2 = this.w0;
        if (i2 == 0) {
            this.A0 = null;
            this.B0 = null;
            this.C0 = null;
            this.D0 = new PickerView(context);
            this.E0 = null;
            this.F0 = null;
            this.G0 = new PickerView(context);
        } else if (i2 == 1) {
            this.A0 = null;
            this.B0 = null;
            this.C0 = null;
            this.D0 = new PickerView(context);
            this.E0 = new PickerView(context);
            this.F0 = new PickerView(context);
            this.G0 = null;
        } else if (i2 == 2) {
            this.A0 = new PickerView(context);
            this.B0 = new PickerView(context);
            this.C0 = new PickerView(context);
            this.D0 = null;
            this.E0 = new PickerView(context);
            this.F0 = new PickerView(context);
            this.G0 = null;
        } else if (i2 != 3) {
            this.A0 = null;
            this.B0 = null;
            this.C0 = null;
            this.D0 = null;
            this.E0 = null;
            this.F0 = null;
            this.G0 = null;
        } else {
            this.A0 = new PickerView(context);
            this.B0 = new PickerView(context);
            this.C0 = new PickerView(context);
            this.D0 = null;
            this.E0 = null;
            this.F0 = null;
            this.G0 = null;
        }
        e();
    }

    private void a(Calendar calendar) {
        a(calendar, false);
    }

    private void a(Calendar calendar, boolean z) {
        int i2 = calendar.get(12);
        int i3 = this.H0;
        int i4 = i2 % i3;
        if (i4 != 0) {
            int i5 = i2 - i4;
            if (z) {
                i3 = 0;
            }
            calendar.set(12, i5 + i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(PickerView pickerView, int i2) {
        k kVar = (k) pickerView.getAdapter().a(0);
        k kVar2 = (k) pickerView.getAdapter().b();
        int i3 = kVar.f8195b;
        if (i2 <= i3) {
            return 0;
        }
        if (i2 >= kVar2.f8195b) {
            return pickerView.getAdapter().a() - 1;
        }
        int i4 = i2 - i3;
        return kVar.f8194a == 4 ? i4 / this.H0 : i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        return com.monter.scrollpiker.f.a(this.z0, this.H0);
    }

    private void a(Runnable runnable, Object... objArr) {
        a(runnable, (Runnable) null, objArr);
    }

    private void a(Runnable runnable, Runnable runnable2, Object... objArr) {
        int length = objArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            } else if (objArr[i2] == null) {
                z = true;
                break;
            } else {
                i2++;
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
