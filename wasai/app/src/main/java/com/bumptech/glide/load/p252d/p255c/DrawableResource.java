package com.bumptech.glide.load.p252d.p255c;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p245b.Initializable;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p252d.p257e.GifDrawable;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.load.d.c.b */
/* loaded from: classes.dex */
public abstract class DrawableResource<T extends Drawable> implements Initializable, Resource<T> {

    /* renamed from: a */
    protected final T f14277a;

    public DrawableResource(T t) {
        this.f14277a = (T) ((Drawable) C2725j.m11214a(t));
    }

    /* renamed from: b */
    public final T mo10575d() {
        Drawable.ConstantState constantState = this.f14277a.getConstantState();
        if (constantState == null) {
            return this.f14277a;
        }
        return (T) constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.p245b.Initializable
    /* renamed from: a */
    public void mo10530a() {
        T t = this.f14277a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).m10544b().prepareToDraw();
        }
    }
}
