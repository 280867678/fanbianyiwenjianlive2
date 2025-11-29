package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieDetailModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieDetailModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* loaded from: classes11.dex */
public final class DaggerCommunityApplyMovieDetailComponent implements CommunityApplyMovieDetailComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieDetailModel> communityApplyMovieDetailModelProvider;
    private Provider<CommunityApplyMovieDetailPresenter> communityApplyMovieDetailPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieDetailContract.Model> provideCommunityApplyMovieDetailModelProvider;
    private Provider<CommunityApplyMovieDetailContract.View> provideCommunityApplyMovieDetailViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCommunityApplyMovieDetailComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.communityApplyMovieDetailModelProvider = DoubleCheck.provider(CommunityApplyMovieDetailModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieDetailModelProvider = DoubleCheck.provider(CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailModelFactory.create(builder.communityApplyMovieDetailModule, this.communityApplyMovieDetailModelProvider));
        this.provideCommunityApplyMovieDetailViewProvider = DoubleCheck.provider(CommunityApplyMovieDetailModule_ProvideCommunityApplyMovieDetailViewFactory.create(builder.communityApplyMovieDetailModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.communityApplyMovieDetailPresenterProvider = DoubleCheck.provider(CommunityApplyMovieDetailPresenter_Factory.create(this.provideCommunityApplyMovieDetailModelProvider, this.provideCommunityApplyMovieDetailViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.community.di.component.CommunityApplyMovieDetailComponent
    public void inject(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        injectCommunityApplyMovieDetailActivity(communityApplyMovieDetailActivity);
    }

    private CommunityApplyMovieDetailActivity injectCommunityApplyMovieDetailActivity(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        BaseActivity_MembersInjector.injectMPresenter(communityApplyMovieDetailActivity, this.communityApplyMovieDetailPresenterProvider.get());
        return communityApplyMovieDetailActivity;
    }

    /* loaded from: classes10.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CommunityApplyMovieDetailModule communityApplyMovieDetailModule;

        private Builder() {
        }

        public CommunityApplyMovieDetailComponent build() {
            if (this.communityApplyMovieDetailModule == null) {
                throw new IllegalStateException(CommunityApplyMovieDetailModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCommunityApplyMovieDetailComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder communityApplyMovieDetailModule(CommunityApplyMovieDetailModule communityApplyMovieDetailModule) {
            this.communityApplyMovieDetailModule = (CommunityApplyMovieDetailModule) Preconditions.checkNotNull(communityApplyMovieDetailModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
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
