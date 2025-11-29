package a.b.i;

import a.b.b;
import a.b.h.i.g;
import a.h.j.m;
import a.h.j.r;
import a.h.j.s;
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
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: b  reason: collision with root package name */
    public final C0007a f289b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f290c;

    /* renamed from: d  reason: collision with root package name */
    public ActionMenuView f291d;

    /* renamed from: e  reason: collision with root package name */
    public c f292e;

    /* renamed from: f  reason: collision with root package name */
    public int f293f;

    /* renamed from: g  reason: collision with root package name */
    public r f294g;
    public boolean h;
    public boolean i;

    /* renamed from: a.b.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0007a implements s {

        /* renamed from: a  reason: collision with root package name */
        public boolean f295a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f296b;

        public C0007a() {
        }

        @Override // a.h.j.s
        public void a(View view) {
            if (!this.f295a) {
                a aVar = a.this;
                aVar.f294g = null;
                a.super.setVisibility(this.f296b);
            }
        }

        @Override // a.h.j.s
        public void b(View view) {
            a.super.setVisibility(0);
            this.f295a = false;
        }

        @Override // a.h.j.s
        public void c(View view) {
            this.f295a = true;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f289b = new C0007a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f290c = context;
        } else {
            this.f290c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    public int d(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public r e(int i, long j) {
        r rVar = this.f294g;
        if (rVar != null) {
            rVar.b();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            r a2 = m.a(this);
            a2.a(1.0f);
            a2.c(j);
            C0007a aVar = this.f289b;
            a.this.f294g = a2;
            aVar.f296b = i;
            View view = a2.f924a.get();
            if (view != null) {
                a2.e(view, aVar);
            }
            return a2;
        }
        r a3 = m.a(this);
        a3.a(0.0f);
        a3.c(j);
        C0007a aVar2 = this.f289b;
        a.this.f294g = a3;
        aVar2.f296b = i;
        View view2 = a3.f924a.get();
        if (view2 != null) {
            a3.e(view2, aVar2);
        }
        return a3;
    }

    public int getAnimatedVisibility() {
        return this.f294g != null ? this.f289b.f296b : getVisibility();
    }

    public int getContentHeight() {
        return this.f293f;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, b.f9a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f292e;
        if (cVar != null) {
            Configuration configuration2 = cVar.f206c.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i2 = configuration2.screenHeightDp;
            cVar.r = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i2 > 720) || (i > 720 && i2 > 960)) ? 5 : (i >= 500 || (i > 640 && i2 > 480) || (i > 480 && i2 > 640)) ? 4 : i >= 360 ? 3 : 2;
            g gVar = cVar.f207d;
            if (gVar != null) {
                gVar.q(true);
            }
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.i = false;
        }
        if (!this.i) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.i = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.i = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = false;
        }
        if (!this.h) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            r rVar = this.f294g;
            if (rVar != null) {
                rVar.b();
            }
            super.setVisibility(i);
        }
    }
}
