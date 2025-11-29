package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0845a;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.AbstractC1074b0;
import p006b.p028g.p038l.C1067a0;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC0206a extends ViewGroup {

    /* renamed from: a */
    protected final C0207a f1052a;

    /* renamed from: b */
    protected final Context f1053b;

    /* renamed from: c */
    protected ActionMenuView f1054c;

    /* renamed from: d */
    protected C0212c f1055d;

    /* renamed from: e */
    protected int f1056e;

    /* renamed from: f */
    protected C1067a0 f1057f;

    /* renamed from: g */
    private boolean f1058g;

    /* renamed from: h */
    private boolean f1059h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.appcompat.widget.a$a */
    /* loaded from: classes.dex */
    public class C0207a implements AbstractC1074b0 {

        /* renamed from: a */
        private boolean f1060a = false;

        /* renamed from: b */
        int f1061b;

        protected C0207a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: a */
        public void mo1623a(View view) {
            this.f1060a = true;
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: b */
        public void mo337b(View view) {
            if (this.f1060a) {
                return;
            }
            AbstractC0206a abstractC0206a = AbstractC0206a.this;
            abstractC0206a.f1057f = null;
            AbstractC0206a.super.setVisibility(this.f1061b);
        }

        @Override // p006b.p028g.p038l.AbstractC1074b0
        /* renamed from: c */
        public void mo338c(View view) {
            AbstractC0206a.super.setVisibility(0);
            this.f1060a = false;
        }

        /* renamed from: d */
        public C0207a mo1624d(C1067a0 c1067a0, int i) {
            AbstractC0206a.this.f1057f = c1067a0;
            this.f1061b = i;
            return this;
        }
    }

    AbstractC0206a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0206a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1052a = new C0207a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C0845a.f4225a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1053b = context;
        } else {
            this.f1053b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public static int m1066d(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public int mo1620c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public int mo1621e(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* renamed from: f */
    public C1067a0 mo895f(int i, long j) {
        C1067a0 mo5926a;
        C1067a0 c1067a0 = this.f1057f;
        if (c1067a0 != null) {
            c1067a0.mo5927b();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            mo5926a = C1132w.m6298d(this).mo5926a(1.0f);
        } else {
            mo5926a = C1132w.m6298d(this).mo5926a(0.0f);
        }
        mo5926a.mo5929d(j);
        mo5926a.mo5931f(this.f1052a.mo1624d(mo5926a, i));
        return mo5926a;
    }

    public int getAnimatedVisibility() {
        return this.f1057f != null ? this.f1052a.f1061b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1056e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C0854j.f4537a, C0845a.f4227c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C0854j.f4583j, 0));
        obtainStyledAttributes.recycle();
        C0212c c0212c = this.f1055d;
        if (c0212c != null) {
            c0212c.mo1650J(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1059h = false;
        }
        if (!this.f1059h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1059h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1059h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1058g = false;
        }
        if (!this.f1058g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1058g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1058g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            C1067a0 c1067a0 = this.f1057f;
            if (c1067a0 != null) {
                c1067a0.mo5927b();
            }
            super.setVisibility(i);
        }
    }
}
