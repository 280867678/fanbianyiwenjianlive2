package com.bumptech.glide.request.k;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.d;

/* compiled from: BaseTarget.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class b<Z> implements p<Z> {
    private d o0;

    @Override // com.bumptech.glide.manager.i
    public void a() {
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@Nullable d dVar) {
        this.o0 = dVar;
    }

    @Override // com.bumptech.glide.request.k.p
    public void b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.k.p
    @Nullable
    public d c() {
        return this.o0;
    }

    @Override // com.bumptech.glide.request.k.p
    public void c(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }
}
