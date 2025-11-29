package com.bumptech.glide.p291r.p293k;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.p291r.p293k.AbstractC3935d;

/* renamed from: com.bumptech.glide.r.k.b */
/* loaded from: classes.dex */
public class C3932b implements AbstractC3935d<Drawable> {

    /* renamed from: a */
    private final int f14941a;

    /* renamed from: b */
    private final boolean f14942b;

    public C3932b(int i, boolean z) {
        this.f14941a = i;
        this.f14942b = z;
    }

    @Override // com.bumptech.glide.p291r.p293k.AbstractC3935d
    /* renamed from: b */
    public boolean mo13005a(Drawable drawable, AbstractC3935d.AbstractC3936a abstractC3936a) {
        Drawable mo13003h = abstractC3936a.mo13003h();
        if (mo13003h == null) {
            mo13003h = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{mo13003h, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f14942b);
        transitionDrawable.startTransition(this.f14941a);
        abstractC3936a.mo13004f(transitionDrawable);
        return true;
    }
}
