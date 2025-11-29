package com.seven.movie.home.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.di.module.NewerHomeModule_ProvideNewerHomeModelFactory;
import com.seven.movie.home.di.module.NewerHomeModule_ProvideNewerHomeViewFactory;
import com.seven.movie.home.mvp.contract.NewerHomeContract$Model;
import com.seven.movie.home.mvp.contract.NewerHomeContract$View;
import com.seven.movie.home.mvp.model.NewerHomeModel;
import com.seven.movie.home.mvp.model.NewerHomeModel_Factory;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter;
import com.seven.movie.home.mvp.presenter.NewerHomePresenter_Factory;
import com.seven.movie.home.mvp.ui.fragment.NewerHomeFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerNewerHomeComponent implements NewerHomeComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<NewerHomeModel> newerHomeModelProvider;
    private Provider<NewerHomePresenter> newerHomePresenterProvider;
    private Provider<NewerHomeContract$Model> provideNewerHomeModelProvider;
    private Provider<NewerHomeContract$View> provideNewerHomeViewProvider;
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

    private DaggerNewerHomeComponent(DaggerNewerHomeComponent$Builder daggerNewerHomeComponent$Builder) {
        initialize(daggerNewerHomeComponent$Builder);
    }

    public static DaggerNewerHomeComponent$Builder builder() {
        return new DaggerNewerHomeComponent$Builder(null);
    }

    private void initialize(DaggerNewerHomeComponent$Builder daggerNewerHomeComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerNewerHomeComponent$Builder.access$100(daggerNewerHomeComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerNewerHomeComponent$Builder.access$100(daggerNewerHomeComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerNewerHomeComponent$Builder.access$100(daggerNewerHomeComponent$Builder));
        this.newerHomeModelProvider = DoubleCheck.provider(NewerHomeModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideNewerHomeModelProvider = DoubleCheck.provider(NewerHomeModule_ProvideNewerHomeModelFactory.create(DaggerNewerHomeComponent$Builder.access$200(daggerNewerHomeComponent$Builder), this.newerHomeModelProvider));
        this.provideNewerHomeViewProvider = DoubleCheck.provider(NewerHomeModule_ProvideNewerHomeViewFactory.create(DaggerNewerHomeComponent$Builder.access$200(daggerNewerHomeComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerNewerHomeComponent$Builder.access$100(daggerNewerHomeComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerNewerHomeComponent$Builder.access$100(daggerNewerHomeComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerNewerHomeComponent$Builder.access$100(daggerNewerHomeComponent$Builder));
        this.newerHomePresenterProvider = DoubleCheck.provider(NewerHomePresenter_Factory.create(this.provideNewerHomeModelProvider, this.provideNewerHomeViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(NewerHomeFragment newerHomeFragment) {
        injectNewerHomeFragment(newerHomeFragment);
    }

    private NewerHomeFragment injectNewerHomeFragment(NewerHomeFragment newerHomeFragment) {
        BaseFragment_MembersInjector.injectMPresenter(newerHomeFragment, (IPresenter) this.newerHomePresenterProvider.get());
        return newerHomeFragment;
    }
}
