package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPropertyAnimatorCompat;
import android.support.p025v4.view.ViewPropertyAnimatorListener;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.a */
/* loaded from: classes.dex */
public abstract class AbsActionBarView extends ViewGroup {

    /* renamed from: a */
    protected final C0718a f3766a;

    /* renamed from: b */
    protected final Context f3767b;

    /* renamed from: c */
    protected ActionMenuView f3768c;

    /* renamed from: d */
    protected ActionMenuPresenter f3769d;

    /* renamed from: e */
    protected int f3770e;

    /* renamed from: f */
    protected ViewPropertyAnimatorCompat f3771f;

    /* renamed from: g */
    private boolean f3772g;

    /* renamed from: h */
    private boolean f3773h;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m22425a(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    AbsActionBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbsActionBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3766a = new C0718a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C0512a.C0513a.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f3767b = context;
        } else {
            this.f3767b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C0512a.C0522j.ActionBar, C0512a.C0513a.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C0512a.C0522j.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter cVar = this.f3769d;
        if (cVar != null) {
            cVar.m21887a(configuration);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3772g = false;
        }
        if (!this.f3772g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f3772g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f3772g = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3773h = false;
        }
        if (!this.f3773h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f3773h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f3773h = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f3770e = i;
        requestLayout();
    }

    public int getContentHeight() {
        return this.f3770e;
    }

    public int getAnimatedVisibility() {
        if (this.f3771f != null) {
            return this.f3766a.f3774a;
        }
        return getVisibility();
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo22424a(int i, long j) {
        ViewPropertyAnimatorCompat zVar = this.f3771f;
        if (zVar != null) {
            zVar.m23619b();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat a = ViewCompat.m23663k(this).m23625a(1.0f);
            a.m23624a(j);
            a.m23623a(this.f3766a.m22419a(a, i));
            return a;
        }
        ViewPropertyAnimatorCompat a2 = ViewCompat.m23663k(this).m23625a(0.0f);
        a2.m23624a(j);
        a2.m23623a(this.f3766a.m22419a(a2, i));
        return a2;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat zVar = this.f3771f;
            if (zVar != null) {
                zVar.m23619b();
            }
            super.setVisibility(i);
        }
    }

    /* renamed from: a */
    public boolean mo22426a() {
        ActionMenuPresenter cVar = this.f3769d;
        if (cVar != null) {
            return cVar.m21869d();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m22422a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m22421a(View view, int i, int i2, int i3, boolean z) {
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

    /* compiled from: AbsActionBarView.java */
    /* renamed from: android.support.v7.widget.a$a */
    /* loaded from: classes.dex */
    protected class C0718a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        int f3774a;

        /* renamed from: c */
        private boolean f3776c = false;

        protected C0718a() {
        }

        /* renamed from: a */
        public C0718a m22419a(ViewPropertyAnimatorCompat zVar, int i) {
            AbsActionBarView.this.f3771f = zVar;
            this.f3774a = i;
            return this;
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo21949a(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f3776c = false;
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo21948b(View view) {
            if (!this.f3776c) {
                AbsActionBarView aVar = AbsActionBarView.this;
                aVar.f3771f = null;
                AbsActionBarView.super.setVisibility(this.f3774a);
            }
        }

        @Override // android.support.p025v4.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo21947c(View view) {
            this.f3776c = true;
        }
    }
}
