package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.g */
/* loaded from: classes.dex */
public interface ResourceDecoder<T, Z> {
    @Nullable
    /* renamed from: a */
    Resource<Z> mo24533a(@NonNull T t, int i, int i2, @NonNull Options fVar) throws IOException;

    /* renamed from: a */
    boolean mo24532a(@NonNull T t, @NonNull Options fVar) throws IOException;
}
