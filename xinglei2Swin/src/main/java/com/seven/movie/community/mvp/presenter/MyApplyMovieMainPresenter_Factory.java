package com.seven.movie.community.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$Model;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$View;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class MyApplyMovieMainPresenter_Factory implements Factory<MyApplyMovieMainPresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<MyApplyMovieMainContract$Model> modelProvider;
    private final Provider<MyApplyMovieMainContract$View> rootViewProvider;

    public MyApplyMovieMainPresenter_Factory(Provider<MyApplyMovieMainContract$Model> provider, Provider<MyApplyMovieMainContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    public MyApplyMovieMainPresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static MyApplyMovieMainPresenter provideInstance(Provider<MyApplyMovieMainContract$Model> provider, Provider<MyApplyMovieMainContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        HLWBasePresenter myApplyMovieMainPresenter = new MyApplyMovieMainPresenter((MyApplyMovieMainContract$Model) provider.get(), (MyApplyMovieMainContract$View) provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myApplyMovieMainPresenter, (RxErrorHandler) provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(myApplyMovieMainPresenter, (Application) provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(myApplyMovieMainPresenter, (ImageLoader) provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(myApplyMovieMainPresenter, (AppManager) provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myApplyMovieMainPresenter, (IRepositoryManager) provider7.get());
        return myApplyMovieMainPresenter;
    }

    public static MyApplyMovieMainPresenter_Factory create(Provider<MyApplyMovieMainContract$Model> provider, Provider<MyApplyMovieMainContract$View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new MyApplyMovieMainPresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static MyApplyMovieMainPresenter newMyApplyMovieMainPresenter(MyApplyMovieMainContract$Model myApplyMovieMainContract$Model, MyApplyMovieMainContract$View myApplyMovieMainContract$View) {
        return new MyApplyMovieMainPresenter(myApplyMovieMainContract$Model, myApplyMovieMainContract$View);
    }
}
