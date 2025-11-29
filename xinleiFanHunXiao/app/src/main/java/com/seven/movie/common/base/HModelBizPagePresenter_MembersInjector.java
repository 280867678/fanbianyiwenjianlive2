package com.seven.movie.common.base;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.ModelService;
import dagger.MembersInjector;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes10.dex */
public final class HModelBizPagePresenter_MembersInjector<S extends ModelService, B extends BizService, M extends IModel, V extends IPageView, P> implements MembersInjector<HModelBizPagePresenter<S, B, M, V, P>> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;

    @Override // dagger.MembersInjector
    public /* bridge */ /* synthetic */ void injectMembers(Object obj) {
        injectMembers((HModelBizPagePresenter) ((HModelBizPagePresenter) obj));
    }

    public HModelBizPagePresenter_MembersInjector(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        this.mErrorHandlerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mImageLoaderProvider = provider3;
        this.mAppManagerProvider = provider4;
        this.mRepositoryManagerProvider = provider5;
    }

    public static <S extends ModelService, B extends BizService, M extends IModel, V extends IPageView, P> MembersInjector<HModelBizPagePresenter<S, B, M, V, P>> create(Provider<RxErrorHandler> provider, Provider<Application> provider2, Provider<ImageLoader> provider3, Provider<AppManager> provider4, Provider<IRepositoryManager> provider5) {
        return new HModelBizPagePresenter_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(HModelBizPagePresenter<S, B, M, V, P> hModelBizPagePresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hModelBizPagePresenter, this.mErrorHandlerProvider.get());
        HLWBasePresenter_MembersInjector.injectMApplication(hModelBizPagePresenter, this.mApplicationProvider.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(hModelBizPagePresenter, this.mImageLoaderProvider.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(hModelBizPagePresenter, this.mAppManagerProvider.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hModelBizPagePresenter, this.mRepositoryManagerProvider.get());
        injectMRepositoryManager(hModelBizPagePresenter, this.mRepositoryManagerProvider.get());
    }

    public static <S extends ModelService, B extends BizService, M extends IModel, V extends IPageView, P> void injectMRepositoryManager(HModelBizPagePresenter<S, B, M, V, P> hModelBizPagePresenter, IRepositoryManager iRepositoryManager) {
        hModelBizPagePresenter.mRepositoryManager = iRepositoryManager;
    }
}
