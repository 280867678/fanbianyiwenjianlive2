package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.C1996l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.g */
/* loaded from: classes.dex */
public class BitmapResource implements Initializable, Resource<Bitmap> {

    /* renamed from: a */
    private final Bitmap f12189a;

    /* renamed from: b */
    private final BitmapPool f12190b;

    @Nullable
    /* renamed from: a */
    public static BitmapResource m24687a(@Nullable Bitmap bitmap, @NonNull BitmapPool eVar) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapResource(bitmap, eVar);
    }

    public BitmapResource(@NonNull Bitmap bitmap, @NonNull BitmapPool eVar) {
        this.f12189a = (Bitmap) C1995k.m24188a(bitmap, "Bitmap must not be null");
        this.f12190b = (BitmapPool) C1995k.m24188a(eVar, "BitmapPool must not be null");
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<Bitmap> mo24568c() {
        return Bitmap.class;
    }

    @NonNull
    /* renamed from: b */
    public Bitmap mo24617d() {
        return this.f12189a;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public int mo24567e() {
        return C1996l.m24166b(this.f12189a);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
        this.f12190b.mo24640a(this.f12189a);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    /* renamed from: a */
    public void mo24569a() {
        this.f12189a.prepareToDraw();
    }
}
