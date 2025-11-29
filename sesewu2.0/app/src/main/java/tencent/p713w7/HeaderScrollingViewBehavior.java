package tencent.p713w7;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;

/* renamed from: tencent.w7.g */
/* loaded from: classes.dex */
public abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: c */
    public final Rect f23593c = new Rect();

    /* renamed from: d */
    public final Rect f23594d = new Rect();

    /* renamed from: e */
    public int f23595e = 0;

    /* renamed from: f */
    public int f23596f;

    public HeaderScrollingViewBehavior() {
    }

    @Override // tencent.p713w7.ViewOffsetBehavior
    /* renamed from: C */
    public void mo1833C(CoordinatorLayout coordinatorLayout, View view, int i) {
        AppBarLayout E = ((AppBarLayout.ScrollingViewBehavior) this).m11882E(coordinatorLayout.m12351l(view));
        if (E != null) {
            CoordinatorLayout.C0111f fVar = (CoordinatorLayout.C0111f) view.getLayoutParams();
            Rect rect = this.f23593c;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, E.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((E.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rect.left = lastWindowInsets.m6590c() + rect.left;
                    rect.right -= lastWindowInsets.m6589d();
                }
            }
            Rect rect2 = this.f23594d;
            int i2 = fVar.f821c;
            if (i2 == 0) {
                i2 = 8388659;
            }
            Gravity.apply(i2, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int D = m1836D(E);
            view.layout(rect2.left, rect2.top - D, rect2.right, rect2.bottom - D);
            this.f23595e = rect2.top - E.getBottom();
            return;
        }
        coordinatorLayout.m12343w(view, i);
        this.f23595e = 0;
    }

    /* renamed from: D */
    public final int m1836D(View view) {
        int i;
        if (this.f23596f == 0) {
            return 0;
        }
        float f = 0.0f;
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            CoordinatorLayout.AbstractC0108c cVar = ((CoordinatorLayout.C0111f) appBarLayout.getLayoutParams()).f819a;
            int D = cVar instanceof AppBarLayout.BaseBehavior ? ((AppBarLayout.BaseBehavior) cVar).mo1841D() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + D > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = 1.0f + (D / i);
            }
        }
        int i2 = this.f23596f;
        return AppOpsManagerCompat.m9000h((int) (f * i2), 0, i2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: l */
    public boolean mo1835l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        WindowInsetsCompat lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if (i5 != -1 && i5 != -2) {
            return false;
        }
        AppBarLayout E = ((AppBarLayout.ScrollingViewBehavior) this).m11882E(coordinatorLayout.m12351l(view));
        if (E == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size > 0) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (E.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.m6591b() + lastWindowInsets.m6588e();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.m12342x(view, i, i2, View.MeasureSpec.makeMeasureSpec((size + E.getTotalScrollRange()) - E.getMeasuredHeight(), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
