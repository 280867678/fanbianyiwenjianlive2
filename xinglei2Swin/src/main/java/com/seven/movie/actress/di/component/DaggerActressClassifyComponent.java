package com.seven.movie.actress.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.actress.di.module.ActressClassifyModule_ProvideActressClassifyModelFactory;
import com.seven.movie.actress.di.module.ActressClassifyModule_ProvideActressClassifyViewFactory;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$Model;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$View;
import com.seven.movie.actress.mvp.model.ActressClassifyModel;
import com.seven.movie.actress.mvp.model.ActressClassifyModel_Factory;
import com.seven.movie.actress.mvp.presenter.ActressClassifyPresenter;
import com.seven.movie.actress.mvp.presenter.ActressClassifyPresenter_Factory;
import com.seven.movie.actress.mvp.ui.fragment.ActressClassifyFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerActressClassifyComponent implements ActressClassifyComponent {
    private Provider<ActressClassifyModel> actressClassifyModelProvider;
    private Provider<ActressClassifyPresenter> actressClassifyPresenterProvider;
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ActressClassifyContract$Model> provideActressClassifyModelProvider;
    private Provider<ActressClassifyContract$View> provideActressClassifyViewProvider;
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

    private DaggerActressClassifyComponent(DaggerActressClassifyComponent$Builder daggerActressClassifyComponent$Builder) {
        initialize(daggerActressClassifyComponent$Builder);
    }

    public static DaggerActressClassifyComponent$Builder builder() {
        return new DaggerActressClassifyComponent$Builder(null);
    }

    private void initialize(DaggerActressClassifyComponent$Builder daggerActressClassifyComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerActressClassifyComponent$Builder.access$100(daggerActressClassifyComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerActressClassifyComponent$Builder.access$100(daggerActressClassifyComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerActressClassifyComponent$Builder.access$100(daggerActressClassifyComponent$Builder));
        this.actressClassifyModelProvider = DoubleCheck.provider(ActressClassifyModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideActressClassifyModelProvider = DoubleCheck.provider(ActressClassifyModule_ProvideActressClassifyModelFactory.create(DaggerActressClassifyComponent$Builder.access$200(daggerActressClassifyComponent$Builder), this.actressClassifyModelProvider));
        this.provideActressClassifyViewProvider = DoubleCheck.provider(ActressClassifyModule_ProvideActressClassifyViewFactory.create(DaggerActressClassifyComponent$Builder.access$200(daggerActressClassifyComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerActressClassifyComponent$Builder.access$100(daggerActressClassifyComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerActressClassifyComponent$Builder.access$100(daggerActressClassifyComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerActressClassifyComponent$Builder.access$100(daggerActressClassifyComponent$Builder));
        this.actressClassifyPresenterProvider = DoubleCheck.provider(ActressClassifyPresenter_Factory.create(this.provideActressClassifyModelProvider, this.provideActressClassifyViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ActressClassifyFragment actressClassifyFragment) {
        injectActressClassifyFragment(actressClassifyFragment);
    }

    private ActressClassifyFragment injectActressClassifyFragment(ActressClassifyFragment actressClassifyFragment) {
        BaseFragment_MembersInjector.injectMPresenter(actressClassifyFragment, (IPresenter) this.actressClassifyPresenterProvider.get());
        return actressClassifyFragment;
    }
}
