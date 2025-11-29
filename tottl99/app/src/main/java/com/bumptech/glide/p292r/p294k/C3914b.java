package com.bumptech.glide.p292r.p294k;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.p292r.p294k.AbstractC3917d;

/* renamed from: com.bumptech.glide.r.k.b */
/* loaded from: classes.dex */
public class C3914b implements AbstractC3917d<Drawable> {

    /* renamed from: a */
    private final int f14935a;

    /* renamed from: b */
    private final boolean f14936b;

    public C3914b(int i, boolean z) {
        this.f14935a = i;
        this.f14936b = z;
    }

    @Override // com.bumptech.glide.p292r.p294k.AbstractC3917d
    /* renamed from: b */
    public boolean mo13697a(Drawable drawable, AbstractC3917d.AbstractC3918a abstractC3918a) {
        Drawable mo13685h = abstractC3918a.mo13685h();
        if (mo13685h == null) {
            mo13685h = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{mo13685h, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f14936b);
        transitionDrawable.startTransition(this.f14935a);
        abstractC3918a.mo13684f(transitionDrawable);
        return true;
    }
}
