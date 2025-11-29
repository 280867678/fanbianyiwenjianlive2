package com.seven.movie.common.base;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes10.dex */
public final class HLWBasePagePresenter_MembersInjector<M extends IModel, V extends IPageView, P> implements MembersInjector<HLWBasePagePresenter<M, V, P>> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HLWBasePagePresenter) ((HLWBasePagePresenter) obj));
    }

    public HLWBasePagePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
    }

    public static <M extends IModel, V extends IPageView, P> MembersInjector<HLWBasePagePresenter<M, V, P>> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4) {
        return new HLWBasePagePresenter_MembersInjector(provider, provider2, provider3, provider4);
    }

    public void injectMembers(HLWBasePagePresenter<M, V, P> hLWBasePagePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hLWBasePagePresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hLWBasePagePresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hLWBasePagePresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hLWBasePagePresenter, this.mAppManagerProvider.get());
    }
}
