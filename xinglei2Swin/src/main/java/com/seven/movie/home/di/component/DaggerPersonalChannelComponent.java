package com.seven.movie.home.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.home.di.module.PersonalChannelModule_ProvidePersonalChannelModelFactory;
import com.seven.movie.home.di.module.PersonalChannelModule_ProvidePersonalChannelViewFactory;
import com.seven.movie.home.mvp.contract.PersonalChannelContract$Model;
import com.seven.movie.home.mvp.contract.PersonalChannelContract$View;
import com.seven.movie.home.mvp.model.PersonalChannelModel;
import com.seven.movie.home.mvp.model.PersonalChannelModel_Factory;
import com.seven.movie.home.mvp.presenter.PersonalChannelPresenter;
import com.seven.movie.home.mvp.presenter.PersonalChannelPresenter_Factory;
import com.seven.movie.home.mvp.ui.fragment.PersonalChannelFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerPersonalChannelComponent implements PersonalChannelComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<PersonalChannelModel> personalChannelModelProvider;
    private Provider<PersonalChannelPresenter> personalChannelPresenterProvider;
    private Provider<PersonalChannelContract$Model> providePersonalChannelModelProvider;
    private Provider<PersonalChannelContract$View> providePersonalChannelViewProvider;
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

    private DaggerPersonalChannelComponent(DaggerPersonalChannelComponent$Builder daggerPersonalChannelComponent$Builder) {
        initialize(daggerPersonalChannelComponent$Builder);
    }

    public static DaggerPersonalChannelComponent$Builder builder() {
        return new DaggerPersonalChannelComponent$Builder(null);
    }

    private void initialize(DaggerPersonalChannelComponent$Builder daggerPersonalChannelComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerPersonalChannelComponent$Builder.access$100(daggerPersonalChannelComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerPersonalChannelComponent$Builder.access$100(daggerPersonalChannelComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerPersonalChannelComponent$Builder.access$100(daggerPersonalChannelComponent$Builder));
        this.personalChannelModelProvider = DoubleCheck.provider(PersonalChannelModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.providePersonalChannelModelProvider = DoubleCheck.provider(PersonalChannelModule_ProvidePersonalChannelModelFactory.create(DaggerPersonalChannelComponent$Builder.access$200(daggerPersonalChannelComponent$Builder), this.personalChannelModelProvider));
        this.providePersonalChannelViewProvider = DoubleCheck.provider(PersonalChannelModule_ProvidePersonalChannelViewFactory.create(DaggerPersonalChannelComponent$Builder.access$200(daggerPersonalChannelComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerPersonalChannelComponent$Builder.access$100(daggerPersonalChannelComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerPersonalChannelComponent$Builder.access$100(daggerPersonalChannelComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerPersonalChannelComponent$Builder.access$100(daggerPersonalChannelComponent$Builder));
        this.personalChannelPresenterProvider = DoubleCheck.provider(PersonalChannelPresenter_Factory.create(this.providePersonalChannelModelProvider, this.providePersonalChannelViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(PersonalChannelFragment personalChannelFragment) {
        injectPersonalChannelFragment(personalChannelFragment);
    }

    private PersonalChannelFragment injectPersonalChannelFragment(PersonalChannelFragment personalChannelFragment) {
        BaseFragment_MembersInjector.injectMPresenter(personalChannelFragment, (IPresenter) this.personalChannelPresenterProvider.get());
        return personalChannelFragment;
    }
}
