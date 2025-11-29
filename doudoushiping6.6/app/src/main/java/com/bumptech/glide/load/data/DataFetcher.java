package com.bumptech.glide.load.data;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* loaded from: classes3.dex */
public interface DataFetcher<T> {

    /* loaded from: classes2.dex */
    public interface DataCallback<T> {
        void onDataReady(@AbstractC0209ag T t);

        void onLoadFailed(@AbstractC0208af Exception exc);
    }

    void cancel();

    void cleanup();

    @AbstractC0208af
    Class<T> getDataClass();

    @AbstractC0208af
    DataSource getDataSource();

    void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataCallback<? super T> dataCallback);
}
