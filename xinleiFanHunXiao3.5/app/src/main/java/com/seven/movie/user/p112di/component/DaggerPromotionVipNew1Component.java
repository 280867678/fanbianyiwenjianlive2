package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.PromotionVipNew1Contract;
import com.seven.movie.user.mvp.model.PromotionVipNew1Model;
import com.seven.movie.user.mvp.model.PromotionVipNew1Model_Factory;
import com.seven.movie.user.mvp.p113ui.fragment.PromotionVipNew1Fragment;
import com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter;
import com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter_Factory;
import com.seven.movie.user.p112di.module.PromotionVipNew1Module;
import com.seven.movie.user.p112di.module.PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory;
import com.seven.movie.user.p112di.module.PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component */
/* loaded from: classes6.dex */
public final class DaggerPromotionVipNew1Component implements PromotionVipNew1Component {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<PromotionVipNew1Model> promotionVipNew1ModelProvider;
    private Provider<PromotionVipNew1Presenter> promotionVipNew1PresenterProvider;
    private Provider<PromotionVipNew1Contract.Model> providePromotionVipNew1ModelProvider;
    private Provider<PromotionVipNew1Contract.View> providePromotionVipNew1ViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerPromotionVipNew1Component(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.promotionVipNew1ModelProvider = DoubleCheck.provider(PromotionVipNew1Model_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.providePromotionVipNew1ModelProvider = DoubleCheck.provider(PromotionVipNew1Module_ProvidePromotionVipNew1ModelFactory.create(builder.promotionVipNew1Module, this.promotionVipNew1ModelProvider));
        this.providePromotionVipNew1ViewProvider = DoubleCheck.provider(PromotionVipNew1Module_ProvidePromotionVipNew1ViewFactory.create(builder.promotionVipNew1Module));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.promotionVipNew1PresenterProvider = DoubleCheck.provider(PromotionVipNew1Presenter_Factory.create(this.providePromotionVipNew1ModelProvider, this.providePromotionVipNew1ViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.PromotionVipNew1Component
    public void inject(PromotionVipNew1Fragment promotionVipNew1Fragment) {
        injectPromotionVipNew1Fragment(promotionVipNew1Fragment);
    }

    private PromotionVipNew1Fragment injectPromotionVipNew1Fragment(PromotionVipNew1Fragment promotionVipNew1Fragment) {
        BaseFragment_MembersInjector.injectMPresenter(promotionVipNew1Fragment, this.promotionVipNew1PresenterProvider.get());
        return promotionVipNew1Fragment;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private PromotionVipNew1Module promotionVipNew1Module;

        private Builder() {
        }

        public PromotionVipNew1Component build() {
            if (this.promotionVipNew1Module == null) {
                throw new IllegalStateException(PromotionVipNew1Module.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerPromotionVipNew1Component(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder promotionVipNew1Module(PromotionVipNew1Module promotionVipNew1Module) {
            this.promotionVipNew1Module = (PromotionVipNew1Module) Preconditions.checkNotNull(promotionVipNew1Module);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerPromotionVipNew1Component$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes6.dex */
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
