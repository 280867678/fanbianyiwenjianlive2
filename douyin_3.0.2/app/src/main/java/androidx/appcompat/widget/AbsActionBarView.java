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
import androidx.appcompat.C0060R;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
public abstract class AbsActionBarView extends ViewGroup {

    /* renamed from: g */
    private static final int f1439g = 200;

    /* renamed from: a */
    protected final C0237a f1440a;

    /* renamed from: b */
    protected final Context f1441b;

    /* renamed from: c */
    protected ActionMenuView f1442c;

    /* renamed from: d */
    protected ActionMenuPresenter f1443d;

    /* renamed from: e */
    protected int f1444e;

    /* renamed from: f */
    protected ViewPropertyAnimatorCompat f1445f;

    /* renamed from: h */
    private boolean f1446h;

    /* renamed from: i */
    private boolean f1447i;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m37826a(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    AbsActionBarView(Context context) {
        this(context, null);
    }

    AbsActionBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbsActionBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1440a = new C0237a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C0060R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1441b = context;
        } else {
            this.f1441b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C0060R.styleable.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m38155a(configuration);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1446h = false;
        }
        if (!this.f1446h) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1446h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1446h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1447i = false;
        }
        if (!this.f1447i) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1447i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1447i = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f1444e = i;
        requestLayout();
    }

    public int getContentHeight() {
        return this.f1444e;
    }

    public int getAnimatedVisibility() {
        if (this.f1445f != null) {
            return this.f1440a.f1449a;
        }
        return getVisibility();
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo37825a(int i, long j) {
        ViewPropertyAnimatorCompat ahVar = this.f1445f;
        if (ahVar != null) {
            ahVar.m34817d();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat a = ViewCompat.m35344F(this).m34830a(1.0f);
            a.m34829a(j);
            a.m34826a(this.f1440a.m37813a(a, i));
            return a;
        }
        ViewPropertyAnimatorCompat a2 = ViewCompat.m35344F(this).m34830a(0.0f);
        a2.m34829a(j);
        a2.m34826a(this.f1440a.m37813a(a2, i));
        return a2;
    }

    /* renamed from: a */
    public void mo37827a(int i) {
        mo37825a(i, 200L).m34815e();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat ahVar = this.f1445f;
            if (ahVar != null) {
                ahVar.m34817d();
            }
            super.setVisibility(i);
        }
    }

    /* renamed from: a */
    public boolean mo37828a() {
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m38140e();
        }
        return false;
    }

    /* renamed from: b */
    public void mo37821b() {
        post(new Runnable() { // from class: androidx.appcompat.widget.a.1
            @Override // java.lang.Runnable
            public void run() {
                AbsActionBarView.this.mo37828a();
            }
        });
    }

    /* renamed from: c */
    public boolean mo37819c() {
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m38137g();
        }
        return false;
    }

    /* renamed from: d */
    public boolean mo37818d() {
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m38134j();
        }
        return false;
    }

    /* renamed from: e */
    public boolean mo37817e() {
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m38133k();
        }
        return false;
    }

    /* renamed from: f */
    public boolean mo37816f() {
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        return actionMenuPresenter != null && actionMenuPresenter.m38132l();
    }

    /* renamed from: g */
    public boolean mo37815g() {
        return mo37816f() && getVisibility() == 0;
    }

    /* renamed from: h */
    public void mo37814h() {
        ActionMenuPresenter actionMenuPresenter = this.f1443d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m38136h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m37824a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m37823a(View view, int i, int i2, int i3, boolean z) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbsActionBarView.java */
    /* renamed from: androidx.appcompat.widget.a$a */
    /* loaded from: classes.dex */
    public class C0237a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        int f1449a;

        /* renamed from: c */
        private boolean f1451c = false;

        protected C0237a() {
        }

        /* renamed from: a */
        public C0237a m37813a(ViewPropertyAnimatorCompat ahVar, int i) {
            AbsActionBarView.this.f1445f = ahVar;
            this.f1449a = i;
            return this;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo28499a(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f1451c = false;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo28498b(View view) {
            if (!this.f1451c) {
                AbsActionBarView aVar = AbsActionBarView.this;
                aVar.f1445f = null;
                AbsActionBarView.super.setVisibility(this.f1449a);
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo34793c(View view) {
            this.f1451c = true;
        }
    }
}
