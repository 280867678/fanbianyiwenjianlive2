package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.FeedBackOrder2Contract;
import com.seven.movie.user.mvp.model.FeedBackOrder2Model;
import com.seven.movie.user.mvp.model.FeedBackOrder2Model_Factory;
import com.seven.movie.user.mvp.p113ui.activity.FeedBackOrder2Activity;
import com.seven.movie.user.mvp.presenter.FeedBackOrder2Presenter;
import com.seven.movie.user.mvp.presenter.FeedBackOrder2Presenter_Factory;
import com.seven.movie.user.p112di.module.FeedBackOrder2Module;
import com.seven.movie.user.p112di.module.FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory;
import com.seven.movie.user.p112di.module.FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component */
/* loaded from: classes6.dex */
public final class DaggerFeedBackOrder2Component implements FeedBackOrder2Component {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<FeedBackOrder2Model> feedBackOrder2ModelProvider;
    private Provider<FeedBackOrder2Presenter> feedBackOrder2PresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<FeedBackOrder2Contract.Model> provideFeedBackOrder2ModelProvider;
    private Provider<FeedBackOrder2Contract.View> provideFeedBackOrder2ViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerFeedBackOrder2Component(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.feedBackOrder2ModelProvider = DoubleCheck.provider(FeedBackOrder2Model_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideFeedBackOrder2ModelProvider = DoubleCheck.provider(FeedBackOrder2Module_ProvideFeedBackOrder2ModelFactory.create(builder.feedBackOrder2Module, this.feedBackOrder2ModelProvider));
        this.provideFeedBackOrder2ViewProvider = DoubleCheck.provider(FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory.create(builder.feedBackOrder2Module));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.feedBackOrder2PresenterProvider = DoubleCheck.provider(FeedBackOrder2Presenter_Factory.create(this.provideFeedBackOrder2ModelProvider, this.provideFeedBackOrder2ViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.FeedBackOrder2Component
    public void inject(FeedBackOrder2Activity feedBackOrder2Activity) {
        injectFeedBackOrder2Activity(feedBackOrder2Activity);
    }

    private FeedBackOrder2Activity injectFeedBackOrder2Activity(FeedBackOrder2Activity feedBackOrder2Activity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackOrder2Activity, this.feedBackOrder2PresenterProvider.get());
        return feedBackOrder2Activity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private FeedBackOrder2Module feedBackOrder2Module;

        private Builder() {
        }

        public FeedBackOrder2Component build() {
            if (this.feedBackOrder2Module == null) {
                throw new IllegalStateException(FeedBackOrder2Module.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerFeedBackOrder2Component(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder feedBackOrder2Module(FeedBackOrder2Module feedBackOrder2Module) {
            this.feedBackOrder2Module = (FeedBackOrder2Module) Preconditions.checkNotNull(feedBackOrder2Module);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackOrder2Component$com_jess_arms_di_component_AppComponent_appManager */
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
