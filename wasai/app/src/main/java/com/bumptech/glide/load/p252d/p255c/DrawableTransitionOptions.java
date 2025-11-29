package com.bumptech.glide.load.p252d.p255c;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.p237e.p239b.DrawableCrossFadeFactory;
import com.bumptech.glide.p237e.p239b.TransitionFactory;

/* renamed from: com.bumptech.glide.load.d.c.c */
/* loaded from: classes.dex */
public final class DrawableTransitionOptions extends TransitionOptions<DrawableTransitionOptions, Drawable> {
    /* renamed from: a */
    public static DrawableTransitionOptions m10574a(int i) {
        return new DrawableTransitionOptions().m10571b(i);
    }

    /* renamed from: b */
    public DrawableTransitionOptions m10571b(int i) {
        return m10573a(new DrawableCrossFadeFactory.C2703a(i));
    }

    /* renamed from: a */
    public DrawableTransitionOptions m10572a(DrawableCrossFadeFactory aVar) {
        return m11120a((TransitionFactory) aVar);
    }

    /* renamed from: a */
    public DrawableTransitionOptions m10573a(DrawableCrossFadeFactory.C2703a aVar) {
        return m10572a(aVar.m11331a());
    }
}
