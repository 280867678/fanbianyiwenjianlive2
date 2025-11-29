package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.h;
import java.io.File;

/* compiled from: BitmapDrawableEncoder.java */
/* loaded from: classes.dex */
public class b implements h<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final e f4078a;

    /* renamed from: b  reason: collision with root package name */
    private final h<Bitmap> f4079b;

    public b(e eVar, h<Bitmap> hVar) {
        this.f4078a = eVar;
        this.f4079b = hVar;
    }

    public boolean a(@NonNull u<BitmapDrawable> uVar, @NonNull File file, @NonNull f fVar) {
        return this.f4079b.a(new g(uVar.get().getBitmap(), this.f4078a), file, fVar);
    }

    @Override // com.bumptech.glide.load.h
    @NonNull
    public EncodeStrategy a(@NonNull f fVar) {
        return this.f4079b.a(fVar);
    }
}
