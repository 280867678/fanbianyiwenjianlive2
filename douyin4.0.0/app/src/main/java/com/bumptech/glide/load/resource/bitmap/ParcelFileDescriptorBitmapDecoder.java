package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

@RequiresApi(21)
/* renamed from: com.bumptech.glide.load.resource.bitmap.y */
/* loaded from: classes.dex */
public final class ParcelFileDescriptorBitmapDecoder implements ResourceDecoder<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    private final Downsampler f13994a;

    public ParcelFileDescriptorBitmapDecoder(Downsampler oVar) {
        this.f13994a = oVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull Options fVar) {
        return this.f13994a.m27796a(parcelFileDescriptor);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo27666a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull Options fVar) throws IOException {
        return this.f13994a.m27795a(parcelFileDescriptor, i, i2, fVar);
    }
}
