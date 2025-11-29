package com.bumptech.glide.load.resource.p154e;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;

/* renamed from: com.bumptech.glide.load.resource.e.g */
/* loaded from: classes.dex */
public class UnitTranscoder<Z> implements ResourceTranscoder<Z, Z> {

    /* renamed from: a */
    private static final UnitTranscoder<?> f14073a = new UnitTranscoder<>();

    @Override // com.bumptech.glide.load.resource.p154e.ResourceTranscoder
    @Nullable
    /* renamed from: a */
    public Resource<Z> mo27658a(@NonNull Resource<Z> uVar, @NonNull Options fVar) {
        return uVar;
    }

    /* renamed from: a */
    public static <Z> ResourceTranscoder<Z, Z> m27659a() {
        return f14073a;
    }
}
