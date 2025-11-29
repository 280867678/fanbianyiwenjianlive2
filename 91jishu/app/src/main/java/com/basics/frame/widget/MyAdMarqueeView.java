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
import p063c.p089d.p090a.C1439f;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class MyAdMarqueeView extends HorizontalScrollView implements Runnable {

    /* renamed from: a */
    public static final C3331a f13582a = new C3331a(null);

    /* renamed from: b */
    private final Context f13583b;

    /* renamed from: c */
    private LinearLayout f13584c;

    /* renamed from: d */
    private int f13585d;

    /* renamed from: e */
    private int f13586e;

    /* renamed from: f */
    private int f13587f;

    /* renamed from: g */
    private int f13588g;

    /* renamed from: h */
    private int f13589h;

    /* renamed from: i */
    private int f13590i;

    /* renamed from: j */
    private boolean f13591j;

    /* renamed from: com.basics.frame.widget.MyAdMarqueeView$a */
    /* loaded from: classes.dex */
    public static final class C3331a {
        private C3331a() {
        }

        public /* synthetic */ C3331a(C7256g c7256g) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context) {
        this(context, null, 0, 6, null);
        C7261l.m1863e(context, "mContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C7261l.m1863e(context, "mContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C7261l.m1863e(context, "mContext");
        this.f13583b = context;
        this.f13585d = 5;
        this.f13586e = 1;
        this.f13588g = 500;
        this.f13591j = true;
        m14583b();
    }

    public /* synthetic */ MyAdMarqueeView(Context context, AttributeSet attributeSet, int i, int i2, C7256g c7256g) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* renamed from: a */
    public final void m14584a(View view) {
        C7261l.m1863e(view, "view");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = this.f13591j ? (-this.f13588g) / 2 : this.f13588g;
        layoutParams.setMargins(i, 0, 0, 0);
        this.f13591j = false;
        view.setLayoutParams(layoutParams);
        LinearLayout linearLayout = this.f13584c;
        if (linearLayout != null) {
            linearLayout.addView(view);
        }
        view.measure(0, 0);
        this.f13589h += view.getMeasuredWidth() + i;
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: b */
    public final void m14583b() {
        Object systemService = getContext().getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int width = ((WindowManager) systemService).getDefaultDisplay().getWidth();
        this.f13590i = width;
        this.f13588g = (int) (width * 0.75d);
        View inflate = LayoutInflater.from(getContext()).inflate(C1439f.f6652j, (ViewGroup) null);
        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) inflate;
        this.f13584c = linearLayout;
        addView(linearLayout);
    }

    /* renamed from: c */
    public final boolean m14582c() {
        return this.f13591j;
    }

    /* renamed from: d */
    public final void m14581d() {
        removeCallbacks(this);
        this.f13587f = this.f13586e == 1 ? this.f13589h : -this.f13590i;
        post(this);
    }

    public final Context getMContext() {
        return this.f13583b;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C7261l.m1863e(motionEvent, "ev");
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        int i2 = this.f13586e;
        if (i2 == 1) {
            LinearLayout linearLayout = this.f13584c;
            if (linearLayout != null) {
                linearLayout.scrollTo(this.f13587f, 0);
            }
            int i3 = this.f13587f - 1;
            this.f13587f = i3;
            if ((-i3) >= this.f13590i) {
                LinearLayout linearLayout2 = this.f13584c;
                if (linearLayout2 != null) {
                    linearLayout2.scrollTo(this.f13589h, 0);
                }
                i = this.f13589h;
                this.f13587f = i;
            }
        } else if (i2 == 2) {
            LinearLayout linearLayout3 = this.f13584c;
            if (linearLayout3 != null) {
                linearLayout3.scrollTo(this.f13587f, 0);
            }
            int i4 = this.f13587f + 1;
            this.f13587f = i4;
            if (i4 >= this.f13589h) {
                LinearLayout linearLayout4 = this.f13584c;
                if (linearLayout4 != null) {
                    linearLayout4.scrollTo(-this.f13590i, 0);
                }
                i = -this.f13590i;
                this.f13587f = i;
            }
        }
        postDelayed(this, 50 / this.f13585d);
    }

    public final void setFirst(boolean z) {
        this.f13591j = z;
    }

    public final void setScrollDirection(int i) {
        this.f13586e = i;
    }

    public final void setScrollSpeed(int i) {
        this.f13585d = i;
    }

    public final void setViewMargin(int i) {
        this.f13588g = i;
    }
}
