package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract;
import com.seven.movie.user.mvp.model.FeedBackDetail2Model;
import com.seven.movie.user.mvp.model.FeedBackDetail2Model_Factory;
import com.seven.movie.user.mvp.p113ui.activity.FeedBackDetail2Activity;
import com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter;
import com.seven.movie.user.mvp.presenter.FeedBackDetail2Presenter_Factory;
import com.seven.movie.user.p112di.module.FeedBackDetail2Module;
import com.seven.movie.user.p112di.module.FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory;
import com.seven.movie.user.p112di.module.FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component */
/* loaded from: classes6.dex */
public final class DaggerFeedBackDetail2Component implements FeedBackDetail2Component {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<FeedBackDetail2Model> feedBackDetail2ModelProvider;
    private Provider<FeedBackDetail2Presenter> feedBackDetail2PresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<FeedBackDetail2Contract.Model> provideFeedBackDetail2ModelProvider;
    private Provider<FeedBackDetail2Contract.View> provideFeedBackDetail2ViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerFeedBackDetail2Component(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.feedBackDetail2ModelProvider = DoubleCheck.provider(FeedBackDetail2Model_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideFeedBackDetail2ModelProvider = DoubleCheck.provider(FeedBackDetail2Module_ProvideFeedBackDetail2ModelFactory.create(builder.feedBackDetail2Module, this.feedBackDetail2ModelProvider));
        this.provideFeedBackDetail2ViewProvider = DoubleCheck.provider(FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory.create(builder.feedBackDetail2Module));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.feedBackDetail2PresenterProvider = DoubleCheck.provider(FeedBackDetail2Presenter_Factory.create(this.provideFeedBackDetail2ModelProvider, this.provideFeedBackDetail2ViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.user.p112di.component.FeedBackDetail2Component
    public void inject(FeedBackDetail2Activity feedBackDetail2Activity) {
        injectFeedBackDetail2Activity(feedBackDetail2Activity);
    }

    private FeedBackDetail2Activity injectFeedBackDetail2Activity(FeedBackDetail2Activity feedBackDetail2Activity) {
        BaseActivity_MembersInjector.injectMPresenter(feedBackDetail2Activity, this.feedBackDetail2PresenterProvider.get());
        return feedBackDetail2Activity;
    }

    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private FeedBackDetail2Module feedBackDetail2Module;

        private Builder() {
        }

        public FeedBackDetail2Component build() {
            if (this.feedBackDetail2Module == null) {
                throw new IllegalStateException(FeedBackDetail2Module.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerFeedBackDetail2Component(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder feedBackDetail2Module(FeedBackDetail2Module feedBackDetail2Module) {
            this.feedBackDetail2Module = (FeedBackDetail2Module) Preconditions.checkNotNull(feedBackDetail2Module);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$com_jess_arms_di_component_AppComponent_application */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$com_jess_arms_di_component_AppComponent_rxErrorHandler */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$com_jess_arms_di_component_AppComponent_imageLoader */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerFeedBackDetail2Component$com_jess_arms_di_component_AppComponent_appManager */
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
