package com.seven.movie.community.p072di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.community.mvp.contract.CommunityTagDetailContract;
import com.seven.movie.community.mvp.model.CommunityTagDetailModel;
import com.seven.movie.community.mvp.model.CommunityTagDetailModel_Factory;
import com.seven.movie.community.mvp.p073ui.activity.CommunityTagDetailActivity;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter;
import com.seven.movie.community.mvp.presenter.CommunityTagDetailPresenter_Factory;
import com.seven.movie.community.p072di.module.CommunityTagDetailModule;
import com.seven.movie.community.p072di.module.CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory;
import com.seven.movie.community.p072di.module.CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent */
/* loaded from: classes11.dex */
public final class DaggerCommunityTagDetailComponent implements CommunityTagDetailComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityTagDetailModel> communityTagDetailModelProvider;
    private Provider<CommunityTagDetailPresenter> communityTagDetailPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityTagDetailContract.Model> provideCommunityTagDetailModelProvider;
    private Provider<CommunityTagDetailContract.View> provideCommunityTagDetailViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCommunityTagDetailComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.communityTagDetailModelProvider = DoubleCheck.provider(CommunityTagDetailModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityTagDetailModelProvider = DoubleCheck.provider(CommunityTagDetailModule_ProvideCommunityTagDetailModelFactory.create(builder.communityTagDetailModule, this.communityTagDetailModelProvider));
        this.provideCommunityTagDetailViewProvider = DoubleCheck.provider(CommunityTagDetailModule_ProvideCommunityTagDetailViewFactory.create(builder.communityTagDetailModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.communityTagDetailPresenterProvider = DoubleCheck.provider(CommunityTagDetailPresenter_Factory.create(this.provideCommunityTagDetailModelProvider, this.provideCommunityTagDetailViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.community.p072di.component.CommunityTagDetailComponent
    public void inject(CommunityTagDetailActivity communityTagDetailActivity) {
        injectCommunityTagDetailActivity(communityTagDetailActivity);
    }

    private CommunityTagDetailActivity injectCommunityTagDetailActivity(CommunityTagDetailActivity communityTagDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityTagDetailActivity, this.communityTagDetailPresenterProvider.get());
        return communityTagDetailActivity;
    }

    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$Builder */
    /* loaded from: classes11.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CommunityTagDetailModule communityTagDetailModule;

        private Builder() {
        }

        public CommunityTagDetailComponent build() {
            if (this.communityTagDetailModule == null) {
                throw new IllegalStateException(CommunityTagDetailModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCommunityTagDetailComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder communityTagDetailModule(CommunityTagDetailModule communityTagDetailModule) {
            this.communityTagDetailModule = (CommunityTagDetailModule) Preconditions.checkNotNull(communityTagDetailModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityTagDetailComponent$com_jess_arms_di_component_AppComponent_appManager */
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
