package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public interface Target<R> extends LifecycleListener {
    /* renamed from: a */
    void mo32150a(@Nullable Drawable drawable);

    /* renamed from: a */
    void mo32149a(@Nullable Request request);

    /* renamed from: a */
    void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback);

    /* renamed from: a */
    void mo32050a(@NonNull R r, @Nullable Transition<? super R> transition);

    /* renamed from: b */
    void mo32146b(@Nullable Drawable drawable);

    /* renamed from: b */
    void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback);

    @Nullable
    /* renamed from: c */
    Request mo32144c();

    /* renamed from: c */
    void mo32049c(@Nullable Drawable drawable);
}
