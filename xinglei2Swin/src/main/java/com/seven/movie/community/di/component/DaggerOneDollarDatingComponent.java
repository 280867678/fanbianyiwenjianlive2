package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.OneDollarDatingModule_ProvideOneDollarDatingModelFactory;
import com.seven.movie.community.di.module.OneDollarDatingModule_ProvideOneDollarDatingViewFactory;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$Model;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import com.seven.movie.community.mvp.model.OneDollarDatingModel;
import com.seven.movie.community.mvp.model.OneDollarDatingModel_Factory;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter;
import com.seven.movie.community.mvp.presenter.OneDollarDatingPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.OneDollarDatingFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerOneDollarDatingComponent implements OneDollarDatingComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<OneDollarDatingModel> oneDollarDatingModelProvider;
    private Provider<OneDollarDatingPresenter> oneDollarDatingPresenterProvider;
    private Provider<OneDollarDatingContract$Model> provideOneDollarDatingModelProvider;
    private Provider<OneDollarDatingContract$View> provideOneDollarDatingViewProvider;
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

    private DaggerOneDollarDatingComponent(DaggerOneDollarDatingComponent$Builder daggerOneDollarDatingComponent$Builder) {
        initialize(daggerOneDollarDatingComponent$Builder);
    }

    public static DaggerOneDollarDatingComponent$Builder builder() {
        return new DaggerOneDollarDatingComponent$Builder(null);
    }

    private void initialize(DaggerOneDollarDatingComponent$Builder daggerOneDollarDatingComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerOneDollarDatingComponent$Builder.access$100(daggerOneDollarDatingComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerOneDollarDatingComponent$Builder.access$100(daggerOneDollarDatingComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerOneDollarDatingComponent$Builder.access$100(daggerOneDollarDatingComponent$Builder));
        this.oneDollarDatingModelProvider = DoubleCheck.provider(OneDollarDatingModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideOneDollarDatingModelProvider = DoubleCheck.provider(OneDollarDatingModule_ProvideOneDollarDatingModelFactory.create(DaggerOneDollarDatingComponent$Builder.access$200(daggerOneDollarDatingComponent$Builder), this.oneDollarDatingModelProvider));
        this.provideOneDollarDatingViewProvider = DoubleCheck.provider(OneDollarDatingModule_ProvideOneDollarDatingViewFactory.create(DaggerOneDollarDatingComponent$Builder.access$200(daggerOneDollarDatingComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerOneDollarDatingComponent$Builder.access$100(daggerOneDollarDatingComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerOneDollarDatingComponent$Builder.access$100(daggerOneDollarDatingComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerOneDollarDatingComponent$Builder.access$100(daggerOneDollarDatingComponent$Builder));
        this.oneDollarDatingPresenterProvider = DoubleCheck.provider(OneDollarDatingPresenter_Factory.create(this.provideOneDollarDatingModelProvider, this.provideOneDollarDatingViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(OneDollarDatingFragment oneDollarDatingFragment) {
        injectOneDollarDatingFragment(oneDollarDatingFragment);
    }

    private OneDollarDatingFragment injectOneDollarDatingFragment(OneDollarDatingFragment oneDollarDatingFragment) {
        BaseFragment_MembersInjector.injectMPresenter(oneDollarDatingFragment, (IPresenter) this.oneDollarDatingPresenterProvider.get());
        return oneDollarDatingFragment;
    }
}
