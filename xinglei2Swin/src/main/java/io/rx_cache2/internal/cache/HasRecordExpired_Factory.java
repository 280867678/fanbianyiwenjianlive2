package io.rx_cache2.internal.cache;

import dagger.internal.Factory;

public final class HasRecordExpired_Factory implements Factory<HasRecordExpired> {
    private static final HasRecordExpired_Factory INSTANCE = new HasRecordExpired_Factory();

    public HasRecordExpired get() {
        return new HasRecordExpired();
    }

    public static HasRecordExpired_Factory create() {
        return INSTANCE;
    }
}
