package com.bumptech.glide.load.p252d.p258f;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p252d.p254b.BytesResource;
import java.io.ByteArrayOutputStream;

/* renamed from: com.bumptech.glide.load.d.f.a */
/* loaded from: classes.dex */
public class BitmapBytesTranscoder implements ResourceTranscoder<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f14329a;

    /* renamed from: b */
    private final int f14330b;

    public BitmapBytesTranscoder() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public BitmapBytesTranscoder(Bitmap.CompressFormat compressFormat, int i) {
        this.f14329a = compressFormat;
        this.f14330b = i;
    }

    @Override // com.bumptech.glide.load.p252d.p258f.ResourceTranscoder
    /* renamed from: a */
    public Resource<byte[]> mo10491a(Resource<Bitmap> vVar, Options jVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        vVar.mo10575d().compress(this.f14329a, this.f14330b, byteArrayOutputStream);
        vVar.mo10527f();
        return new BytesResource(byteArrayOutputStream.toByteArray());
    }
}
