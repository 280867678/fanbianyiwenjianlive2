package com.bumptech.glide.request.p156b;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.b.d */
/* loaded from: classes.dex */
public class DrawableCrossFadeTransition implements Transition<Drawable> {

    /* renamed from: a */
    private final int f14246a;

    /* renamed from: b */
    private final boolean f14247b;

    public DrawableCrossFadeTransition(int i, boolean z) {
        this.f14246a = i;
        this.f14247b = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27465a(Drawable drawable, Transition.AbstractC2258a aVar) {
        Drawable e = aVar.mo27470e();
        if (e == null) {
            e = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{e, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f14247b);
        transitionDrawable.startTransition(this.f14246a);
        aVar.mo27469e(transitionDrawable);
        return true;
    }
}
