package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {

    /* renamed from: a */
    public final int f12321a;

    /* renamed from: b */
    public final boolean f12322b;

    /* renamed from: c */
    public DrawableCrossFadeTransition f12323c;

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        public final int f12324a;

        public Builder() {
            this(300);
        }

        public Builder(int i) {
            this.f12324a = i;
        }
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    /* renamed from: a */
    public Transition<Drawable> mo32119a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return NoTransition.m32123a();
        }
        return m32125a();
    }

    /* renamed from: a */
    public final Transition<Drawable> m32125a() {
        if (this.f12323c == null) {
            this.f12323c = new DrawableCrossFadeTransition(this.f12321a, this.f12322b);
        }
        return this.f12323c;
    }
}
