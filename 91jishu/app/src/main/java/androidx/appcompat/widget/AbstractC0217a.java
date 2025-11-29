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
import p006b.p007a.C0863a;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.AbstractC1092b0;
import p006b.p028g.p038l.C1085a0;
import p006b.p028g.p038l.C1150w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC0217a extends ViewGroup {

    /* renamed from: a */
    protected final C0218a f1052a;

    /* renamed from: b */
    protected final Context f1053b;

    /* renamed from: c */
    protected ActionMenuView f1054c;

    /* renamed from: d */
    protected C0223c f1055d;

    /* renamed from: e */
    protected int f1056e;

    /* renamed from: f */
    protected C1085a0 f1057f;

    /* renamed from: g */
    private boolean f1058g;

    /* renamed from: h */
    private boolean f1059h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.appcompat.widget.a$a */
    /* loaded from: classes.dex */
    public class C0218a implements AbstractC1092b0 {

        /* renamed from: a */
        private boolean f1060a = false;

        /* renamed from: b */
        int f1061b;

        protected C0218a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: a */
        public void mo21809a(View view) {
            this.f1060a = true;
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: b */
        public void mo21811b(View view) {
            if (this.f1060a) {
                return;
            }
            AbstractC0217a abstractC0217a = AbstractC0217a.this;
            abstractC0217a.f1057f = null;
            AbstractC0217a.super.setVisibility(this.f1061b);
        }

        @Override // p006b.p028g.p038l.AbstractC1092b0
        /* renamed from: c */
        public void mo21808c(View view) {
            AbstractC0217a.super.setVisibility(0);
            this.f1060a = false;
        }

        /* renamed from: d */
        public C0218a m25817d(C1085a0 c1085a0, int i) {
            AbstractC0217a.this.f1057f = c1085a0;
            this.f1061b = i;
            return this;
        }
    }

    AbstractC0217a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0217a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1052a = new C0218a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C0863a.f4231a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1053b = context;
        } else {
            this.f1053b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public static int m25820d(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public int m25821c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public int m25819e(View view, int i, int i2, int i3, boolean z) {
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
    public C1085a0 mo25818f(int i, long j) {
        C1085a0 m21835a;
        C1085a0 c1085a0 = this.f1057f;
        if (c1085a0 != null) {
            c1085a0.m21834b();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            m21835a = C1150w.m21550d(this).m21835a(1.0f);
        } else {
            m21835a = C1150w.m21550d(this).m21835a(0.0f);
        }
        m21835a.m21832d(j);
        m21835a.m21830f(this.f1052a.m25817d(m21835a, i));
        return m21835a;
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C0872j.f4543a, C0863a.f4233c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C0872j.f4589j, 0));
        obtainStyledAttributes.recycle();
        C0223c c0223c = this.f1055d;
        if (c0223c != null) {
            c0223c.m25783J(configuration);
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
            C1085a0 c1085a0 = this.f1057f;
            if (c1085a0 != null) {
                c1085a0.m21834b();
            }
            super.setVisibility(i);
        }
    }
}
