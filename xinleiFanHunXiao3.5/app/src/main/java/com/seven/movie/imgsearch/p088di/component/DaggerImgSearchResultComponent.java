package com.seven.movie.imgsearch.p088di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract;
import com.seven.movie.imgsearch.mvp.model.ImgSearchResultModel;
import com.seven.movie.imgsearch.mvp.model.ImgSearchResultModel_Factory;
import com.seven.movie.imgsearch.mvp.p089ui.fragment.ImgSearchResultFragment;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter_Factory;
import com.seven.movie.imgsearch.p088di.module.ImgSearchResultModule;
import com.seven.movie.imgsearch.p088di.module.ImgSearchResultModule_ProvideImgSearchResultModelFactory;
import com.seven.movie.imgsearch.p088di.module.ImgSearchResultModule_ProvideImgSearchResultViewFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent */
/* loaded from: classes13.dex */
public final class DaggerImgSearchResultComponent implements ImgSearchResultComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ImgSearchResultModel> imgSearchResultModelProvider;
    private Provider<ImgSearchResultPresenter> imgSearchResultPresenterProvider;
    private Provider<ImgSearchResultContract.Model> provideImgSearchResultModelProvider;
    private Provider<ImgSearchResultContract.View> provideImgSearchResultViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private DaggerImgSearchResultComponent(Builder builder) {
        initialize(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.imgSearchResultModelProvider = DoubleCheck.provider(ImgSearchResultModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideImgSearchResultModelProvider = DoubleCheck.provider(ImgSearchResultModule_ProvideImgSearchResultModelFactory.create(builder.imgSearchResultModule, this.imgSearchResultModelProvider));
        this.provideImgSearchResultViewProvider = DoubleCheck.provider(ImgSearchResultModule_ProvideImgSearchResultViewFactory.create(builder.imgSearchResultModule));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(builder.appComponent);
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(builder.appComponent);
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(builder.appComponent);
        this.imgSearchResultPresenterProvider = DoubleCheck.provider(ImgSearchResultPresenter_Factory.create(this.provideImgSearchResultModelProvider, this.provideImgSearchResultViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    @Override // com.seven.movie.imgsearch.p088di.component.ImgSearchResultComponent
    public void inject(ImgSearchResultFragment imgSearchResultFragment) {
        injectImgSearchResultFragment(imgSearchResultFragment);
    }

    private ImgSearchResultFragment injectImgSearchResultFragment(ImgSearchResultFragment imgSearchResultFragment) {
        BaseFragment_MembersInjector.injectMPresenter(imgSearchResultFragment, this.imgSearchResultPresenterProvider.get());
        return imgSearchResultFragment;
    }

    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$Builder */
    /* loaded from: classes13.dex */
    public static final class Builder {
        private AppComponent appComponent;
        private ImgSearchResultModule imgSearchResultModule;

        private Builder() {
        }

        public ImgSearchResultComponent build() {
            if (this.imgSearchResultModule == null) {
                throw new IllegalStateException(ImgSearchResultModule.class.getCanonicalName() + " must be set");
            } else if (this.appComponent != null) {
                return new DaggerImgSearchResultComponent(this);
            } else {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            }
        }

        public Builder imgSearchResultModule(ImgSearchResultModule imgSearchResultModule) {
            this.imgSearchResultModule = (ImgSearchResultModule) Preconditions.checkNotNull(imgSearchResultModule);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$com_jess_arms_di_component_AppComponent_rxErrorHandler */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$com_jess_arms_di_component_AppComponent_imageLoader */
    /* loaded from: classes13.dex */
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
    /* renamed from: com.seven.movie.imgsearch.di.component.DaggerImgSearchResultComponent$com_jess_arms_di_component_AppComponent_appManager */
    /* loaded from: classes13.dex */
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
