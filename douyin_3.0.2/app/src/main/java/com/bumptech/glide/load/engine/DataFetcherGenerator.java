package com.bumptech.glide.load.engine;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p135a.DataFetcher;

/* renamed from: com.bumptech.glide.load.engine.f */
/* loaded from: classes.dex */
interface DataFetcherGenerator {

    /* compiled from: DataFetcherGenerator.java */
    /* renamed from: com.bumptech.glide.load.engine.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC1886a {
        /* renamed from: a */
        void mo24800a(Key cVar, Exception exc, DataFetcher<?> dVar, DataSource dataSource);

        /* renamed from: a */
        void mo24799a(Key cVar, @Nullable Object obj, DataFetcher<?> dVar, DataSource dataSource, Key cVar2);

        /* renamed from: c */
        void mo24795c();
    }

    /* renamed from: a */
    boolean mo24804a();

    /* renamed from: b */
    void mo24797b();
}
