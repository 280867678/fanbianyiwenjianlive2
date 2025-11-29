package com.bumptech.glide.load.p142a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* renamed from: com.bumptech.glide.load.a.d */
/* loaded from: classes.dex */
public interface DataFetcher<T> {

    /* compiled from: DataFetcher.java */
    /* renamed from: com.bumptech.glide.load.a.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2044a<T> {
        /* renamed from: a */
        void mo27926a(@NonNull Exception exc);

        /* renamed from: a */
        void mo27925a(@Nullable T t);
    }

    @NonNull
    /* renamed from: a */
    Class<T> mo11777a();

    /* renamed from: a */
    void mo11776a(@NonNull Priority priority, @NonNull AbstractC2044a<? super T> aVar);

    /* renamed from: b */
    void mo11775b();

    /* renamed from: c */
    void mo11774c();

    @NonNull
    /* renamed from: d */
    DataSource mo11773d();
}
