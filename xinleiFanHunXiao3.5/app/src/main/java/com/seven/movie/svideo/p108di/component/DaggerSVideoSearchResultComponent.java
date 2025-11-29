package com.seven.movie.svideo.p108di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.svideo.mvp.contract.SVideoSearchResultContract;
import com.seven.movie.svideo.mvp.model.SVideoSearchResultModel;
import com.seven.movie.svideo.mvp.model.SVideoSearchResultModel_Factory;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSearchResultFragment;
import com.seven.movie.svideo.mvp.presenter.SVideoSearchResultNewPresenter;
import com.seven.movie.svideo.mvp.presenter.SVideoSearchResultNewPresenter_Factory;
import com.seven.movie.svideo.p108di.module.SVideoSearchResultModule;
import com.seven.movie.svideo.p108di.module.SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory;
import com.seven.movie.svideo.p108di.module.SVideoSearchResultModule_ProvideSVideoSearchResultViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSearchResultComponent */
/* loaded from: classes4.dex */
public final class DaggerSVideoSearchResultComponent implements SVideoSearchResultComponent {
    private AppComponent appComponent;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<SVideoSearchResultContract.Model> provideSVideoSearchResultModelProvider;
    private Provider<SVideoSearchResultContract.View> provideSVideoSearchResultViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private Provider<SVideoSearchResultModel> sVideoSearchResultModelProvider;

    private DaggerSVideoSearchResultComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private SVideoSearchResultNewPresenter getSVideoSearchResultNewPresenter() {
        return injectSVideoSearchResultNewPresenter(SVideoSearchResultNewPresenter_Factory.newSVideoSearchResultNewPresenter(this.provideSVideoSearchResultModelProvider.get(), this.provideSVideoSearchResultViewProvider.get()));
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.sVideoSearchResultModelProvider = DoubleCheck.provider(SVideoSearchResultModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSVideoSearchResultModelProvider = DoubleCheck.provider(SVideoSearchResultModule_ProvideSVideoSearchResultModelFactory.create(builder.sVideoSearchResultModule, this.sVideoSearchResultModelProvider));
        this.provideSVideoSearchResultViewProvider = DoubleCheck.provider(SVideoSearchResultModule_ProvideSVideoSearchResultViewFactory.create(builder.sVideoSearchResultModule));
        this.appComponent = builder.appComponent;
    }

    @Override // com.seven.movie.svideo.p108di.component.SVideoSearchResultComponent
    public void inject(SVideoSearchResultFragment sVideoSearchResultFragment) {
        injectSVideoSearchResultFragment(sVideoSearchResultFragment);
    }

    private SVideoSearchResultNewPresenter injectSVideoSearchResultNewPresenter(SVideoSearchResultNewPresenter sVideoSearchResultNewPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(sVideoSearchResultNewPresenter, (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMApplication(sVideoSearchResultNewPresenter, (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMImageLoader(sVideoSearchResultNewPresenter, (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMAppManager(sVideoSearchResultNewPresenter, (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(sVideoSearchResultNewPresenter, (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method"));
        return sVideoSearchResultNewPresenter;
    }

    private SVideoSearchResultFragment injectSVideoSearchResultFragment(SVideoSearchResultFragment sVideoSearchResultFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoSearchResultFragment, getSVideoSearchResultNewPresenter());
        return sVideoSearchResultFragment;
    }

    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSearchResultComponent$Builder */
    /* loaded from: classes4.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SVideoSearchResultModule sVideoSearchResultModule;

        private Builder() {
        }

        public SVideoSearchResultComponent build() {
            if (this.sVideoSearchResultModule == null) {
                throw new IllegalStateException(SVideoSearchResultModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSVideoSearchResultComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder sVideoSearchResultModule(SVideoSearchResultModule sVideoSearchResultModule) {
            this.sVideoSearchResultModule = (SVideoSearchResultModule) Preconditions.checkNotNull(sVideoSearchResultModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSearchResultComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSearchResultComponent$com_jess_arms_di_component_AppComponent_gson */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSearchResultComponent$com_jess_arms_di_component_AppComponent_application */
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
