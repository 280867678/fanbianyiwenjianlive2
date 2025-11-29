package io.rx_cache2.internal.migration;

import io.reactivex.Observable;
import io.rx_cache2.MigrationCache;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class GetClassesToEvictFromMigrations {
    private List<MigrationCache> migrations;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GetClassesToEvictFromMigrations with(List<MigrationCache> list) {
        this.migrations = list;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Observable<List<Class>> react() {
        Class[] evictClasses;
        ArrayList arrayList = new ArrayList();
        for (MigrationCache migrationCache : this.migrations) {
            for (Class cls : migrationCache.evictClasses()) {
                if (!isAlreadyAdded(arrayList, cls)) {
                    arrayList.add(cls);
                }
            }
        }
        return Observable.just(arrayList);
    }

    private boolean isAlreadyAdded(List<Class> list, Class cls) {
        for (Class cls2 : list) {
            if (cls2.getName().equals(cls.getName())) {
                return true;
            }
        }
        return false;
    }
}
