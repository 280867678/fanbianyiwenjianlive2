package io.rx_cache2.internal.cache;

import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import javax.inject.Inject;

public final class EvictRecord extends Action {
    @Inject
    public EvictRecord(Memory memory, Persistence persistence) {
        super(memory, persistence);
    }

    void evictRecordsMatchingProviderKey(String str) {
        for (String str2 : getKeysOnMemoryMatchingProviderKey(str)) {
            this.memory.evict(str2);
            this.persistence.evict(str2);
        }
    }

    void evictRecordsMatchingDynamicKey(String str, String str2) {
        for (String str22 : getKeysOnMemoryMatchingDynamicKey(str, str22)) {
            this.memory.evict(str22);
            this.persistence.evict(str22);
        }
    }

    void evictRecordMatchingDynamicKeyGroup(String str, String str2, String str3) {
        str = getKeyOnMemoryMatchingDynamicKeyGroup(str, str2, str3);
        this.memory.evict(str);
        this.persistence.evict(str);
    }

    void mockMemoryDestroyed() {
        this.memory.evictAll();
    }

    void evictAll() {
        this.memory.evictAll();
        this.persistence.evictAll();
    }
}
