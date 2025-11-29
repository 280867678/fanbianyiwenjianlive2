package com.basics.frame.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.Objects;
import p063c.p089d.p090a.C1448f;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MyAdMarqueeView extends HorizontalScrollView implements Runnable {

    /* renamed from: a */
    public static final C3399a f13744a = new C3399a(null);

    /* renamed from: b */
    private final Context f13745b;

    /* renamed from: c */
    private LinearLayout f13746c;

    /* renamed from: d */
    private int f13747d;

    /* renamed from: e */
    private int f13748e;

    /* renamed from: f */
    private int f13749f;

    /* renamed from: g */
    private int f13750g;

    /* renamed from: h */
    private int f13751h;

    /* renamed from: i */
    private int f13752i;

    /* renamed from: j */
    private boolean f13753j;

    /* renamed from: com.basics.frame.widget.MyAdMarqueeView$a */
    /* loaded from: classes.dex */
    public static final class C3399a {
        private C3399a() {
        }

        public /* synthetic */ C3399a(C7598g c7598g) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context) {
        this(context, null, 0, 6, null);
        C7603l.m1980e(context, "mContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C7603l.m1980e(context, "mContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C7603l.m1980e(context, "mContext");
        this.f13745b = context;
        this.f13747d = 5;
        this.f13748e = 1;
        this.f13750g = 500;
        this.f13753j = true;
        m15506b();
    }

    public /* synthetic */ MyAdMarqueeView(Context context, AttributeSet attributeSet, int i, int i2, C7598g c7598g) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* renamed from: a */
    public final void m15507a(View view) {
        C7603l.m1980e(view, "view");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = this.f13753j ? (-this.f13750g) / 2 : this.f13750g;
        layoutParams.setMargins(i, 0, 0, 0);
        this.f13753j = false;
        view.setLayoutParams(layoutParams);
        LinearLayout linearLayout = this.f13746c;
        if (linearLayout != null) {
            linearLayout.addView(view);
        }
        view.measure(0, 0);
        this.f13751h += view.getMeasuredWidth() + i;
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: b */
    public final void m15506b() {
        Object systemService = getContext().getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int width = ((WindowManager) systemService).getDefaultDisplay().getWidth();
        this.f13752i = width;
        this.f13750g = (int) (width * 0.75d);
        View inflate = LayoutInflater.from(getContext()).inflate(C1448f.f6644k, (ViewGroup) null);
        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) inflate;
        this.f13746c = linearLayout;
        addView(linearLayout);
    }

    /* renamed from: c */
    public final boolean m15505c() {
        return this.f13753j;
    }

    /* renamed from: d */
    public final void m15504d() {
        removeCallbacks(this);
        this.f13749f = this.f13748e == 1 ? this.f13751h : -this.f13752i;
        post(this);
    }

    public final Context getMContext() {
        return this.f13745b;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C7603l.m1980e(motionEvent, "ev");
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        int i2 = this.f13748e;
        if (i2 == 1) {
            LinearLayout linearLayout = this.f13746c;
            if (linearLayout != null) {
                linearLayout.scrollTo(this.f13749f, 0);
            }
            int i3 = this.f13749f - 1;
            this.f13749f = i3;
            if ((-i3) >= this.f13752i) {
                LinearLayout linearLayout2 = this.f13746c;
                if (linearLayout2 != null) {
                    linearLayout2.scrollTo(this.f13751h, 0);
                }
                i = this.f13751h;
                this.f13749f = i;
            }
        } else if (i2 == 2) {
            LinearLayout linearLayout3 = this.f13746c;
            if (linearLayout3 != null) {
                linearLayout3.scrollTo(this.f13749f, 0);
            }
            int i4 = this.f13749f + 1;
            this.f13749f = i4;
            if (i4 >= this.f13751h) {
                LinearLayout linearLayout4 = this.f13746c;
                if (linearLayout4 != null) {
                    linearLayout4.scrollTo(-this.f13752i, 0);
                }
                i = -this.f13752i;
                this.f13749f = i;
            }
        }
        postDelayed(this, 50 / this.f13747d);
    }

    public final void setFirst(boolean z) {
        this.f13753j = z;
    }

    public final void setScrollDirection(int i) {
        this.f13748e = i;
    }

    public final void setScrollSpeed(int i) {
        this.f13747d = i;
    }

    public final void setViewMargin(int i) {
        this.f13750g = i;
    }
}
