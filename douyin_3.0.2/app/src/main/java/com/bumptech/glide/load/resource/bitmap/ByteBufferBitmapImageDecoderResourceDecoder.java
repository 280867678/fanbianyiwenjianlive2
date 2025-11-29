package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;
import java.nio.ByteBuffer;

@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.k */
/* loaded from: classes.dex */
public final class ByteBufferBitmapImageDecoderResourceDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final BitmapImageDecoderResourceDecoder f12192a = new BitmapImageDecoderResourceDecoder();

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull ByteBuffer byteBuffer, @NonNull Options fVar) throws IOException {
        return true;
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo24533a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull Options fVar) throws IOException {
        return this.f12192a.mo24533a(ImageDecoder.createSource(byteBuffer), i, i2, fVar);
    }
}
