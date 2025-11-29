package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.C2726k;

/* renamed from: com.bumptech.glide.load.d.a.x */
/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(Bitmap bitmap, Options jVar) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo10475a(Bitmap bitmap, int i, int i2, Options jVar) {
        return new C2884a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnitBitmapDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.a.x$a */
    /* loaded from: classes.dex */
    public static final class C2884a implements Resource<Bitmap> {

        /* renamed from: a */
        private final Bitmap f14264a;

        @Override // com.bumptech.glide.load.p245b.Resource
        /* renamed from: f */
        public void mo10527f() {
        }

        C2884a(Bitmap bitmap) {
            this.f14264a = bitmap;
        }

        @Override // com.bumptech.glide.load.p245b.Resource
        /* renamed from: c */
        public Class<Bitmap> mo10529c() {
            return Bitmap.class;
        }

        /* renamed from: a */
        public Bitmap mo10575d() {
            return this.f14264a;
        }

        @Override // com.bumptech.glide.load.p245b.Resource
        /* renamed from: e */
        public int mo10528e() {
            return C2726k.m11202a(this.f14264a);
        }
    }
}
