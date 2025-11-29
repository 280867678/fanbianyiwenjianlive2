package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;

/* loaded from: classes.dex */
public interface DataRewinder<T> {

    /* loaded from: classes.dex */
    public interface Factory<T> {
        @NonNull
        /* renamed from: a */
        DataRewinder<T> mo32452a(@NonNull T t);

        @NonNull
        /* renamed from: a */
        Class<T> mo32453a();
    }

    @NonNull
    /* renamed from: a */
    T mo32455a() throws IOException;

    /* renamed from: b */
    void mo32454b();
}
