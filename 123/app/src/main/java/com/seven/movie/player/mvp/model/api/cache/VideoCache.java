package com.seven.movie.player.mvp.model.api.cache;

import io.reactivex.Observable;
import io.rx_cache2.DynamicKey;
import io.rx_cache2.EvictProvider;
import io.rx_cache2.LifeCache;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public interface VideoCache {
    @LifeCache(duration = 1, timeUnit = TimeUnit.DAYS)
    String getQueryHomePage(DynamicKey dynamicKey);

    @LifeCache(duration = 1, timeUnit = TimeUnit.DAYS)
    void putQueryHomePage(String str, DynamicKey dynamicKey, EvictProvider evictProvider);

    @LifeCache(duration = 1, timeUnit = TimeUnit.DAYS)
    Observable<String> recommendType(Observable<String> observable, DynamicKey dynamicKey, EvictProvider evictProvider);
}
