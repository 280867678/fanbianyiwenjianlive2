package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.UpLongVideoModule_ProvideUpLongVideoModelFactory;
import com.seven.movie.lvideo.di.module.UpLongVideoModule_ProvideUpLongVideoViewFactory;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.UpLongVideoContract$View;
import com.seven.movie.lvideo.mvp.model.UpLongVideoModel;
import com.seven.movie.lvideo.mvp.model.UpLongVideoModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.UpLongVideoPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.fragment.UpLongVideoFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerUpLongVideoComponent implements UpLongVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<UpLongVideoContract$Model> provideUpLongVideoModelProvider;
    private Provider<UpLongVideoContract$View> provideUpLongVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<UpLongVideoModel> upLongVideoModelProvider;
    private Provider<UpLongVideoPresenter> upLongVideoPresenterProvider;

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

    private DaggerUpLongVideoComponent(DaggerUpLongVideoComponent$Builder daggerUpLongVideoComponent$Builder) {
        initialize(daggerUpLongVideoComponent$Builder);
    }

    public static DaggerUpLongVideoComponent$Builder builder() {
        return new DaggerUpLongVideoComponent$Builder(null);
    }

    private void initialize(DaggerUpLongVideoComponent$Builder daggerUpLongVideoComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerUpLongVideoComponent$Builder.access$100(daggerUpLongVideoComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerUpLongVideoComponent$Builder.access$100(daggerUpLongVideoComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerUpLongVideoComponent$Builder.access$100(daggerUpLongVideoComponent$Builder));
        this.upLongVideoModelProvider = DoubleCheck.provider(UpLongVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideUpLongVideoModelProvider = DoubleCheck.provider(UpLongVideoModule_ProvideUpLongVideoModelFactory.create(DaggerUpLongVideoComponent$Builder.access$200(daggerUpLongVideoComponent$Builder), this.upLongVideoModelProvider));
        this.provideUpLongVideoViewProvider = DoubleCheck.provider(UpLongVideoModule_ProvideUpLongVideoViewFactory.create(DaggerUpLongVideoComponent$Builder.access$200(daggerUpLongVideoComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerUpLongVideoComponent$Builder.access$100(daggerUpLongVideoComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerUpLongVideoComponent$Builder.access$100(daggerUpLongVideoComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerUpLongVideoComponent$Builder.access$100(daggerUpLongVideoComponent$Builder));
        this.upLongVideoPresenterProvider = DoubleCheck.provider(UpLongVideoPresenter_Factory.create(this.provideUpLongVideoModelProvider, this.provideUpLongVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(UpLongVideoFragment upLongVideoFragment) {
        injectUpLongVideoFragment(upLongVideoFragment);
    }

    private UpLongVideoFragment injectUpLongVideoFragment(UpLongVideoFragment upLongVideoFragment) {
        BaseFragment_MembersInjector.injectMPresenter(upLongVideoFragment, (IPresenter) this.upLongVideoPresenterProvider.get());
        return upLongVideoFragment;
    }
}
