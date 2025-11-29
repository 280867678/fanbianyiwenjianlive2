package com.bumptech.glide.load.resource.p151b;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.p156b.DrawableCrossFadeFactory;
import com.bumptech.glide.request.p156b.TransitionFactory;

/* renamed from: com.bumptech.glide.load.resource.b.c */
/* loaded from: classes.dex */
public final class DrawableTransitionOptions extends TransitionOptions<DrawableTransitionOptions, Drawable> {
    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m27905a() {
        return new DrawableTransitionOptions().m27897e();
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m27904a(int i) {
        return new DrawableTransitionOptions().m27898c(i);
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m27902a(@NonNull DrawableCrossFadeFactory cVar) {
        return new DrawableTransitionOptions().m27899b(cVar);
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m27903a(@NonNull DrawableCrossFadeFactory.C2256a aVar) {
        return new DrawableTransitionOptions().m27900b(aVar);
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m27901a(@NonNull TransitionFactory<Drawable> gVar) {
        return new DrawableTransitionOptions().m28461b(gVar);
    }

    @NonNull
    /* renamed from: e */
    public DrawableTransitionOptions m27897e() {
        return m27900b(new DrawableCrossFadeFactory.C2256a());
    }

    @NonNull
    /* renamed from: c */
    public DrawableTransitionOptions m27898c(int i) {
        return m27900b(new DrawableCrossFadeFactory.C2256a(i));
    }

    @NonNull
    /* renamed from: b */
    public DrawableTransitionOptions m27899b(@NonNull DrawableCrossFadeFactory cVar) {
        return m28461b((TransitionFactory) cVar);
    }

    @NonNull
    /* renamed from: b */
    public DrawableTransitionOptions m27900b(@NonNull DrawableCrossFadeFactory.C2256a aVar) {
        return m27899b(aVar.m27475a());
    }
}
