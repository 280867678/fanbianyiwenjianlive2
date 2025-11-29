package com.bumptech.glide.request.l;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.l.f;

/* compiled from: BitmapContainerTransitionFactory.java */
/* loaded from: classes.dex */
public abstract class a<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final g<Drawable> f4207a;

    /* compiled from: BitmapContainerTransitionFactory.java */
    /* renamed from: com.bumptech.glide.request.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private final class C0158a implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        private final f<Drawable> f4208a;

        C0158a(f<Drawable> fVar) {
            this.f4208a = fVar;
        }

        @Override // com.bumptech.glide.request.l.f
        public boolean a(R r, f.a aVar) {
            return this.f4208a.a(new BitmapDrawable(aVar.getView().getResources(), a.this.a(r)), aVar);
        }
    }

    public a(g<Drawable> gVar) {
        this.f4207a = gVar;
    }

    protected abstract Bitmap a(R r);

    @Override // com.bumptech.glide.request.l.g
    public f<R> a(DataSource dataSource, boolean z) {
        return new C0158a(this.f4207a.a(dataSource, z));
    }
}
