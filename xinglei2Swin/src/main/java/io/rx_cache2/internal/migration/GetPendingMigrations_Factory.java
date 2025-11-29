package io.rx_cache2.internal.migration;

import dagger.internal.Factory;

public final class GetPendingMigrations_Factory implements Factory<GetPendingMigrations> {
    private static final GetPendingMigrations_Factory INSTANCE = new GetPendingMigrations_Factory();

    public GetPendingMigrations get() {
        return new GetPendingMigrations();
    }

    public static GetPendingMigrations_Factory create() {
        return INSTANCE;
    }

    public static GetPendingMigrations newGetPendingMigrations() {
        return new GetPendingMigrations();
    }
}
