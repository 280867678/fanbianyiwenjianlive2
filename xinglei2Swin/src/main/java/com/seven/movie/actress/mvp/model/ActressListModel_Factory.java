package com.seven.movie.actress.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActressListModel_Factory implements Factory<ActressListModel> {
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ActressListModel_Factory(Provider<IRepositoryManager> provider) {
        this.repositoryManagerProvider = provider;
    }

    public ActressListModel get() {
        return provideInstance(this.repositoryManagerProvider);
    }

    public static ActressListModel provideInstance(Provider<IRepositoryManager> provider) {
        return new ActressListModel((IRepositoryManager) provider.get());
    }

    public static ActressListModel_Factory create(Provider<IRepositoryManager> provider) {
        return new ActressListModel_Factory(provider);
    }

    public static ActressListModel newActressListModel(IRepositoryManager iRepositoryManager) {
        return new ActressListModel(iRepositoryManager);
    }
}
