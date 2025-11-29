package android.support.design.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.math.MathUtils;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.util.AttributeSet;
import android.view.View;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: a */
    final Rect f1331a = new Rect();

    /* renamed from: b */
    final Rect f1332b = new Rect();

    /* renamed from: c */
    private int f1333c = 0;

    /* renamed from: d */
    private int f1334d;

    /* renamed from: d */
    private static int m71373d(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* renamed from: a */
    float mo71379a(View view) {
        return 1.0f;
    }

    /* renamed from: b */
    abstract View mo71376b(List<View> list);

    public HeaderScrollingViewBehavior() {
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo42043a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View b;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (b = mo71376b(coordinatorLayout.m71473c(view))) == null) {
            return false;
        }
        if (ViewCompat.getFitsSystemWindows(b) && !ViewCompat.getFitsSystemWindows(view)) {
            ViewCompat.setFitsSystemWindows(view, true);
            if (ViewCompat.getFitsSystemWindows(view)) {
                view.requestLayout();
                return true;
            }
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size == 0) {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.m71493a(view, i, i2, View.MeasureSpec.makeMeasureSpec((size - b.getMeasuredHeight()) + mo71377b(b), i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    @Override // android.support.design.widget.ViewOffsetBehavior
    /* renamed from: b */
    protected void mo71283b(CoordinatorLayout coordinatorLayout, View view, int i) {
        View b = mo71376b(coordinatorLayout.m71473c(view));
        if (b != null) {
            CoordinatorLayout.C0393e eVar = (CoordinatorLayout.C0393e) view.getLayoutParams();
            Rect rect = this.f1331a;
            rect.set(coordinatorLayout.getPaddingLeft() + eVar.leftMargin, b.getBottom() + eVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - eVar.rightMargin, ((coordinatorLayout.getHeight() + b.getBottom()) - coordinatorLayout.getPaddingBottom()) - eVar.bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(view)) {
                rect.left += lastWindowInsets.getSystemWindowInsetLeft();
                rect.right -= lastWindowInsets.getSystemWindowInsetRight();
            }
            Rect rect2 = this.f1332b;
            GravityCompat.apply(m71373d(eVar.f1277c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int c = m71374c(b);
            view.layout(rect2.left, rect2.top - c, rect2.right, rect2.bottom - c);
            this.f1333c = rect2.top - b.getBottom();
            return;
        }
        super.mo71283b(coordinatorLayout, (CoordinatorLayout) view, i);
        this.f1333c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final int m71374c(View view) {
        if (this.f1334d == 0) {
            return 0;
        }
        float a = mo71379a(view);
        int i = this.f1334d;
        return MathUtils.clamp((int) (a * i), 0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo71377b(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m71380a() {
        return this.f1333c;
    }

    /* renamed from: c */
    public final void m71375c(int i) {
        this.f1334d = i;
    }

    /* renamed from: b */
    public final int m71378b() {
        return this.f1334d;
    }
}
