package com.niming.weipa.widget.behavior;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.lili.dwalulu.R;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class HeaderBgFloatBehavior extends CoordinatorLayout.Behavior<View> {

    /* renamed from: a */
    private WeakReference<View> f29453a;

    /* renamed from: b */
    private ArgbEvaluator f29454b = new ArgbEvaluator();

    public HeaderBgFloatBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: a */
    public boolean mo6158a(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 == null || view2.getId() != R.id.scrolling_header) {
            return false;
        }
        this.f29453a = new WeakReference<>(view2);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* renamed from: b */
    public boolean mo6150b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Resources resources = m6165b().getResources();
        view.setBackgroundColor(((Integer) this.f29454b.evaluate(1.0f - Math.abs(view2.getTranslationY() / (view2.getHeight() - resources.getDimension(R.dimen.collapsed_header_height))), Integer.valueOf(resources.getColor(R.color.colorCollapsedFloatBackground)), Integer.valueOf(resources.getColor(R.color.colorInitFloatBackground)))).intValue());
        return true;
    }

    /* renamed from: b */
    private View m6165b() {
        return this.f29453a.get();
    }
}
