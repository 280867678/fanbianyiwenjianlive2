package com.seven.movie.net.app;

import android.content.Context;
import com.jess.arms.p047di.module.ClientModule;
import io.rx_cache2.internal.RxCache;

/* compiled from: lambda */
/* renamed from: com.seven.movie.net.app.-$$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY  reason: invalid class name */
/* loaded from: classes14.dex */
public final /* synthetic */ class $$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY implements ClientModule.RxCacheConfiguration {
    public static final /* synthetic */ $$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY INSTANCE = new $$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY();

    private /* synthetic */ $$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY() {
    }

    @Override // com.jess.arms.p047di.module.ClientModule.RxCacheConfiguration
    public final RxCache configRxCache(Context context, RxCache.Builder builder) {
        return builder.useExpiredDataIfLoaderNotAvailable(true);
    }
}
