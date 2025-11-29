package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.TestContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class TestPresenter_Factory implements Factory<TestPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<TestContract.Model> modelProvider;
    private final Provider<TestContract.View> rootViewProvider;

    public TestPresenter_Factory(Provider<TestContract.Model> provider, Provider<TestContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public TestPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static TestPresenter provideInstance(Provider<TestContract.Model> provider, Provider<TestContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        TestPresenter testPresenter = new TestPresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(testPresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(testPresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(testPresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(testPresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(testPresenter, provider7.get());
        TestPresenter_MembersInjector.injectMErrorHandler(testPresenter, provider3.get());
        TestPresenter_MembersInjector.injectMApplication(testPresenter, provider4.get());
        TestPresenter_MembersInjector.injectMImageLoader(testPresenter, provider5.get());
        TestPresenter_MembersInjector.injectMAppManager(testPresenter, provider6.get());
        return testPresenter;
    }

    public static TestPresenter_Factory create(Provider<TestContract.Model> provider, Provider<TestContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new TestPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static TestPresenter newTestPresenter(TestContract.Model model, TestContract.View view) {
        return new TestPresenter(model, view);
    }
}
