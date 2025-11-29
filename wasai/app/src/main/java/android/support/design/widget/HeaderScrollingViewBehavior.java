package android.support.design.widget;

import android.content.Context;
import android.graphics.Rect;
import android.support.design.widget.CoordinatorLayout;
import android.support.p025v4.p028b.C0300a;
import android.support.p025v4.view.GravityCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.WindowInsetsCompat;
import android.util.AttributeSet;
import android.view.View;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: android.support.design.widget.h */
/* loaded from: classes.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* renamed from: a */
    final Rect f1468a = new Rect();

    /* renamed from: b */
    final Rect f1469b = new Rect();

    /* renamed from: c */
    private int f1470c = 0;

    /* renamed from: d */
    private int f1471d;

    /* renamed from: c */
    private static int m24987c(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    /* renamed from: a */
    float mo24991a(View view) {
        return 1.0f;
    }

    /* renamed from: b */
    abstract View mo24988b(List<View> list);

    public HeaderScrollingViewBehavior() {
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
    /* renamed from: a */
    public boolean mo24992a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View b;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (b = mo24988b(coordinatorLayout.m25286c(view))) == null) {
            return false;
        }
        if (ViewCompat.m23658p(b) && !ViewCompat.m23658p(view)) {
            ViewCompat.m23678b(view, true);
            if (ViewCompat.m23658p(view)) {
                view.requestLayout();
                return true;
            }
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size == 0) {
            size = coordinatorLayout.getHeight();
        }
        coordinatorLayout.m25305a(view, i, i2, View.MeasureSpec.makeMeasureSpec((size - b.getMeasuredHeight()) + mo24989b(b), i5 == -1 ? NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE : Integer.MIN_VALUE), i4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.design.widget.ViewOffsetBehavior
    /* renamed from: b */
    public void mo24941b(CoordinatorLayout coordinatorLayout, View view, int i) {
        View b = mo24988b(coordinatorLayout.m25286c(view));
        if (b != null) {
            CoordinatorLayout.C0179e eVar = (CoordinatorLayout.C0179e) view.getLayoutParams();
            Rect rect = this.f1468a;
            rect.set(coordinatorLayout.getPaddingLeft() + eVar.leftMargin, b.getBottom() + eVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - eVar.rightMargin, ((coordinatorLayout.getHeight() + b.getBottom()) - coordinatorLayout.getPaddingBottom()) - eVar.bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.m23658p(coordinatorLayout) && !ViewCompat.m23658p(view)) {
                rect.left += lastWindowInsets.m23772a();
                rect.right -= lastWindowInsets.m23767c();
            }
            Rect rect2 = this.f1469b;
            GravityCompat.m23752a(m24987c(eVar.f1192c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int c = m24986c(b);
            view.layout(rect2.left, rect2.top - c, rect2.right, rect2.bottom - c);
            this.f1470c = rect2.top - b.getBottom();
            return;
        }
        super.mo24941b(coordinatorLayout, (CoordinatorLayout) view, i);
        this.f1470c = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final int m24986c(View view) {
        if (this.f1471d == 0) {
            return 0;
        }
        float a = mo24991a(view);
        int i = this.f1471d;
        return C0300a.m24485a((int) (a * i), 0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int mo24989b(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m24993a() {
        return this.f1470c;
    }

    /* renamed from: b */
    public final void m24990b(int i) {
        this.f1471d = i;
    }

    /* renamed from: d */
    public final int m24985d() {
        return this.f1471d;
    }
}
