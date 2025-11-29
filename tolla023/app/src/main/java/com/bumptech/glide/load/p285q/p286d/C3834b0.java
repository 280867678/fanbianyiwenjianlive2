package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4030k;

/* renamed from: com.bumptech.glide.load.q.d.b0 */
/* loaded from: classes.dex */
public final class C3834b0 implements AbstractC3617l<Bitmap, Bitmap> {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.b0$a */
    /* loaded from: classes.dex */
    public static final class C3835a implements AbstractC3731v<Bitmap> {

        /* renamed from: a */
        private final Bitmap f14720a;

        C3835a(Bitmap bitmap) {
            this.f14720a = bitmap;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: a */
        public Bitmap get() {
            return this.f14720a;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: c */
        public Class<Bitmap> mo14280c() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public int getSize() {
            return C4030k.m13863h(this.f14720a);
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public void recycle() {
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(Bitmap bitmap, int i, int i2, C3615j c3615j) {
        return new C3835a(bitmap);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(Bitmap bitmap, C3615j c3615j) {
        return true;
    }
}
