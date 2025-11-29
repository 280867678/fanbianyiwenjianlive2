package com.google.android.material.shape;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;

/* loaded from: classes.dex */
public class InterpolateOnScrollPositionChangeHelper {

    /* renamed from: a */
    public View f23363a;

    /* renamed from: b */
    public MaterialShapeDrawable f23364b;

    /* renamed from: c */
    public ScrollView f23365c;

    /* renamed from: d */
    public final int[] f23366d;

    /* renamed from: e */
    public final int[] f23367e;

    /* renamed from: com.google.android.material.shape.InterpolateOnScrollPositionChangeHelper$1 */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnScrollChangedListenerC33121 implements ViewTreeObserver.OnScrollChangedListener {
        public final /* synthetic */ InterpolateOnScrollPositionChangeHelper this$0;

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            this.this$0.m20213a();
        }
    }

    /* renamed from: a */
    public void m20213a() {
        ScrollView scrollView = this.f23365c;
        if (scrollView != null) {
            if (scrollView.getChildCount() != 0) {
                this.f23365c.getLocationInWindow(this.f23366d);
                this.f23365c.getChildAt(0).getLocationInWindow(this.f23367e);
                int top = (this.f23363a.getTop() - this.f23366d[1]) + this.f23367e[1];
                int height = this.f23363a.getHeight();
                int height2 = this.f23365c.getHeight();
                if (top < 0) {
                    this.f23364b.m20178c(Math.max(0.0f, Math.min(1.0f, (top / height) + 1.0f)));
                    this.f23363a.invalidate();
                    return;
                }
                int i = top + height;
                if (i > height2) {
                    this.f23364b.m20178c(Math.max(0.0f, Math.min(1.0f, 1.0f - ((i - height2) / height))));
                    this.f23363a.invalidate();
                } else if (this.f23364b.m20163i() != 1.0f) {
                    this.f23364b.m20178c(1.0f);
                    this.f23363a.invalidate();
                }
            } else {
                throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
            }
        }
    }
}
