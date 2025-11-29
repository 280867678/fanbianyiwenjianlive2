package com.bumptech.glide.request.k;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.i;
import com.bumptech.glide.request.d;
import com.bumptech.glide.request.l.f;

/* compiled from: Target.java */
/* loaded from: classes.dex */
public interface p<R> extends i {

    /* renamed from: c  reason: collision with root package name */
    public static final int f4202c = Integer.MIN_VALUE;

    void a(@Nullable Drawable drawable);

    void a(@Nullable d dVar);

    void a(@NonNull o oVar);

    void a(@NonNull R r, @Nullable f<? super R> fVar);

    void b(@Nullable Drawable drawable);

    void b(@NonNull o oVar);

    @Nullable
    d c();

    void c(@Nullable Drawable drawable);
}
