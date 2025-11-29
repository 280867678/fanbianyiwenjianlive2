package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes.dex */
public interface MemoryCache {

    /* loaded from: classes.dex */
    public interface ResourceRemovedListener {
        /* renamed from: a */
        void mo32732a(@NonNull Resource<?> resource);
    }

    @Nullable
    /* renamed from: a */
    Resource<?> mo32730a(@NonNull Key key);

    @Nullable
    /* renamed from: a */
    Resource<?> mo32729a(@NonNull Key key, @Nullable Resource<?> resource);

    /* renamed from: a */
    void mo32731a();

    /* renamed from: a */
    void mo32728a(@NonNull ResourceRemovedListener resourceRemovedListener);

    /* renamed from: b */
    long mo32727b();

    /* renamed from: c */
    long mo32726c();

    void trimMemory(int i);
}
