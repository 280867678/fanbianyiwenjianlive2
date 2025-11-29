package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.l.e.e;

/* compiled from: ResourceBitmapDecoder.java */
/* loaded from: classes.dex */
public class a0 implements g<Uri, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final e f4076a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f4077b;

    public a0(e eVar, com.bumptech.glide.load.engine.z.e eVar2) {
        this.f4076a = eVar;
        this.f4077b = eVar2;
    }

    public boolean a(@NonNull Uri uri, @NonNull f fVar) {
        return "android.resource".equals(uri.getScheme());
    }

    @Nullable
    public u<Bitmap> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        u<Drawable> a2 = this.f4076a.a(uri, i, i2, fVar);
        if (a2 == null) {
            return null;
        }
        return p.a(this.f4077b, a2.get(), i, i2);
    }
}
