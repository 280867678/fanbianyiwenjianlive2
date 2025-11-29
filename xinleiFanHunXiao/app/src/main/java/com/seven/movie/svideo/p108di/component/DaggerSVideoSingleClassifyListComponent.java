package com.seven.movie.svideo.p108di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.svideo.mvp.contract.SVideoSingleClassifyListContract;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel;
import com.seven.movie.svideo.mvp.model.SVideoSingleClassifyListModel_Factory;
import com.seven.movie.svideo.mvp.p109ui.fragment.SVideoSingleClassifyListFragment;
import com.seven.movie.svideo.mvp.presenter.SVideoSingleClassifyListPresenter;
import com.seven.movie.svideo.mvp.presenter.SVideoSingleClassifyListPresenter_Factory;
import com.seven.movie.svideo.p108di.module.C5637x16786273;
import com.seven.movie.svideo.p108di.module.C5638x2ccb9393;
import com.seven.movie.svideo.p108di.module.SVideoSingleClassifyListModule;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent */
/* loaded from: classes5.dex */
public final class DaggerSVideoSingleClassifyListComponent implements SVideoSingleClassifyListComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<SVideoSingleClassifyListContract.Model> provideSVideoSingleClassifyListModelProvider;
    private Provider<SVideoSingleClassifyListContract.View> provideSVideoSingleClassifyListViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<SVideoSingleClassifyListModel> sVideoSingleClassifyListModelProvider;
    private Provider<SVideoSingleClassifyListPresenter> sVideoSingleClassifyListPresenterProvider;

    private DaggerSVideoSingleClassifyListComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.sVideoSingleClassifyListModelProvider = DoubleCheck.provider(SVideoSingleClassifyListModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideSVideoSingleClassifyListModelProvider = DoubleCheck.provider(C5637x16786273.create(builder.sVideoSingleClassifyListModule, this.sVideoSingleClassifyListModelProvider));
        this.provideSVideoSingleClassifyListViewProvider = DoubleCheck.provider(C5638x2ccb9393.create(builder.sVideoSingleClassifyListModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.sVideoSingleClassifyListPresenterProvider = DoubleCheck.provider(SVideoSingleClassifyListPresenter_Factory.create(this.provideSVideoSingleClassifyListModelProvider, this.provideSVideoSingleClassifyListViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.svideo.p108di.component.SVideoSingleClassifyListComponent
    public void inject(SVideoSingleClassifyListFragment sVideoSingleClassifyListFragment) {
        injectSVideoSingleClassifyListFragment(sVideoSingleClassifyListFragment);
    }

    private SVideoSingleClassifyListFragment injectSVideoSingleClassifyListFragment(SVideoSingleClassifyListFragment sVideoSingleClassifyListFragment) {
        BaseFragment_MembersInjector.injectMPresenter(sVideoSingleClassifyListFragment, this.sVideoSingleClassifyListPresenterProvider.get());
        return sVideoSingleClassifyListFragment;
    }

    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$Builder */
    /* loaded from: classes4.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private SVideoSingleClassifyListModule sVideoSingleClassifyListModule;

        private Builder() {
        }

        public SVideoSingleClassifyListComponent build() {
            if (this.sVideoSingleClassifyListModule == null) {
                throw new IllegalStateException(SVideoSingleClassifyListModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerSVideoSingleClassifyListComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder sVideoSingleClassifyListModule(SVideoSingleClassifyListModule sVideoSingleClassifyListModule) {
            this.sVideoSingleClassifyListModule = (SVideoSingleClassifyListModule) Preconditions.checkNotNull(sVideoSingleClassifyListModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes5.dex */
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
    /* renamed from: com.seven.movie.svideo.di.component.DaggerSVideoSingleClassifyListComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes5.dex */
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
