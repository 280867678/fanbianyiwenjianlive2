package com.bumptech.glide.load.engine.p140b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;

/* renamed from: com.bumptech.glide.load.engine.b.j */
/* loaded from: classes.dex */
public interface MemoryCache {

    /* compiled from: MemoryCache.java */
    /* renamed from: com.bumptech.glide.load.engine.b.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC1867a {
        /* renamed from: b */
        void mo24866b(@NonNull Resource<?> uVar);
    }

    /* renamed from: a */
    long mo25012a();

    @Nullable
    /* renamed from: a */
    Resource<?> mo25009a(@NonNull Key cVar);

    /* renamed from: a */
    void mo25011a(float f);

    /* renamed from: a */
    void mo25010a(int i);

    /* renamed from: a */
    void mo25008a(@NonNull AbstractC1867a aVar);

    /* renamed from: b */
    long mo25007b();

    @Nullable
    /* renamed from: b */
    Resource<?> mo25006b(@NonNull Key cVar, @Nullable Resource<?> uVar);

    /* renamed from: c */
    void mo25005c();
}
