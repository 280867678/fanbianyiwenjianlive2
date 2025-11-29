package com.seven.movie.net.app;

import android.content.Context;
import com.jess.arms.di.module.ClientModule.RxCacheConfiguration;
import io.rx_cache2.internal.RxCache;
import io.rx_cache2.internal.RxCache.Builder;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY implements RxCacheConfiguration {
    public static final /* synthetic */ -$$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY INSTANCE = new -$$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY();

    private /* synthetic */ -$$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY() {
    }

    public final RxCache configRxCache(Context context, Builder builder) {
        return builder.useExpiredDataIfLoaderNotAvailable(true);
    }
}
