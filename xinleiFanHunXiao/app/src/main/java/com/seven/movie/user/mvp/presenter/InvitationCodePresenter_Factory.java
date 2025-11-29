package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import dagger.internal.Factory;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes6.dex */
public final class InvitationCodePresenter_Factory implements Factory<InvitationCodePresenter> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<RxErrorHandler> mErrorHandlerProvider;
    private final Provider<ImageLoader> mImageLoaderProvider;
    private final Provider<IRepositoryManager> mRepositoryManagerProvider;
    private final Provider<InvitationCodeContract.Model> modelProvider;
    private final Provider<InvitationCodeContract.View> rootViewProvider;

    public InvitationCodePresenter_Factory(Provider<InvitationCodeContract.Model> provider, Provider<InvitationCodeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        this.modelProvider = provider;
        this.rootViewProvider = provider2;
        this.mErrorHandlerProvider = provider3;
        this.mApplicationProvider = provider4;
        this.mImageLoaderProvider = provider5;
        this.mAppManagerProvider = provider6;
        this.mRepositoryManagerProvider = provider7;
    }

    @Override // javax.inject.Provider
    public InvitationCodePresenter get() {
        return provideInstance(this.modelProvider, this.rootViewProvider, this.mErrorHandlerProvider, this.mApplicationProvider, this.mImageLoaderProvider, this.mAppManagerProvider, this.mRepositoryManagerProvider);
    }

    public static InvitationCodePresenter provideInstance(Provider<InvitationCodeContract.Model> provider, Provider<InvitationCodeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        InvitationCodePresenter invitationCodePresenter = new InvitationCodePresenter(provider.get(), provider2.get());
        HLWBasePresenter_MembersInjector.injectMErrorHandler(invitationCodePresenter, provider3.get());
        HLWBasePresenter_MembersInjector.injectMApplication(invitationCodePresenter, provider4.get());
        HLWBasePresenter_MembersInjector.injectMImageLoader(invitationCodePresenter, provider5.get());
        HLWBasePresenter_MembersInjector.injectMAppManager(invitationCodePresenter, provider6.get());
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(invitationCodePresenter, provider7.get());
        return invitationCodePresenter;
    }

    public static InvitationCodePresenter_Factory create(Provider<InvitationCodeContract.Model> provider, Provider<InvitationCodeContract.View> provider2, Provider<RxErrorHandler> provider3, Provider<Application> provider4, Provider<ImageLoader> provider5, Provider<AppManager> provider6, Provider<IRepositoryManager> provider7) {
        return new InvitationCodePresenter_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static InvitationCodePresenter newInvitationCodePresenter(InvitationCodeContract.Model model, InvitationCodeContract.View view) {
        return new InvitationCodePresenter(model, view);
    }
}
