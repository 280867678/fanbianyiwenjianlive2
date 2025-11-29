package com.bumptech.glide.load.resource.p154e;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p150a.BytesResource;
import java.io.ByteArrayOutputStream;

/* renamed from: com.bumptech.glide.load.resource.e.a */
/* loaded from: classes.dex */
public class BitmapBytesTranscoder implements ResourceTranscoder<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f14063a;

    /* renamed from: b */
    private final int f14064b;

    public BitmapBytesTranscoder() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public BitmapBytesTranscoder(@NonNull Bitmap.CompressFormat compressFormat, int i) {
        this.f14063a = compressFormat;
        this.f14064b = i;
    }

    @Override // com.bumptech.glide.load.resource.p154e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<byte[]> mo27658a(@NonNull Resource<Bitmap> uVar, @NonNull Options fVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        uVar.mo27750d().compress(this.f14063a, this.f14064b, byteArrayOutputStream);
        uVar.mo27699f();
        return new BytesResource(byteArrayOutputStream.toByteArray());
    }
}
