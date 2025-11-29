package com.bumptech.glide.request.p156b;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.b.a */
/* loaded from: classes.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    private final TransitionFactory<Drawable> f14237a;

    /* renamed from: a */
    protected abstract Bitmap mo27477a(R r);

    public BitmapContainerTransitionFactory(TransitionFactory<Drawable> gVar) {
        this.f14237a = gVar;
    }

    @Override // com.bumptech.glide.request.p156b.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo27467a(DataSource dataSource, boolean z) {
        return new C2255a(this.f14237a.mo27467a(dataSource, z));
    }

    /* compiled from: BitmapContainerTransitionFactory.java */
    /* renamed from: com.bumptech.glide.request.b.a$a */
    /* loaded from: classes.dex */
    private final class C2255a implements Transition<R> {

        /* renamed from: b */
        private final Transition<Drawable> f14239b;

        C2255a(Transition<Drawable> fVar) {
            this.f14239b = fVar;
        }

        @Override // com.bumptech.glide.request.p156b.Transition
        /* renamed from: a */
        public boolean mo27465a(R r, Transition.AbstractC2258a aVar) {
            return this.f14239b.mo27465a(new BitmapDrawable(aVar.m27468j().getResources(), BitmapContainerTransitionFactory.this.mo27477a(r)), aVar);
        }
    }
}
