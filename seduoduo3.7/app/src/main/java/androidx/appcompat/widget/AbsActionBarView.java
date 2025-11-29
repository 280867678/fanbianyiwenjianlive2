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
import androidx.appcompat.C0072R;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* loaded from: classes.dex */
public abstract class AbsActionBarView extends ViewGroup {

    /* renamed from: a */
    public final VisibilityAnimListener f787a;

    /* renamed from: b */
    public final Context f788b;

    /* renamed from: c */
    public ActionMenuView f789c;

    /* renamed from: d */
    public ActionMenuPresenter f790d;

    /* renamed from: e */
    public int f791e;

    /* renamed from: f */
    public ViewPropertyAnimatorCompat f792f;

    /* renamed from: g */
    public boolean f793g;

    /* renamed from: h */
    public boolean f794h;

    /* renamed from: androidx.appcompat.widget.AbsActionBarView$1 */
    /* loaded from: classes.dex */
    public class RunnableC01261 implements Runnable {
        public final /* synthetic */ AbsActionBarView this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.mo42185a();
        }
    }

    public AbsActionBarView(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static int m42194a(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    public int getAnimatedVisibility() {
        if (this.f792f != null) {
            return this.f787a.f796b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f791e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C0072R.styleable.ActionBar, C0072R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(C0072R.styleable.ActionBar_height, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f790d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m42161a(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f794h = false;
        }
        if (!this.f794h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f794h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f794h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f793g = false;
        }
        if (!this.f793g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f793g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f793g = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.f791e = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f792f;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.m39536a();
            }
            super.setVisibility(i);
        }
    }

    /* loaded from: classes.dex */
    protected class VisibilityAnimListener implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        public boolean f795a = false;

        /* renamed from: b */
        public int f796b;

        public VisibilityAnimListener() {
        }

        /* renamed from: a */
        public VisibilityAnimListener m42188a(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, int i) {
            AbsActionBarView.this.f792f = viewPropertyAnimatorCompat;
            this.f796b = i;
            return this;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo39524b(View view) {
            if (!this.f795a) {
                AbsActionBarView absActionBarView = AbsActionBarView.this;
                absActionBarView.f792f = null;
                AbsActionBarView.super.setVisibility(this.f796b);
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo39523c(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f795a = false;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo39525a(View view) {
            this.f795a = true;
        }
    }

    public AbsActionBarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public ViewPropertyAnimatorCompat m42193a(int i, long j) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f792f;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.m39536a();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat a = ViewCompat.m39655a(this).m39535a(1.0f);
            a.m39534a(j);
            a.m39531a(this.f787a.m42188a(a, i));
            return a;
        }
        ViewPropertyAnimatorCompat a2 = ViewCompat.m39655a(this).m39535a(0.0f);
        a2.m39534a(j);
        a2.m39531a(this.f787a.m42188a(a2, i));
        return a2;
    }

    public AbsActionBarView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        this.f787a = new VisibilityAnimListener();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C0072R.attr.actionBarPopupTheme, typedValue, true) || (i2 = typedValue.resourceId) == 0) {
            this.f788b = context;
        } else {
            this.f788b = new ContextThemeWrapper(context, i2);
        }
    }

    /* renamed from: a */
    public boolean mo42185a() {
        ActionMenuPresenter actionMenuPresenter = this.f790d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m42138j();
        }
        return false;
    }

    /* renamed from: a */
    public int m42192a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* renamed from: a */
    public int m42191a(View view, int i, int i2, int i3, boolean z) {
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
