package io.rx_cache2;

import io.reactivex.Observable;
import io.rx_cache2.internal.Locale;

public final class ConfigProvider {
    private final String dynamicKey;
    private final String dynamicKeyGroup;
    private final boolean encrypted;
    private final EvictProvider evictProvider;
    private final boolean expirable;
    private final Long lifeTime;
    private final Observable loaderObservable;
    private final String providerKey;
    private final boolean requiredDetailedResponse;
    private final Boolean useExpiredDataIfNotLoaderAvailable;

    public ConfigProvider(String str, Boolean bool, Long l, boolean z, boolean z2, boolean z3, String str2, String str3, Observable observable, EvictProvider evictProvider) {
        this.providerKey = str;
        this.useExpiredDataIfNotLoaderAvailable = bool;
        this.lifeTime = l;
        this.requiredDetailedResponse = z;
        this.expirable = z2;
        this.encrypted = z3;
        this.dynamicKey = str2;
        this.dynamicKeyGroup = str3;
        this.loaderObservable = observable;
        this.evictProvider = evictProvider;
        checkIntegrity();
    }

    public String getProviderKey() {
        return this.providerKey;
    }

    public String getDynamicKey() {
        return this.dynamicKey;
    }

    public String getDynamicKeyGroup() {
        return this.dynamicKeyGroup;
    }

    public Long getLifeTimeMillis() {
        return this.lifeTime;
    }

    public boolean requiredDetailedResponse() {
        return this.requiredDetailedResponse;
    }

    public Observable getLoaderObservable() {
        return this.loaderObservable;
    }

    public EvictProvider evictProvider() {
        return this.evictProvider;
    }

    public boolean isExpirable() {
        return this.expirable;
    }

    public boolean isEncrypted() {
        return this.encrypted;
    }

    public Boolean useExpiredDataIfNotLoaderAvailable() {
        return this.useExpiredDataIfNotLoaderAvailable;
    }

    private void checkIntegrity() {
        if (evictProvider() instanceof EvictDynamicKeyGroup) {
            if (getDynamicKeyGroup().isEmpty()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.providerKey);
                stringBuilder.append(Locale.EVICT_DYNAMIC_KEY_GROUP_PROVIDED_BUT_NOT_PROVIDED_ANY_DYNAMIC_KEY_GROUP);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        if (!(evictProvider() instanceof EvictDynamicKey)) {
            return;
        }
        if (getDynamicKey().isEmpty()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.providerKey);
            stringBuilder.append(Locale.EVICT_DYNAMIC_KEY_PROVIDED_BUT_NOT_PROVIDED_ANY_DYNAMIC_KEY);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
