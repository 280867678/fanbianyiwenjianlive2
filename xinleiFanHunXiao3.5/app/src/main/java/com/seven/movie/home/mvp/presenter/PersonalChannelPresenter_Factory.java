package com.seven.movie.home.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.home.mvp.contract.PersonalChannelContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes12.dex */
public final class PersonalChannelPresenter_Factory implements Factory<PersonalChannelPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<PersonalChannelContract.Model> modelProvider;
    private final Provider<PersonalChannelContract.View> rootViewProvider;

    public PersonalChannelPresenter_Factory(Provider<PersonalChannelContract.Model> provider, Provider<PersonalChannelContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public PersonalChannelPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static PersonalChannelPresenter provideInstance(Provider<PersonalChannelContract.Model> provider, Provider<PersonalChannelContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        PersonalChannelPresenter personalChannelPresenter = new PersonalChannelPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(personalChannelPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(personalChannelPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(personalChannelPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(personalChannelPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(personalChannelPresenter, provider7.get());
        return personalChannelPresenter;
    }

    public static PersonalChannelPresenter_Factory create(Provider<PersonalChannelContract.Model> provider, Provider<PersonalChannelContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new PersonalChannelPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PersonalChannelPresenter newPersonalChannelPresenter(PersonalChannelContract.Model model, PersonalChannelContract.View view) {
        return new PersonalChannelPresenter(model, view);
    }
}
