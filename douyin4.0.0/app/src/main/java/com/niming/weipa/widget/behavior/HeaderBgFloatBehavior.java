package com.niming.weipa.widget.behavior;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.wechat.gogogo_0423.R;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class HeaderBgFloatBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a */
    private WeakReference<View> f33079a;

    /* renamed from: b */
    private ArgbEvaluator f33080b = new ArgbEvaluator();

    public HeaderBgFloatBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6087a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 == null || view2.getId() != R.id.scrolling_header) {
            return false;
        }
        this.f33079a = new WeakReference<>(view2);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo6079b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Resources resources = m6094b().getResources();
        view.setBackgroundColor(((Integer) this.f33080b.evaluate(1.0f - Math.abs(view2.getTranslationY() / (view2.getHeight() - resources.getDimension(R.dimen.collapsed_header_height))), Integer.valueOf(resources.getColor(R.color.colorCollapsedFloatBackground)), Integer.valueOf(resources.getColor(R.color.colorInitFloatBackground)))).intValue());
        return true;
    }

    /* renamed from: b */
    private View m6094b() {
        return this.f33079a.get();
    }
}
