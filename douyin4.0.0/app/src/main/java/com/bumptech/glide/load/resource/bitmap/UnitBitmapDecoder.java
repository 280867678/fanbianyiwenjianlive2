package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C2281l;

/* renamed from: com.bumptech.glide.load.resource.bitmap.af */
/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull Bitmap bitmap, @NonNull Options fVar) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo27666a(@NonNull Bitmap bitmap, int i, int i2, @NonNull Options fVar) {
        return new C2218a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnitBitmapDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.af$a */
    /* loaded from: classes.dex */
    public static final class C2218a implements Resource<Bitmap> {

        /* renamed from: a */
        private final Bitmap f13909a;

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: f */
        public void mo27699f() {
        }

        C2218a(@NonNull Bitmap bitmap) {
            this.f13909a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        @NonNull
        /* renamed from: c */
        public Class<Bitmap> mo27701c() {
            return Bitmap.class;
        }

        @NonNull
        /* renamed from: a */
        public Bitmap mo27750d() {
            return this.f13909a;
        }

        @Override // com.bumptech.glide.load.engine.Resource
        /* renamed from: e */
        public int mo27700e() {
            return C2281l.m27299b(this.f13909a);
        }
    }
}
