package com.seven.movie.splash.p106di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.splash.mvp.contract.SplashContract;
import com.seven.movie.splash.mvp.model.SplashModel;
import com.seven.movie.splash.mvp.model.SplashModel_Factory;
import com.seven.movie.splash.mvp.p107ui.activity.SplashActivity2;
import com.seven.movie.splash.mvp.presenter.SplashPresenter2;
import com.seven.movie.splash.mvp.presenter.SplashPresenter2_Factory;
import com.seven.movie.splash.p106di.module.SplashModule;
import com.seven.movie.splash.p106di.module.SplashModule_ProvideSplashModelFactory;
import com.seven.movie.splash.p106di.module.SplashModule_ProvideSplashViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.splash.di.component.DaggerSplashComponent */
/* loaded from: classes4.dex */
public final class DaggerSplashComponent implements SplashComponent {
    private AppComponent appComponent;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<SplashContract.Model> provideSplashModelProvider;
    private Provider<SplashContract.View> provideSplashViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private Provider<SplashModel> splashModelProvider;

    private DaggerSplashComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private SplashPresenter2 getSplashPresenter2() {
        return injectSplashPresenter2(SplashPresenter2_Factory.newSplashPresenter2(this.provideSplashModelProvider.get(), this.provideSplashViewProvider.get()));
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.splashModelProvider = DoubleCheck.provider(SplashModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSplashModelProvider = DoubleCheck.provider(SplashModule_ProvideSplashModelFactory.create(builder.splashModule, this.splashModelProvider));
        this.provideSplashViewProvider = DoubleCheck.provider(SplashModule_ProvideSplashViewFactory.create(builder.splashModule));
        this.appComponent = builder.appComponent;
    }

    @Override // com.seven.movie.splash.p106di.component.SplashComponent
    public void inject(SplashActivity2 splashActivity2) {
        injectSplashActivity2(splashActivity2);
    }

    private SplashPresenter2 injectSplashPresenter2(SplashPresenter2 splashPresenter2) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(splashPresenter2, (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMApplication(splashPresenter2, (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMImageLoader(splashPresenter2, (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMAppManager(splashPresenter2, (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(splashPresenter2, (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method"));
        return splashPresenter2;
    }

    private SplashActivity2 injectSplashActivity2(SplashActivity2 splashActivity2) {
        BaseActivity_MembersInjector.injectMPresenter(splashActivity2, getSplashPresenter2());
        return splashActivity2;
    }

    /* renamed from: com.seven.movie.splash.di.component.DaggerSplashComponent$Builder */
    /* loaded from: classes4.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SplashModule splashModule;

        private Builder() {
        }

        public SplashComponent build() {
            if (this.splashModule == null) {
                throw new IllegalStateException(SplashModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSplashComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder splashModule(SplashModule splashModule) {
            this.splashModule = (SplashModule) Preconditions.checkNotNull(splashModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.splash.di.component.DaggerSplashComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.splash.di.component.DaggerSplashComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes4.dex */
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
    /* renamed from: com.seven.movie.splash.di.component.DaggerSplashComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes4.dex */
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
}
