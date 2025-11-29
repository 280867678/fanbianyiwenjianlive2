package com.fanchen.imovie.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes.dex */
public class EnabledScrollView extends NestedScrollView {

    /* renamed from: C */
    public View f12896C;

    public EnabledScrollView(Context context) {
        super(context);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        ViewGroup viewGroup;
        int childCount;
        super.setNestedScrollingEnabled(z);
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if ((childAt instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) childAt).getChildCount()) > 0) {
                if (!z) {
                    int measuredHeight = (int) (viewGroup.getChildAt(childCount - 1).getMeasuredHeight() / 1.3d);
                    if (this.f12896C == null) {
                        this.f12896C = new View(getContext());
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, measuredHeight);
                    if (this.f12896C.getParent() != null) {
                        ((ViewGroup) this.f12896C.getParent()).removeView(this.f12896C);
                    }
                    viewGroup.addView(this.f12896C, layoutParams);
                    return;
                }
                View view = this.f12896C;
                if (view != null) {
                    viewGroup.removeView(view);
                }
            }
        }
    }

    public EnabledScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EnabledScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
