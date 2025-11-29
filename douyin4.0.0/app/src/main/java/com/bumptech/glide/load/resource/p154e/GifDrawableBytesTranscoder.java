package com.bumptech.glide.load.resource.p154e;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p150a.BytesResource;
import com.bumptech.glide.load.resource.p153d.GifDrawable;
import com.bumptech.glide.util.ByteBufferUtil;

/* renamed from: com.bumptech.glide.load.resource.e.d */
/* loaded from: classes.dex */
public class GifDrawableBytesTranscoder implements ResourceTranscoder<GifDrawable, byte[]> {
    @Override // com.bumptech.glide.load.resource.p154e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<byte[]> mo27658a(@NonNull Resource<GifDrawable> uVar, @NonNull Options fVar) {
        return new BytesResource(ByteBufferUtil.m27384a(uVar.mo27750d().m27718e()));
    }
}
