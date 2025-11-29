package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.io.InputStream;

@RequiresApi(api = 28)
/* renamed from: com.bumptech.glide.load.resource.bitmap.w */
/* loaded from: classes.dex */
public final class InputStreamBitmapImageDecoderResourceDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    private final BitmapImageDecoderResourceDecoder f13991a = new BitmapImageDecoderResourceDecoder();

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull InputStream inputStream, @NonNull Options fVar) throws IOException {
        return true;
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo27666a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options fVar) throws IOException {
        return this.f13991a.mo27666a(ImageDecoder.createSource(ByteBufferUtil.m27385a(inputStream)), i, i2, fVar);
    }
}
