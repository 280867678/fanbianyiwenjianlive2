package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class DrawableCrossFadeTransition implements Transition<Drawable> {

    /* renamed from: a */
    public final int f12325a;

    /* renamed from: b */
    public final boolean f12326b;

    public DrawableCrossFadeTransition(int i, boolean z) {
        this.f12325a = i;
        this.f12326b = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32117a(Drawable drawable, Transition.ViewAdapter viewAdapter) {
        Drawable d = viewAdapter.mo32121d();
        if (d == null) {
            d = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{d, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f12326b);
        transitionDrawable.startTransition(this.f12325a);
        viewAdapter.mo32120d(transitionDrawable);
        return true;
    }
}
