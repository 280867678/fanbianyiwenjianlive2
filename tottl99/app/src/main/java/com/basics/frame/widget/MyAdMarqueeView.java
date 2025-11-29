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
import p063c.p089d.p090a.C1421f;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MyAdMarqueeView extends HorizontalScrollView implements Runnable {

    /* renamed from: a */
    public static final C3313a f13576a = new C3313a(null);

    /* renamed from: b */
    private final Context f13577b;

    /* renamed from: c */
    private LinearLayout f13578c;

    /* renamed from: d */
    private int f13579d;

    /* renamed from: e */
    private int f13580e;

    /* renamed from: f */
    private int f13581f;

    /* renamed from: g */
    private int f13582g;

    /* renamed from: h */
    private int f13583h;

    /* renamed from: i */
    private int f13584i;

    /* renamed from: j */
    private boolean f13585j;

    /* renamed from: com.basics.frame.widget.MyAdMarqueeView$a */
    /* loaded from: classes.dex */
    public static final class C3313a {
        private C3313a() {
        }

        public /* synthetic */ C3313a(C7229g c7229g) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context) {
        this(context, null, 0, 6, null);
        C7234l.m30617e(context, "mContext");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C7234l.m30617e(context, "mContext");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAdMarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C7234l.m30617e(context, "mContext");
        this.f13577b = context;
        this.f13579d = 5;
        this.f13580e = 1;
        this.f13582g = 500;
        this.f13585j = true;
        mo12514b();
    }

    public /* synthetic */ MyAdMarqueeView(Context context, AttributeSet attributeSet, int i, int i2, C7229g c7229g) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* renamed from: a */
    public final void mo12513a(View view) {
        C7234l.m30617e(view, "view");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = this.f13585j ? (-this.f13582g) / 2 : this.f13582g;
        layoutParams.setMargins(i, 0, 0, 0);
        this.f13585j = false;
        view.setLayoutParams(layoutParams);
        LinearLayout linearLayout = this.f13578c;
        if (linearLayout != null) {
            linearLayout.addView(view);
        }
        view.measure(0, 0);
        this.f13583h += view.getMeasuredWidth() + i;
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: b */
    public final void mo12514b() {
        Object systemService = getContext().getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int width = ((WindowManager) systemService).getDefaultDisplay().getWidth();
        this.f13584i = width;
        this.f13582g = (int) (width * 0.75d);
        View inflate = LayoutInflater.from(getContext()).inflate(C1421f.f6646j, (ViewGroup) null);
        Objects.requireNonNull(inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) inflate;
        this.f13578c = linearLayout;
        addView(linearLayout);
    }

    /* renamed from: c */
    public final boolean mo12515c() {
        return this.f13585j;
    }

    /* renamed from: d */
    public final void mo12516d() {
        removeCallbacks(this);
        this.f13581f = this.f13580e == 1 ? this.f13583h : -this.f13584i;
        post(this);
    }

    public final Context getMContext() {
        return this.f13577b;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C7234l.m30617e(motionEvent, "ev");
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        int i2 = this.f13580e;
        if (i2 == 1) {
            LinearLayout linearLayout = this.f13578c;
            if (linearLayout != null) {
                linearLayout.scrollTo(this.f13581f, 0);
            }
            int i3 = this.f13581f - 1;
            this.f13581f = i3;
            if ((-i3) >= this.f13584i) {
                LinearLayout linearLayout2 = this.f13578c;
                if (linearLayout2 != null) {
                    linearLayout2.scrollTo(this.f13583h, 0);
                }
                i = this.f13583h;
                this.f13581f = i;
            }
        } else if (i2 == 2) {
            LinearLayout linearLayout3 = this.f13578c;
            if (linearLayout3 != null) {
                linearLayout3.scrollTo(this.f13581f, 0);
            }
            int i4 = this.f13581f + 1;
            this.f13581f = i4;
            if (i4 >= this.f13583h) {
                LinearLayout linearLayout4 = this.f13578c;
                if (linearLayout4 != null) {
                    linearLayout4.scrollTo(-this.f13584i, 0);
                }
                i = -this.f13584i;
                this.f13581f = i;
            }
        }
        postDelayed(this, 50 / this.f13579d);
    }

    public final void setFirst(boolean z) {
        this.f13585j = z;
    }

    public final void setScrollDirection(int i) {
        this.f13580e = i;
    }

    public final void setScrollSpeed(int i) {
        this.f13579d = i;
    }

    public final void setViewMargin(int i) {
        this.f13582g = i;
    }
}
