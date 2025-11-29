package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C1996l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.af */
/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull Bitmap bitmap, @NonNull Options fVar) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo24533a(@NonNull Bitmap bitmap, int i, int i2, @NonNull Options fVar) {
        return new C1933a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnitBitmapDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.af$a */
    /* loaded from: classes.dex */
    public static final class C1933a implements Resource<Bitmap> {

        /* renamed from: a */
        private final Bitmap f12165a;

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: f */
        public void mo24566f() {
        }

        C1933a(@NonNull Bitmap bitmap) {
            this.f12165a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        @NonNull
        /* renamed from: c */
        public Class<Bitmap> mo24568c() {
            return Bitmap.class;
        }

        @NonNull
        /* renamed from: a */
        public Bitmap mo24617d() {
            return this.f12165a;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: e */
        public int mo24567e() {
            return C1996l.m24166b(this.f12165a);
        }
    }
}
