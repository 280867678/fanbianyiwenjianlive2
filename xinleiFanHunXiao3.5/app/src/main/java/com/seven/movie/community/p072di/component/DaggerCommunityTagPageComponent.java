package com.seven.movie.community.p072di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract;
import com.seven.movie.community.mvp.model.CommunityTagPageModel;
import com.seven.movie.community.mvp.model.CommunityTagPageModel_Factory;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityTagPageFragment;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter_Factory;
import com.seven.movie.community.p072di.module.CommunityTagPageModule;
import com.seven.movie.community.p072di.module.CommunityTagPageModule_ProvideCommunityTagPageModelFactory;
import com.seven.movie.community.p072di.module.CommunityTagPageModule_ProvideCommunityTagPageViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent */
/* loaded from: classes11.dex */
public final class DaggerCommunityTagPageComponent implements CommunityTagPageComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityTagPageModel> communityTagPageModelProvider;
    private Provider<CommunityTagPagePresenter> communityTagPagePresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityTagPageContract.Model> provideCommunityTagPageModelProvider;
    private Provider<CommunityTagPageContract.View> provideCommunityTagPageViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCommunityTagPageComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.communityTagPageModelProvider = DoubleCheck.provider(CommunityTagPageModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityTagPageModelProvider = DoubleCheck.provider(CommunityTagPageModule_ProvideCommunityTagPageModelFactory.create(builder.communityTagPageModule, this.communityTagPageModelProvider));
        this.provideCommunityTagPageViewProvider = DoubleCheck.provider(CommunityTagPageModule_ProvideCommunityTagPageViewFactory.create(builder.communityTagPageModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.communityTagPagePresenterProvider = DoubleCheck.provider(CommunityTagPagePresenter_Factory.create(this.provideCommunityTagPageModelProvider, this.provideCommunityTagPageViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.community.p072di.component.CommunityTagPageComponent
    public void inject(CommunityTagPageFragment communityTagPageFragment) {
        injectCommunityTagPageFragment(communityTagPageFragment);
    }

    private CommunityTagPageFragment injectCommunityTagPageFragment(CommunityTagPageFragment communityTagPageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityTagPageFragment, this.communityTagPagePresenterProvider.get());
        return communityTagPageFragment;
    }

    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$Builder */
    /* loaded from: classes11.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CommunityTagPageModule communityTagPageModule;

        private Builder() {
        }

        public CommunityTagPageComponent build() {
            if (this.communityTagPageModule == null) {
                throw new IllegalStateException(CommunityTagPageModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCommunityTagPageComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder communityTagPageModule(CommunityTagPageModule communityTagPageModule) {
            this.communityTagPageModule = (CommunityTagPageModule) Preconditions.checkNotNull(communityTagPageModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagPageComponent$com_jess_arms_di_component_AppComponent_appManager */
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
