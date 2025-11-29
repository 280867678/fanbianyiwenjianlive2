package com.seven.movie.player.p098di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import com.seven.movie.player.mvp.model.LongVideoDetailPlayerModel;
import com.seven.movie.player.mvp.model.LongVideoDetailPlayerModel_Factory;
import com.seven.movie.player.mvp.p099ui.activity.LongVideoDetailPlayerActivity;
import com.seven.movie.player.mvp.presenter.LongVideoDetailPlayerPresenter;
import com.seven.movie.player.mvp.presenter.LongVideoDetailPlayerPresenter_Factory;
import com.seven.movie.player.p098di.component.LongVideoDetailPlayerComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent */
/* loaded from: classes3.dex */
public final class DaggerLongVideoDetailPlayerComponent implements LongVideoDetailPlayerComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<LongVideoDetailPlayerModel> longVideoDetailPlayerModelProvider;
    private Provider<LongVideoDetailPlayerPresenter> longVideoDetailPlayerPresenterProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<LongVideoDetailPlayerContract.View> viewProvider;

    private DaggerLongVideoDetailPlayerComponent(Builder builder) {
        initialize(builder);
    }

    public static LongVideoDetailPlayerComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.longVideoDetailPlayerModelProvider = DoubleCheck.provider(LongVideoDetailPlayerModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.viewProvider = InstanceFactory.create(builder.view);
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.longVideoDetailPlayerPresenterProvider = DoubleCheck.provider(LongVideoDetailPlayerPresenter_Factory.create(this.longVideoDetailPlayerModelProvider, this.viewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.player.p098di.component.LongVideoDetailPlayerComponent
    public void inject(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity) {
        injectLongVideoDetailPlayerActivity(longVideoDetailPlayerActivity);
    }

    private LongVideoDetailPlayerActivity injectLongVideoDetailPlayerActivity(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity) {
        BaseActivity_MembersInjector.injectMPresenter(longVideoDetailPlayerActivity, this.longVideoDetailPlayerPresenterProvider.get());
        return longVideoDetailPlayerActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder implements LongVideoDetailPlayerComponent.Builder {
        private AppComponent appComponent;
        private LongVideoDetailPlayerContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.player.p098di.component.LongVideoDetailPlayerComponent.Builder
        public LongVideoDetailPlayerComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerLongVideoDetailPlayerComponent(this);
            } else {
                throw new IllegalStateException(LongVideoDetailPlayerContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.player.p098di.component.LongVideoDetailPlayerComponent.Builder
        public Builder view(LongVideoDetailPlayerContract.View view) {
            this.view = (LongVideoDetailPlayerContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.player.p098di.component.LongVideoDetailPlayerComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes3.dex */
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
    /* renamed from: com.seven.movie.player.di.component.DaggerLongVideoDetailPlayerComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes3.dex */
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
