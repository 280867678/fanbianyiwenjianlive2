package com.bumptech.glide.load.p252d.p258f;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p252d.p254b.BytesResource;
import com.bumptech.glide.load.p252d.p257e.GifDrawable;
import com.bumptech.glide.p241g.ByteBufferUtil;

/* renamed from: com.bumptech.glide.load.d.f.d */
/* loaded from: classes.dex */
public class GifDrawableBytesTranscoder implements ResourceTranscoder<GifDrawable, byte[]> {
    @Override // com.bumptech.glide.load.p252d.p258f.ResourceTranscoder
    /* renamed from: a */
    public Resource<byte[]> mo10491a(Resource<GifDrawable> vVar, Options jVar) {
        return new BytesResource(ByteBufferUtil.m11259a(vVar.mo10575d().m10543c()));
    }
}
