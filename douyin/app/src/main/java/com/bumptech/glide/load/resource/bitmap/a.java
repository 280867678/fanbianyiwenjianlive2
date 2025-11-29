package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.k;
import java.io.IOException;

/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: classes.dex */
public class a<DataType> implements g<DataType, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final g<DataType, Bitmap> f4074a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f4075b;

    public a(Context context, g<DataType, Bitmap> gVar) {
        this(context.getResources(), gVar);
    }

    @Override // com.bumptech.glide.load.g
    public boolean a(@NonNull DataType datatype, @NonNull f fVar) throws IOException {
        return this.f4074a.a(datatype, fVar);
    }

    @Deprecated
    public a(Resources resources, e eVar, g<DataType, Bitmap> gVar) {
        this(resources, gVar);
    }

    @Override // com.bumptech.glide.load.g
    public u<BitmapDrawable> a(@NonNull DataType datatype, int i, int i2, @NonNull f fVar) throws IOException {
        return x.a(this.f4075b, this.f4074a.a(datatype, i, i2, fVar));
    }

    public a(@NonNull Resources resources, @NonNull g<DataType, Bitmap> gVar) {
        this.f4075b = (Resources) k.a(resources);
        this.f4074a = (g) k.a(gVar);
    }
}
