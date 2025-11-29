package com.bumptech.glide.request.l;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.l.f;

/* compiled from: DrawableCrossFadeTransition.java */
/* loaded from: classes.dex */
public class d implements f<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f4216a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4217b;

    public d(int i, boolean z) {
        this.f4216a = i;
        this.f4217b = z;
    }

    public boolean a(Drawable drawable, f.a aVar) {
        Drawable b2 = aVar.b();
        if (b2 == null) {
            b2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{b2, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f4217b);
        transitionDrawable.startTransition(this.f4216a);
        aVar.d(transitionDrawable);
        return true;
    }
}
