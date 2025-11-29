package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.util.k;

/* compiled from: LazyBitmapDrawableResource.java */
/* loaded from: classes.dex */
public final class x implements u<BitmapDrawable>, q {
    private final Resources o0;
    private final u<Bitmap> p0;

    private x(@NonNull Resources resources, @NonNull u<Bitmap> uVar) {
        this.o0 = (Resources) k.a(resources);
        this.p0 = (u) k.a(uVar);
    }

    @Deprecated
    public static x a(Context context, Bitmap bitmap) {
        return (x) a(context.getResources(), g.a(bitmap, c.a(context).d()));
    }

    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.q
    public void c() {
        u<Bitmap> uVar = this.p0;
        if (uVar instanceof q) {
            ((q) uVar).c();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    public void recycle() {
        this.p0.recycle();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.engine.u
    @NonNull
    public BitmapDrawable get() {
        return new BitmapDrawable(this.o0, this.p0.get());
    }

    @Deprecated
    public static x a(Resources resources, e eVar, Bitmap bitmap) {
        return (x) a(resources, g.a(bitmap, eVar));
    }

    @Nullable
    public static u<BitmapDrawable> a(@NonNull Resources resources, @Nullable u<Bitmap> uVar) {
        if (uVar == null) {
            return null;
        }
        return new x(resources, uVar);
    }

    @Override // com.bumptech.glide.load.engine.u
    public int a() {
        return this.p0.a();
    }
}
