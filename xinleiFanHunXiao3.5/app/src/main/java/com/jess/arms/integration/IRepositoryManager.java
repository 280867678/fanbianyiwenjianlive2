package com.jess.arms.integration;

import android.content.Context;
import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public interface IRepositoryManager {
    void clearAllCache();

    @NonNull
    Context getContext();

    @NonNull
    <T> T obtainCacheService(@NonNull Class<T> cls);

    @NonNull
    <T> T obtainRetrofitService(@NonNull Class<T> cls);
}
