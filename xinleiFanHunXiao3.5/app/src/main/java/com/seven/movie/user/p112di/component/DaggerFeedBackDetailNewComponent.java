package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.FeedBackDetailNewContract;
import com.seven.movie.user.mvp.model.FeedBackDetailNewModel;
import com.seven.movie.user.mvp.model.FeedBackDetailNewModel_Factory;
import com.seven.movie.user.mvp.p113ui.activity.FeedBackDetailNewActivity;
import com.seven.movie.user.mvp.presenter.FeedBackDetailNewPresenter;
import com.seven.movie.user.mvp.presenter.FeedBackDetailNewPresenter_Factory;
import com.seven.movie.user.p112di.module.FeedBackDetailNewModule;
import com.seven.movie.user.p112di.module.FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory;
import com.seven.movie.user.p112di.module.FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent */
/* loaded from: classes6.dex */
public final class DaggerFeedBackDetailNewComponent implements FeedBackDetailNewComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<FeedBackDetailNewModel> feedBackDetailNewModelProvider;
    private Provider<FeedBackDetailNewPresenter> feedBackDetailNewPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<FeedBackDetailNewContract.Model> provideFeedBackDetailNewModelProvider;
    private Provider<FeedBackDetailNewContract.View> provideFeedBackDetailNewViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerFeedBackDetailNewComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.feedBackDetailNewModelProvider = DoubleCheck.provider(FeedBackDetailNewModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideFeedBackDetailNewModelProvider = DoubleCheck.provider(FeedBackDetailNewModule_ProvideFeedBackDetailNewModelFactory.create(builder.feedBackDetailNewModule, this.feedBackDetailNewModelProvider));
        this.provideFeedBackDetailNewViewProvider = DoubleCheck.provider(FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory.create(builder.feedBackDetailNewModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.feedBackDetailNewPresenterProvider = DoubleCheck.provider(FeedBackDetailNewPresenter_Factory.create(this.provideFeedBackDetailNewModelProvider, this.provideFeedBackDetailNewViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.FeedBackDetailNewComponent
    public void inject(FeedBackDetailNewActivity feedBackDetailNewActivity) {
        injectFeedBackDetailNewActivity(feedBackDetailNewActivity);
    }

    private FeedBackDetailNewActivity injectFeedBackDetailNewActivity(FeedBackDetailNewActivity feedBackDetailNewActivity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackDetailNewActivity, this.feedBackDetailNewPresenterProvider.get());
        return feedBackDetailNewActivity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private FeedBackDetailNewModule feedBackDetailNewModule;

        private Builder() {
        }

        public FeedBackDetailNewComponent build() {
            if (this.feedBackDetailNewModule == null) {
                throw new IllegalStateException(FeedBackDetailNewModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerFeedBackDetailNewComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder feedBackDetailNewModule(FeedBackDetailNewModule feedBackDetailNewModule) {
            this.feedBackDetailNewModule = (FeedBackDetailNewModule) Preconditions.checkNotNull(feedBackDetailNewModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetailNewComponent$com_jess_arms_di_component_AppComponent_appManager */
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
