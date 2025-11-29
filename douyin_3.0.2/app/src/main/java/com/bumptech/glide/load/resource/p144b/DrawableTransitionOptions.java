package com.bumptech.glide.load.resource.p144b;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.p149b.DrawableCrossFadeFactory;
import com.bumptech.glide.request.p149b.TransitionFactory;

/* renamed from: com.bumptech.glide.load.resource.b.c */
/* loaded from: classes.dex */
public final class DrawableTransitionOptions extends TransitionOptions<DrawableTransitionOptions, Drawable> {
    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m24772a() {
        return new DrawableTransitionOptions().m24764e();
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m24771a(int i) {
        return new DrawableTransitionOptions().m24765c(i);
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m24769a(@NonNull DrawableCrossFadeFactory cVar) {
        return new DrawableTransitionOptions().m24766b(cVar);
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m24770a(@NonNull DrawableCrossFadeFactory.C1971a aVar) {
        return new DrawableTransitionOptions().m24767b(aVar);
    }

    @NonNull
    /* renamed from: a */
    public static DrawableTransitionOptions m24768a(@NonNull TransitionFactory<Drawable> gVar) {
        return new DrawableTransitionOptions().m25328b(gVar);
    }

    @NonNull
    /* renamed from: e */
    public DrawableTransitionOptions m24764e() {
        return m24767b(new DrawableCrossFadeFactory.C1971a());
    }

    @NonNull
    /* renamed from: c */
    public DrawableTransitionOptions m24765c(int i) {
        return m24767b(new DrawableCrossFadeFactory.C1971a(i));
    }

    @NonNull
    /* renamed from: b */
    public DrawableTransitionOptions m24766b(@NonNull DrawableCrossFadeFactory cVar) {
        return m25328b((TransitionFactory) cVar);
    }

    @NonNull
    /* renamed from: b */
    public DrawableTransitionOptions m24767b(@NonNull DrawableCrossFadeFactory.C1971a aVar) {
        return m24766b(aVar.m24342a());
    }
}
