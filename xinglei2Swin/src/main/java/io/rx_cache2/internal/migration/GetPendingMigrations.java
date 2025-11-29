package io.rx_cache2.internal.migration;

import io.reactivex.Observable;
import io.rx_cache2.MigrationCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;

final class GetPendingMigrations {
    private int cacheVersion;
    private List<MigrationCache> migrations;

    @Inject
    GetPendingMigrations() {
    }

    GetPendingMigrations with(int i, List<MigrationCache> list) {
        this.cacheVersion = i;
        this.migrations = list;
        return this;
    }

    public Observable<List<MigrationCache>> react() {
        List list = this.migrations;
        if (list != null) {
            if (!list.isEmpty()) {
                Collections.sort(this.migrations, new Comparator<MigrationCache>() {
                    public int compare(MigrationCache migrationCache, MigrationCache migrationCache2) {
                        return migrationCache.version() - migrationCache2.version();
                    }
                });
                list = new ArrayList();
                for (MigrationCache migrationCache : this.migrations) {
                    if (this.cacheVersion < migrationCache.version()) {
                        list.add(migrationCache);
                    }
                }
                return Observable.just(list);
            }
        }
        return Observable.just(new ArrayList());
    }
}
