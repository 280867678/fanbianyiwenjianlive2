package com.seven.movie.imgsearch.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.imgsearch.di.module.ImgSearchResultModule_ProvideImgSearchResultModelFactory;
import com.seven.movie.imgsearch.di.module.ImgSearchResultModule_ProvideImgSearchResultViewFactory;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$Model;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$View;
import com.seven.movie.imgsearch.mvp.model.ImgSearchResultModel;
import com.seven.movie.imgsearch.mvp.model.ImgSearchResultModel_Factory;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter;
import com.seven.movie.imgsearch.mvp.presenter.ImgSearchResultPresenter_Factory;
import com.seven.movie.imgsearch.mvp.ui.fragment.ImgSearchResultFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerImgSearchResultComponent implements ImgSearchResultComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ImgSearchResultModel> imgSearchResultModelProvider;
    private Provider<ImgSearchResultPresenter> imgSearchResultPresenterProvider;
    private Provider<ImgSearchResultContract$Model> provideImgSearchResultModelProvider;
    private Provider<ImgSearchResultContract$View> provideImgSearchResultViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

    private static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private DaggerImgSearchResultComponent(DaggerImgSearchResultComponent$Builder daggerImgSearchResultComponent$Builder) {
        initialize(daggerImgSearchResultComponent$Builder);
    }

    public static DaggerImgSearchResultComponent$Builder builder() {
        return new DaggerImgSearchResultComponent$Builder(null);
    }

    private void initialize(DaggerImgSearchResultComponent$Builder daggerImgSearchResultComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerImgSearchResultComponent$Builder.access$100(daggerImgSearchResultComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerImgSearchResultComponent$Builder.access$100(daggerImgSearchResultComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerImgSearchResultComponent$Builder.access$100(daggerImgSearchResultComponent$Builder));
        this.imgSearchResultModelProvider = DoubleCheck.provider(ImgSearchResultModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideImgSearchResultModelProvider = DoubleCheck.provider(ImgSearchResultModule_ProvideImgSearchResultModelFactory.create(DaggerImgSearchResultComponent$Builder.access$200(daggerImgSearchResultComponent$Builder), this.imgSearchResultModelProvider));
        this.provideImgSearchResultViewProvider = DoubleCheck.provider(ImgSearchResultModule_ProvideImgSearchResultViewFactory.create(DaggerImgSearchResultComponent$Builder.access$200(daggerImgSearchResultComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerImgSearchResultComponent$Builder.access$100(daggerImgSearchResultComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerImgSearchResultComponent$Builder.access$100(daggerImgSearchResultComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerImgSearchResultComponent$Builder.access$100(daggerImgSearchResultComponent$Builder));
        this.imgSearchResultPresenterProvider = DoubleCheck.provider(ImgSearchResultPresenter_Factory.create(this.provideImgSearchResultModelProvider, this.provideImgSearchResultViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ImgSearchResultFragment imgSearchResultFragment) {
        injectImgSearchResultFragment(imgSearchResultFragment);
    }

    private ImgSearchResultFragment injectImgSearchResultFragment(ImgSearchResultFragment imgSearchResultFragment) {
        BaseFragment_MembersInjector.injectMPresenter(imgSearchResultFragment, (IPresenter) this.imgSearchResultPresenterProvider.get());
        return imgSearchResultFragment;
    }
}
