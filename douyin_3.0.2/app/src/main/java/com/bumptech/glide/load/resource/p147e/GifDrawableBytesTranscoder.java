package com.bumptech.glide.load.resource.p147e;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p143a.BytesResource;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
import com.bumptech.glide.util.ByteBufferUtil;

/* renamed from: com.bumptech.glide.load.resource.e.d */
/* loaded from: classes.dex */
public class GifDrawableBytesTranscoder implements ResourceTranscoder<GifDrawable, byte[]> {
    @Override // com.bumptech.glide.load.resource.p147e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<byte[]> mo24525a(@NonNull Resource<GifDrawable> uVar, @NonNull Options fVar) {
        return new BytesResource(ByteBufferUtil.m24251a(uVar.mo24617d().m24585e()));
    }
}
