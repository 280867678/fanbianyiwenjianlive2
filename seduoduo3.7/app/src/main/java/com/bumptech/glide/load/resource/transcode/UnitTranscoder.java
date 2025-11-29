package com.bumptech.glide.load.resource.transcode;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes.dex */
public class UnitTranscoder<Z> implements ResourceTranscoder<Z, Z> {

    /* renamed from: a */
    public static final UnitTranscoder<?> f12118a = new UnitTranscoder<>();

    /* renamed from: a */
    public static <Z> ResourceTranscoder<Z, Z> m32365a() {
        return f12118a;
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<Z> mo32364a(@NonNull Resource<Z> resource, @NonNull Options options) {
        return resource;
    }
}
