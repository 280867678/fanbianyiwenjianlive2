package io.rx_cache2.internal;

import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.rx_cache2.ConfigProvider;
import io.rx_cache2.DynamicKey;
import io.rx_cache2.DynamicKeyGroup;
import io.rx_cache2.Encrypt;
import io.rx_cache2.EvictProvider;
import io.rx_cache2.Expirable;
import io.rx_cache2.LifeCache;
import io.rx_cache2.ProviderKey;
import io.rx_cache2.Reply;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

public final class ProxyTranslator {
    private final Map<Method, ConfigProvider> configProviderMethodCache = new HashMap();

    @Inject
    ProxyTranslator() {
    }

    ConfigProvider processMethod(Method method, Object[] objArr) {
        ConfigProvider loadConfigProviderMethod = loadConfigProviderMethod(method);
        return new ConfigProvider(loadConfigProviderMethod.getProviderKey(), null, loadConfigProviderMethod.getLifeTimeMillis(), loadConfigProviderMethod.requiredDetailedResponse(), loadConfigProviderMethod.isExpirable(), loadConfigProviderMethod.isEncrypted(), getDynamicKey(method, objArr), getDynamicKeyGroup(method, objArr), getLoaderObservable(method, objArr), evictProvider(method, objArr));
    }

    private String getProviderKey(Method method) {
        ProviderKey providerKey = (ProviderKey) method.getAnnotation(ProviderKey.class);
        if (providerKey != null) {
            return providerKey.value();
        }
        return method.getName();
    }

    private String getDynamicKey(Method method, Object[] objArr) {
        DynamicKey dynamicKey = (DynamicKey) getObjectFromMethodParam(method, DynamicKey.class, objArr);
        if (dynamicKey != null) {
            return dynamicKey.getDynamicKey().toString();
        }
        DynamicKeyGroup dynamicKeyGroup = (DynamicKeyGroup) getObjectFromMethodParam(method, DynamicKeyGroup.class, objArr);
        return dynamicKeyGroup != null ? dynamicKeyGroup.getDynamicKey().toString() : "";
    }

    private String getDynamicKeyGroup(Method method, Object[] objArr) {
        DynamicKeyGroup dynamicKeyGroup = (DynamicKeyGroup) getObjectFromMethodParam(method, DynamicKeyGroup.class, objArr);
        return dynamicKeyGroup != null ? dynamicKeyGroup.getGroup().toString() : "";
    }

    private Observable getLoaderObservable(Method method, Object[] objArr) {
        Observable observable = (Observable) getObjectFromMethodParam(method, Observable.class, objArr);
        if (observable != null) {
            return observable;
        }
        Single single = (Single) getObjectFromMethodParam(method, Single.class, objArr);
        if (single != null) {
            return single.toObservable();
        }
        Maybe maybe = (Maybe) getObjectFromMethodParam(method, Maybe.class, objArr);
        if (maybe != null) {
            return maybe.toObservable();
        }
        Flowable flowable = (Flowable) getObjectFromMethodParam(method, Flowable.class, objArr);
        if (flowable != null) {
            return flowable.toObservable();
        }
        objArr = new StringBuilder();
        objArr.append(method.getName());
        objArr.append(Locale.NOT_REACTIVE_TYPE_FOR_LOADER_WAS_FOUND);
        throw new IllegalArgumentException(objArr.toString());
    }

    private Long getLifeTimeCache(Method method) {
        LifeCache lifeCache = (LifeCache) method.getAnnotation(LifeCache.class);
        if (lifeCache == null) {
            return null;
        }
        return Long.valueOf(lifeCache.timeUnit().toMillis(lifeCache.duration()));
    }

    private boolean getExpirable(Method method) {
        Expirable expirable = (Expirable) method.getAnnotation(Expirable.class);
        return expirable != null ? expirable.value() : true;
    }

    private boolean isEncrypted(Method method) {
        return ((Encrypt) method.getAnnotation(Encrypt.class)) != null ? true : null;
    }

    private boolean requiredDetailResponse(Method method) {
        if (!(method.getReturnType() == Observable.class || method.getReturnType() == Single.class || method.getReturnType() == Maybe.class)) {
            if (method.getReturnType() != Flowable.class) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(method.getName());
                stringBuilder.append(Locale.INVALID_RETURN_TYPE);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return method.getGenericReturnType().toString().contains(Reply.class.getName());
    }

    private EvictProvider evictProvider(Method method, Object[] objArr) {
        EvictProvider evictProvider = (EvictProvider) getObjectFromMethodParam(method, EvictProvider.class, objArr);
        if (evictProvider != null) {
            return evictProvider;
        }
        return new EvictProvider(null);
    }

    private <T> T getObjectFromMethodParam(Method method, Class<T> cls, Object[] objArr) {
        T t = null;
        int i = 0;
        for (T t2 : objArr) {
            if (cls.isAssignableFrom(t2.getClass())) {
                i++;
                t = t2;
            }
        }
        if (i <= 1) {
            return t;
        }
        cls = new StringBuilder();
        cls.append(method.getName());
        cls.append(Locale.JUST_ONE_INSTANCE);
        cls.append(t.getClass().getSimpleName());
        throw new IllegalArgumentException(cls.toString());
    }

    private ConfigProvider loadConfigProviderMethod(Method method) {
        ConfigProvider configProvider;
        synchronized (this.configProviderMethodCache) {
            configProvider = (ConfigProvider) this.configProviderMethodCache.get(method);
            if (configProvider == null) {
                ConfigProvider configProvider2 = new ConfigProvider(getProviderKey(method), null, getLifeTimeCache(method), requiredDetailResponse(method), getExpirable(method), isEncrypted(method), null, null, null, null);
                this.configProviderMethodCache.put(method, configProvider2);
            }
        }
        return configProvider;
    }
}
