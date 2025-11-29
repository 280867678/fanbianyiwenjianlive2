package com.seven.movie.common.base;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.ModelService;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes10.dex */
public final class HModelBizPresenter_MembersInjector<S extends ModelService, B extends BizService, M extends IModel, V extends IView> implements MembersInjector<HModelBizPresenter<S, B, M, V>> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HModelBizPresenter) ((HModelBizPresenter) obj));
    }

    public HModelBizPresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static <S extends ModelService, B extends BizService, M extends IModel, V extends IView> MembersInjector<HModelBizPresenter<S, B, M, V>> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new HModelBizPresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(HModelBizPresenter<S, B, M, V> hModelBizPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hModelBizPresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hModelBizPresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hModelBizPresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hModelBizPresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hModelBizPresenter, this.mRepositoryManagerProvider.get());
        HModelPresenter_MembersInjector.injectMRepositoryManager(hModelBizPresenter, this.mRepositoryManagerProvider.get());
        injectMRepositoryManager(hModelBizPresenter, this.mRepositoryManagerProvider.get());
    }

    public static <S extends ModelService, B extends BizService, M extends IModel, V extends IView> void injectMRepositoryManager(HModelBizPresenter<S, B, M, V> hModelBizPresenter, IRepositoryManager iRepositoryManager) {
        hModelBizPresenter.mRepositoryManager = iRepositoryManager;
    }
}
