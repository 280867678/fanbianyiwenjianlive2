package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.IOException;

/* compiled from: ParcelFileDescriptorBitmapDecoder.java */
@RequiresApi(21)
/* loaded from: classes.dex */
public final class y implements g<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final o f4141a;

    public y(o oVar) {
        this.f4141a = oVar;
    }

    public boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull f fVar) {
        return this.f4141a.a(parcelFileDescriptor);
    }

    @Nullable
    public u<Bitmap> a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull f fVar) throws IOException {
        return this.f4141a.a(parcelFileDescriptor, i, i2, fVar);
    }
}
