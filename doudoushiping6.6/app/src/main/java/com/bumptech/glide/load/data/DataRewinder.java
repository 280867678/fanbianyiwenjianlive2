package com.bumptech.glide.load.data;

import android.support.annotation.AbstractC0208af;
import java.io.IOException;

/* loaded from: classes3.dex */
public interface DataRewinder<T> {

    /* loaded from: classes3.dex */
    public interface Factory<T> {
        @AbstractC0208af
        DataRewinder<T> build(@AbstractC0208af T t);

        @AbstractC0208af
        Class<T> getDataClass();
    }

    void cleanup();

    @AbstractC0208af
    T rewindAndGet() throws IOException;
}
