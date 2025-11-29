package io.rx_cache2.internal;

import dagger.Module;
import dagger.Provides;
import io.rx_cache2.MigrationCache;
import io.rx_cache2.internal.cache.memory.ReferenceMapMemory;
import io.rx_cache2.internal.encrypt.BuiltInEncryptor;
import io.rx_cache2.internal.encrypt.Encryptor;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Singleton;

@Module
public final class RxCacheModule {
    private final File cacheDirectory;
    private final String encryptKey;
    private final JolyglotGenerics jolyglot;
    private final Integer maxMgPersistenceCache;
    private final List<MigrationCache> migrations;
    private final boolean useExpiredDataIfLoaderNotAvailable;

    @Singleton
    @Provides
    Persistence providePersistence(Disk disk) {
        return disk;
    }

    @Provides
    ProcessorProviders provideProcessorProviders(ProcessorProvidersBehaviour processorProvidersBehaviour) {
        return processorProvidersBehaviour;
    }

    public RxCacheModule(File file, Boolean bool, Integer num, String str, List<MigrationCache> list, JolyglotGenerics jolyglotGenerics) {
        this.cacheDirectory = file;
        this.useExpiredDataIfLoaderNotAvailable = bool.booleanValue();
        this.maxMgPersistenceCache = num;
        this.encryptKey = str;
        this.migrations = list;
        this.jolyglot = jolyglotGenerics;
    }

    @Singleton
    @Provides
    File provideCacheDirectory() {
        return this.cacheDirectory;
    }

    @Singleton
    @Provides
    Boolean useExpiredDataIfLoaderNotAvailable() {
        return Boolean.valueOf(this.useExpiredDataIfLoaderNotAvailable);
    }

    @Singleton
    @Provides
    Memory provideMemory() {
        return new ReferenceMapMemory();
    }

    @Singleton
    @Provides
    Integer maxMbPersistenceCache() {
        Integer num = this.maxMgPersistenceCache;
        return Integer.valueOf(num != null ? num.intValue() : 100);
    }

    @Singleton
    @Provides
    Encryptor provideEncryptor() {
        return new BuiltInEncryptor();
    }

    @Singleton
    @Provides
    String provideEncryptKey() {
        String str = this.encryptKey;
        return str != null ? str : "";
    }

    @Singleton
    @Provides
    List<MigrationCache> provideMigrations() {
        List<MigrationCache> list = this.migrations;
        return list != null ? list : new ArrayList();
    }

    @Singleton
    @Provides
    JolyglotGenerics provideJolyglot() {
        return this.jolyglot;
    }
}
