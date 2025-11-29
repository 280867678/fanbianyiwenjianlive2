package com.bumptech.glide.load.l.h;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.bitmap.g;

/* compiled from: DrawableBytesTranscoder.java */
/* loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final e f4056a;

    /* renamed from: b  reason: collision with root package name */
    private final e<Bitmap, byte[]> f4057b;

    /* renamed from: c  reason: collision with root package name */
    private final e<com.bumptech.glide.load.l.g.c, byte[]> f4058c;

    public c(@NonNull e eVar, @NonNull e<Bitmap, byte[]> eVar2, @NonNull e<com.bumptech.glide.load.l.g.c, byte[]> eVar3) {
        this.f4056a = eVar;
        this.f4057b = eVar2;
        this.f4058c = eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    private static u<com.bumptech.glide.load.l.g.c> a(@NonNull u<Drawable> uVar) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.l.h.e
    @Nullable
    public u<byte[]> a(@NonNull u<Drawable> uVar, @NonNull f fVar) {
        Drawable drawable = uVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f4057b.a(g.a(((BitmapDrawable) drawable).getBitmap(), this.f4056a), fVar);
        }
        if (drawable instanceof com.bumptech.glide.load.l.g.c) {
            return this.f4058c.a(a(uVar), fVar);
        }
        return null;
    }
}
