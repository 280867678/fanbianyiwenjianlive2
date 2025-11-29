package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes.dex */
public interface DataFetcher<T> {

    /* loaded from: classes.dex */
    public interface DataCallback<T> {
        /* renamed from: a */
        void mo32636a(@NonNull Exception exc);

        /* renamed from: a */
        void mo32635a(@Nullable T t);
    }

    @NonNull
    /* renamed from: a */
    Class<T> mo14519a();

    /* renamed from: a */
    void mo14518a(@NonNull Priority priority, @NonNull DataCallback<? super T> dataCallback);

    /* renamed from: b */
    void mo14517b();

    void cancel();

    @NonNull
    DataSource getDataSource();
}
