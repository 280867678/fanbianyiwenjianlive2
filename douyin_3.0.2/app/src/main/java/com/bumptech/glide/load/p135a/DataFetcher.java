package com.bumptech.glide.load.p135a;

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
    public interface AbstractC1760a<T> {
        /* renamed from: a */
        void mo24793a(@NonNull Exception exc);

        /* renamed from: a */
        void mo24792a(@Nullable T t);
    }

    @NonNull
    /* renamed from: a */
    Class<T> mo9397a();

    /* renamed from: a */
    void mo9396a(@NonNull Priority priority, @NonNull AbstractC1760a<? super T> aVar);

    /* renamed from: b */
    void mo9395b();

    /* renamed from: c */
    void mo9394c();

    @NonNull
    /* renamed from: d */
    DataSource mo9393d();
}
