package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3939k;

/* renamed from: com.bumptech.glide.load.q.d.b0 */
/* loaded from: classes.dex */
public final class C3743b0 implements AbstractC3526l<Bitmap, Bitmap> {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.b0$a */
    /* loaded from: classes.dex */
    public static final class C3744a implements AbstractC3640v<Bitmap> {

        /* renamed from: a */
        private final Bitmap f14541a;

        C3744a(Bitmap bitmap) {
            this.f14541a = bitmap;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: a */
        public Bitmap get() {
            return this.f14541a;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: c */
        public Class<Bitmap> mo6930c() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public int getSize() {
            return C3939k.m17448h(this.f14541a);
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public void recycle() {
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(Bitmap bitmap, int i, int i2, C3524j c3524j) {
        return new C3744a(bitmap);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(Bitmap bitmap, C3524j c3524j) {
        return true;
    }
}
