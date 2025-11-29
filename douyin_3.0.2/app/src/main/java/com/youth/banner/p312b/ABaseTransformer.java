package com.youth.banner.p312b;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* renamed from: com.youth.banner.b.a */
/* loaded from: classes2.dex */
public abstract class ABaseTransformer implements ViewPager.AbstractC1086e {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static final float m4046a(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    /* renamed from: a */
    protected boolean m4047a() {
        return true;
    }

    /* renamed from: b */
    protected abstract void mo4040b(View view, float f);

    /* renamed from: b */
    protected boolean mo4042b() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo4043d(View view, float f) {
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1086e
    /* renamed from: a */
    public void mo4045a(View view, float f) {
        m4044c(view, f);
        mo4040b(view, f);
        mo4043d(view, f);
    }

    /* renamed from: c */
    protected void m4044c(View view, float f) {
        float width = view.getWidth();
        float f2 = 0.0f;
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationY(0.0f);
        view.setTranslationX(mo4042b() ? 0.0f : (-width) * f);
        if (m4047a()) {
            if (f > -1.0f && f < 1.0f) {
                f2 = 1.0f;
            }
            view.setAlpha(f2);
            return;
        }
        view.setAlpha(1.0f);
    }
}
