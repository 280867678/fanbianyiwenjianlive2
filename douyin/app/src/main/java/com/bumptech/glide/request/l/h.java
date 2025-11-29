package com.bumptech.glide.request.l;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.l.k;

/* compiled from: ViewAnimationFactory.java */
/* loaded from: classes.dex */
public class h<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final k.a f4220a;

    /* renamed from: b  reason: collision with root package name */
    private f<R> f4221b;

    /* compiled from: ViewAnimationFactory.java */
    /* loaded from: classes.dex */
    private static class a implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final Animation f4222a;

        a(Animation animation) {
            this.f4222a = animation;
        }

        @Override // com.bumptech.glide.request.l.k.a
        public Animation a(Context context) {
            return this.f4222a;
        }
    }

    /* compiled from: ViewAnimationFactory.java */
    /* loaded from: classes.dex */
    private static class b implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final int f4223a;

        b(int i) {
            this.f4223a = i;
        }

        @Override // com.bumptech.glide.request.l.k.a
        public Animation a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f4223a);
        }
    }

    public h(Animation animation) {
        this(new a(animation));
    }

    @Override // com.bumptech.glide.request.l.g
    public f<R> a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return e.a();
        }
        if (this.f4221b == null) {
            this.f4221b = new k(this.f4220a);
        }
        return this.f4221b;
    }

    public h(int i) {
        this(new b(i));
    }

    h(k.a aVar) {
        this.f4220a = aVar;
    }
}
