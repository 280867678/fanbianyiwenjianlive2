package com.bumptech.glide.load.l.e;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.l.g.c;
import com.bumptech.glide.util.k;

/* compiled from: DrawableResource.java */
/* loaded from: classes.dex */
public abstract class b<T extends Drawable> implements u<T>, q {
    protected final T o0;

    public b(T t) {
        this.o0 = (T) ((Drawable) k.a(t));
    }

    @Override // com.bumptech.glide.load.engine.q
    public void c() {
        T t = this.o0;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof c) {
            ((c) t).d().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public final T get() {
        Drawable.ConstantState constantState = this.o0.getConstantState();
        if (constantState == null) {
            return this.o0;
        }
        return (T) constantState.newDrawable();
    }
}
