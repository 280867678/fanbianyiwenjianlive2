package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.FeedBackOrderContract;
import com.seven.movie.user.mvp.model.FeedBackOrderModel;
import com.seven.movie.user.mvp.model.FeedBackOrderModel_Factory;
import com.seven.movie.user.mvp.p113ui.activity.FeedBackOrderActivity;
import com.seven.movie.user.mvp.presenter.FeedBackOrderPresenter;
import com.seven.movie.user.mvp.presenter.FeedBackOrderPresenter_Factory;
import com.seven.movie.user.p112di.module.FeedBackOrderModule;
import com.seven.movie.user.p112di.module.FeedBackOrderModule_ProvideFeedBackOrderModelFactory;
import com.seven.movie.user.p112di.module.FeedBackOrderModule_ProvideFeedBackOrderViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent */
/* loaded from: classes6.dex */
public final class DaggerFeedBackOrderComponent implements FeedBackOrderComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<FeedBackOrderModel> feedBackOrderModelProvider;
    private Provider<FeedBackOrderPresenter> feedBackOrderPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<FeedBackOrderContract.Model> provideFeedBackOrderModelProvider;
    private Provider<FeedBackOrderContract.View> provideFeedBackOrderViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerFeedBackOrderComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.feedBackOrderModelProvider = DoubleCheck.provider(FeedBackOrderModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideFeedBackOrderModelProvider = DoubleCheck.provider(FeedBackOrderModule_ProvideFeedBackOrderModelFactory.create(builder.feedBackOrderModule, this.feedBackOrderModelProvider));
        this.provideFeedBackOrderViewProvider = DoubleCheck.provider(FeedBackOrderModule_ProvideFeedBackOrderViewFactory.create(builder.feedBackOrderModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.feedBackOrderPresenterProvider = DoubleCheck.provider(FeedBackOrderPresenter_Factory.create(this.provideFeedBackOrderModelProvider, this.provideFeedBackOrderViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.FeedBackOrderComponent
    public void inject(FeedBackOrderActivity feedBackOrderActivity) {
        injectFeedBackOrderActivity(feedBackOrderActivity);
    }

    private FeedBackOrderActivity injectFeedBackOrderActivity(FeedBackOrderActivity feedBackOrderActivity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackOrderActivity, this.feedBackOrderPresenterProvider.get());
        return feedBackOrderActivity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private FeedBackOrderModule feedBackOrderModule;

        private Builder() {
        }

        public FeedBackOrderComponent build() {
            if (this.feedBackOrderModule == null) {
                throw new IllegalStateException(FeedBackOrderModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerFeedBackOrderComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder feedBackOrderModule(FeedBackOrderModule feedBackOrderModule) {
            this.feedBackOrderModule = (FeedBackOrderModule) Preconditions.checkNotNull(feedBackOrderModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrderComponent$com_jess_arms_di_component_AppComponent_appManager */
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
