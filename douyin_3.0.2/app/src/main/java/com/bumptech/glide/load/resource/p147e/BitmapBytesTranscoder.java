package com.bumptech.glide.load.resource.p147e;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p143a.BytesResource;
import java.io.ByteArrayOutputStream;

/* renamed from: com.bumptech.glide.load.resource.e.a */
/* loaded from: classes.dex */
public class BitmapBytesTranscoder implements ResourceTranscoder<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f12319a;

    /* renamed from: b */
    private final int f12320b;

    public BitmapBytesTranscoder() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public BitmapBytesTranscoder(@NonNull Bitmap.CompressFormat compressFormat, int i) {
        this.f12319a = compressFormat;
        this.f12320b = i;
    }

    @Override // com.bumptech.glide.load.resource.p147e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<byte[]> mo24525a(@NonNull Resource<Bitmap> uVar, @NonNull Options fVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        uVar.mo24617d().compress(this.f12319a, this.f12320b, byteArrayOutputStream);
        uVar.mo24566f();
        return new BytesResource(byteArrayOutputStream.toByteArray());
    }
}
