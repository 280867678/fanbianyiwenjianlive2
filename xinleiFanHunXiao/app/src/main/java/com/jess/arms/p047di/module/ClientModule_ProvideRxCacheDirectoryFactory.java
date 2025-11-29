package com.jess.arms.p047di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.io.File;
import javax.inject.Provider;

/* renamed from: com.jess.arms.di.module.ClientModule_ProvideRxCacheDirectoryFactory */
/* loaded from: classes7.dex */
public final class ClientModule_ProvideRxCacheDirectoryFactory implements Factory<File> {
    private final Provider<File> cacheDirProvider;

    public ClientModule_ProvideRxCacheDirectoryFactory(Provider<File> provider) {
        this.cacheDirProvider = provider;
    }

    @Override // javax.inject.Provider
    public File get() {
        return provideInstance(this.cacheDirProvider);
    }

    public static File provideInstance(Provider<File> provider) {
        return proxyProvideRxCacheDirectory(provider.get());
    }

    public static ClientModule_ProvideRxCacheDirectoryFactory create(Provider<File> provider) {
        return new ClientModule_ProvideRxCacheDirectoryFactory(provider);
    }

    public static File proxyProvideRxCacheDirectory(File file) {
        return (File) Preconditions.checkNotNull(ClientModule.provideRxCacheDirectory(file), "Cannot return null from a non-@Nullable @Provides method");
    }
}
