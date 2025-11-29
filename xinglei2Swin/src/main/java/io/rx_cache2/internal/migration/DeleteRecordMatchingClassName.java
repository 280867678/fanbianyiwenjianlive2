package io.rx_cache2.internal.migration;

import io.reactivex.Observable;
import io.rx_cache2.internal.Persistence;
import io.rx_cache2.internal.Record;
import java.util.List;
import javax.inject.Inject;

public final class DeleteRecordMatchingClassName {
    private List<Class> classes;
    private final String encryptKey;
    private final Persistence persistence;

    @Inject
    public DeleteRecordMatchingClassName(Persistence persistence, String str) {
        this.persistence = persistence;
        this.encryptKey = str;
    }

    public DeleteRecordMatchingClassName with(List<Class> list) {
        this.classes = list;
        return this;
    }

    public Observable<Integer> react() {
        boolean isEmpty = this.classes.isEmpty();
        Integer valueOf = Integer.valueOf(1);
        if (isEmpty) {
            return Observable.just(valueOf);
        }
        for (String str : this.persistence.allKeys()) {
            Record retrieveRecord = this.persistence.retrieveRecord(str, false, this.encryptKey);
            if (retrieveRecord == null) {
                retrieveRecord = this.persistence.retrieveRecord(str, true, this.encryptKey);
            }
            if (evictRecord(retrieveRecord)) {
                this.persistence.evict(str);
            }
        }
        return Observable.just(valueOf);
    }

    private boolean evictRecord(Record record) {
        record = record.getDataClassName();
        for (Class name : this.classes) {
            if (name.getName().equals(record)) {
                return true;
            }
        }
        return null;
    }
}
