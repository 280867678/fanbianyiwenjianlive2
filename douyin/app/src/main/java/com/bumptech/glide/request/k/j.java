package com.bumptech.glide.request.k;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.l.f;

/* compiled from: ImageViewTarget.java */
/* loaded from: classes.dex */
public abstract class j<Z> extends r<ImageView, Z> implements f.a {
    @Nullable
    private Animatable x0;

    public j(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    public void a(@Nullable Drawable drawable) {
        super.a(drawable);
        c((j<Z>) null);
        d(drawable);
    }

    protected abstract void a(@Nullable Z z);

    @Override // com.bumptech.glide.request.l.f.a
    @Nullable
    public Drawable b() {
        return ((ImageView) this.p0).getDrawable();
    }

    @Override // com.bumptech.glide.request.k.r, com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    public void c(@Nullable Drawable drawable) {
        super.c(drawable);
        Animatable animatable = this.x0;
        if (animatable != null) {
            animatable.stop();
        }
        c((j<Z>) null);
        d(drawable);
    }

    @Override // com.bumptech.glide.request.l.f.a
    public void d(Drawable drawable) {
        ((ImageView) this.p0).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.manager.i
    public void onStart() {
        Animatable animatable = this.x0;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.k.b, com.bumptech.glide.manager.i
    public void onStop() {
        Animatable animatable = this.x0;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Deprecated
    public j(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // com.bumptech.glide.request.k.r, com.bumptech.glide.request.k.b, com.bumptech.glide.request.k.p
    public void b(@Nullable Drawable drawable) {
        super.b(drawable);
        c((j<Z>) null);
        d(drawable);
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@NonNull Z z, @Nullable f<? super Z> fVar) {
        if (fVar == null || !fVar.a(z, this)) {
            c((j<Z>) z);
        } else {
            b((j<Z>) z);
        }
    }

    private void b(@Nullable Z z) {
        if (z instanceof Animatable) {
            this.x0 = (Animatable) z;
            this.x0.start();
            return;
        }
        this.x0 = null;
    }

    private void c(@Nullable Z z) {
        a((j<Z>) z);
        b((j<Z>) z);
    }
}
