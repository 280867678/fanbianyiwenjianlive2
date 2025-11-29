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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0060R;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
public abstract class AbsActionBarView extends ViewGroup {

    /* renamed from: g */
    private static final int f1432g = 200;

    /* renamed from: a */
    protected final C0241a f1433a;

    /* renamed from: b */
    protected final Context f1434b;

    /* renamed from: c */
    protected ActionMenuView f1435c;

    /* renamed from: d */
    protected ActionMenuPresenter f1436d;

    /* renamed from: e */
    protected int f1437e;

    /* renamed from: f */
    protected ViewPropertyAnimatorCompat f1438f;

    /* renamed from: h */
    private boolean f1439h;

    /* renamed from: i */
    private boolean f1440i;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int m42748a(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    AbsActionBarView(@NonNull Context context) {
        this(context, null);
    }

    AbsActionBarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbsActionBarView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1433a = new C0241a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C0060R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f1434b = context;
        } else {
            this.f1434b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C0060R.styleable.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m43079a(configuration);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1439h = false;
        }
        if (!this.f1439h) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1439h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1439h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1440i = false;
        }
        if (!this.f1440i) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1440i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1440i = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f1437e = i;
        requestLayout();
    }

    public int getContentHeight() {
        return this.f1437e;
    }

    public int getAnimatedVisibility() {
        if (this.f1438f != null) {
            return this.f1433a.f1442a;
        }
        return getVisibility();
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat mo42747a(int i, long j) {
        ViewPropertyAnimatorCompat aiVar = this.f1438f;
        if (aiVar != null) {
            aiVar.m38569d();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat a = ViewCompat.m39112F(this).m38582a(1.0f);
            a.m38581a(j);
            a.m38578a(this.f1433a.m42735a(a, i));
            return a;
        }
        ViewPropertyAnimatorCompat a2 = ViewCompat.m39112F(this).m38582a(0.0f);
        a2.m38581a(j);
        a2.m38578a(this.f1433a.m42735a(a2, i));
        return a2;
    }

    /* renamed from: a */
    public void mo42749a(int i) {
        mo42747a(i, 200L).m38567e();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat aiVar = this.f1438f;
            if (aiVar != null) {
                aiVar.m38569d();
            }
            super.setVisibility(i);
        }
    }

    /* renamed from: a */
    public boolean mo42750a() {
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m43064e();
        }
        return false;
    }

    /* renamed from: b */
    public void mo42743b() {
        post(new Runnable() { // from class: androidx.appcompat.widget.a.1
            @Override // java.lang.Runnable
            public void run() {
                AbsActionBarView.this.mo42750a();
            }
        });
    }

    /* renamed from: c */
    public boolean mo42741c() {
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m43061g();
        }
        return false;
    }

    /* renamed from: d */
    public boolean mo42740d() {
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m43057j();
        }
        return false;
    }

    /* renamed from: e */
    public boolean mo42739e() {
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m43056k();
        }
        return false;
    }

    /* renamed from: f */
    public boolean mo42738f() {
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        return actionMenuPresenter != null && actionMenuPresenter.m43055l();
    }

    /* renamed from: g */
    public boolean mo42737g() {
        return mo42738f() && getVisibility() == 0;
    }

    /* renamed from: h */
    public void mo42736h() {
        ActionMenuPresenter actionMenuPresenter = this.f1436d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m43059h();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m42746a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int m42745a(View view, int i, int i2, int i3, boolean z) {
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
    public class C0241a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        int f1442a;

        /* renamed from: c */
        private boolean f1444c = false;

        protected C0241a() {
        }

        /* renamed from: a */
        public C0241a m42735a(ViewPropertyAnimatorCompat aiVar, int i) {
            AbsActionBarView.this.f1438f = aiVar;
            this.f1442a = i;
            return this;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo32343a(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f1444c = false;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo32342b(View view) {
            if (!this.f1444c) {
                AbsActionBarView aVar = AbsActionBarView.this;
                aVar.f1438f = null;
                AbsActionBarView.super.setVisibility(this.f1442a);
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo38545c(View view) {
            this.f1444c = true;
        }
    }
}
