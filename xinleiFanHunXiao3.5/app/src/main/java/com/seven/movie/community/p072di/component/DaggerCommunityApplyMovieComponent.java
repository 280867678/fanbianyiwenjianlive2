package com.seven.movie.community.p072di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieModel_Factory;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityApplyMovieFragment;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter_Factory;
import com.seven.movie.community.p072di.module.CommunityApplyMovieModule;
import com.seven.movie.community.p072di.module.CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory;
import com.seven.movie.community.p072di.module.CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent */
/* loaded from: classes11.dex */
public final class DaggerCommunityApplyMovieComponent implements CommunityApplyMovieComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieModel> communityApplyMovieModelProvider;
    private Provider<CommunityApplyMoviePresenter> communityApplyMoviePresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieContract.Model> provideCommunityApplyMovieModelProvider;
    private Provider<CommunityApplyMovieContract.View> provideCommunityApplyMovieViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCommunityApplyMovieComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.communityApplyMovieModelProvider = DoubleCheck.provider(CommunityApplyMovieModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieModelProvider = DoubleCheck.provider(CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory.create(builder.communityApplyMovieModule, this.communityApplyMovieModelProvider));
        this.provideCommunityApplyMovieViewProvider = DoubleCheck.provider(CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory.create(builder.communityApplyMovieModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.communityApplyMoviePresenterProvider = DoubleCheck.provider(CommunityApplyMoviePresenter_Factory.create(this.provideCommunityApplyMovieModelProvider, this.provideCommunityApplyMovieViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.community.p072di.component.CommunityApplyMovieComponent
    public void inject(CommunityApplyMovieFragment communityApplyMovieFragment) {
        injectCommunityApplyMovieFragment(communityApplyMovieFragment);
    }

    private CommunityApplyMovieFragment injectCommunityApplyMovieFragment(CommunityApplyMovieFragment communityApplyMovieFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieFragment, this.communityApplyMoviePresenterProvider.get());
        return communityApplyMovieFragment;
    }

    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$Builder */
    /* loaded from: classes11.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CommunityApplyMovieModule communityApplyMovieModule;

        private Builder() {
        }

        public CommunityApplyMovieComponent build() {
            if (this.communityApplyMovieModule == null) {
                throw new IllegalStateException(CommunityApplyMovieModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCommunityApplyMovieComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder communityApplyMovieModule(CommunityApplyMovieModule communityApplyMovieModule) {
            this.communityApplyMovieModule = (CommunityApplyMovieModule) Preconditions.checkNotNull(communityApplyMovieModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes11.dex */
    public static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes11.dex */
    public static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes11.dex */
    public static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes11.dex */
    public static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        @Override // javax.inject.Provider
        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes11.dex */
    public static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes11.dex */
    public static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }
}
