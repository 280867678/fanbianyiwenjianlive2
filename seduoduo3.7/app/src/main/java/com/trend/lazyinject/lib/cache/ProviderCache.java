package com.trend.lazyinject.lib.cache;

import com.trend.lazyinject.lib.provider.IProvider;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class ProviderCache {

    /* renamed from: a */
    public Map<Type, IProvider> f33958a = new ConcurrentHashMap();
}
