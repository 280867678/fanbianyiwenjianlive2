package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.util.k;
import com.bumptech.glide.util.l;

/* compiled from: BitmapResource.java */
/* loaded from: classes.dex */
public class g implements u<Bitmap>, q {
    private final Bitmap o0;
    private final e p0;

    public g(@NonNull Bitmap bitmap, @NonNull e eVar) {
        this.o0 = (Bitmap) k.a(bitmap, "Bitmap must not be null");
        this.p0 = (e) k.a(eVar, "BitmapPool must not be null");
    }

    @Nullable
    public static g a(@Nullable Bitmap bitmap, @NonNull e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new g(bitmap, eVar);
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.q
    public void c() {
        this.o0.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    public void recycle() {
        this.p0.a(this.o0);
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return l.a(this.o0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Bitmap get() {
        return this.o0;
    }
}
