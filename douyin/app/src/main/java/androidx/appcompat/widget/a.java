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
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import androidx.core.view.i0;
import androidx.core.view.j0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsActionBarView.java */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {
    private static final int w0 = 200;
    protected final b o0;
    protected final Context p0;
    protected ActionMenuView q0;
    protected ActionMenuPresenter r0;
    protected int s0;
    protected i0 t0;
    private boolean u0;
    private boolean v0;

    /* compiled from: AbsActionBarView.java */
    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0004a implements Runnable {
        RunnableC0004a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.h();
        }
    }

    a(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int a(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public boolean c() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.g();
        }
        return false;
    }

    public boolean d() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.i();
        }
        return false;
    }

    public boolean e() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.j();
        }
        return false;
    }

    public boolean f() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        return actionMenuPresenter != null && actionMenuPresenter.k();
    }

    public void g() {
        post(new RunnableC0004a());
    }

    public int getAnimatedVisibility() {
        if (this.t0 != null) {
            return this.o0.f201b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.s0;
    }

    public boolean h() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.l();
        }
        return false;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(R.styleable.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.a(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.v0 = false;
        }
        if (!this.v0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.v0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.v0 = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.u0 = false;
        }
        if (!this.u0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.u0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.u0 = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.s0 = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            i0 i0Var = this.t0;
            if (i0Var != null) {
                i0Var.a();
            }
            super.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbsActionBarView.java */
    /* loaded from: classes.dex */
    public class b implements j0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f200a = false;

        /* renamed from: b  reason: collision with root package name */
        int f201b;

        protected b() {
        }

        public b a(i0 i0Var, int i) {
            a.this.t0 = i0Var;
            this.f201b = i;
            return this;
        }

        @Override // androidx.core.view.j0
        public void b(View view) {
            if (!this.f200a) {
                a aVar = a.this;
                aVar.t0 = null;
                a.super.setVisibility(this.f201b);
            }
        }

        @Override // androidx.core.view.j0
        public void c(View view) {
            a.super.setVisibility(0);
            this.f200a = false;
        }

        @Override // androidx.core.view.j0
        public void a(View view) {
            this.f200a = true;
        }
    }

    a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i0 a(int i, long j) {
        i0 i0Var = this.t0;
        if (i0Var != null) {
            i0Var.a();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            i0 a2 = ViewCompat.a(this).a(1.0f);
            a2.a(j);
            a2.a(this.o0.a(a2, i));
            return a2;
        }
        i0 a3 = ViewCompat.a(this).a(0.0f);
        a3.a(j);
        a3.a(this.o0.a(a3, i));
        return a3;
    }

    public void b() {
        ActionMenuPresenter actionMenuPresenter = this.r0;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        this.o0 = new b();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || (i2 = typedValue.resourceId) == 0) {
            this.p0 = context;
        } else {
            this.p0 = new ContextThemeWrapper(context, i2);
        }
    }

    public void a(int i) {
        a(i, 200L).e();
    }

    public boolean a() {
        return f() && getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(View view, int i, int i2, int i3, boolean z) {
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
}
