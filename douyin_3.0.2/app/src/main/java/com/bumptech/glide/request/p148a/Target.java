package com.bumptech.glide.request.p148a;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.a.p */
/* loaded from: classes.dex */
public interface Target<R> extends LifecycleListener {

    /* renamed from: c */
    public static final int f12470c = Integer.MIN_VALUE;

    @Nullable
    /* renamed from: a */
    Request mo24330a();

    /* renamed from: a */
    void mo24329a(@Nullable Drawable drawable);

    /* renamed from: a */
    void mo24328a(@NonNull SizeReadyCallback oVar);

    /* renamed from: a */
    void mo24327a(@Nullable Request dVar);

    /* renamed from: a */
    void mo7619a(@NonNull R r, @Nullable Transition<? super R> fVar);

    /* renamed from: b */
    void mo24158b(@Nullable Drawable drawable);

    /* renamed from: b */
    void mo24324b(@NonNull SizeReadyCallback oVar);

    /* renamed from: c */
    void mo24322c(@Nullable Drawable drawable);
}
