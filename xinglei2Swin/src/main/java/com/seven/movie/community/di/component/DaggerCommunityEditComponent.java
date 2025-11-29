package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityEditModule_ProvideCommunityEditModelFactory;
import com.seven.movie.community.di.module.CommunityEditModule_ProvideCommunityEditViewFactory;
import com.seven.movie.community.mvp.contract.CommunityEditContract$Model;
import com.seven.movie.community.mvp.contract.CommunityEditContract$View;
import com.seven.movie.community.mvp.model.CommunityEditModel;
import com.seven.movie.community.mvp.model.CommunityEditModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityEditPresenter;
import com.seven.movie.community.mvp.presenter.CommunityEditPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityEditFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityEditComponent implements CommunityEditComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityEditModel> communityEditModelProvider;
    private Provider<CommunityEditPresenter> communityEditPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityEditContract$Model> provideCommunityEditModelProvider;
    private Provider<CommunityEditContract$View> provideCommunityEditViewProvider;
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

    private DaggerCommunityEditComponent(DaggerCommunityEditComponent$Builder daggerCommunityEditComponent$Builder) {
        initialize(daggerCommunityEditComponent$Builder);
    }

    public static DaggerCommunityEditComponent$Builder builder() {
        return new DaggerCommunityEditComponent$Builder(null);
    }

    private void initialize(DaggerCommunityEditComponent$Builder daggerCommunityEditComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityEditComponent$Builder.access$100(daggerCommunityEditComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityEditComponent$Builder.access$100(daggerCommunityEditComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityEditComponent$Builder.access$100(daggerCommunityEditComponent$Builder));
        this.communityEditModelProvider = DoubleCheck.provider(CommunityEditModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityEditModelProvider = DoubleCheck.provider(CommunityEditModule_ProvideCommunityEditModelFactory.create(DaggerCommunityEditComponent$Builder.access$200(daggerCommunityEditComponent$Builder), this.communityEditModelProvider));
        this.provideCommunityEditViewProvider = DoubleCheck.provider(CommunityEditModule_ProvideCommunityEditViewFactory.create(DaggerCommunityEditComponent$Builder.access$200(daggerCommunityEditComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityEditComponent$Builder.access$100(daggerCommunityEditComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityEditComponent$Builder.access$100(daggerCommunityEditComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityEditComponent$Builder.access$100(daggerCommunityEditComponent$Builder));
        this.communityEditPresenterProvider = DoubleCheck.provider(CommunityEditPresenter_Factory.create(this.provideCommunityEditModelProvider, this.provideCommunityEditViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityEditFragment communityEditFragment) {
        injectCommunityEditFragment(communityEditFragment);
    }

    private CommunityEditFragment injectCommunityEditFragment(CommunityEditFragment communityEditFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityEditFragment, (IPresenter) this.communityEditPresenterProvider.get());
        return communityEditFragment;
    }
}
