package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Util;

/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class NonOwnedBitmapResource implements Resource<Bitmap> {

        /* renamed from: a */
        public final Bitmap f12041a;

        public NonOwnedBitmapResource(@NonNull Bitmap bitmap) {
            this.f12041a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: a */
        public void mo32404a() {
        }

        @Override // com.bumptech.glide.load.engine.Resource
        @NonNull
        /* renamed from: b */
        public Class<Bitmap> mo32403b() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        public int getSize() {
            return Util.m32069a(this.f12041a);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.load.engine.Resource
        @NonNull
        public Bitmap get() {
            return this.f12041a;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull Bitmap bitmap, @NonNull Options options) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo32372a(@NonNull Bitmap bitmap, int i, int i2, @NonNull Options options) {
        return new NonOwnedBitmapResource(bitmap);
    }
}
