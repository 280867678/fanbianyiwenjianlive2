package io.rx_cache2.internal.cache;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.rx_cache2.internal.Locale;
import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import io.rx_cache2.internal.Record;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public final class EvictExpirableRecordsPersistence extends Action {
    private static final float PERCENTAGE_MEMORY_STORED_TO_START = 0.95f;
    public static final float PERCENTAGE_MEMORY_STORED_TO_STOP = 0.7f;
    private boolean couldBeExpirableRecords = true;
    private final String encryptKey;
    private boolean isEncrypted;
    private final Integer maxMgPersistenceCache;
    private final Observable<String> oEvictingTask = oEvictingTask();

    @Inject
    public EvictExpirableRecordsPersistence(Memory memory, Persistence persistence, Integer num, String str) {
        super(memory, persistence);
        this.maxMgPersistenceCache = num;
        this.encryptKey = str;
    }

    Observable<String> startTaskIfNeeded(boolean z) {
        this.isEncrypted = z;
        this.oEvictingTask.subscribe();
        return this.oEvictingTask;
    }

    private Observable<String> oEvictingTask() {
        return Observable.create(new ObservableOnSubscribe<String>() {
            public void subscribe(ObservableEmitter<String> observableEmitter) throws Exception {
                if (EvictExpirableRecordsPersistence.this.couldBeExpirableRecords) {
                    int storedMB = EvictExpirableRecordsPersistence.this.persistence.storedMB();
                    if (EvictExpirableRecordsPersistence.this.reachedPercentageMemoryToStart(storedMB)) {
                        float f = 0.0f;
                        for (String str : EvictExpirableRecordsPersistence.this.persistence.allKeys()) {
                            if (EvictExpirableRecordsPersistence.this.reachedPercentageMemoryToStop(storedMB, f)) {
                                break;
                            }
                            Action action = EvictExpirableRecordsPersistence.this;
                            Record retrieveRecord = action.persistence.retrieveRecord(str, action.isEncrypted, EvictExpirableRecordsPersistence.this.encryptKey);
                            if (retrieveRecord != null) {
                                if (retrieveRecord.getExpirable().booleanValue()) {
                                    EvictExpirableRecordsPersistence.this.persistence.evict(str);
                                    observableEmitter.onNext(str);
                                    f += retrieveRecord.getSizeOnMb();
                                }
                            }
                        }
                        EvictExpirableRecordsPersistence evictExpirableRecordsPersistence = EvictExpirableRecordsPersistence.this;
                        evictExpirableRecordsPersistence.couldBeExpirableRecords = evictExpirableRecordsPersistence.reachedPercentageMemoryToStop(storedMB, f);
                        observableEmitter.onComplete();
                        return;
                    }
                    observableEmitter.onComplete();
                    return;
                }
                observableEmitter.onNext(Locale.RECORD_CAN_NOT_BE_EVICTED_BECAUSE_NO_ONE_IS_EXPIRABLE);
                observableEmitter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnError(new Consumer<Throwable>() {
            public void accept(Throwable th) throws Exception {
                th.printStackTrace();
            }
        }).share();
    }

    private boolean reachedPercentageMemoryToStop(int i, float f) {
        return ((float) i) - f <= ((float) this.maxMgPersistenceCache.intValue()) * 0.7f;
    }

    private boolean reachedPercentageMemoryToStart(int i) {
        return i >= ((int) (((float) this.maxMgPersistenceCache.intValue()) * PERCENTAGE_MEMORY_STORED_TO_START));
    }
}
