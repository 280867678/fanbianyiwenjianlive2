package io.rx_cache2.internal.cache;

import io.reactivex.Observable;
import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import io.rx_cache2.internal.Record;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public final class EvictExpiredRecordsPersistence extends Action {
    private final String encryptKey;
    private final HasRecordExpired hasRecordExpired;

    @Inject
    public EvictExpiredRecordsPersistence(Memory memory, Persistence persistence, HasRecordExpired hasRecordExpired, String str) {
        super(memory, persistence);
        this.hasRecordExpired = hasRecordExpired;
        this.encryptKey = str;
    }

    public Observable<Integer> startEvictingExpiredRecords() {
        for (String str : this.persistence.allKeys()) {
            Record retrieveRecord = this.persistence.retrieveRecord(str, false, this.encryptKey);
            if (retrieveRecord == null) {
                String str2 = this.encryptKey;
                if (!(str2 == null || str2.isEmpty())) {
                    retrieveRecord = this.persistence.retrieveRecord(str, true, this.encryptKey);
                }
            }
            if (retrieveRecord != null && this.hasRecordExpired.hasRecordExpired(retrieveRecord)) {
                this.persistence.evict(str);
            }
        }
        return Observable.just(Integer.valueOf(1));
    }
}
