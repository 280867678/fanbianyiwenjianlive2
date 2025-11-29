package com.bumptech.glide.request.p149b;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.b.d */
/* loaded from: classes.dex */
public class DrawableCrossFadeTransition implements Transition<Drawable> {

    /* renamed from: a */
    private final int f12502a;

    /* renamed from: b */
    private final boolean f12503b;

    public DrawableCrossFadeTransition(int i, boolean z) {
        this.f12502a = i;
        this.f12503b = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24332a(Drawable drawable, Transition.AbstractC1973a aVar) {
        Drawable e = aVar.mo24337e();
        if (e == null) {
            e = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{e, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f12503b);
        transitionDrawable.startTransition(this.f12502a);
        aVar.mo24336e(transitionDrawable);
        return true;
    }
}
