package io.rx_cache2.internal.migration;

import io.reactivex.Observable;
import io.rx_cache2.MigrationCache;
import io.rx_cache2.internal.Persistence;
import java.util.List;
import javax.inject.Inject;

final class UpgradeCacheVersion extends CacheVersion {
    private List<MigrationCache> migrations;

    @Inject
    public UpgradeCacheVersion(Persistence persistence) {
        super(persistence);
    }

    UpgradeCacheVersion with(List<MigrationCache> list) {
        this.migrations = list;
        return this;
    }

    Observable<Integer> react() {
        List list = this.migrations;
        Integer valueOf = Integer.valueOf(1);
        if (list != null) {
            if (!list.isEmpty()) {
                list = this.migrations;
                String str = "key_cache_version";
                this.persistence.save(str, Integer.valueOf(((MigrationCache) list.get(list.size() - 1)).version()), false, null);
                return Observable.just(valueOf);
            }
        }
        return Observable.just(valueOf);
    }
}
