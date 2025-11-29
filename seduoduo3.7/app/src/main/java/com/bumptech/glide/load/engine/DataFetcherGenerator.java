package com.bumptech.glide.load.engine;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;

/* loaded from: classes.dex */
public interface DataFetcherGenerator {

    /* loaded from: classes.dex */
    public interface FetcherReadyCallback {
        /* renamed from: a */
        void mo32826a(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource);

        /* renamed from: a */
        void mo32825a(Key key, @Nullable Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2);

        /* renamed from: d */
        void mo32818d();
    }

    /* renamed from: a */
    boolean mo32827a();

    void cancel();
}
