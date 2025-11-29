package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorBitmapDecoder implements ResourceDecoder<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    public final Downsampler f12014a;

    public ParcelFileDescriptorBitmapDecoder(Downsampler downsampler) {
        this.f12014a = downsampler;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull Options options) {
        return this.f12014a.m32547a(parcelFileDescriptor);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo32372a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull Options options) throws IOException {
        return this.f12014a.m32546a(parcelFileDescriptor, i, i2, options);
    }
}
