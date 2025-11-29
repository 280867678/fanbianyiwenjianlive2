package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.p156b.BitmapTransitionFactory;
import com.bumptech.glide.request.p156b.DrawableCrossFadeFactory;
import com.bumptech.glide.request.p156b.TransitionFactory;

/* renamed from: com.bumptech.glide.load.resource.bitmap.i */
/* loaded from: classes.dex */
public final class BitmapTransitionOptions extends TransitionOptions<BitmapTransitionOptions, Bitmap> {
    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m27818a() {
        return new BitmapTransitionOptions().m27808e();
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m27817a(int i) {
        return new BitmapTransitionOptions().m27811c(i);
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m27815a(@NonNull DrawableCrossFadeFactory cVar) {
        return new BitmapTransitionOptions().m27812b(cVar);
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m27816a(@NonNull DrawableCrossFadeFactory.C2256a aVar) {
        return new BitmapTransitionOptions().m27813b(aVar);
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m27814a(@NonNull TransitionFactory<Drawable> gVar) {
        return new BitmapTransitionOptions().m27809d(gVar);
    }

    @NonNull
    /* renamed from: c */
    public static BitmapTransitionOptions m27810c(@NonNull TransitionFactory<Bitmap> gVar) {
        return new BitmapTransitionOptions().m28461b(gVar);
    }

    @NonNull
    /* renamed from: e */
    public BitmapTransitionOptions m27808e() {
        return m27813b(new DrawableCrossFadeFactory.C2256a());
    }

    @NonNull
    /* renamed from: c */
    public BitmapTransitionOptions m27811c(int i) {
        return m27813b(new DrawableCrossFadeFactory.C2256a(i));
    }

    @NonNull
    /* renamed from: b */
    public BitmapTransitionOptions m27812b(@NonNull DrawableCrossFadeFactory cVar) {
        return m27809d(cVar);
    }

    @NonNull
    /* renamed from: d */
    public BitmapTransitionOptions m27809d(@NonNull TransitionFactory<Drawable> gVar) {
        return m28461b(new BitmapTransitionFactory(gVar));
    }

    @NonNull
    /* renamed from: b */
    public BitmapTransitionOptions m27813b(@NonNull DrawableCrossFadeFactory.C2256a aVar) {
        return m27809d(aVar.m27475a());
    }
}
