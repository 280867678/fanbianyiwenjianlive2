package com.bumptech.glide.request.p149b;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.b.a */
/* loaded from: classes.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    private final TransitionFactory<Drawable> f12493a;

    /* renamed from: a */
    protected abstract Bitmap mo24344a(R r);

    public BitmapContainerTransitionFactory(TransitionFactory<Drawable> gVar) {
        this.f12493a = gVar;
    }

    @Override // com.bumptech.glide.request.p149b.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo24334a(DataSource dataSource, boolean z) {
        return new C1970a(this.f12493a.mo24334a(dataSource, z));
    }

    /* compiled from: BitmapContainerTransitionFactory.java */
    /* renamed from: com.bumptech.glide.request.b.a$a */
    /* loaded from: classes.dex */
    private final class C1970a implements Transition<R> {

        /* renamed from: b */
        private final Transition<Drawable> f12495b;

        C1970a(Transition<Drawable> fVar) {
            this.f12495b = fVar;
        }

        @Override // com.bumptech.glide.request.p149b.Transition
        /* renamed from: a */
        public boolean mo24332a(R r, Transition.AbstractC1973a aVar) {
            return this.f12495b.mo24332a(new BitmapDrawable(aVar.m24335j().getResources(), BitmapContainerTransitionFactory.this.mo24344a(r)), aVar);
        }
    }
}
