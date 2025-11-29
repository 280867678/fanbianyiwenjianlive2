package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.l;

/* compiled from: UnitBitmapDecoder.java */
/* loaded from: classes.dex */
public final class f0 implements g<Bitmap, Bitmap> {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnitBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static final class a implements u<Bitmap> {
        private final Bitmap o0;

        a(@NonNull Bitmap bitmap) {
            this.o0 = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.u
        public int a() {
            return l.a(this.o0);
        }

        @Override // com.bumptech.glide.load.engine.u
        @NonNull
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.u
        public void recycle() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.load.engine.u
        @NonNull
        public Bitmap get() {
            return this.o0;
        }
    }

    public boolean a(@NonNull Bitmap bitmap, @NonNull f fVar) {
        return true;
    }

    public u<Bitmap> a(@NonNull Bitmap bitmap, int i, int i2, @NonNull f fVar) {
        return new a(bitmap);
    }
}
