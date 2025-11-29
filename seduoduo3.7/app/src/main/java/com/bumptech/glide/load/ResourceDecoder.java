package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* loaded from: classes.dex */
public interface ResourceDecoder<T, Z> {
    @Nullable
    /* renamed from: a */
    Resource<Z> mo32372a(@NonNull T t, int i, int i2, @NonNull Options options) throws IOException;

    /* renamed from: a */
    boolean mo32371a(@NonNull T t, @NonNull Options options) throws IOException;
}
