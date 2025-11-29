package com.bumptech.glide.request.k;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.d;
import com.bumptech.glide.util.l;

/* compiled from: CustomTarget.java */
/* loaded from: classes.dex */
public abstract class e<T> implements p<T> {
    private final int o0;
    private final int p0;
    @Nullable
    private d q0;

    public e() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.manager.i
    public void a() {
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.k.p
    public final void a(@Nullable d dVar) {
        this.q0 = dVar;
    }

    @Override // com.bumptech.glide.request.k.p
    public final void a(@NonNull o oVar) {
    }

    @Override // com.bumptech.glide.request.k.p
    public void b(@Nullable Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.k.p
    public final void b(@NonNull o oVar) {
        oVar.a(this.o0, this.p0);
    }

    @Override // com.bumptech.glide.request.k.p
    @Nullable
    public final d c() {
        return this.q0;
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }

    public e(int i, int i2) {
        if (l.b(i, i2)) {
            this.o0 = i;
            this.p0 = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
