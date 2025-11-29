package com.bumptech.glide.p237e.p239b;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;

/* renamed from: com.bumptech.glide.e.b.b */
/* loaded from: classes.dex */
public class DrawableCrossFadeTransition implements AbstractC2705d<Drawable> {

    /* renamed from: a */
    private final int f13561a;

    /* renamed from: b */
    private final boolean f13562b;

    public DrawableCrossFadeTransition(int i, boolean z) {
        this.f13561a = i;
        this.f13562b = z;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11327a(Drawable drawable, AbstractC2705d.AbstractC2706a aVar) {
        Drawable b = aVar.mo11326b();
        if (b == null) {
            b = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{b, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f13562b);
        transitionDrawable.startTransition(this.f13561a);
        aVar.mo11325e(transitionDrawable);
        return true;
    }
}
