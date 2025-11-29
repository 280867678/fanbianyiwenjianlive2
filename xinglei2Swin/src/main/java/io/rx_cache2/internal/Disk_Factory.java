package io.rx_cache2.internal;

import dagger.internal.Factory;
import io.rx_cache2.internal.encrypt.FileEncryptor;
import io.victoralbertos.jolyglot.JolyglotGenerics;
import java.io.File;
import javax.inject.Provider;

public final class Disk_Factory implements Factory<Disk> {
    private final Provider<File> cacheDirectoryProvider;
    private final Provider<FileEncryptor> fileEncryptorProvider;
    private final Provider<JolyglotGenerics> jolyglotProvider;

    public Disk_Factory(Provider<File> provider, Provider<FileEncryptor> provider2, Provider<JolyglotGenerics> provider3) {
        this.cacheDirectoryProvider = provider;
        this.fileEncryptorProvider = provider2;
        this.jolyglotProvider = provider3;
    }

    public Disk get() {
        return new Disk((File) this.cacheDirectoryProvider.get(), (FileEncryptor) this.fileEncryptorProvider.get(), (JolyglotGenerics) this.jolyglotProvider.get());
    }

    public static Disk_Factory create(Provider<File> provider, Provider<FileEncryptor> provider2, Provider<JolyglotGenerics> provider3) {
        return new Disk_Factory(provider, provider2, provider3);
    }
}
