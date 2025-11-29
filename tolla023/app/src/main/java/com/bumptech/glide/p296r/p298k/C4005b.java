package com.bumptech.glide.p296r.p298k;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.p296r.p298k.AbstractC4008d;

/* renamed from: com.bumptech.glide.r.k.b */
/* loaded from: classes.dex */
public class C4005b implements AbstractC4008d<Drawable> {

    /* renamed from: a */
    private final int f15114a;

    /* renamed from: b */
    private final boolean f15115b;

    public C4005b(int i, boolean z) {
        this.f15114a = i;
        this.f15115b = z;
    }

    @Override // com.bumptech.glide.p296r.p298k.AbstractC4008d
    /* renamed from: b */
    public boolean mo13916a(Drawable drawable, AbstractC4008d.AbstractC4009a abstractC4009a) {
        Drawable mo13914h = abstractC4009a.mo13914h();
        if (mo13914h == null) {
            mo13914h = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{mo13914h, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f15115b);
        transitionDrawable.startTransition(this.f15114a);
        abstractC4009a.mo13915f(transitionDrawable);
        return true;
    }
}
