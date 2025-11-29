package com.seven.movie.community.p072di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditItemModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditItemModel_Factory;
import com.seven.movie.community.mvp.p073ui.fragment.CommunityApplyMovieEditItemFragment;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter_Factory;
import com.seven.movie.community.p072di.module.C4374xd1a4e733;
import com.seven.movie.community.p072di.module.C4375x4b9b76d3;
import com.seven.movie.community.p072di.module.CommunityApplyMovieEditItemModule;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent */
/* loaded from: classes11.dex */
public final class DaggerCommunityApplyMovieEditItemComponent implements CommunityApplyMovieEditItemComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieEditItemModel> communityApplyMovieEditItemModelProvider;
    private Provider<CommunityApplyMovieEditItemPresenter> communityApplyMovieEditItemPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieEditItemContract.Model> provideCommunityApplyMovieEditItemModelProvider;
    private Provider<CommunityApplyMovieEditItemContract.View> provideCommunityApplyMovieEditItemViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerCommunityApplyMovieEditItemComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.communityApplyMovieEditItemModelProvider = DoubleCheck.provider(CommunityApplyMovieEditItemModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieEditItemModelProvider = DoubleCheck.provider(C4374xd1a4e733.create(builder.communityApplyMovieEditItemModule, this.communityApplyMovieEditItemModelProvider));
        this.provideCommunityApplyMovieEditItemViewProvider = DoubleCheck.provider(C4375x4b9b76d3.create(builder.communityApplyMovieEditItemModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.communityApplyMovieEditItemPresenterProvider = DoubleCheck.provider(CommunityApplyMovieEditItemPresenter_Factory.create(this.provideCommunityApplyMovieEditItemModelProvider, this.provideCommunityApplyMovieEditItemViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.community.p072di.component.CommunityApplyMovieEditItemComponent
    public void inject(CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment) {
        injectCommunityApplyMovieEditItemFragment(communityApplyMovieEditItemFragment);
    }

    private CommunityApplyMovieEditItemFragment injectCommunityApplyMovieEditItemFragment(CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieEditItemFragment, this.communityApplyMovieEditItemPresenterProvider.get());
        return communityApplyMovieEditItemFragment;
    }

    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$Builder */
    /* loaded from: classes11.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule;

        private Builder() {
        }

        public CommunityApplyMovieEditItemComponent build() {
            if (this.communityApplyMovieEditItemModule == null) {
                throw new IllegalStateException(CommunityApplyMovieEditItemModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerCommunityApplyMovieEditItemComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder communityApplyMovieEditItemModule(CommunityApplyMovieEditItemModule communityApplyMovieEditItemModule) {
            this.communityApplyMovieEditItemModule = (CommunityApplyMovieEditItemModule) Preconditions.checkNotNull(communityApplyMovieEditItemModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.community.di.component.DaggerCommunityApplyMovieEditItemComponent$com_jess_arms_di_component_AppComponent_appManager */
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
