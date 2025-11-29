package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.p149b.BitmapTransitionFactory;
import com.bumptech.glide.request.p149b.DrawableCrossFadeFactory;
import com.bumptech.glide.request.p149b.TransitionFactory;

/* renamed from: com.bumptech.glide.load.resource.bitmap.i */
/* loaded from: classes.dex */
public final class BitmapTransitionOptions extends TransitionOptions<BitmapTransitionOptions, Bitmap> {
    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m24685a() {
        return new BitmapTransitionOptions().m24675e();
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m24684a(int i) {
        return new BitmapTransitionOptions().m24678c(i);
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m24682a(@NonNull DrawableCrossFadeFactory cVar) {
        return new BitmapTransitionOptions().m24679b(cVar);
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m24683a(@NonNull DrawableCrossFadeFactory.C1971a aVar) {
        return new BitmapTransitionOptions().m24680b(aVar);
    }

    @NonNull
    /* renamed from: a */
    public static BitmapTransitionOptions m24681a(@NonNull TransitionFactory<Drawable> gVar) {
        return new BitmapTransitionOptions().m24676d(gVar);
    }

    @NonNull
    /* renamed from: c */
    public static BitmapTransitionOptions m24677c(@NonNull TransitionFactory<Bitmap> gVar) {
        return new BitmapTransitionOptions().m25328b(gVar);
    }

    @NonNull
    /* renamed from: e */
    public BitmapTransitionOptions m24675e() {
        return m24680b(new DrawableCrossFadeFactory.C1971a());
    }

    @NonNull
    /* renamed from: c */
    public BitmapTransitionOptions m24678c(int i) {
        return m24680b(new DrawableCrossFadeFactory.C1971a(i));
    }

    @NonNull
    /* renamed from: b */
    public BitmapTransitionOptions m24679b(@NonNull DrawableCrossFadeFactory cVar) {
        return m24676d(cVar);
    }

    @NonNull
    /* renamed from: d */
    public BitmapTransitionOptions m24676d(@NonNull TransitionFactory<Drawable> gVar) {
        return m25328b(new BitmapTransitionFactory(gVar));
    }

    @NonNull
    /* renamed from: b */
    public BitmapTransitionOptions m24680b(@NonNull DrawableCrossFadeFactory.C1971a aVar) {
        return m24676d(aVar.m24342a());
    }
}
