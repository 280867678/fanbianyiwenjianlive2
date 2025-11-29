package com.bumptech.glide.load.resource.p151b;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p153d.GifDrawable;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.resource.b.b */
/* loaded from: classes.dex */
public abstract class DrawableResource<T extends Drawable> implements Initializable, Resource<T> {

    /* renamed from: a */
    protected final T f13837a;

    public DrawableResource(T t) {
        this.f13837a = (T) ((Drawable) C2280k.m27322a(t));
    }

    @NonNull
    /* renamed from: b */
    public final T mo27750d() {
        Drawable.ConstantState constantState = this.f13837a.getConstantState();
        if (constantState == null) {
            return this.f13837a;
        }
        return (T) constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo27702a() {
        T t = this.f13837a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).m27720c().prepareToDraw();
        }
    }
}
