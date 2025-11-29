package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityModule_ProvideCommunityModelFactory;
import com.seven.movie.community.di.module.CommunityModule_ProvideCommunityViewFactory;
import com.seven.movie.community.mvp.contract.CommunityContract$Model;
import com.seven.movie.community.mvp.contract.CommunityContract$View;
import com.seven.movie.community.mvp.model.CommunityModel;
import com.seven.movie.community.mvp.model.CommunityModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityPresenter;
import com.seven.movie.community.mvp.presenter.CommunityPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityComponent implements CommunityComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityModel> communityModelProvider;
    private Provider<CommunityPresenter> communityPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityContract$Model> provideCommunityModelProvider;
    private Provider<CommunityContract$View> provideCommunityViewProvider;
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

    private DaggerCommunityComponent(DaggerCommunityComponent$Builder daggerCommunityComponent$Builder) {
        initialize(daggerCommunityComponent$Builder);
    }

    public static DaggerCommunityComponent$Builder builder() {
        return new DaggerCommunityComponent$Builder(null);
    }

    private void initialize(DaggerCommunityComponent$Builder daggerCommunityComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityComponent$Builder.access$100(daggerCommunityComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityComponent$Builder.access$100(daggerCommunityComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityComponent$Builder.access$100(daggerCommunityComponent$Builder));
        this.communityModelProvider = DoubleCheck.provider(CommunityModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityModelProvider = DoubleCheck.provider(CommunityModule_ProvideCommunityModelFactory.create(DaggerCommunityComponent$Builder.access$200(daggerCommunityComponent$Builder), this.communityModelProvider));
        this.provideCommunityViewProvider = DoubleCheck.provider(CommunityModule_ProvideCommunityViewFactory.create(DaggerCommunityComponent$Builder.access$200(daggerCommunityComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityComponent$Builder.access$100(daggerCommunityComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityComponent$Builder.access$100(daggerCommunityComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityComponent$Builder.access$100(daggerCommunityComponent$Builder));
        this.communityPresenterProvider = DoubleCheck.provider(CommunityPresenter_Factory.create(this.provideCommunityModelProvider, this.provideCommunityViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityFragment communityFragment) {
        injectCommunityFragment(communityFragment);
    }

    private CommunityFragment injectCommunityFragment(CommunityFragment communityFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityFragment, (IPresenter) this.communityPresenterProvider.get());
        return communityFragment;
    }
}
