package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3957k;

/* renamed from: com.bumptech.glide.load.q.d.b0 */
/* loaded from: classes.dex */
public final class C3761b0 implements AbstractC3544l<Bitmap, Bitmap> {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.q.d.b0$a */
    /* loaded from: classes.dex */
    public static final class C3762a implements AbstractC3658v<Bitmap> {

        /* renamed from: a */
        private final Bitmap f14547a;

        C3762a(Bitmap bitmap) {
            this.f14547a = bitmap;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: a */
        public Bitmap get() {
            return this.f14547a;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: c */
        public Class<Bitmap> mo13369c() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public int getSize() {
            return C3957k.m12952h(this.f14547a);
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public void recycle() {
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(Bitmap bitmap, int i, int i2, C3542j c3542j) {
        return new C3762a(bitmap);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(Bitmap bitmap, C3542j c3542j) {
        return true;
    }
}
