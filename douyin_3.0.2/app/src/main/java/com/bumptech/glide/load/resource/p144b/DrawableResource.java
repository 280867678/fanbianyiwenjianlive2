package com.bumptech.glide.load.resource.p144b;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.resource.b.b */
/* loaded from: classes.dex */
public abstract class DrawableResource<T extends Drawable> implements Initializable, Resource<T> {

    /* renamed from: a */
    protected final T f12093a;

    public DrawableResource(T t) {
        this.f12093a = (T) ((Drawable) C1995k.m24189a(t));
    }

    @NonNull
    /* renamed from: b */
    public final T mo24617d() {
        Drawable.ConstantState constantState = this.f12093a.getConstantState();
        if (constantState == null) {
            return this.f12093a;
        }
        return (T) constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo24569a() {
        T t = this.f12093a;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).m24587c().prepareToDraw();
        }
    }
}
