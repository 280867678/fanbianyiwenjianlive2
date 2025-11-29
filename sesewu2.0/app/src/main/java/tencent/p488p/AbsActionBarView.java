package tencent.p488p;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import com.qq.ssw6.R;
import tencent.p271i.C2348b;
import tencent.p457o.MenuBuilder;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.ViewPropertyAnimatorCompat;
import tencent.p458o0.ViewPropertyAnimatorListener;
import tencent.p583s1.outline;

/* renamed from: tencent.p.a */
/* loaded from: classes.dex */
public abstract class AbsActionBarView extends ViewGroup {

    /* renamed from: a */
    public final C4224a f16622a;

    /* renamed from: b */
    public final Context f16623b;

    /* renamed from: c */
    public ActionMenuView f16624c;

    /* renamed from: d */
    public ActionMenuPresenter f16625d;

    /* renamed from: e */
    public int f16626e;

    /* renamed from: f */
    public ViewPropertyAnimatorCompat f16627f;

    /* renamed from: g */
    public boolean f16628g;

    /* renamed from: h */
    public boolean f16629h;

    /* compiled from: AbsActionBarView.java */
    /* renamed from: tencent.p.a$a */
    /* loaded from: classes.dex */
    public class C4224a implements ViewPropertyAnimatorListener {

        /* renamed from: a */
        public boolean f16630a = false;

        /* renamed from: b */
        public int f16631b;

        public C4224a() {
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: a */
        public void mo5150a(View view) {
            this.f16630a = true;
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: b */
        public void mo5149b(View view) {
            if (!this.f16630a) {
                AbsActionBarView aVar = AbsActionBarView.this;
                aVar.f16627f = null;
                AbsActionBarView.super.setVisibility(this.f16631b);
            }
        }

        @Override // tencent.p458o0.ViewPropertyAnimatorListener
        /* renamed from: c */
        public void mo5148c(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f16630a = false;
        }
    }

    public AbsActionBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public int m5247c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    /* renamed from: d */
    public int m5246d(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int x = outline.m3593x(i3, measuredHeight, 2, i2);
        if (z) {
            view.layout(i - measuredWidth, x, i, measuredHeight + x);
        } else {
            view.layout(i, x, i + measuredWidth, measuredHeight + x);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* renamed from: e */
    public ViewPropertyAnimatorCompat m5245e(int i, long j) {
        ViewPropertyAnimatorCompat xVar = this.f16627f;
        if (xVar != null) {
            xVar.m6506b();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat b = ViewCompat.m6537b(this);
            b.m6507a(1.0f);
            b.m6505c(j);
            C4224a aVar = this.f16622a;
            AbsActionBarView.this.f16627f = b;
            aVar.f16631b = i;
            View view = b.f15300a.get();
            if (view != null) {
                b.m6503e(view, aVar);
            }
            return b;
        }
        ViewPropertyAnimatorCompat b2 = ViewCompat.m6537b(this);
        b2.m6507a(0.0f);
        b2.m6505c(j);
        C4224a aVar2 = this.f16622a;
        AbsActionBarView.this.f16627f = b2;
        aVar2.f16631b = i;
        View view2 = b2.f15300a.get();
        if (view2 != null) {
            b2.m6503e(view2, aVar2);
        }
        return b2;
    }

    public int getAnimatedVisibility() {
        if (this.f16627f != null) {
            return this.f16622a.f16631b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f16626e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, C2348b.f10440a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter cVar = this.f16625d;
        if (cVar != null) {
            Configuration configuration2 = cVar.f15069b.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i2 = configuration2.screenHeightDp;
            cVar.f16650q = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i2 > 720) || (i > 720 && i2 > 960)) ? 5 : (i >= 500 || (i > 640 && i2 > 480) || (i > 480 && i2 > 640)) ? 4 : i >= 360 ? 3 : 2;
            MenuBuilder gVar = cVar.f15070c;
            if (gVar != null) {
                gVar.mo6664q(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f16629h = false;
        }
        if (!this.f16629h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f16629h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f16629h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f16628g = false;
        }
        if (!this.f16628g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f16628g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f16628g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat xVar = this.f16627f;
            if (xVar != null) {
                xVar.m6506b();
            }
            super.setVisibility(i);
        }
    }

    public AbsActionBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16622a = new C4224a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f16623b = context;
        } else {
            this.f16623b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
