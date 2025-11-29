package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.C2281l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.g */
/* loaded from: classes.dex */
public class BitmapResource implements Initializable, Resource<Bitmap> {

    /* renamed from: a */
    private final Bitmap f13933a;

    /* renamed from: b */
    private final BitmapPool f13934b;

    @Nullable
    /* renamed from: a */
    public static BitmapResource m27820a(@Nullable Bitmap bitmap, @NonNull BitmapPool eVar) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, eVar);
    }

    public BitmapResource(@NonNull Bitmap bitmap, @NonNull BitmapPool eVar) {
        this.f13933a = (Bitmap) C2280k.m27321a(bitmap, "Bitmap must not be null");
        this.f13934b = (BitmapPool) C2280k.m27321a(eVar, "BitmapPool must not be null");
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Bitmap> mo27701c() {
        return Bitmap.class;
    }

    @NonNull
    /* renamed from: b */
    public Bitmap mo27750d() {
        return this.f13933a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo27700e() {
        return C2281l.m27299b(this.f13933a);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo27699f() {
        this.f13934b.mo27773a(this.f13933a);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo27702a() {
        this.f13933a.prepareToDraw();
    }
}
