package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityPageModule_ProvideCommunityPageModelFactory;
import com.seven.movie.community.di.module.CommunityPageModule_ProvideCommunityPageViewFactory;
import com.seven.movie.community.mvp.contract.CommunityPageContract$Model;
import com.seven.movie.community.mvp.contract.CommunityPageContract$View;
import com.seven.movie.community.mvp.model.CommunityPageModel;
import com.seven.movie.community.mvp.model.CommunityPageModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter;
import com.seven.movie.community.mvp.presenter.CommunityPagePresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityPageFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityPageComponent implements CommunityPageComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityPageModel> communityPageModelProvider;
    private Provider<CommunityPagePresenter> communityPagePresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityPageContract$Model> provideCommunityPageModelProvider;
    private Provider<CommunityPageContract$View> provideCommunityPageViewProvider;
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

    private DaggerCommunityPageComponent(DaggerCommunityPageComponent$Builder daggerCommunityPageComponent$Builder) {
        initialize(daggerCommunityPageComponent$Builder);
    }

    public static DaggerCommunityPageComponent$Builder builder() {
        return new DaggerCommunityPageComponent$Builder(null);
    }

    private void initialize(DaggerCommunityPageComponent$Builder daggerCommunityPageComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityPageComponent$Builder.access$100(daggerCommunityPageComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityPageComponent$Builder.access$100(daggerCommunityPageComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityPageComponent$Builder.access$100(daggerCommunityPageComponent$Builder));
        this.communityPageModelProvider = DoubleCheck.provider(CommunityPageModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityPageModelProvider = DoubleCheck.provider(CommunityPageModule_ProvideCommunityPageModelFactory.create(DaggerCommunityPageComponent$Builder.access$200(daggerCommunityPageComponent$Builder), this.communityPageModelProvider));
        this.provideCommunityPageViewProvider = DoubleCheck.provider(CommunityPageModule_ProvideCommunityPageViewFactory.create(DaggerCommunityPageComponent$Builder.access$200(daggerCommunityPageComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityPageComponent$Builder.access$100(daggerCommunityPageComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityPageComponent$Builder.access$100(daggerCommunityPageComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityPageComponent$Builder.access$100(daggerCommunityPageComponent$Builder));
        this.communityPagePresenterProvider = DoubleCheck.provider(CommunityPagePresenter_Factory.create(this.provideCommunityPageModelProvider, this.provideCommunityPageViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityPageFragment communityPageFragment) {
        injectCommunityPageFragment(communityPageFragment);
    }

    private CommunityPageFragment injectCommunityPageFragment(CommunityPageFragment communityPageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityPageFragment, (IPresenter) this.communityPagePresenterProvider.get());
        return communityPageFragment;
    }
}
