package com.bumptech.glide.request.p155a;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.a.p */
/* loaded from: classes.dex */
public interface Target<R> extends LifecycleListener {

    /* renamed from: c */
    public static final int f14214c = Integer.MIN_VALUE;

    @Nullable
    /* renamed from: a */
    Request mo27463a();

    /* renamed from: a */
    void mo27462a(@Nullable Drawable drawable);

    /* renamed from: a */
    void mo27461a(@NonNull SizeReadyCallback oVar);

    /* renamed from: a */
    void mo27460a(@Nullable Request dVar);

    /* renamed from: a */
    void mo7038a(@NonNull R r, @Nullable Transition<? super R> fVar);

    /* renamed from: b */
    void mo7037b(@Nullable Drawable drawable);

    /* renamed from: b */
    void mo27457b(@NonNull SizeReadyCallback oVar);

    /* renamed from: c */
    void mo27455c(@Nullable Drawable drawable);
}
